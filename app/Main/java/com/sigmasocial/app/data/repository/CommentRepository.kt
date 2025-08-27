package com.sigmasocial.app.data.repository

import com.sigmasocial.app.data.api.SigmaSocialApi
import com.sigmasocial.app.data.api.AddCommentRequest
import com.sigmasocial.app.data.api.VoteRequest
import com.sigmasocial.app.data.model.Comment
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CommentRepository @Inject constructor(
    private val api: SigmaSocialApi
) {
    // … all Comment-related methods you pasted …
}
