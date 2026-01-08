package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;

/* compiled from: CloudConfigRequestData.kt */
/* loaded from: classes7.dex */
public final class ne3 {
    @SerializedName("albumSWAutoSync")

    /* renamed from: a  reason: collision with root package name */
    private final boolean f7565a;
    @SerializedName("albumSWSyncAllAlbum")
    private final boolean b;
    @SerializedName("albumSWMobileDataAllow")
    private final boolean c;
    @SerializedName("albumSWOptimizeStorage")
    private final boolean d;
    @SerializedName("localImagesStorageSpace")
    private final long e;
    @SerializedName("localVideosStorageSpace")
    private final long f;
    @SerializedName("localDeviceRemainStorageSpace")
    private final long g;

    public ne3(boolean z, boolean z2, boolean z3, boolean z4, long j, long j2, long j3) {
        this.f7565a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = j;
        this.f = j2;
        this.g = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ne3)) {
            return false;
        }
        ne3 ne3 = (ne3) obj;
        if (this.f7565a == ne3.f7565a && this.b == ne3.b && this.c == ne3.c && this.d == ne3.d && this.e == ne3.e && this.f == ne3.f && this.g == ne3.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + u8b.a(this.f, u8b.a(this.e, rd5.a(this.d, rd5.a(this.c, rd5.a(this.b, Boolean.hashCode(this.f7565a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CloudConfigRequestData(isAutoSync=");
        sb.append(this.f7565a);
        sb.append(", isSyncAllAlbum=");
        sb.append(this.b);
        sb.append(", isMobileDataAllow=");
        sb.append(this.c);
        sb.append(", isOptimizeStorage=");
        sb.append(this.d);
        sb.append(", imagesStorage=");
        sb.append(this.e);
        sb.append(", videosStorage=");
        sb.append(this.f);
        sb.append(", remainStorage=");
        return mu7.a(sb, this.g, ')');
    }
}
