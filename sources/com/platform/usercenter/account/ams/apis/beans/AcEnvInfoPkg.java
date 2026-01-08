package com.platform.usercenter.account.ams.apis.beans;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcEnvInfoPkg.kt */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/beans/AcEnvInfoPkg;", "", "appId", "", "deviceId", "pkgName", "pkgNameSign", "envParam", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppId", "()Ljava/lang/String;", "getDeviceId", "getEnvParam", "getPkgName", "getPkgNameSign", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AcEnvInfoPkg {
    private final String appId;
    private final String deviceId;
    private final String envParam;
    private final String pkgName;
    private final String pkgNameSign;

    public AcEnvInfoPkg(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "appId");
        Intrinsics.checkNotNullParameter(str2, "deviceId");
        Intrinsics.checkNotNullParameter(str3, "pkgName");
        Intrinsics.checkNotNullParameter(str4, "pkgNameSign");
        Intrinsics.checkNotNullParameter(str5, "envParam");
        this.appId = str;
        this.deviceId = str2;
        this.pkgName = str3;
        this.pkgNameSign = str4;
        this.envParam = str5;
    }

    public static /* synthetic */ AcEnvInfoPkg copy$default(AcEnvInfoPkg acEnvInfoPkg, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = acEnvInfoPkg.appId;
        }
        if ((i & 2) != 0) {
            str2 = acEnvInfoPkg.deviceId;
        }
        if ((i & 4) != 0) {
            str3 = acEnvInfoPkg.pkgName;
        }
        if ((i & 8) != 0) {
            str4 = acEnvInfoPkg.pkgNameSign;
        }
        if ((i & 16) != 0) {
            str5 = acEnvInfoPkg.envParam;
        }
        return acEnvInfoPkg.copy(str, str2, str3, str4, str5);
    }

    public final String component1() {
        return this.appId;
    }

    public final String component2() {
        return this.deviceId;
    }

    public final String component3() {
        return this.pkgName;
    }

    public final String component4() {
        return this.pkgNameSign;
    }

    public final String component5() {
        return this.envParam;
    }

    public final AcEnvInfoPkg copy(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "appId");
        Intrinsics.checkNotNullParameter(str2, "deviceId");
        Intrinsics.checkNotNullParameter(str3, "pkgName");
        Intrinsics.checkNotNullParameter(str4, "pkgNameSign");
        Intrinsics.checkNotNullParameter(str5, "envParam");
        return new AcEnvInfoPkg(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AcEnvInfoPkg)) {
            return false;
        }
        AcEnvInfoPkg acEnvInfoPkg = (AcEnvInfoPkg) obj;
        if (Intrinsics.areEqual(this.appId, acEnvInfoPkg.appId) && Intrinsics.areEqual(this.deviceId, acEnvInfoPkg.deviceId) && Intrinsics.areEqual(this.pkgName, acEnvInfoPkg.pkgName) && Intrinsics.areEqual(this.pkgNameSign, acEnvInfoPkg.pkgNameSign) && Intrinsics.areEqual(this.envParam, acEnvInfoPkg.envParam)) {
            return true;
        }
        return false;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getEnvParam() {
        return this.envParam;
    }

    public final String getPkgName() {
        return this.pkgName;
    }

    public final String getPkgNameSign() {
        return this.pkgNameSign;
    }

    public int hashCode() {
        return this.envParam.hashCode() + nl.b(this.pkgNameSign, nl.b(this.pkgName, nl.b(this.deviceId, this.appId.hashCode() * 31, 31), 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AcEnvInfoPkg(appId=");
        sb.append(this.appId);
        sb.append(", deviceId=");
        sb.append(this.deviceId);
        sb.append(", pkgName=");
        sb.append(this.pkgName);
        sb.append(", pkgNameSign=");
        sb.append(this.pkgNameSign);
        sb.append(", envParam=");
        return q15.a(sb, this.envParam, ')');
    }
}
