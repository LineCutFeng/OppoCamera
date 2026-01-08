package com.platform.usercenter.sdk.verifysystembasic.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.app.NotificationCompat;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.lg2;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.platform.usercenter.basic.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;

/* compiled from: AcInnerVerifyResultData.kt */
@Parcelize
@Keep
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001:\u0001#B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0017HÖ\u0001J\b\u0010\u001d\u001a\u00020\u0003H\u0016J\u0019\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0017HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006$"}, d2 = {"Lcom/platform/usercenter/sdk/verifysystembasic/data/AcInnerVerifyResultData;", "Landroid/os/Parcelable;", "code", "", NotificationCompat.CATEGORY_MESSAGE, "data", "Lcom/platform/usercenter/sdk/verifysystembasic/data/AcInnerVerifyResultData$Data;", "(Ljava/lang/String;Ljava/lang/String;Lcom/platform/usercenter/sdk/verifysystembasic/data/AcInnerVerifyResultData$Data;)V", "getCode", "()Ljava/lang/String;", "setCode", "(Ljava/lang/String;)V", "getData", "()Lcom/platform/usercenter/sdk/verifysystembasic/data/AcInnerVerifyResultData$Data;", "setData", "(Lcom/platform/usercenter/sdk/verifysystembasic/data/AcInnerVerifyResultData$Data;)V", "getMsg", "setMsg", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", Downloads.Impl.COLUMN_FLAGS, "Data", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AcInnerVerifyResultData implements Parcelable {
    public static final Parcelable.Creator<AcInnerVerifyResultData> CREATOR = new a();
    private String code;
    private Data data;
    private String msg;

    /* compiled from: AcInnerVerifyResultData.kt */
    @Parcelize
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\u0019\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0010HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/platform/usercenter/sdk/verifysystembasic/data/AcInnerVerifyResultData$Data;", "Landroid/os/Parcelable;", "ticket", "", TrackHelper.KEY_CANCEL, "", "(Ljava/lang/String;Z)V", "getCancel", "()Z", "setCancel", "(Z)V", "getTicket", "()Ljava/lang/String;", "setTicket", "(Ljava/lang/String;)V", "describeContents", "", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", Downloads.Impl.COLUMN_FLAGS, "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Keep
    /* loaded from: classes4.dex */
    public static final class Data implements Parcelable {
        public static final Parcelable.Creator<Data> CREATOR = new a();
        private boolean cancel;
        private String ticket;

        /* compiled from: AcInnerVerifyResultData.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes4.dex */
        public static final class a implements Parcelable.Creator<Data> {
            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public Data createFromParcel(Parcel parcel) {
                boolean z;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String readString = parcel.readString();
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                return new Data(readString, z);
            }

            /* Return type fixed from 'java.lang.Object[]' to match base method */
            @Override // android.os.Parcelable.Creator
            public Data[] newArray(int i) {
                return new Data[i];
            }
        }

        public Data() {
            this(null, false, 3, null);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final boolean getCancel() {
            return this.cancel;
        }

        public final String getTicket() {
            return this.ticket;
        }

        public final void setCancel(boolean z) {
            this.cancel = z;
        }

        public final void setTicket(String str) {
            this.ticket = str;
        }

        @Override // java.lang.Object
        public String toString() {
            StringBuilder sb = new StringBuilder("Data(ticket=");
            sb.append(this.ticket);
            sb.append(", cancel=");
            return lg2.c(sb, this.cancel, ')');
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeString(this.ticket);
            parcel.writeInt(this.cancel ? 1 : 0);
        }

        public Data(String str, boolean z) {
            this.ticket = str;
            this.cancel = z;
        }

        public /* synthetic */ Data(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? false : z);
        }
    }

    /* compiled from: AcInnerVerifyResultData.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class a implements Parcelable.Creator<AcInnerVerifyResultData> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public AcInnerVerifyResultData createFromParcel(Parcel parcel) {
            Data data;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            if (parcel.readInt() == 0) {
                data = null;
            } else {
                data = Data.CREATOR.createFromParcel(parcel);
            }
            return new AcInnerVerifyResultData(readString, readString2, data);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public AcInnerVerifyResultData[] newArray(int i) {
            return new AcInnerVerifyResultData[i];
        }
    }

    public AcInnerVerifyResultData() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ AcInnerVerifyResultData copy$default(AcInnerVerifyResultData acInnerVerifyResultData, String str, String str2, Data data, int i, Object obj) {
        if ((i & 1) != 0) {
            str = acInnerVerifyResultData.code;
        }
        if ((i & 2) != 0) {
            str2 = acInnerVerifyResultData.msg;
        }
        if ((i & 4) != 0) {
            data = acInnerVerifyResultData.data;
        }
        return acInnerVerifyResultData.copy(str, str2, data);
    }

    public final String component1() {
        return this.code;
    }

    public final String component2() {
        return this.msg;
    }

    public final Data component3() {
        return this.data;
    }

    public final AcInnerVerifyResultData copy(String str, String str2, Data data) {
        return new AcInnerVerifyResultData(str, str2, data);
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
        if (!(obj instanceof AcInnerVerifyResultData)) {
            return false;
        }
        AcInnerVerifyResultData acInnerVerifyResultData = (AcInnerVerifyResultData) obj;
        if (Intrinsics.areEqual(this.code, acInnerVerifyResultData.code) && Intrinsics.areEqual(this.msg, acInnerVerifyResultData.msg) && Intrinsics.areEqual(this.data, acInnerVerifyResultData.data)) {
            return true;
        }
        return false;
    }

    public final String getCode() {
        return this.code;
    }

    public final Data getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        String str = this.code;
        int i3 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i4 = i * 31;
        String str2 = this.msg;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        Data data = this.data;
        if (data != null) {
            i3 = data.hashCode();
        }
        return i5 + i3;
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setData(Data data) {
        this.data = data;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }

    @Override // java.lang.Object
    public String toString() {
        return "InnerVerifyResultData(code=" + this.code + ", msg=" + this.msg + ", data=" + this.data + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.code);
        parcel.writeString(this.msg);
        Data data = this.data;
        if (data == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        data.writeToParcel(parcel, i);
    }

    public AcInnerVerifyResultData(String str, String str2, Data data) {
        this.code = str;
        this.msg = str2;
        this.data = data;
    }

    public /* synthetic */ AcInnerVerifyResultData(String str, String str2, Data data, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : data);
    }
}
