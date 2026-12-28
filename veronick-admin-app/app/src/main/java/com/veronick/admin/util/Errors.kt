package com.veronick.admin.util

import com.google.gson.Gson
import com.veronick.admin.data.ApiError
import retrofit2.Response

object Errors {
    fun parse(response: Response<*>): ApiError { /* withheld */ }
}
