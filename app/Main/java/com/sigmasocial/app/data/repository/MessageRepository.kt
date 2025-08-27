package com.sigmasocial.app.data.repository

import com.sigmasocial.app.data.api.SigmaSocialApi
import com.sigmasocial.app.data.api.SendMessageRequest
import com.sigmasocial.app.data.api.CreateConversationRequest
import com.sigmasocial.app.data.model.Message
import com.sigmasocial.app.data.model.Conversation
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MessageRepository @Inject constructor(
    private val api: SigmaSocialApi
) {
    // … all Message-related methods you pasted …
}
