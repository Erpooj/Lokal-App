package com.example.sem6.dataclass

import android.os.Parcel
import android.os.Parcelable

data class serviceproviderposting(
    var Companyname :String? = null,
    var address :String? = null,
    var field :String? = null,
    var price :String? = null,
    var phone :String? = null,
    var uid :String? = null,
    var postid :String? = null
): Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!


        ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(Companyname)
        parcel.writeString(address)
        parcel.writeString(field)
        parcel.writeString(price)
        parcel.writeString(phone)
        parcel.writeString(uid)
        parcel.writeString(postid)

    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<serviceproviderposting> {
        override fun createFromParcel(parcel: Parcel): serviceproviderposting {
            return serviceproviderposting(parcel)
        }

        override fun newArray(size: Int): Array<serviceproviderposting?> {
            return arrayOfNulls(size)
        }
    }
}
