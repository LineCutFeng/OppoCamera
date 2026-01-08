package com.oplus.aiunit.filllight.request;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;

@Parcelize
@Keep
/* loaded from: classes7.dex */
public final class CancelRequest implements Parcelable {
    public static final Parcelable.Creator<CancelRequest> CREATOR = new Creator();
    private final String requestId;
    private final int timeout;

    /* loaded from: classes7.dex */
    public static final class Creator implements Parcelable.Creator<CancelRequest> {
        @Override // android.os.Parcelable.Creator
        public final CancelRequest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CancelRequest(parcel.readString(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final CancelRequest[] newArray(int i) {
            return new CancelRequest[i];
        }
    }

    public CancelRequest(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "requestId");
        this.requestId = str;
        this.timeout = i;
    }

    public static /* synthetic */ CancelRequest copy$default(CancelRequest cancelRequest, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cancelRequest.requestId;
        }
        if ((i2 & 2) != 0) {
            i = cancelRequest.timeout;
        }
        return cancelRequest.copy(str, i);
    }

    public final String component1() {
        return this.requestId;
    }

    public final int component2() {
        return this.timeout;
    }

    public final CancelRequest copy(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "requestId");
        return new CancelRequest(str, i);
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
        if (!(obj instanceof CancelRequest)) {
            return false;
        }
        CancelRequest cancelRequest = (CancelRequest) obj;
        if (Intrinsics.areEqual(this.requestId, cancelRequest.requestId) && this.timeout == cancelRequest.timeout) {
            return true;
        }
        return false;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final int getTimeout() {
        return this.timeout;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return Integer.hashCode(this.timeout) + (this.requestId.hashCode() * 31);
    }

    @Override // java.lang.Object
    public String toString() {
        String str = this.requestId;
        int i = this.timeout;
        return "CancelRequest(requestId=" + str + ", timeout=" + i + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.requestId);
        parcel.writeInt(this.timeout);
    }

    public /* synthetic */ CancelRequest(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? 20000 : i);
    }
}
