package com.veronick.admin.network

import com.veronick.admin.data.*
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.*

interface AdminApiService {

    @POST("auth/signin") suspend fun signIn(@Body body: AdminSignInRequest): Response<AuthResponse>
    @POST("auth/refresh") fun refreshCall(@Body body: RefreshRequest): Call<RefreshResponse>
    @POST("auth/change-password") suspend fun changePassword(@Body body: ChangePasswordRequest): Response<Map<String, Boolean>>
    @POST("auth/admin/device/reset") suspend fun resetDeviceBinding(): Response<Map<String, Boolean>>

    @GET("admin/dashboard") suspend fun dashboard(): Response<DashboardResponse>
    @GET("admin/pyramids") suspend fun pyramids(): Response<PyramidsResponse>
    @GET("admin/overdue") suspend fun overdue(): Response<OverdueResponse>

    @GET("admin/members") suspend fun members(@Query("q") q: String? = null): Response<MembersResponse>
    @POST("admin/members/{id}/distributor") suspend fun setDistributor(@Path("id") id: String, @Body body: ValueRequest): Response<Map<String, Any>>
    @POST("admin/members/{id}/active") suspend fun setActive(@Path("id") id: String, @Body body: ValueRequest): Response<Map<String, Any>>

    @GET("admin/transactions") suspend fun transactions(@Query("status") status: String? = null): Response<TransactionsResponse>

    @GET("admin/payments/pending") suspend fun pendingPayments(): Response<PendingPaymentsResponse>
    @POST("admin/payments/{id}/confirm") suspend fun confirmPayment(@Path("id") id: String, @Body body: ConfirmPaymentRequest = ConfirmPaymentRequest()): Response<Map<String, Any>>
    @POST("admin/payments/{id}/reject") suspend fun rejectPayment(@Path("id") id: String): Response<Map<String, Any>>

    @POST("admin/receipts") suspend fun submitReceipt(@Body body: SubmitReceiptRequest): Response<Map<String, Any>>
    @GET("admin/receipts") suspend fun receipts(@Query("status") status: String = "UNMATCHED"): Response<ReceiptsResponse>
    @POST("admin/receipts/{id}/attach") suspend fun attachReceipt(@Path("id") id: String, @Body body: AttachReceiptRequest): Response<Map<String, Any>>
    @POST("admin/receipts/{id}/dismiss") suspend fun dismissReceipt(@Path("id") id: String): Response<Map<String, Any>>

    @GET("whatsapp/events") suspend fun pendingWhatsAppEvents(@Query("status") status: String = "PENDING_ADMIN_REVIEW"): Response<WhatsAppEventsResponse>
    @POST("whatsapp/events") suspend fun submitWhatsAppEvent(@Body body: SubmitWhatsAppEventRequest): Response<Map<String, Any>>
    @POST("whatsapp/events/{id}/approve") suspend fun approveWhatsAppEvent(@Path("id") id: String, @Body body: ApproveEventRequest = ApproveEventRequest()): Response<Map<String, Any>>
    @POST("whatsapp/events/{id}/reject") suspend fun rejectWhatsAppEvent(@Path("id") id: String): Response<Map<String, Any>>

    @GET("commissions") suspend fun commissions(@Query("status") status: String? = null): Response<CommissionsResponse>
    @POST("commissions/{id}/approve-and-pay") suspend fun approveAndPay(@Path("id") id: String, @Body body: ApproveAndPayRequest): Response<ApproveAndPayResponse>
    @POST("commissions/pay-member/{userId}") suspend fun payMember(@Path("userId") userId: String, @Body body: PayMemberRequest): Response<PayMemberResponse>
    @POST("commissions/{id}/mark-paid") suspend fun markPaid(@Path("id") id: String, @Body body: MarkPaidRequest): Response<Map<String, Any>>
}
