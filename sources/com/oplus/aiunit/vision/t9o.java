package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.view.Surface;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: YuvData.kt */
/* loaded from: classes10.dex */
public final class t9o extends dsa implements rgd {
    public byte[] g;
    public Function1<? super ColorSpace, ? extends ColorSpace> h;
    public zw9 i;

    public t9o(zw9 zw9) {
        j(zw9);
    }

    @Override // com.oplus.aiunit.vision.rgd
    public final void a(Surface surface) {
        boolean z;
        Intrinsics.checkNotNullParameter(surface, "surface");
        zw9 zw9 = this.i;
        if (zw9 != null) {
            if (zw9.e() == null) {
                z = true;
            } else {
                z = false;
            }
            ColorSpace b = zw9.b();
            Function1<? super ColorSpace, ? extends ColorSpace> function1 = this.h;
            if (b == null || function1 == null) {
                zw9.h(surface, z, null);
            } else {
                zw9.h(surface, z, (ColorSpace) function1.invoke(b));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.dsa
    public final ColorSpace c() {
        ColorSpace colorSpace;
        zw9 zw9 = this.i;
        if (zw9 != null) {
            colorSpace = zw9.b();
        } else {
            colorSpace = null;
        }
        if (colorSpace == null) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        zw9 zw92 = this.i;
        if (zw92 != null) {
            return zw92.b();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.dsa
    public final Bitmap.Config d() {
        return null;
    }

    public final void finalize() {
        h();
    }

    @Override // com.oplus.aiunit.vision.dsa
    public final boolean g() {
        if (!this.f3397a) {
            Bitmap bitmap = this.f;
            if (bitmap != null) {
                return bitmap.isRecycled();
            }
            return false;
        }
        zw9 zw9 = this.i;
        if (zw9 != null) {
            return zw9.f();
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.dsa
    public final synchronized void h() {
        zw9 zw9 = this.i;
        if (zw9 != null && !zw9.f()) {
            zw9.g();
        }
        j(null);
    }

    public final void j(zw9 zw9) {
        this.i = zw9;
        if (zw9 != null) {
            this.f3397a = true;
            this.b = zw9.d();
            this.c = zw9.c();
            this.g = zw9.e();
            zw9.a();
            this.d = this;
        }
    }
}
