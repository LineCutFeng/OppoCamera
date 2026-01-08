package com.oplus.nearx.track.internal.remoteconfig;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.vdo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CheckTestDeviceUtils.kt */
/* access modifiers changed from: package-private */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB'\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J1\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0002HÆ\u0001J\t\u0010\f\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/oplus/nearx/track/internal/remoteconfig/DeviceInfo;", "", "", "component1", "component2", "component3", "component4", "imei", "duid", "ouid", "customClientId", "copy", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "getImei", "()Ljava/lang/String;", "getDuid", "getOuid", "getCustomClientId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class DeviceInfo {
    public static final a Companion = new a();
    private final String customClientId;
    private final String duid;
    private final String imei;
    private final String ouid;

    /* compiled from: CheckTestDeviceUtils.kt */
    /* loaded from: classes11.dex */
    public static final class a {
    }

    public DeviceInfo(String str, String str2, String str3, String str4) {
        Intrinsics.checkParameterIsNotNull(str, "imei");
        Intrinsics.checkParameterIsNotNull(str2, "duid");
        Intrinsics.checkParameterIsNotNull(str3, "ouid");
        Intrinsics.checkParameterIsNotNull(str4, "customClientId");
        this.imei = str;
        this.duid = str2;
        this.ouid = str3;
        this.customClientId = str4;
    }

    public static /* synthetic */ DeviceInfo copy$default(DeviceInfo deviceInfo, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deviceInfo.imei;
        }
        if ((i & 2) != 0) {
            str2 = deviceInfo.duid;
        }
        if ((i & 4) != 0) {
            str3 = deviceInfo.ouid;
        }
        if ((i & 8) != 0) {
            str4 = deviceInfo.customClientId;
        }
        return deviceInfo.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.imei;
    }

    public final String component2() {
        return this.duid;
    }

    public final String component3() {
        return this.ouid;
    }

    public final String component4() {
        return this.customClientId;
    }

    public final DeviceInfo copy(String str, String str2, String str3, String str4) {
        Intrinsics.checkParameterIsNotNull(str, "imei");
        Intrinsics.checkParameterIsNotNull(str2, "duid");
        Intrinsics.checkParameterIsNotNull(str3, "ouid");
        Intrinsics.checkParameterIsNotNull(str4, "customClientId");
        return new DeviceInfo(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceInfo)) {
            return false;
        }
        DeviceInfo deviceInfo = (DeviceInfo) obj;
        if (!Intrinsics.areEqual(this.imei, deviceInfo.imei) || !Intrinsics.areEqual(this.duid, deviceInfo.duid) || !Intrinsics.areEqual(this.ouid, deviceInfo.ouid) || !Intrinsics.areEqual(this.customClientId, deviceInfo.customClientId)) {
            return false;
        }
        return true;
    }

    public final String getCustomClientId() {
        return this.customClientId;
    }

    public final String getDuid() {
        return this.duid;
    }

    public final String getImei() {
        return this.imei;
    }

    public final String getOuid() {
        return this.ouid;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        String str = this.imei;
        int i4 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i5 = i * 31;
        String str2 = this.duid;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i6 = (i5 + i2) * 31;
        String str3 = this.ouid;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int i7 = (i6 + i3) * 31;
        String str4 = this.customClientId;
        if (str4 != null) {
            i4 = str4.hashCode();
        }
        return i7 + i4;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DeviceInfo(imei=");
        sb.append(this.imei);
        sb.append(", duid=");
        sb.append(this.duid);
        sb.append(", ouid=");
        sb.append(this.ouid);
        sb.append(", customClientId=");
        return vdo.a(sb, this.customClientId, ")");
    }
}
