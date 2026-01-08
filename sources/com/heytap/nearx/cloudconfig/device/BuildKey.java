package com.heytap.nearx.cloudconfig.device;

import com.heytap.httpdns.domainUnit.DomainUnitEntity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ApkBuildInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003JQ\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006 "}, d2 = {"Lcom/heytap/nearx/cloudconfig/device/BuildKey;", "", "productId", "", "channelId", "buildNo", "region", DomainUnitEntity.COLUMN_ADG, "customParams", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getAdg", "()Ljava/lang/String;", "getBuildNo", "getChannelId", "getCustomParams", "()Ljava/util/Map;", "getProductId", "getRegion", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class BuildKey {
    private final String adg;
    private final String buildNo;
    private final String channelId;
    private final Map<String, String> customParams;
    private final String productId;
    private final String region;

    public BuildKey(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        Intrinsics.checkParameterIsNotNull(str, "productId");
        Intrinsics.checkParameterIsNotNull(str2, "channelId");
        Intrinsics.checkParameterIsNotNull(str3, "buildNo");
        Intrinsics.checkParameterIsNotNull(str4, "region");
        Intrinsics.checkParameterIsNotNull(str5, DomainUnitEntity.COLUMN_ADG);
        Intrinsics.checkParameterIsNotNull(map, "customParams");
        this.productId = str;
        this.channelId = str2;
        this.buildNo = str3;
        this.region = str4;
        this.adg = str5;
        this.customParams = map;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.heytap.nearx.cloudconfig.device.BuildKey */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BuildKey copy$default(BuildKey buildKey, String str, String str2, String str3, String str4, String str5, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = buildKey.productId;
        }
        if ((i & 2) != 0) {
            str2 = buildKey.channelId;
        }
        if ((i & 4) != 0) {
            str3 = buildKey.buildNo;
        }
        if ((i & 8) != 0) {
            str4 = buildKey.region;
        }
        if ((i & 16) != 0) {
            str5 = buildKey.adg;
        }
        if ((i & 32) != 0) {
            map = buildKey.customParams;
        }
        return buildKey.copy(str, str2, str3, str4, str5, map);
    }

    public final String component1() {
        return this.productId;
    }

    public final String component2() {
        return this.channelId;
    }

    public final String component3() {
        return this.buildNo;
    }

    public final String component4() {
        return this.region;
    }

    public final String component5() {
        return this.adg;
    }

    public final Map<String, String> component6() {
        return this.customParams;
    }

    public final BuildKey copy(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        Intrinsics.checkParameterIsNotNull(str, "productId");
        Intrinsics.checkParameterIsNotNull(str2, "channelId");
        Intrinsics.checkParameterIsNotNull(str3, "buildNo");
        Intrinsics.checkParameterIsNotNull(str4, "region");
        Intrinsics.checkParameterIsNotNull(str5, DomainUnitEntity.COLUMN_ADG);
        Intrinsics.checkParameterIsNotNull(map, "customParams");
        return new BuildKey(str, str2, str3, str4, str5, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BuildKey)) {
            return false;
        }
        BuildKey buildKey = (BuildKey) obj;
        if (!Intrinsics.areEqual(this.productId, buildKey.productId) || !Intrinsics.areEqual(this.channelId, buildKey.channelId) || !Intrinsics.areEqual(this.buildNo, buildKey.buildNo) || !Intrinsics.areEqual(this.region, buildKey.region) || !Intrinsics.areEqual(this.adg, buildKey.adg) || !Intrinsics.areEqual(this.customParams, buildKey.customParams)) {
            return false;
        }
        return true;
    }

    public final String getAdg() {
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

    public final String getProductId() {
        return this.productId;
    }

    public final String getRegion() {
        return this.region;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str = this.productId;
        int i6 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i7 = i * 31;
        String str2 = this.channelId;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i8 = (i7 + i2) * 31;
        String str3 = this.buildNo;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int i9 = (i8 + i3) * 31;
        String str4 = this.region;
        if (str4 != null) {
            i4 = str4.hashCode();
        } else {
            i4 = 0;
        }
        int i10 = (i9 + i4) * 31;
        String str5 = this.adg;
        if (str5 != null) {
            i5 = str5.hashCode();
        } else {
            i5 = 0;
        }
        int i11 = (i10 + i5) * 31;
        Map<String, String> map = this.customParams;
        if (map != null) {
            i6 = map.hashCode();
        }
        return i11 + i6;
    }

    public String toString() {
        return "BuildKey(productId=" + this.productId + ", channelId=" + this.channelId + ", buildNo=" + this.buildNo + ", region=" + this.region + ", adg=" + this.adg + ", customParams=" + this.customParams + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ BuildKey(java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.util.Map r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
        /*
            r5 = this;
            r0 = r12 & 2
            java.lang.String r1 = "0"
            if (r0 == 0) goto L_0x0008
            r0 = r1
            goto L_0x0009
        L_0x0008:
            r0 = r7
        L_0x0009:
            r2 = r12 & 4
            if (r2 == 0) goto L_0x000f
            r2 = r1
            goto L_0x0010
        L_0x000f:
            r2 = r8
        L_0x0010:
            r3 = r12 & 8
            if (r3 == 0) goto L_0x0017
            java.lang.String r3 = "CN"
            goto L_0x0018
        L_0x0017:
            r3 = r9
        L_0x0018:
            r4 = r12 & 16
            if (r4 == 0) goto L_0x001d
            goto L_0x001e
        L_0x001d:
            r1 = r10
        L_0x001e:
            r4 = r12 & 32
            if (r4 == 0) goto L_0x0028
            java.util.concurrent.ConcurrentHashMap r4 = new java.util.concurrent.ConcurrentHashMap
            r4.<init>()
            goto L_0x0029
        L_0x0028:
            r4 = r11
        L_0x0029:
            r7 = r5
            r8 = r6
            r9 = r0
            r10 = r2
            r11 = r3
            r12 = r1
            r13 = r4
            r7.<init>(r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.device.BuildKey.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Map, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
