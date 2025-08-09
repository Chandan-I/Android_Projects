package com.example.consultrapidapp1.Model

import android.os.Parcel
import android.os.Parcelable

data class DoctorsModel(
    val doctorFirstName: String = "",
    val doctorLastName: String = "",
    val doctorPhone: String = "",
    val doctorDegree: String = "",
    val doctorSpecialization: String = "",
    val doctorExperience: String = "",
    val doctorFee: String = "",
    val bioTxt: String = ""
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readString().toString()
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(doctorFirstName)
        parcel.writeString(doctorLastName)
        parcel.writeString(doctorPhone)
        parcel.writeString(doctorDegree)
        parcel.writeString(doctorSpecialization)
        parcel.writeString(doctorExperience)
        parcel.writeString(doctorFee)
        parcel.writeString(bioTxt)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<DoctorsModel> {
        override fun createFromParcel(parcel: Parcel): DoctorsModel {
            return DoctorsModel(parcel)
        }

        override fun newArray(size: Int): Array<DoctorsModel?> {
            return arrayOfNulls(size)
        }
    }
}
