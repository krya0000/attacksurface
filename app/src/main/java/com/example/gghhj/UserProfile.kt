package com.example.gghhj

import android.os.Bundle

data class UserProfile(
    val userId: String? = null,
    val nickname: String? = null,
    val firstName: String? = null,
    val lastName: String? = null,
    val birthday: String? = null,        // в формате "YYYY-MM-DD"
    val gender: Int? = null,             // 1 — мужской, 2 — женский
    val avatarUrl: String? = null,
    val email: String? = null
) {
    constructor(bundle: Bundle) : this(
        userId = bundle.getString("userId"),
        nickname = bundle.getString("nickname"),
        firstName = bundle.getString("firstName"),
        lastName = bundle.getString("lastName"),
        birthday = bundle.getString("birthday"),
        gender = bundle.getInt("gender", 0).takeIf { it != 0 },
        avatarUrl = bundle.getString("avatarUrl"),
        email = bundle.getString("email")
    )
}