package com.heytap.nearx.cloudconfig.device;

import androidx.exifinterface.media.ExifInterface;
import com.customer.feedback.sdk.model.RequestData;
import com.heytap.httpdns.domainUnit.DomainUnitEntity;
import com.oplus.aiunit.vision.l65;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ApkBuildInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010%\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\u0002\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\u0015\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\u0007HÖ\u0001J\u000e\u00105\u001a\u00020\u00002\u0006\u00106\u001a\u00020\u0007J\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000308J\t\u00109\u001a\u00020\u0003HÖ\u0001J/\u0010:\u001a\u0002H;\"\u0004\b\u0000\u0010;*\u00020\u00072\u0006\u0010<\u001a\u00020\u00072\u0006\u0010=\u001a\u0002H;2\u0006\u0010>\u001a\u0002H;H\u0002¢\u0006\u0002\u0010?R\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0011\u0010\u000f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014¨\u0006@"}, d2 = {"Lcom/heytap/nearx/cloudconfig/device/MatchConditions;", "", "processName", "", "regionCode", "package_name", "version_code", "", "build_number", "channel_id", "platform_brand", "platform_android_version", "platform_os_version", RequestData.TYPE_MODEL, DomainUnitEntity.COLUMN_ADG, "preview", "map", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IILjava/util/Map;)V", "getAdg", "()I", "getBuild_number", "()Ljava/lang/String;", "getChannel_id", "getMap", "()Ljava/util/Map;", "getModel", "getPackage_name", "getPlatform_android_version", "getPlatform_brand", "getPlatform_os_version", "getPreview", "getProcessName", "getRegionCode", "getVersion_code", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "requestConditions", "dimen", "toMap", "", "toString", "value", ExifInterface.GPS_DIRECTION_TRUE, "len", "curr", "default", "(IILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class MatchConditions {
    private final int adg;
    private final String build_number;
    private final String channel_id;
    private final Map<String, String> map;
    private final String model;
    private final String package_name;
    private final int platform_android_version;
    private final String platform_brand;
    private final String platform_os_version;
    private final int preview;
    private final String processName;
    private final String regionCode;
    private final int version_code;

    public MatchConditions(String str, String str2, String str3, int i, String str4, String str5, String str6, int i2, String str7, String str8, int i3, int i4, Map<String, String> map) {
        Intrinsics.checkParameterIsNotNull(str, "processName");
        Intrinsics.checkParameterIsNotNull(str2, "regionCode");
        Intrinsics.checkParameterIsNotNull(str3, "package_name");
        Intrinsics.checkParameterIsNotNull(str4, "build_number");
        Intrinsics.checkParameterIsNotNull(str5, "channel_id");
        Intrinsics.checkParameterIsNotNull(str6, "platform_brand");
        Intrinsics.checkParameterIsNotNull(str7, "platform_os_version");
        Intrinsics.checkParameterIsNotNull(str8, RequestData.TYPE_MODEL);
        Intrinsics.checkParameterIsNotNull(map, "map");
        this.processName = str;
        this.regionCode = str2;
        this.package_name = str3;
        this.version_code = i;
        this.build_number = str4;
        this.channel_id = str5;
        this.platform_brand = str6;
        this.platform_android_version = i2;
        this.platform_os_version = str7;
        this.model = str8;
        this.adg = i3;
        this.preview = i4;
        this.map = map;
    }

    private final <T> T value(int i, int i2, T t, T t2) {
        if (((i >> i2) & 1) == 0) {
            return t;
        }
        return t2;
    }

    public final String component1() {
        return this.processName;
    }

    public final String component10() {
        return this.model;
    }

    public final int component11() {
        return this.adg;
    }

    public final int component12() {
        return this.preview;
    }

    public final Map<String, String> component13() {
        return this.map;
    }

    public final String component2() {
        return this.regionCode;
    }

    public final String component3() {
        return this.package_name;
    }

    public final int component4() {
        return this.version_code;
    }

    public final String component5() {
        return this.build_number;
    }

    public final String component6() {
        return this.channel_id;
    }

    public final String component7() {
        return this.platform_brand;
    }

    public final int component8() {
        return this.platform_android_version;
    }

    public final String component9() {
        return this.platform_os_version;
    }

    public final MatchConditions copy(String str, String str2, String str3, int i, String str4, String str5, String str6, int i2, String str7, String str8, int i3, int i4, Map<String, String> map) {
        Intrinsics.checkParameterIsNotNull(str, "processName");
        Intrinsics.checkParameterIsNotNull(str2, "regionCode");
        Intrinsics.checkParameterIsNotNull(str3, "package_name");
        Intrinsics.checkParameterIsNotNull(str4, "build_number");
        Intrinsics.checkParameterIsNotNull(str5, "channel_id");
        Intrinsics.checkParameterIsNotNull(str6, "platform_brand");
        Intrinsics.checkParameterIsNotNull(str7, "platform_os_version");
        Intrinsics.checkParameterIsNotNull(str8, RequestData.TYPE_MODEL);
        Intrinsics.checkParameterIsNotNull(map, "map");
        return new MatchConditions(str, str2, str3, i, str4, str5, str6, i2, str7, str8, i3, i4, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatchConditions)) {
            return false;
        }
        MatchConditions matchConditions = (MatchConditions) obj;
        if (!Intrinsics.areEqual(this.processName, matchConditions.processName) || !Intrinsics.areEqual(this.regionCode, matchConditions.regionCode) || !Intrinsics.areEqual(this.package_name, matchConditions.package_name) || this.version_code != matchConditions.version_code || !Intrinsics.areEqual(this.build_number, matchConditions.build_number) || !Intrinsics.areEqual(this.channel_id, matchConditions.channel_id) || !Intrinsics.areEqual(this.platform_brand, matchConditions.platform_brand) || this.platform_android_version != matchConditions.platform_android_version || !Intrinsics.areEqual(this.platform_os_version, matchConditions.platform_os_version) || !Intrinsics.areEqual(this.model, matchConditions.model) || this.adg != matchConditions.adg || this.preview != matchConditions.preview || !Intrinsics.areEqual(this.map, matchConditions.map)) {
            return false;
        }
        return true;
    }

    public final int getAdg() {
        return this.adg;
    }

    public final String getBuild_number() {
        return this.build_number;
    }

    public final String getChannel_id() {
        return this.channel_id;
    }

    public final Map<String, String> getMap() {
        return this.map;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getPackage_name() {
        return this.package_name;
    }

    public final int getPlatform_android_version() {
        return this.platform_android_version;
    }

    public final String getPlatform_brand() {
        return this.platform_brand;
    }

    public final String getPlatform_os_version() {
        return this.platform_os_version;
    }

    public final int getPreview() {
        return this.preview;
    }

    public final String getProcessName() {
        return this.processName;
    }

    public final String getRegionCode() {
        return this.regionCode;
    }

    public final int getVersion_code() {
        return this.version_code;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        String str = this.processName;
        int i9 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i10 = i * 31;
        String str2 = this.regionCode;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i11 = (i10 + i2) * 31;
        String str3 = this.package_name;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int a2 = l65.a(this.version_code, (i11 + i3) * 31, 31);
        String str4 = this.build_number;
        if (str4 != null) {
            i4 = str4.hashCode();
        } else {
            i4 = 0;
        }
        int i12 = (a2 + i4) * 31;
        String str5 = this.channel_id;
        if (str5 != null) {
            i5 = str5.hashCode();
        } else {
            i5 = 0;
        }
        int i13 = (i12 + i5) * 31;
        String str6 = this.platform_brand;
        if (str6 != null) {
            i6 = str6.hashCode();
        } else {
            i6 = 0;
        }
        int a3 = l65.a(this.platform_android_version, (i13 + i6) * 31, 31);
        String str7 = this.platform_os_version;
        if (str7 != null) {
            i7 = str7.hashCode();
        } else {
            i7 = 0;
        }
        int i14 = (a3 + i7) * 31;
        String str8 = this.model;
        if (str8 != null) {
            i8 = str8.hashCode();
        } else {
            i8 = 0;
        }
        int a4 = l65.a(this.preview, l65.a(this.adg, (i14 + i8) * 31, 31), 31);
        Map<String, String> map = this.map;
        if (map != null) {
            i9 = map.hashCode();
        }
        return a4 + i9;
    }

    public final MatchConditions requestConditions(int i) {
        if (i <= 0) {
            return this;
        }
        return new MatchConditions(this.processName, (String) value(i, 9, this.regionCode, ""), (String) value(i, 0, this.package_name, ""), ((Number) value(i, 1, Integer.valueOf(this.version_code), 0)).intValue(), (String) value(i, 2, this.build_number, ""), (String) value(i, 3, this.channel_id, ""), (String) value(i, 4, this.platform_brand, ""), ((Number) value(i, 6, Integer.valueOf(this.platform_android_version), 0)).intValue(), (String) value(i, 5, this.platform_os_version, ""), (String) value(i, 7, this.model, ""), ((Number) value(i, 10, Integer.valueOf(this.adg), 0)).intValue(), this.preview, this.map);
    }

    public final Map<String, String> toMap() {
        return MapsKt.plus(MapsKt.mapOf(TuplesKt.to("processName", this.processName), TuplesKt.to("regionCode", this.regionCode), TuplesKt.to("package_name", this.package_name), TuplesKt.to("version_code", String.valueOf(this.version_code)), TuplesKt.to("build_number", this.build_number), TuplesKt.to("channel_id", this.channel_id), TuplesKt.to("platform_brand", this.platform_brand), TuplesKt.to("platform_android_version", String.valueOf(this.platform_android_version)), TuplesKt.to("platform_os_version", this.platform_os_version), TuplesKt.to(RequestData.TYPE_MODEL, this.model), TuplesKt.to("preview", String.valueOf(this.preview)), TuplesKt.to("adg_model", String.valueOf(this.adg))), this.map);
    }

    public String toString() {
        return "MatchConditions(processName=" + this.processName + ", regionCode=" + this.regionCode + ", package_name=" + this.package_name + ", version_code=" + this.version_code + ", build_number=" + this.build_number + ", channel_id=" + this.channel_id + ", platform_brand=" + this.platform_brand + ", platform_android_version=" + this.platform_android_version + ", platform_os_version=" + this.platform_os_version + ", model=" + this.model + ", adg=" + this.adg + ", preview=" + this.preview + ", map=" + this.map + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ MatchConditions(java.lang.String r17, java.lang.String r18, java.lang.String r19, int r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, int r24, java.lang.String r25, java.lang.String r26, int r27, int r28, java.util.Map r29, int r30, kotlin.jvm.internal.DefaultConstructorMarker r31) {
        /*
            r16 = this;
            r0 = r30
            r1 = r0 & 2
            if (r1 == 0) goto L_0x000a
            java.lang.String r1 = "CN"
            r4 = r1
            goto L_0x000c
        L_0x000a:
            r4 = r18
        L_0x000c:
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L_0x0013
            r6 = r2
            goto L_0x0015
        L_0x0013:
            r6 = r20
        L_0x0015:
            r1 = r0 & 16
            java.lang.String r3 = ""
            if (r1 == 0) goto L_0x001d
            r7 = r3
            goto L_0x001f
        L_0x001d:
            r7 = r21
        L_0x001f:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0025
            r8 = r3
            goto L_0x0027
        L_0x0025:
            r8 = r22
        L_0x0027:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0034
            java.lang.String r1 = android.os.Build.BRAND
            java.lang.String r3 = "Build.BRAND"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r3)
            r9 = r1
            goto L_0x0036
        L_0x0034:
            r9 = r23
        L_0x0036:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L_0x003e
            int r1 = android.os.Build.VERSION.SDK_INT
            r10 = r1
            goto L_0x0040
        L_0x003e:
            r10 = r24
        L_0x0040:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L_0x004d
            java.lang.String r1 = android.os.Build.MODEL
            java.lang.String r3 = "Build.MODEL"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r3)
            r12 = r1
            goto L_0x004f
        L_0x004d:
            r12 = r26
        L_0x004f:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x0055
            r13 = r2
            goto L_0x0057
        L_0x0055:
            r13 = r27
        L_0x0057:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x0065
            com.heytap.nearx.cloudconfig.util.SystemProperty r1 = com.heytap.nearx.cloudconfig.util.SystemProperty.INSTANCE
            java.lang.String r3 = "debug.heytap.cloudconfig.preview"
            boolean r1 = r1.getBoolean(r3, r2)
            r14 = r1
            goto L_0x0067
        L_0x0065:
            r14 = r28
        L_0x0067:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L_0x0072
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r15 = r0
            goto L_0x0074
        L_0x0072:
            r15 = r29
        L_0x0074:
            r2 = r16
            r3 = r17
            r5 = r19
            r11 = r25
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.device.MatchConditions.<init>(java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, int, int, java.util.Map, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
