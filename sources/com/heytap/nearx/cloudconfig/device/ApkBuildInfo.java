package com.heytap.nearx.cloudconfig.device;

import com.heytap.httpdns.domainUnit.DomainUnitEntity;
import com.oplus.aiunit.vision.l65;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ApkBuildInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001BE\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0002\u0010\nJ\u0015\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\u0019J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\u0015\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003JG\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0007HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006%"}, d2 = {"Lcom/heytap/nearx/cloudconfig/device/ApkBuildInfo;", "", "channelId", "", "buildNo", "region", DomainUnitEntity.COLUMN_ADG, "", "customParams", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/Map;)V", "getAdg", "()I", "getBuildNo", "()Ljava/lang/String;", "getChannelId", "getCustomParams", "()Ljava/util/Map;", "productId", "getProductId$com_heytap_nearx_cloudconfig", "setProductId$com_heytap_nearx_cloudconfig", "(Ljava/lang/String;)V", "getRegion", "buildKey", "Lcom/heytap/nearx/cloudconfig/device/BuildKey;", "buildKey$com_heytap_nearx_cloudconfig", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class ApkBuildInfo {
    private final int adg;
    private final String buildNo;
    private final String channelId;
    private final Map<String, String> customParams;
    private String productId;
    private final String region;

    @JvmOverloads
    public ApkBuildInfo() {
        this(null, null, null, 0, null, 31, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.heytap.nearx.cloudconfig.device.ApkBuildInfo */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApkBuildInfo copy$default(ApkBuildInfo apkBuildInfo, String str, String str2, String str3, int i, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = apkBuildInfo.channelId;
        }
        if ((i2 & 2) != 0) {
            str2 = apkBuildInfo.buildNo;
        }
        if ((i2 & 4) != 0) {
            str3 = apkBuildInfo.region;
        }
        if ((i2 & 8) != 0) {
            i = apkBuildInfo.adg;
        }
        if ((i2 & 16) != 0) {
            map = apkBuildInfo.customParams;
        }
        return apkBuildInfo.copy(str, str2, str3, i, map);
    }

    public final BuildKey buildKey$com_heytap_nearx_cloudconfig(String str) {
        Intrinsics.checkParameterIsNotNull(str, "productId");
        return new BuildKey(str, this.channelId, this.buildNo, this.region, String.valueOf(this.adg), this.customParams);
    }

    public final String component1() {
        return this.channelId;
    }

    public final String component2() {
        return this.buildNo;
    }

    public final String component3() {
        return this.region;
    }

    public final int component4() {
        return this.adg;
    }

    public final Map<String, String> component5() {
        return this.customParams;
    }

    public final ApkBuildInfo copy(String str, String str2, String str3, int i, Map<String, String> map) {
        Intrinsics.checkParameterIsNotNull(str, "channelId");
        Intrinsics.checkParameterIsNotNull(str2, "buildNo");
        Intrinsics.checkParameterIsNotNull(str3, "region");
        Intrinsics.checkParameterIsNotNull(map, "customParams");
        return new ApkBuildInfo(str, str2, str3, i, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApkBuildInfo)) {
            return false;
        }
        ApkBuildInfo apkBuildInfo = (ApkBuildInfo) obj;
        if (!Intrinsics.areEqual(this.channelId, apkBuildInfo.channelId) || !Intrinsics.areEqual(this.buildNo, apkBuildInfo.buildNo) || !Intrinsics.areEqual(this.region, apkBuildInfo.region) || this.adg != apkBuildInfo.adg || !Intrinsics.areEqual(this.customParams, apkBuildInfo.customParams)) {
            return false;
        }
        return true;
    }

    public final int getAdg() {
        return this.adg;
    }

    public final String getBuildNo() {
        return this.buildNo;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final Map<String, String> getCustomParams() {
        return this.customParams;
    }

    public final String getProductId$com_heytap_nearx_cloudconfig() {
        return this.productId;
    }

    public final String getRegion() {
        return this.region;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        String str = this.channelId;
        int i4 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i5 = i * 31;
        String str2 = this.buildNo;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i6 = (i5 + i2) * 31;
        String str3 = this.region;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int a2 = l65.a(this.adg, (i6 + i3) * 31, 31);
        Map<String, String> map = this.customParams;
        if (map != null) {
            i4 = map.hashCode();
        }
        return a2 + i4;
    }

    public final void setProductId$com_heytap_nearx_cloudconfig(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.productId = str;
    }

    public String toString() {
        return "ApkBuildInfo(channelId=" + this.channelId + ", buildNo=" + this.buildNo + ", region=" + this.region + ", adg=" + this.adg + ", customParams=" + this.customParams + ")";
    }

    @JvmOverloads
    public ApkBuildInfo(String str) {
        this(str, null, null, 0, null, 30, null);
    }

    @JvmOverloads
    public ApkBuildInfo(String str, String str2) {
        this(str, str2, null, 0, null, 28, null);
    }

    @JvmOverloads
    public ApkBuildInfo(String str, String str2, String str3) {
        this(str, str2, str3, 0, null, 24, null);
    }

    @JvmOverloads
    public ApkBuildInfo(String str, String str2, String str3, int i) {
        this(str, str2, str3, i, null, 16, null);
    }

    @JvmOverloads
    public ApkBuildInfo(String str, String str2, String str3, int i, Map<String, String> map) {
        Intrinsics.checkParameterIsNotNull(str, "channelId");
        Intrinsics.checkParameterIsNotNull(str2, "buildNo");
        Intrinsics.checkParameterIsNotNull(str3, "region");
        Intrinsics.checkParameterIsNotNull(map, "customParams");
        this.channelId = str;
        this.buildNo = str2;
        this.region = str3;
        this.adg = i;
        this.customParams = map;
        this.productId = "";
    }

    public /* synthetic */ ApkBuildInfo(String str, String str2, String str3, int i, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "0" : str, (i2 & 2) != 0 ? "0" : str2, (i2 & 4) != 0 ? "CN" : str3, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? new ConcurrentHashMap() : map);
    }
}
