package com.platform.usercenter.account.ams.apis.beans;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcEnvInfo.kt */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JI\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/beans/AcEnvInfo;", "", "bizAppId", "", "bizAppKey", "bizPkgName", "bizPkgNameSign", "deviceId", "envParam", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBizAppId", "()Ljava/lang/String;", "getBizAppKey", "getBizPkgName", "getBizPkgNameSign", "getDeviceId", "getEnvParam", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AcEnvInfo {
    private final String bizAppId;
    private final String bizAppKey;
    private final String bizPkgName;
    private final String bizPkgNameSign;
    private final String deviceId;
    private final String envParam;

    public AcEnvInfo(String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, "bizAppId");
        Intrinsics.checkNotNullParameter(str2, "bizAppKey");
        Intrinsics.checkNotNullParameter(str5, "deviceId");
        Intrinsics.checkNotNullParameter(str6, "envParam");
        this.bizAppId = str;
        this.bizAppKey = str2;
        this.bizPkgName = str3;
        this.bizPkgNameSign = str4;
        this.deviceId = str5;
        this.envParam = str6;
    }

    public static /* synthetic */ AcEnvInfo copy$default(AcEnvInfo acEnvInfo, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = acEnvInfo.bizAppId;
        }
        if ((i & 2) != 0) {
            str2 = acEnvInfo.bizAppKey;
        }
        if ((i & 4) != 0) {
            str3 = acEnvInfo.bizPkgName;
        }
        if ((i & 8) != 0) {
            str4 = acEnvInfo.bizPkgNameSign;
        }
        if ((i & 16) != 0) {
            str5 = acEnvInfo.deviceId;
        }
        if ((i & 32) != 0) {
            str6 = acEnvInfo.envParam;
        }
        return acEnvInfo.copy(str, str2, str3, str4, str5, str6);
    }

    public final String component1() {
        return this.bizAppId;
    }

    public final String component2() {
        return this.bizAppKey;
    }

    public final String component3() {
        return this.bizPkgName;
    }

    public final String component4() {
        return this.bizPkgNameSign;
    }

    public final String component5() {
        return this.deviceId;
    }

    public final String component6() {
        return this.envParam;
    }

    public final AcEnvInfo copy(String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, "bizAppId");
        Intrinsics.checkNotNullParameter(str2, "bizAppKey");
        Intrinsics.checkNotNullParameter(str5, "deviceId");
        Intrinsics.checkNotNullParameter(str6, "envParam");
        return new AcEnvInfo(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AcEnvInfo)) {
            return false;
        }
        AcEnvInfo acEnvInfo = (AcEnvInfo) obj;
        if (Intrinsics.areEqual(this.bizAppId, acEnvInfo.bizAppId) && Intrinsics.areEqual(this.bizAppKey, acEnvInfo.bizAppKey) && Intrinsics.areEqual(this.bizPkgName, acEnvInfo.bizPkgName) && Intrinsics.areEqual(this.bizPkgNameSign, acEnvInfo.bizPkgNameSign) && Intrinsics.areEqual(this.deviceId, acEnvInfo.deviceId) && Intrinsics.areEqual(this.envParam, acEnvInfo.envParam)) {
            return true;
        }
        return false;
    }

    public final String getBizAppId() {
        return this.bizAppId;
    }

    public final String getBizAppKey() {
        return this.bizAppKey;
    }

    public final String getBizPkgName() {
        return this.bizPkgName;
    }

    public final String getBizPkgNameSign() {
        return this.bizPkgNameSign;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getEnvParam() {
        return this.envParam;
    }

    public int hashCode() {
        int i;
        int b = nl.b(this.bizAppKey, this.bizAppId.hashCode() * 31, 31);
        String str = this.bizPkgName;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (b + i) * 31;
        String str2 = this.bizPkgNameSign;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return this.envParam.hashCode() + nl.b(this.deviceId, (i3 + i2) * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AcEnvInfo(bizAppId=");
        sb.append(this.bizAppId);
        sb.append(", bizAppKey=");
        sb.append(this.bizAppKey);
        sb.append(", bizPkgName=");
        sb.append(this.bizPkgName);
        sb.append(", bizPkgNameSign=");
        sb.append(this.bizPkgNameSign);
        sb.append(", deviceId=");
        sb.append(this.deviceId);
        sb.append(", envParam=");
        return q15.a(sb, this.envParam, ')');
    }
}
