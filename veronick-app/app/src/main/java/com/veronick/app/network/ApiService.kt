package com.veronick.app.network

import com.veronick.app.data.*
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    @POST("auth/signup")
    suspend fun signUp(@Body body: SignUpRequest): Response<AuthResponse>

    @POST("auth/signin")
    suspend fun signIn(@Body body: SignInRequest): Response<AuthResponse>

    @POST("auth/refresh")
    suspend fun refresh(@Body body: RefreshRequest): Response<RefreshResponse>

    @POST("auth/refresh")
    fun refreshCall(@Body body: RefreshRequest): Call<RefreshResponse>

    @POST("auth/logout")
    suspend fun logout(@Body body: RefreshRequest): Response<Map<String, Boolean>>

    @GET("auth/me")
    suspend fun me(): Response<MeResponse>

    @GET("referrals/{code}")
    suspend fun lookupReferral(@Path("code") code: String): Response<ReferralLookupResponse>

    @GET("referrals/me/link")
    suspend fun myReferralLink(): Response<Map<String, String>>

    @GET("referrals/me/referrals")
    suspend fun myReferrals(): Response<Map<String, List<Map<String, Any>>>>

    @GET("catalog")
    suspend fun catalog(): Response<CatalogResponse>

    @POST("orders")
    suspend fun createOrder(@Body body: CreateOrderRequest): Response<OrderResponse>

    @POST("payments/qr")
    suspend fun payQr(@Body body: QrPayRequest): Response<QrPayResponse>

    @GET("payments/{externalId}")
    suspend fun paymentStatus(@Path("externalId") externalId: String): Response<PaymentStatusResponse>

    @POST("distributors/apply")
    suspend fun applyDistributor(): Response<Map<String, Any>>
}
