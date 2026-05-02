package com.example.odoopractice

import com.google.gson.JsonObject
import retrofit2.http.Body
import retrofit2.http.POST

interface OdooApi {

    @POST("jsonrpc")
    suspend fun call(@Body body: JsonObject): JsonObject

}