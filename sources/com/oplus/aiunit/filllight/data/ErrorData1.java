package com.oplus.aiunit.filllight.data;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;

@Parcelize
/* loaded from: classes7.dex */
public final class ErrorData1 implements Parcelable {
    public static final Parcelable.Creator<ErrorData1> CREATOR = new Creator();

    /* renamed from: a  reason: collision with root package name */
    public final int f1689a;
    public final String b;

    /* loaded from: classes7.dex */
    public static final class Creator implements Parcelable.Creator<ErrorData1> {
        @Override // android.os.Parcelable.Creator
        public final ErrorData1 createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ErrorData1(parcel.readInt(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final ErrorData1[] newArray(int i) {
            return new ErrorData1[i];
        }
    }

    public ErrorData1(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "errorMsg");
        this.f1689a = i;
        this.b = str;
    }

    public static /* synthetic */ ErrorData1 copy$default(ErrorData1 errorData1, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = errorData1.f1689a;
        }
        if ((i2 & 2) != 0) {
            str = errorData1.b;
        }
        return errorData1.copy(i, str);
    }

    public final int component1() {
        return this.f1689a;
    }

    public final String component2() {
        return this.b;
    }

    public final ErrorData1 copy(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "errorMsg");
        return new ErrorData1(i, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorData1)) {
            return false;
        }
        ErrorData1 errorData1 = (ErrorData1) obj;
        if (this.f1689a == errorData1.f1689a && Intrinsics.areEqual(this.b, errorData1.b)) {
            return true;
        }
        return false;
    }

    public final int getErrorCode() {
        return this.f1689a;
    }

    public final String getErrorMsg() {
        return this.b;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f1689a) * 31);
    }

    @Override // java.lang.Object
    public String toString() {
        int i = this.f1689a;
        String str = this.b;
        return "ErrorData1(errorCode=" + i + ", errorMsg=" + str + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeInt(this.f1689a);
        parcel.writeString(this.b);
    }
}
