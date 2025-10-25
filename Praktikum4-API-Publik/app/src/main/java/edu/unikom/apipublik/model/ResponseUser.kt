package edu.unikom.apipublik.model

//gson serialize name

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.android.parcel.Parcelize

@Parcelize
data class ResponseUser(
    @SerializedName("name")
    val name: String? = null,

    @SerializedName("powerstats")
    val powerstats: Powerstats? = null,

    @SerializedName("biography")
    val biography: Biography? = null,

    @SerializedName("image")
    val images: Image? = null
) :Parcelable

@Parcelize
data class Biography(
    @SerializedName("full-name")
    val fullName: String? = null
):Parcelable

@Parcelize
data class Image(
    @SerializedName("url")
    val url: String? = null
):Parcelable

@Parcelize
data class Powerstats(
    @SerializedName("intelligence")
    val intelligence: String? = null,
    val strength: String? = null,
    val speed: String? = null,
    val durability: String? = null,
    val power: String? = null,
    val combat: String? = null
):Parcelable
