package com.platform.usercenter.account.ams.apis.beans;

import androidx.annotation.Keep;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.cx7;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcAccountToken.kt */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JK\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/beans/AcAccountToken;", "", "accessToken", "", "deviceId", "ssoid", RequestData.TYPE_BRAND, "country", "idc", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getBrand", "getCountry", "getDeviceId", "getIdc", "getSsoid", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AcAccountToken {
    private final String accessToken;
    private final String brand;
    private final String country;
    private final String deviceId;
    private final String idc;
    private final String ssoid;

    public AcAccountToken(String str, String str2, String str3, String str4, String str5, String str6) {
        cx7.a(str, "accessToken", str2, "deviceId", str3, "ssoid");
        this.accessToken = str;
        this.deviceId = str2;
        this.ssoid = str3;
        this.brand = str4;
        this.country = str5;
        this.idc = str6;
    }

    public static /* synthetic */ AcAccountToken copy$default(AcAccountToken acAccountToken, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = acAccountToken.accessToken;
        }
        if ((i & 2) != 0) {
            str2 = acAccountToken.deviceId;
        }
        if ((i & 4) != 0) {
            str3 = acAccountToken.ssoid;
        }
        if ((i & 8) != 0) {
            str4 = acAccountToken.brand;
        }
        if ((i & 16) != 0) {
            str5 = acAccountToken.country;
        }
        if ((i & 32) != 0) {
            str6 = acAccountToken.idc;
        }
        return acAccountToken.copy(str, str2, str3, str4, str5, str6);
    }

    public final String component1() {
        return this.accessToken;
    }

    public final String component2() {
        return this.deviceId;
    }

    public final String component3() {
        return this.ssoid;
    }

    public final String component4() {
        return this.brand;
    }

    public final String component5() {
        return this.country;
    }

    public final String component6() {
        return this.idc;
    }

    public final AcAccountToken copy(String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, "accessToken");
        Intrinsics.checkNotNullParameter(str2, "deviceId");
        Intrinsics.checkNotNullParameter(str3, "ssoid");
        return new AcAccountToken(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AcAccountToken)) {
            return false;
        }
        AcAccountToken acAccountToken = (AcAccountToken) obj;
        if (Intrinsics.areEqual(this.accessToken, acAccountToken.accessToken) && Intrinsics.areEqual(this.deviceId, acAccountToken.deviceId) && Intrinsics.areEqual(this.ssoid, acAccountToken.ssoid) && Intrinsics.areEqual(this.brand, acAccountToken.brand) && Intrinsics.areEqual(this.country, acAccountToken.country) && Intrinsics.areEqual(this.idc, acAccountToken.idc)) {
            return true;
        }
        return false;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getBrand() {
        return this.brand;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getIdc() {
        return this.idc;
    }

    public final String getSsoid() {
        return this.ssoid;
    }

    public int hashCode() {
        int i;
        int i2;
        int b = nl.b(this.ssoid, nl.b(this.deviceId, this.accessToken.hashCode() * 31, 31), 31);
        String str = this.brand;
        int i3 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i4 = (b + i) * 31;
        String str2 = this.country;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        String str3 = this.idc;
        if (str3 != null) {
            i3 = str3.hashCode();
        }
        return i5 + i3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AcAccountToken(accessToken=");
        sb.append(this.accessToken);
        sb.append(", deviceId=");
        sb.append(this.deviceId);
        sb.append(", ssoid=");
        sb.append(this.ssoid);
        sb.append(", brand=");
        sb.append(this.brand);
        sb.append(", country=");
        sb.append(this.country);
        sb.append(", idc=");
        return q15.a(sb, this.idc, ')');
    }
}
