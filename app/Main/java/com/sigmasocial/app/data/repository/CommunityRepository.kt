package com.sigmasocial.app.data.repository

import com.sigmasocial.app.data.api.SigmaSocialApi
import com.sigmasocial.app.data.api.CreateCommunityRequest
import com.sigmasocial.app.data.model.Community
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CommunityRepository @Inject constructor(
    private val api: SigmaSocialApi
) {
    // … all Community-related methods you pasted …
}
