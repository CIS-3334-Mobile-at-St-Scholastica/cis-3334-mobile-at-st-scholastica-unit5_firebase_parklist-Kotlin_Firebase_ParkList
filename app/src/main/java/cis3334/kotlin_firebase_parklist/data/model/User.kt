package cis3334.kotlin_firebase_parklist.data.model

/**
 * Represents a user.
 * For now, it's a simplified version. It will be aligned with FirebaseUser later.
 */
data class User(
    val uid: String,
    val email: String? = null, // Email might be null depending on the auth provider
    val displayName: String? = null,
    val favoriteParkType: String? = null // e.g., "National", "State", "Local", "Dog Park"
)
