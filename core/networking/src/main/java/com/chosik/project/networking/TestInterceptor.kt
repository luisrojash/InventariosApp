package com.chosik.project.networking

import okhttp3.Interceptor
import okhttp3.Response


class TestInterceptor() : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val requestBuilder = request.newBuilder()

        val neededToAddBearerToken = isValidPath(request.url.toUri().rawPath)


        return chain.proceed(requestBuilder.build())
    }

    private fun isValidPath(rawPath: String): Boolean {
        if (rawPath.contains("v1/users/login")) return false
        if (rawPath.contains("v2/auth/refresh-token")) return false
        return true
    }
}