package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoTransEffect.kt */
/* loaded from: classes10.dex */
public final class yin {

    /* renamed from: a  reason: collision with root package name */
    public final Matrix f12570a;
    public final List<Float> b;
    public final List<Float> c;
    public final Size d;
    public final Size e;

    public yin(Matrix matrix, List<Float> list, List<Float> list2, Size size, Size size2) {
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        Intrinsics.checkNotNullParameter(list, "clipRect");
        Intrinsics.checkNotNullParameter(list2, "imageRect");
        Intrinsics.checkNotNullParameter(size, "noWatermarkVideoSize");
        Intrinsics.checkNotNullParameter(size2, "originVideoSize");
        this.f12570a = matrix;
        this.b = list;
        this.c = list2;
        this.d = size;
        this.e = size2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yin)) {
            return false;
        }
        yin yin = (yin) obj;
        if (Intrinsics.areEqual(this.f12570a, yin.f12570a) && Intrinsics.areEqual(this.b, yin.b) && Intrinsics.areEqual(this.c, yin.c) && Intrinsics.areEqual(this.d, yin.d) && Intrinsics.areEqual(this.e, yin.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = ra3.a(this.c, ra3.a(this.b, this.f12570a.hashCode() * 31, 31), 31);
        return this.e.hashCode() + ((this.d.hashCode() + a2) * 31);
    }

    public final String toString() {
        return "VideoTransEffect(matrix=" + this.f12570a + ", clipRect=" + this.b + ", imageRect=" + this.c + ", noWatermarkVideoSize=" + this.d + ", originVideoSize=" + this.e + ')';
    }
}
