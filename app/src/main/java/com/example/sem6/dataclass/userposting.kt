package com.example.sem6.dataclass

import android.os.Parcel
import android.os.Parcelable
import java.util.*

data class userposting(
    var name :String? = null,
    var requirement :String? = null,
    var address :String? = null,
    var price :String? = null,
    var phone :String?= null,
    var uid :String? = null,
    var postid :String? = null
):Parcelable { constructor(parcel: Parcel) : this(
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
        parcel.writeString(name)
        parcel.writeString(address)
        parcel.writeString(requirement)
        parcel.writeString(price)
        parcel.writeString(phone)
        parcel.writeString(uid)
        parcel.writeString(postid)

    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<userposting> {
        override fun createFromParcel(parcel: Parcel): userposting {
            return userposting(parcel)
        }

        override fun newArray(size: Int): Array<userposting?> {
            return arrayOfNulls(size)
        }
    }
}
