package com.sigmasocial.app.data.repository

import com.sigmasocial.app.data.api.SigmaSocialApi
import com.sigmasocial.app.data.api.UpdateUserRequest
import com.sigmasocial.app.data.model.User
import com.sigmasocial.app.data.model.Friend
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(
    private val api: SigmaSocialApi
) {
    // … all User-related methods you pasted …
}
