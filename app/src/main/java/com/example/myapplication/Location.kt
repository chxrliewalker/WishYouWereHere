package com.example.myapplication

import android.os.Parcel
import android.os.Parcelable


///// HAD A MASSIVE PROBLEM WITH GRADLE IMPORTING @PARCELIZE. ENDED UP
//// JUST WRITING THE LOGIC MYSELF
data class Location(
    val name: String,
    val city: String,
    val dateLastVisit: String,
    val rating: Float,
    val imageResId: Int
) : Parcelable {

    // Read values back from the Parcel
    constructor(parcel: Parcel) : this(
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readFloat(),
        parcel.readInt()
    )

    // Write values into the Parcel
    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(name)
        parcel.writeString(city)
        parcel.writeString(dateLastVisit)
        parcel.writeFloat(rating)
        parcel.writeInt(imageResId)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<Location> {
        override fun createFromParcel(parcel: Parcel): Location = Location(parcel)
        override fun newArray(size: Int): Array<Location?> = arrayOfNulls(size)
    }
}