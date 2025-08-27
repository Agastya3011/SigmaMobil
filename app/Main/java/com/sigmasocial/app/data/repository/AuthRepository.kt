package com.sigmasocial.app.data.repository

import com.sigmasocial.app.data.api.SigmaSocialApi
import com.sigmasocial.app.data.api.GoogleAuthRequest
import com.sigmasocial.app.data.api.DiscordAuthRequest
import com.sigmasocial.app.data.model.User
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val api: SigmaSocialApi
) {
    // … all Auth-related methods you pasted …
}
