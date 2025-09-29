package cis3334.kotlin_firebase_parklist.viewmodel

import androidx.lifecycle.ViewModel
import cis3334.kotlin_firebase_parklist.data.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AuthViewModel : ViewModel() {

    private val _user = MutableStateFlow<User?>(null)
    val user: StateFlow<User?> = _user.asStateFlow()

    // We can add a StateFlow for loading/error states later if needed
    // private val _authInProgress = MutableStateFlow(false)
    // val authInProgress: StateFlow<Boolean> = _authInProgress.asStateFlow()

    // private val _authError = MutableStateFlow<String?>(null)
    // val authError: StateFlow<String?> = _authError.asStateFlow()

    /**
     * Simulates signing in a user.
     * Later, this will call Firebase Authentication.
     */
    fun signIn(email: String, password: String) {
        // TODO: Implement actual Firebase sign-in
        // For now, simulate success with a dummy user if email and password are not blank
        if (email.isNotBlank() && password.isNotBlank()) {
            // Retrieve existing user details if any, or create new. For now, always creates new on sign-in.
            _user.value = User(
                uid = "dummyUid-${email.hashCode()}", 
                email = email,
                displayName = "Dummy ${email.substringBefore("@")}", // Add a dummy display name for signIn too
                favoriteParkType = "Any"
            )
            // _authError.value = null // Clear any previous error
        } else {
            // _user.value = null // Ensure user is null if sign-in fails due to blank fields
            // _authError.value = "Email and password cannot be blank."
        }
    }

    /**
     * Simulates signing up a new user.
     * Later, this will call Firebase Authentication.
     */
    fun signUp(email: String, password: String, displayName: String?, favoriteParkType: String?) {
        // TODO: Implement actual Firebase sign-up
        // For now, simulate success with a dummy user if email and password are not blank
        if (email.isNotBlank() && password.isNotBlank()) {
            _user.value = User(
                uid = "dummyUid-${email.hashCode()}-new", 
                email = email, 
                displayName = displayName,
                favoriteParkType = favoriteParkType
            )
            // _authError.value = null
        } else {
            // _user.value = null
            // _authError.value = "Email and password cannot be blank for sign up."
        }
    }

    /**
     * Signs out the current user.
     */
    fun signOut() {
        // TODO: Implement actual Firebase sign-out
        _user.value = null
    }

    override fun onCleared() {
        super.onCleared()
        // Clean up resources if any
    }
}
