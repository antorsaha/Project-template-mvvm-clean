package com.saha.projectsetuptest.data.model

import com.google.gson.annotations.SerializedName

data class MessageTextDto(
    @SerializedName("message")
    val text: String,

    @SerializedName("success")
    val success: Boolean,
)