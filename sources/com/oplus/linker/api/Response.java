package com.oplus.linker.api;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes11.dex */
public class Response implements Parcelable {
    public static final Parcelable.Creator<Response> CREATOR = new a();
    public String cmdBody;

    /* loaded from: classes11.dex */
    public class a implements Parcelable.Creator<Response> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final Response createFromParcel(Parcel parcel) {
            return new Response(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final Response[] newArray(int i) {
            return new Response[i];
        }
    }

    public Response() {
    }

    public Response(Parcel parcel) {
        this.cmdBody = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.cmdBody);
    }

    public Response(String str) {
        this.cmdBody = str;
    }
}
