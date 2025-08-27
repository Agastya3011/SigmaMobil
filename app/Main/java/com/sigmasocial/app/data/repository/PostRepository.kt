package com.sigmasocial.app.data.repository

import com.sigmasocial.app.data.api.SigmaSocialApi
import com.sigmasocial.app.data.api.CreatePostRequest
import com.sigmasocial.app.data.api.VoteRequest
import com.sigmasocial.app.data.api.RateRequest
import com.sigmasocial.app.data.model.Post
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PostRepository @Inject constructor(
    private val api: SigmaSocialApi
) {
    // … all Post-related methods you pasted …
}
