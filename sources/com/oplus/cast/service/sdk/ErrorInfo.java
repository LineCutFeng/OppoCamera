package com.oplus.cast.service.sdk;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.ac7;

/* loaded from: classes7.dex */
public class ErrorInfo implements Parcelable {
    public static final int CONTROL_ERROR_CODE_SERVER = 3001;
    public static final Parcelable.Creator<ErrorInfo> CREATOR = new a();
    public static final int ERROR_CODE_CONTROL_NO_URI_PERMISSTION = 3002;
    public static final int ERROR_CODE_WIFI_DISCONNECTED = 3003;
    private static final String KEY_ERROR_CODE = "error_code";
    private int mErrorCode;

    /* loaded from: classes7.dex */
    public class a implements Parcelable.Creator<ErrorInfo> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ErrorInfo createFromParcel(Parcel parcel) {
            return new ErrorInfo(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ErrorInfo[] newArray(int i) {
            return new ErrorInfo[i];
        }
    }

    public ErrorInfo(Parcel parcel) {
        this.mErrorCode = 0;
        this.mErrorCode = parcel.readInt();
    }

    public static ac7 copyFromErrorInfo(ErrorInfo errorInfo) {
        ac7 ac7 = new ac7();
        ac7.f1862a = errorInfo.getErrorCode();
        return ac7;
    }

    public Bundle buildBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("error_code", this.mErrorCode);
        return bundle;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public void setErrorCode(int i) {
        this.mErrorCode = i;
    }

    @Override // java.lang.Object
    public String toString() {
        return "error = " + this.mErrorCode;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mErrorCode);
    }

    public ErrorInfo() {
        this.mErrorCode = 0;
    }
}
