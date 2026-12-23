package com.example.gongreen.ui.feature.auth

import com.example.gongreen.domain.model.User

sealed interface SessionState
{
    data object Loading: SessionState
    data object Unauthenticated: SessionState

    data class Authenticated(val user: User): SessionState
}