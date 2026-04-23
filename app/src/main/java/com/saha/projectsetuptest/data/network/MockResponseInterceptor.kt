package com.saha.projectsetuptest.data.network

import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.Protocol
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody

/**
 * Returns fixed JSON for local paths so Retrofit can be exercised without a real backend.
 */
class MockResponseInterceptor : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val path = chain.request().url.encodedPath.trimEnd('/')
        val bodyJson = when {
            path.endsWith("/test") -> """{"text":"Hello from api"}"""
            path.endsWith("/user") -> """
                {"id":"user_001","name":"John Doe","phoneNumber":"+1-202-555-0147",
                "email":"john.doe@example.com","address":"221B Baker Street, London"}
            """.trimIndent().replace("\n", "")

            else -> null
        } ?: return chain.proceed(chain.request())

        val body = bodyJson.toResponseBody(JSON_MEDIA_TYPE)
        return Response.Builder()
            .request(chain.request())
            .protocol(Protocol.HTTP_1_1)
            .code(200)
            .message("OK")
            .body(body)
            .build()
    }

    companion object {
        private val JSON_MEDIA_TYPE = "application/json; charset=utf-8".toMediaType()
    }
}
