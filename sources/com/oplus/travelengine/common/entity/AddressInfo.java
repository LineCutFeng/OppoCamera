package com.oplus.travelengine.common.entity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.baidu.platform.comapi.location.CoordinateType;
import com.oplus.aiunit.vision.vdo;
import java.util.Objects;

/* loaded from: classes4.dex */
public class AddressInfo implements Parcelable {
    public static final Parcelable.Creator<AddressInfo> CREATOR = new a();
    String address;
    String coordType;
    String latitude;
    String longitude;
    String poiName;

    /* loaded from: classes4.dex */
    public class a implements Parcelable.Creator<AddressInfo> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AddressInfo createFromParcel(Parcel parcel) {
            return new AddressInfo(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AddressInfo[] newArray(int i) {
            return new AddressInfo[i];
        }
    }

    public AddressInfo() {
        this.coordType = CoordinateType.GCJ02;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof AddressInfo)) {
            return false;
        }
        AddressInfo addressInfo = (AddressInfo) obj;
        if (!Objects.equals(this.address, addressInfo.address) || !Objects.equals(this.latitude, addressInfo.latitude) || !Objects.equals(this.longitude, addressInfo.longitude) || !Objects.equals(this.coordType, addressInfo.coordType) || !Objects.equals(this.poiName, addressInfo.poiName)) {
            return false;
        }
        return true;
    }

    public void filterAddress() {
        String str = this.address;
        if (str != null && str.contains("…") && this.address.contains("（")) {
            String str2 = this.address;
            this.address = str2.substring(0, str2.indexOf("（"));
        }
    }

    public String getAddress() {
        return this.address;
    }

    public String getCoordType() {
        return this.coordType;
    }

    public String getLatitude() {
        return this.latitude;
    }

    public String getLongitude() {
        return this.longitude;
    }

    public String getPoiName() {
        return this.poiName;
    }

    public boolean latLngInvalid() {
        if (this.latitude.length() <= 5 || this.longitude.length() <= 5) {
            return true;
        }
        return false;
    }

    public void readFromParcel(Parcel parcel) {
        this.address = parcel.readString();
        this.latitude = parcel.readString();
        this.longitude = parcel.readString();
        this.coordType = parcel.readString();
        this.poiName = parcel.readString();
    }

    public void setAddress(String str) {
        this.address = str;
    }

    public void setCoordType(String str) {
        this.coordType = str;
    }

    public void setLatitude(String str) {
        this.latitude = str;
    }

    public void setLongitude(String str) {
        this.longitude = str;
    }

    public void setPoiName(String str) {
        this.poiName = str;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("AddressInfo{address='");
        sb.append(this.address);
        sb.append("', latitude='");
        sb.append(this.latitude);
        sb.append("', longitude='");
        sb.append(this.longitude);
        sb.append("', coordType='");
        sb.append(this.coordType);
        sb.append("', poiName='");
        return vdo.a(sb, this.poiName, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.address);
        parcel.writeString(this.latitude);
        parcel.writeString(this.longitude);
        parcel.writeString(this.coordType);
        parcel.writeString(this.poiName);
    }

    public AddressInfo(Parcel parcel) {
        this.coordType = CoordinateType.GCJ02;
        this.address = parcel.readString();
        this.latitude = parcel.readString();
        this.longitude = parcel.readString();
        this.coordType = parcel.readString();
        this.poiName = parcel.readString();
    }
}
