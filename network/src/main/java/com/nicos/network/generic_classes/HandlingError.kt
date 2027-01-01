package com.nicos.network.generic_classes

import android.content.Context
import com.nicos.network.R
import okhttp3.ResponseBody
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException

class HandlingError(private var context: Context) {
    fun handleErrorMessage(e: Throwable): String {
        return when (e) {
            is HttpException -> {
                val responseBody: ResponseBody? = e.response()?.errorBody()
                val errorMessage = responseBody?.let { getErrorMessage(it.string()) }
                    ?: context.getString(R.string.something_went_wrong)
                errorMessage
            }

            is SocketTimeoutException -> {
                context.getString(R.string.something_went_wrong_with_server)
            }

            is IOException -> {
                context.getString(R.string.check_your_internet_connection)
            }

            else -> {
                e.message ?: context.getString(R.string.something_went_wrong)
            }
        }
    }

    private fun getErrorMessage(errorBody: String): String {
        return try {
            JSONObject(errorBody).getString("message") // depends on the server's JSON key
        } catch (e: JSONException) {
            context.getString(R.string.something_went_wrong)
        }
    }
}