package com.heytap.cloudkit.libcommon.provider;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.vdo;

@Keep
/* loaded from: classes6.dex */
public class LogoutDeleteDataResult implements Parcelable {
    public static final int BUNDLE_IS_NULL_RESULT = -1;
    public static final Parcelable.Creator<LogoutDeleteDataResult> CREATOR = new a();
    public static final int SUCCESS = 0;
    private int code;
    private String errorMsg;
    private boolean isCanRetry;

    /* loaded from: classes6.dex */
    public class a implements Parcelable.Creator<LogoutDeleteDataResult> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final LogoutDeleteDataResult createFromParcel(Parcel parcel) {
            return new LogoutDeleteDataResult(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final LogoutDeleteDataResult[] newArray(int i) {
            return new LogoutDeleteDataResult[i];
        }
    }

    public LogoutDeleteDataResult(int i, String str) {
        this.code = i;
        this.errorMsg = str;
    }

    public static LogoutDeleteDataResult newSuccessResult() {
        return new LogoutDeleteDataResult(0, "");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isCanRetry() {
        return this.isCanRetry;
    }

    public boolean isSuccess() {
        if (this.code == 0) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("LogoutDeleteDataResult{code=");
        sb.append(this.code);
        sb.append(", isCanRetry=");
        sb.append(this.isCanRetry);
        sb.append(", errorMsg='");
        return vdo.a(sb, this.errorMsg, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.code);
        parcel.writeByte(this.isCanRetry ? (byte) 1 : 0);
        parcel.writeString(this.errorMsg);
    }

    public LogoutDeleteDataResult(int i, boolean z, String str) {
        this.code = i;
        this.isCanRetry = z;
        this.errorMsg = str;
    }

    public LogoutDeleteDataResult(Parcel parcel) {
        this.code = parcel.readInt();
        this.isCanRetry = parcel.readByte() != 0;
        this.errorMsg = parcel.readString();
    }
}
