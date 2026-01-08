package com.platform.usercenter.sdk.verifysystembasic.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.app.NotificationCompat;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.q15;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.common.constants.AcConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;

/* compiled from: AcResultData.kt */
@Parcelize
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020 HÖ\u0001J\b\u0010&\u001a\u00020\u0003H\u0016J\u0019\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020 HÖ\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\r¨\u0006,"}, d2 = {"Lcom/platform/usercenter/sdk/verifysystembasic/data/AcResultData;", "Landroid/os/Parcelable;", "code", "", "originalCode", NotificationCompat.CATEGORY_MESSAGE, "ticket", EventType.EventAssociationExtra.BUSINESS_ID, "requestCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBusinessId", "()Ljava/lang/String;", "setBusinessId", "(Ljava/lang/String;)V", "getCode", "setCode", "getMsg", "setMsg", "getOriginalCode", "setOriginalCode", "getRequestCode", "setRequestCode", "getTicket", "setTicket", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", Downloads.Impl.COLUMN_FLAGS, "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AcResultData implements Parcelable {
    public static final Parcelable.Creator<AcResultData> CREATOR = new a();
    private String businessId;
    private String code;
    private String msg;
    private String originalCode;
    private String requestCode;
    private String ticket;

    /* compiled from: AcResultData.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class a implements Parcelable.Creator<AcResultData> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public AcResultData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AcResultData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public AcResultData[] newArray(int i) {
            return new AcResultData[i];
        }
    }

    public AcResultData() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ AcResultData copy$default(AcResultData acResultData, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = acResultData.code;
        }
        if ((i & 2) != 0) {
            str2 = acResultData.originalCode;
        }
        if ((i & 4) != 0) {
            str3 = acResultData.msg;
        }
        if ((i & 8) != 0) {
            str4 = acResultData.ticket;
        }
        if ((i & 16) != 0) {
            str5 = acResultData.businessId;
        }
        if ((i & 32) != 0) {
            str6 = acResultData.requestCode;
        }
        return acResultData.copy(str, str2, str3, str4, str5, str6);
    }

    public final String component1() {
        return this.code;
    }

    public final String component2() {
        return this.originalCode;
    }

    public final String component3() {
        return this.msg;
    }

    public final String component4() {
        return this.ticket;
    }

    public final String component5() {
        return this.businessId;
    }

    public final String component6() {
        return this.requestCode;
    }

    public final AcResultData copy(String str, String str2, String str3, String str4, String str5, String str6) {
        return new AcResultData(str, str2, str3, str4, str5, str6);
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
        if (!(obj instanceof AcResultData)) {
            return false;
        }
        AcResultData acResultData = (AcResultData) obj;
        if (Intrinsics.areEqual(this.code, acResultData.code) && Intrinsics.areEqual(this.originalCode, acResultData.originalCode) && Intrinsics.areEqual(this.msg, acResultData.msg) && Intrinsics.areEqual(this.ticket, acResultData.ticket) && Intrinsics.areEqual(this.businessId, acResultData.businessId) && Intrinsics.areEqual(this.requestCode, acResultData.requestCode)) {
            return true;
        }
        return false;
    }

    public final String getBusinessId() {
        return this.businessId;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getOriginalCode() {
        return this.originalCode;
    }

    public final String getRequestCode() {
        return this.requestCode;
    }

    public final String getTicket() {
        return this.ticket;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str = this.code;
        int i6 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i7 = i * 31;
        String str2 = this.originalCode;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i8 = (i7 + i2) * 31;
        String str3 = this.msg;
        if (str3 == null) {
            i3 = 0;
        } else {
            i3 = str3.hashCode();
        }
        int i9 = (i8 + i3) * 31;
        String str4 = this.ticket;
        if (str4 == null) {
            i4 = 0;
        } else {
            i4 = str4.hashCode();
        }
        int i10 = (i9 + i4) * 31;
        String str5 = this.businessId;
        if (str5 == null) {
            i5 = 0;
        } else {
            i5 = str5.hashCode();
        }
        int i11 = (i10 + i5) * 31;
        String str6 = this.requestCode;
        if (str6 != null) {
            i6 = str6.hashCode();
        }
        return i11 + i6;
    }

    public final void setBusinessId(String str) {
        this.businessId = str;
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }

    public final void setOriginalCode(String str) {
        this.originalCode = str;
    }

    public final void setRequestCode(String str) {
        this.requestCode = str;
    }

    public final void setTicket(String str) {
        this.ticket = str;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("VerifyResultData(code=");
        sb.append(this.code);
        sb.append(", originalCode=");
        sb.append(this.originalCode);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", ticket=");
        sb.append(this.ticket);
        sb.append(", businessId=");
        sb.append(this.businessId);
        sb.append(", requestCode=");
        return q15.a(sb, this.requestCode, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.code);
        parcel.writeString(this.originalCode);
        parcel.writeString(this.msg);
        parcel.writeString(this.ticket);
        parcel.writeString(this.businessId);
        parcel.writeString(this.requestCode);
    }

    public AcResultData(String str, String str2, String str3, String str4, String str5, String str6) {
        this.code = str;
        this.originalCode = str2;
        this.msg = str3;
        this.ticket = str4;
        this.businessId = str5;
        this.requestCode = str6;
    }

    public /* synthetic */ AcResultData(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? AcConstants.VERIFY_RESULT_CODE_FAILED : str, (i & 2) != 0 ? AcConstants.VERIFY_RESULT_CODE_FAILED : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6);
    }
}
