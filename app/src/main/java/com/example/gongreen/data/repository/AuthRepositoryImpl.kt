package com.example.gongreen.data.repository

import com.example.gongreen.domain.model.User
import com.example.gongreen.domain.repository.AuthRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

class AuthRepositoryImpl @Inject constructor(private val auth: FirebaseAuth): AuthRepository
{
    override suspend fun login(
        email: String,
        password: String
    ): Result<User> {
        return safeAuthCall{
            val result = auth.signInWithEmailAndPassword(email.trim(), password).await()

            val user = requireNotNull(result.user)

            user.toDomain()
        }
    }

    override suspend fun register(
        email: String,
        password: String
    ): Result<User> {
        return safeAuthCall{
            val result = auth.createUserWithEmailAndPassword(email.trim(), password).await()

            val user = requireNotNull(result.user)

            user.toDomain()
        }
    }

    override suspend fun resetPassword(
        email: String,
        password: String
    ): Result<Unit> {
        return safeAuthCall {
            auth.sendPasswordResetEmail(email.trim()).await()
            Unit
        }
    }

    override fun logout() {
        auth.signOut()
    }

    override fun getCurrentUser(): User? {
        return auth.currentUser?.toDomain()
    }

    override fun observeAuthState(): Flow<User?> {
        return callbackFlow {
            val listener = FirebaseAuth.AuthStateListener { firebaseAuth ->
                val user = firebaseAuth.currentUser

                trySend(user?.toDomain())
            }

            auth.addAuthStateListener(listener)

            awaitClose {
                auth.removeAuthStateListener(listener)
            }
        }
    }

    private fun FirebaseUser.toDomain(): User
    {
        return User(
            id = uid,
            email = email,
            displayName = displayName,
            photoUrl = photoUrl?.toString(),
            isEmailVerified = isEmailVerified
        )
    }

    private suspend fun <T> safeAuthCall(
        operation: suspend () -> T
    ): Result<T> {
        return try {
            val result = operation()

            Result.success(result)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

}