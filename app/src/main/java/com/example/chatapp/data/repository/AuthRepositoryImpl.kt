package com.example.chatapp.data.repository

import android.annotation.SuppressLint
import com.example.chatapp.UserModel
import com.example.chatapp.data.network.NetworkResponse
import com.example.chatapp.domain.repository.AuthRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.UserProfileChangeRequest
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

class AuthRepositoryImpl : AuthRepository {
    val firebaseAuth = FirebaseAuth.getInstance()
    private val firebaseFirestore = FirebaseFirestore.getInstance()
    override suspend fun signUp(email: String, password: String): NetworkResponse<FirebaseUser> {
        return try {

            withContext(Dispatchers.IO) {
                val result = firebaseAuth.createUserWithEmailAndPassword(email, password).await()
                NetworkResponse.Success(result.user!!)
            }
        } catch (e: Exception) {
            NetworkResponse.Failure(e.localizedMessage ?: "An unexpected error occurred")
        }
    }

    override suspend fun signIn(email: String, password: String): NetworkResponse<FirebaseUser> {
        return try {

            withContext(Dispatchers.IO) {
                val result = firebaseAuth.signInWithEmailAndPassword(email, password).await()
                NetworkResponse.Success(result.user!!)
            }
        } catch (e: Exception) {
            NetworkResponse.Failure(e.localizedMessage ?: "An unexpected error occurred")
        }
    }

    override fun signOut() {
        firebaseAuth.signOut()
    }

    override fun isUserLoggedIn(): Boolean {
        return firebaseAuth.currentUser != null
    }

    override suspend fun saveUserInDb(
        uid: String,
        name: String,
        password: String,
        email: String
    ): NetworkResponse<Boolean> {
        return try {
            val model = UserModel(
                name = name,
                password = password,
                email = email,
                id = uid
            )
            firebaseFirestore.collection("users").document(uid).set(model)
                .await()
            NetworkResponse.Success(true)
        } catch (e: Exception) {
            NetworkResponse.Failure(e.localizedMessage ?: "")
        }
    }

    @SuppressLint("SuspiciousIndentation")
    override suspend fun setDisplayName(displayName: String): NetworkResponse<Boolean> {
        return try{
        val user = firebaseAuth.currentUser
            if (user == null){
                return NetworkResponse.Failure("No user logged In")
            }
            withContext(Dispatchers.IO) {
                val profileUpdate = UserProfileChangeRequest.Builder()
                    .setDisplayName(displayName)
                    .build()
                user.updateProfile(profileUpdate).await()
                user.reload().await()
                firebaseFirestore.collection("users").document(user.uid)
                    .update("name", displayName).await()
            }
            NetworkResponse.Success(true)
        }
        catch (e: Exception){
            NetworkResponse.Failure(e.localizedMessage ?: "Failed to update name")
        }
    }
}