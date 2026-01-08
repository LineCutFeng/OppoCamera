package com.oplus.aiunit.vision;

import android.graphics.BitmapFactory;
import com.android.providers.downloads.Downloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AvCodecManager.kt */
/* loaded from: classes9.dex */
public final class r64 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f9294a;
    public final String b;
    public final BitmapFactory.Options c;
    public final boolean d;
    public final int e;
    public final int f;

    public r64() {
        this(0);
    }

    public final boolean equals(Object obj) {
        r64 r64;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof r64) && this.f9294a == (r64 = (r64) obj).f9294a && Intrinsics.areEqual(this.b, r64.b) && Intrinsics.areEqual(this.c, r64.c) && this.d == r64.d && this.e == r64.e && this.f == r64.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int b = nl.b(this.b, Boolean.hashCode(this.f9294a) * 31, 31);
        BitmapFactory.Options options = this.c;
        if (options == null) {
            i = 0;
        } else {
            i = options.hashCode();
        }
        return Integer.hashCode(this.f) + l65.a(this.e, rd5.a(this.d, (b + i) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CodecInfo(isHardCodecPreferred=");
        sb.append(this.f9294a);
        sb.append(", mimetype=");
        sb.append(this.b);
        sb.append(", bitmapOps=");
        sb.append(this.c);
        sb.append(", isHighQuality=");
        sb.append(this.d);
        sb.append(", width=");
        sb.append(this.e);
        sb.append(", height=");
        return kj1.a(sb, this.f, ')');
    }

    public /* synthetic */ r64(int i) {
        this(true, "*/*", null, false, 0, 0);
    }

    public r64(boolean z, String str, BitmapFactory.Options options, boolean z2, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, Downloads.Impl.COLUMN_MIME_TYPE);
        this.f9294a = z;
        this.b = str;
        this.c = options;
        this.d = z2;
        this.e = i;
        this.f = i2;
    }
}
