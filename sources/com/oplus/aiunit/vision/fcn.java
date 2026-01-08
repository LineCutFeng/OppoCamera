package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoSourceInfo.kt */
/* loaded from: classes9.dex */
public final class fcn {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f4079a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public fcn(Uri uri, long j, long j2, long j3, long j4) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.f4079a = uri;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fcn)) {
            return false;
        }
        fcn fcn = (fcn) obj;
        if (Intrinsics.areEqual(this.f4079a, fcn.f4079a) && this.b == fcn.b && this.c == fcn.c && this.d == fcn.d && this.e == fcn.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + u8b.a(this.d, u8b.a(this.c, u8b.a(this.b, this.f4079a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoClipInfo(uri=");
        sb.append(this.f4079a);
        sb.append(", offset=");
        sb.append(this.b);
        sb.append(", length=");
        sb.append(this.c);
        sb.append(", trimIn=");
        sb.append(this.d);
        sb.append(", trimOut=");
        return mu7.a(sb, this.e, ')');
    }
}
