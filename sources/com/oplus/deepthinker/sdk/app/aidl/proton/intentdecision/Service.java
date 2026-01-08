package com.oplus.deepthinker.sdk.app.aidl.proton.intentdecision;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.k3f;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.mu7;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Service.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B_\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003Jc\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\nHÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/Service;", "", "intentId", "", "serviceId", "serviceName", "serviceType", "serviceScore", "", "serviceChannel", "", "packageName", "traceId", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DILjava/lang/String;J)V", "getIntentId", "()Ljava/lang/String;", "getPackageName", "getServiceChannel", "()I", "getServiceId", "getServiceName", "getServiceScore", "()D", "getServiceType", "getTraceId", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class Service {
    @SerializedName("intent_id")
    private final String intentId;
    @SerializedName("package_name")
    private final String packageName;
    @SerializedName("service_channel")
    private final int serviceChannel;
    @SerializedName("service_id")
    private final String serviceId;
    @SerializedName(FFmpegMediaMetadataRetriever.METADATA_KEY_SERVICE_NAME)
    private final String serviceName;
    @SerializedName("service_score")
    private final double serviceScore;
    @SerializedName("service_type")
    private final String serviceType;
    @SerializedName("trace_id")
    private final long traceId;

    public Service() {
        this(null, null, null, null, 0.0d, 0, null, 0, 255, null);
    }

    public static /* synthetic */ Service copy$default(Service service, String str, String str2, String str3, String str4, double d, int i, String str5, long j, int i2, Object obj) {
        String str6;
        String str7;
        String str8;
        String str9;
        double d2;
        int i3;
        String str10;
        long j2;
        if ((i2 & 1) != 0) {
            str6 = service.intentId;
        } else {
            str6 = str;
        }
        if ((i2 & 2) != 0) {
            str7 = service.serviceId;
        } else {
            str7 = str2;
        }
        if ((i2 & 4) != 0) {
            str8 = service.serviceName;
        } else {
            str8 = str3;
        }
        if ((i2 & 8) != 0) {
            str9 = service.serviceType;
        } else {
            str9 = str4;
        }
        if ((i2 & 16) != 0) {
            d2 = service.serviceScore;
        } else {
            d2 = d;
        }
        if ((i2 & 32) != 0) {
            i3 = service.serviceChannel;
        } else {
            i3 = i;
        }
        if ((i2 & 64) != 0) {
            str10 = service.packageName;
        } else {
            str10 = str5;
        }
        if ((i2 & 128) != 0) {
            j2 = service.traceId;
        } else {
            j2 = j;
        }
        return service.copy(str6, str7, str8, str9, d2, i3, str10, j2);
    }

    public final String component1() {
        return this.intentId;
    }

    public final String component2() {
        return this.serviceId;
    }

    public final String component3() {
        return this.serviceName;
    }

    public final String component4() {
        return this.serviceType;
    }

    public final double component5() {
        return this.serviceScore;
    }

    public final int component6() {
        return this.serviceChannel;
    }

    public final String component7() {
        return this.packageName;
    }

    public final long component8() {
        return this.traceId;
    }

    public final Service copy(String str, String str2, String str3, String str4, double d, int i, String str5, long j) {
        return new Service(str, str2, str3, str4, d, i, str5, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Service)) {
            return false;
        }
        Service service = (Service) obj;
        if (Intrinsics.areEqual(this.intentId, service.intentId) && Intrinsics.areEqual(this.serviceId, service.serviceId) && Intrinsics.areEqual(this.serviceName, service.serviceName) && Intrinsics.areEqual(this.serviceType, service.serviceType) && Intrinsics.areEqual((Object) Double.valueOf(this.serviceScore), (Object) Double.valueOf(service.serviceScore)) && this.serviceChannel == service.serviceChannel && Intrinsics.areEqual(this.packageName, service.packageName) && this.traceId == service.traceId) {
            return true;
        }
        return false;
    }

    public final String getIntentId() {
        return this.intentId;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getServiceChannel() {
        return this.serviceChannel;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final String getServiceName() {
        return this.serviceName;
    }

    public final double getServiceScore() {
        return this.serviceScore;
    }

    public final String getServiceType() {
        return this.serviceType;
    }

    public final long getTraceId() {
        return this.traceId;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        String str = this.intentId;
        int i5 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i6 = i * 31;
        String str2 = this.serviceId;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i7 = (i6 + i2) * 31;
        String str3 = this.serviceName;
        if (str3 == null) {
            i3 = 0;
        } else {
            i3 = str3.hashCode();
        }
        int i8 = (i7 + i3) * 31;
        String str4 = this.serviceType;
        if (str4 == null) {
            i4 = 0;
        } else {
            i4 = str4.hashCode();
        }
        int a2 = l65.a(this.serviceChannel, k3f.a(this.serviceScore, (i8 + i4) * 31, 31), 31);
        String str5 = this.packageName;
        if (str5 != null) {
            i5 = str5.hashCode();
        }
        return Long.hashCode(this.traceId) + ((a2 + i5) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Service(intentId=");
        sb.append((Object) this.intentId);
        sb.append(", serviceId=");
        sb.append((Object) this.serviceId);
        sb.append(", serviceName=");
        sb.append((Object) this.serviceName);
        sb.append(", serviceType=");
        sb.append((Object) this.serviceType);
        sb.append(", serviceScore=");
        sb.append(this.serviceScore);
        sb.append(", serviceChannel=");
        sb.append(this.serviceChannel);
        sb.append(", packageName=");
        sb.append((Object) this.packageName);
        sb.append(", traceId=");
        return mu7.a(sb, this.traceId, ')');
    }

    public Service(String str, String str2, String str3, String str4, double d, int i, String str5, long j) {
        this.intentId = str;
        this.serviceId = str2;
        this.serviceName = str3;
        this.serviceType = str4;
        this.serviceScore = d;
        this.serviceChannel = i;
        this.packageName = str5;
        this.traceId = j;
    }

    public /* synthetic */ Service(String str, String str2, String str3, String str4, double d, int i, String str5, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? 0.0d : d, (i2 & 32) != 0 ? -1 : i, (i2 & 64) != 0 ? null : str5, (i2 & 128) != 0 ? 0 : j);
    }
}
