package com.example.chatapp

import com.example.chatapp.data.network.NetworkResponse
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class UserRepositoryImpl : UserRepository {

    private val firebaseFirestore = FirebaseFirestore.getInstance()
    override suspend fun getAllUsers(): NetworkResponse<List<UserModel>> {
        return try {
            val snapshot = firebaseFirestore.collection("users").get().await()
            val currentUserId = FirebaseAuth.getInstance().uid
            val users = snapshot.documents.mapNotNull { documentSnapshot ->
                documentSnapshot.toObject(UserModel::class.java)

            }.filter {
                it.id != currentUserId
            }
            NetworkResponse.Success(users)
        } catch (e: Exception) {
            NetworkResponse.Failure(e.localizedMessage ?: "")
        }
    }

    override suspend fun getLoggedInUser(): NetworkResponse<UserModel> {
        return try {
            val uid = FirebaseAuth.getInstance().uid
            if (uid != null) {
                val doc = firebaseFirestore.collection("users").document(uid).get()
                    .await()
                val user = doc.toObject(UserModel::class.java)
                if (user != null) {
                    return NetworkResponse.Success(user)
                } else {
                    NetworkResponse.Failure("User Not Found")
                }
            } else {
                NetworkResponse.Failure("User not logged in")
            }
        } catch (e: Exception) {
            NetworkResponse.Failure(e.localizedMessage ?: "Something went wrong")
        }
    }
}