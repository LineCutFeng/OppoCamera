package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.gy4;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoSizeEntry.kt */
/* loaded from: classes10.dex */
public final class rug {
    public static final rug h;

    /* renamed from: a  reason: collision with root package name */
    public final String f9636a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;
    public final int g;

    static {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        String string = context.getResources().getString(R$string.picture3d_aiidphoto_default);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Lazy<gy4> lazy = gy4.h;
        h = new rug(string, 0, gy4.l.a().d, gy4.l.a().e, 0, false, gy4.l.a().b);
    }

    public rug(String str, int i, int i2, int i3, int i4, boolean z, int i5) {
        Intrinsics.checkNotNullParameter(str, "title");
        this.f9636a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = z;
        this.g = i5;
    }

    public final String a() {
        boolean z;
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.b == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = "px";
        } else {
            str = "mm";
        }
        sb.append(this.c);
        sb.append("x");
        sb.append(this.d);
        sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        sb.append(str);
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rug)) {
            return false;
        }
        rug rug = (rug) obj;
        if (Intrinsics.areEqual(this.f9636a, rug.f9636a) && this.b == rug.b && this.c == rug.c && this.d == rug.d && this.e == rug.e && this.f == rug.f && this.g == rug.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + rd5.a(this.f, l65.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, this.f9636a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PhotoSizeEntry(title=");
        sb.append(this.f9636a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", width=");
        sb.append(this.c);
        sb.append(", height=");
        sb.append(this.d);
        sb.append(", size=");
        sb.append(this.e);
        sb.append(", isDiy=");
        sb.append(this.f);
        sb.append(", templateType=");
        return kj1.a(sb, this.g, ')');
    }
}
