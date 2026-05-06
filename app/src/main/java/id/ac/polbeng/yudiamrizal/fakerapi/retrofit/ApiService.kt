package id.ac.polbeng.yudiamrizal.fakerapi.retrofit

import id.ac.polbeng.yudiamrizal.fakerapi.response.UserResponse
import retrofit2.Call
import retrofit2.http.GET

interface ApiService {

    //@GET("persons")
   // fun getUsers(): Call<UserResponse>

    @GET("persons?_quantity=15&_locale=id_ID")
    fun getUsers(): Call<UserResponse>
}