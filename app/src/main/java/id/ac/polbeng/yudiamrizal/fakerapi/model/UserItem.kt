package id.ac.polbeng.yudiamrizal.fakerapi.model

import com.google.gson.annotations.SerializedName

data class UserItem(
    @SerializedName("id")
    val id: Int,

    @SerializedName("firstname")
    val firstname: String,

    @SerializedName("lastname")
    val lastname: String,

    @SerializedName("email")
    val email: String,

    @SerializedName("phone")
    val phone: String,

    @SerializedName("birthday")
    val birthday: String,

    @SerializedName("gender")
    val gender: String,

    @SerializedName("website")
    val website: String,

    @SerializedName("image")
    val image: String,

    @SerializedName("address")
    val address: Address
)

data class Address(
    @SerializedName("street")
    val street: String,

    @SerializedName("city")
    val city: String,

    @SerializedName("zipcode")
    val zipcode: String,

    @SerializedName("country")
    val country: String
)