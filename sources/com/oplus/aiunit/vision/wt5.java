package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: DownloadState.kt */
/* loaded from: classes8.dex */
public final class wt5 {

    /* renamed from: a  reason: collision with root package name */
    public final int f11847a;
    public final String b;
    public final int c;
    public int d;
    public final boolean e;
    public final long f;
    public final boolean g;

    public wt5(int i, String str, int i2, int i3, boolean z, long j, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "mimeType");
        this.f11847a = i;
        this.b = str;
        this.c = i2;
        this.d = i3;
        this.e = z;
        this.f = j;
        this.g = z2;
    }

    public final boolean equals(Object obj) {
        wt5 wt5;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof wt5) && this.f11847a == (wt5 = (wt5) obj).f11847a && Intrinsics.areEqual(this.b, wt5.b) && this.c == wt5.c && this.d == wt5.d && this.e == wt5.e && this.f == wt5.f && this.g == wt5.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + u8b.a(this.f, rd5.a(this.e, l65.a(this.d, l65.a(this.c, nl.b(this.b, Integer.hashCode(this.f11847a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DownloadState(galleryId=");
        sb.append(this.f11847a);
        sb.append(", mimeType=");
        sb.append(this.b);
        sb.append(", downloadState=");
        sb.append(this.c);
        sb.append(", downloadProgress=");
        sb.append(this.d);
        sb.append(", isOriginFile=");
        sb.append(this.e);
        sb.append(", originalFileSize=");
        sb.append(this.f);
        sb.append(", autoDownloadOrigin=");
        return lg2.c(sb, this.g, ')');
    }
}
