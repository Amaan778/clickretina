package com.app.clickretina

import retrofit2.Call
import retrofit2.http.GET

interface ApiService {

    @GET("android-assesment/profile/refs/heads/main/data.json")
    fun getProfile(): Call<UserResponse>
}
