package com.example.cosmowatch.model

import com.google.gson.annotations.SerializedName

data class Launch(
    val name: String,
    @SerializedName("date_utc") val date: String,
    @SerializedName("links") val links: Links
)

data class Links(
    @SerializedName("patch") val patch: Patch
)

data class Patch(
    @SerializedName("small") val imageUrl: String?
)