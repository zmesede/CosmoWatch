package com.example.cosmowatch.Launch

import com.google.gson.annotations.SerializedName

data class Launch(
    val id: String,
    val name: String,
    val net: String,
    @SerializedName("launch_service_provider") val launchServiceProvider: LaunchServiceProvider?,
    val imageUrl: String
)