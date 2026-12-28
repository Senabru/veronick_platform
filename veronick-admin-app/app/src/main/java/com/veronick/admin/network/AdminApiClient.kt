package com.veronick.admin.network

import com.veronick.admin.BuildConfig
import com.veronick.admin.data.RefreshRequest
import okhttp3.Authenticator
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.IOException
import java.util.concurrent.TimeUnit

object AdminApiClient {

    @Volatile private var instance: AdminApiService? = null

    fun create(session: AdminSessionManager): AdminApiService = TODO("withheld")

    private fun retrofit(client: OkHttpClient) = TODO("withheld")

    private fun build(session: AdminSessionManager): AdminApiService { /* withheld */ }
}

private class TokenAuthenticator(private val session: AdminSessionManager, private val refreshApi: AdminApiService) : Authenticator {

    override fun authenticate(route: Route?, response: Response): Request? { /* withheld */ }

    private fun withToken(response: Response, token: String): Request = TODO("withheld")

    private fun attempts(response: Response): Int { /* withheld */ }
}
