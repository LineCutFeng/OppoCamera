package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RenderExt.kt */
/* loaded from: classes9.dex */
public final class iri {
    public static final void a(eri eri, ioa ioa) {
        Intrinsics.checkNotNullParameter(ioa, "<this>");
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        f7j f7j = (f7j) eri.b(seb.d.a(pkd.d, "texturePool"));
        if (f7j != null) {
            Intrinsics.checkNotNullParameter(ioa, "tex");
            f7j.c.add(ioa);
        }
    }

    public static final int b(ColorSpace colorSpace) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Intrinsics.checkNotNullParameter(colorSpace, "<this>");
        boolean z9 = true;
        if (Intrinsics.areEqual(colorSpace, yk4.e())) {
            z = true;
        } else {
            z = Intrinsics.areEqual(colorSpace, yk4.a());
        }
        if (z) {
            return 1;
        }
        if (Intrinsics.areEqual(colorSpace, (ColorSpace.Rgb) yk4.s.getValue())) {
            z2 = true;
        } else {
            z2 = Intrinsics.areEqual(colorSpace, yk4.b());
        }
        if (z2) {
            return 2;
        }
        if (Intrinsics.areEqual(colorSpace, yk4.j())) {
            z3 = true;
        } else {
            z3 = Intrinsics.areEqual(colorSpace, yk4.h());
        }
        if (z3) {
            z4 = true;
        } else {
            z4 = Intrinsics.areEqual(colorSpace, yk4.c());
        }
        if (z4) {
            z5 = true;
        } else {
            z5 = Intrinsics.areEqual(colorSpace, yk4.f());
        }
        if (z5) {
            return 3;
        }
        if (Intrinsics.areEqual(colorSpace, (ColorSpace) yk4.g.getValue())) {
            return 4;
        }
        if (Intrinsics.areEqual(colorSpace, (ColorSpace) yk4.f12585a.getValue())) {
            z6 = true;
        } else {
            z6 = Intrinsics.areEqual(colorSpace, yk4.d());
        }
        if (z6) {
            z7 = true;
        } else {
            z7 = Intrinsics.areEqual(colorSpace, yk4.k());
        }
        if (z7) {
            z8 = true;
        } else {
            z8 = Intrinsics.areEqual(colorSpace, yk4.g());
        }
        if (!z8) {
            z9 = Intrinsics.areEqual(colorSpace, yk4.i());
        }
        if (z9) {
            return 5;
        }
        if (Intrinsics.areEqual(colorSpace, (ColorSpace) yk4.j.getValue())) {
            return 6;
        }
        return 0;
    }

    public static final void c(eri eri, ioa ioa) {
        Intrinsics.checkNotNullParameter(ioa, "<this>");
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        f7j f7j = (f7j) eri.b(seb.d.a(pkd.d, "texturePool"));
        if (f7j != null) {
            Intrinsics.checkNotNullParameter(ioa, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
            if (f7j.b(ioa)) {
                f7j.c.remove(ioa);
            }
        }
    }
}
