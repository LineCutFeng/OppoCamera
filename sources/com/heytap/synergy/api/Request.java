package com.heytap.synergy.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.lu9;

/* loaded from: classes6.dex */
public class Request<T extends Parcelable> extends lu9 implements Parcelable {
    public static final Parcelable.Creator<Request> CREATOR = new a();
    private T data;

    /* loaded from: classes6.dex */
    public class a implements Parcelable.Creator<Request> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final Request createFromParcel(Parcel parcel) {
            return new Request(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final Request[] newArray(int i) {
            return new Request[i];
        }
    }

    public Request() {
    }

    public Request(Parcel parcel) {
        try {
            this.data = (T) parcel.readParcelable(Class.forName(parcel.readString()).getClassLoader());
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public T getData() {
        return this.data;
    }

    public void setData(T t) {
        this.data = t;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.data.getClass().getName());
        parcel.writeParcelable(this.data, i);
    }
}
