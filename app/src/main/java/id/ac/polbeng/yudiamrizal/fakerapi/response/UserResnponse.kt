package id.ac.polbeng.yudiamrizal.fakerapi.response

import com.google.gson.annotations.SerializedName
import id.ac.polbeng.yudiamrizal.fakerapi.model.UserItem

data class UserResponse(
    @SerializedName("data")
    val data: List<UserItem>,

    @SerializedName("status")
    val status: String
)