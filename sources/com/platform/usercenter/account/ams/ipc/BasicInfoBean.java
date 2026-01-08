package com.platform.usercenter.account.ams.ipc;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.cx7;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Beans.kt */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JK\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/platform/usercenter/account/ams/ipc/BasicInfoBean;", "", "pkgName", "", "pkgVersion", "sdkVersion", "traceInfo", "Lcom/platform/usercenter/account/ams/ipc/TraceLogBean;", "bizAppId", "bizAppKey", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/platform/usercenter/account/ams/ipc/TraceLogBean;Ljava/lang/String;Ljava/lang/String;)V", "getBizAppId", "()Ljava/lang/String;", "setBizAppId", "(Ljava/lang/String;)V", "getBizAppKey", "setBizAppKey", "getPkgName", "getPkgVersion", "getSdkVersion", "getTraceInfo", "()Lcom/platform/usercenter/account/ams/ipc/TraceLogBean;", "setTraceInfo", "(Lcom/platform/usercenter/account/ams/ipc/TraceLogBean;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "account-service-ipc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class BasicInfoBean {
    private String bizAppId;
    private String bizAppKey;
    private final String pkgName;
    private final String pkgVersion;
    private final String sdkVersion;
    private TraceLogBean traceInfo;

    public BasicInfoBean(String str, String str2, String str3, TraceLogBean traceLogBean, String str4, String str5) {
        cx7.a(str, "pkgName", str2, "pkgVersion", str3, "sdkVersion");
        this.pkgName = str;
        this.pkgVersion = str2;
        this.sdkVersion = str3;
        this.traceInfo = traceLogBean;
        this.bizAppId = str4;
        this.bizAppKey = str5;
    }

    public static /* synthetic */ BasicInfoBean copy$default(BasicInfoBean basicInfoBean, String str, String str2, String str3, TraceLogBean traceLogBean, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = basicInfoBean.pkgName;
        }
        if ((i & 2) != 0) {
            str2 = basicInfoBean.pkgVersion;
        }
        if ((i & 4) != 0) {
            str3 = basicInfoBean.sdkVersion;
        }
        if ((i & 8) != 0) {
            traceLogBean = basicInfoBean.traceInfo;
        }
        if ((i & 16) != 0) {
            str4 = basicInfoBean.bizAppId;
        }
        if ((i & 32) != 0) {
            str5 = basicInfoBean.bizAppKey;
        }
        return basicInfoBean.copy(str, str2, str3, traceLogBean, str4, str5);
    }

    public final String component1() {
        return this.pkgName;
    }

    public final String component2() {
        return this.pkgVersion;
    }

    public final String component3() {
        return this.sdkVersion;
    }

    public final TraceLogBean component4() {
        return this.traceInfo;
    }

    public final String component5() {
        return this.bizAppId;
    }

    public final String component6() {
        return this.bizAppKey;
    }

    public final BasicInfoBean copy(String str, String str2, String str3, TraceLogBean traceLogBean, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "pkgName");
        Intrinsics.checkNotNullParameter(str2, "pkgVersion");
        Intrinsics.checkNotNullParameter(str3, "sdkVersion");
        return new BasicInfoBean(str, str2, str3, traceLogBean, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BasicInfoBean)) {
            return false;
        }
        BasicInfoBean basicInfoBean = (BasicInfoBean) obj;
        if (Intrinsics.areEqual(this.pkgName, basicInfoBean.pkgName) && Intrinsics.areEqual(this.pkgVersion, basicInfoBean.pkgVersion) && Intrinsics.areEqual(this.sdkVersion, basicInfoBean.sdkVersion) && Intrinsics.areEqual(this.traceInfo, basicInfoBean.traceInfo) && Intrinsics.areEqual(this.bizAppId, basicInfoBean.bizAppId) && Intrinsics.areEqual(this.bizAppKey, basicInfoBean.bizAppKey)) {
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

    public final String getPkgName() {
        return this.pkgName;
    }

    public final String getPkgVersion() {
        return this.pkgVersion;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final TraceLogBean getTraceInfo() {
        return this.traceInfo;
    }

    public int hashCode() {
        int i;
        int i2;
        int b = nl.b(this.sdkVersion, nl.b(this.pkgVersion, this.pkgName.hashCode() * 31, 31), 31);
        TraceLogBean traceLogBean = this.traceInfo;
        int i3 = 0;
        if (traceLogBean == null) {
            i = 0;
        } else {
            i = traceLogBean.hashCode();
        }
        int i4 = (b + i) * 31;
        String str = this.bizAppId;
        if (str == null) {
            i2 = 0;
        } else {
            i2 = str.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        String str2 = this.bizAppKey;
        if (str2 != null) {
            i3 = str2.hashCode();
        }
        return i5 + i3;
    }

    public final void setBizAppId(String str) {
        this.bizAppId = str;
    }

    public final void setBizAppKey(String str) {
        this.bizAppKey = str;
    }

    public final void setTraceInfo(TraceLogBean traceLogBean) {
        this.traceInfo = traceLogBean;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BasicInfoBean(pkgName=");
        sb.append(this.pkgName);
        sb.append(", pkgVersion=");
        sb.append(this.pkgVersion);
        sb.append(", sdkVersion=");
        sb.append(this.sdkVersion);
        sb.append(", traceInfo=");
        sb.append(this.traceInfo);
        sb.append(", bizAppId=");
        sb.append(this.bizAppId);
        sb.append(", bizAppKey=");
        return q15.a(sb, this.bizAppKey, ')');
    }

    public /* synthetic */ BasicInfoBean(String str, String str2, String str3, TraceLogBean traceLogBean, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : traceLogBean, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5);
    }
}
