package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.hzl;
import com.oplus.gallery.foundation.opengl.renderer.GLCanvas;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FilterWrapper.kt */
/* loaded from: classes10.dex */
public final class u18 {
    public static void a(GLCanvas gLCanvas, zy1 zy1) {
        int a2;
        oaa x76;
        Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
        Intrinsics.checkNotNullParameter(zy1, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        mk4.f7211a.getClass();
        ColorSpace colorSpace = mk4.d;
        boolean b = zy1.b(gLCanvas);
        if ((zy1 instanceof rm4) && zy1.getTarget() == 36197) {
            b = ((rm4) zy1).C;
        }
        ColorSpace colorSpace2 = zy1.j;
        oaa oaa = null;
        if (colorSpace2 != null && !Intrinsics.areEqual(colorSpace2, colorSpace)) {
            Intrinsics.checkNotNullParameter(colorSpace2, "source");
            Intrinsics.checkNotNullParameter(colorSpace, TypedValues.AttributesType.S_TARGET);
            if (Intrinsics.areEqual(colorSpace2, ColorSpace.get(ColorSpace.Named.DCI_P3))) {
                if (Intrinsics.areEqual(colorSpace, ColorSpace.get(ColorSpace.Named.SRGB))) {
                    x76 = new n25();
                } else {
                    if (Intrinsics.areEqual(colorSpace, ColorSpace.get(ColorSpace.Named.DISPLAY_P3))) {
                        x76 = new m25();
                    }
                    kg8.o("ColorSpaceFilter", " getFilter EmptyFilter", null);
                    x76 = new x76();
                }
                oaa = x76;
            } else if (Intrinsics.areEqual(colorSpace2, ColorSpace.get(ColorSpace.Named.SRGB))) {
                if (Intrinsics.areEqual(colorSpace, ColorSpace.get(ColorSpace.Named.DISPLAY_P3))) {
                    x76 = new v5l();
                } else {
                    if (Intrinsics.areEqual(colorSpace, ColorSpace.get(ColorSpace.Named.DCI_P3))) {
                        x76 = new u5l();
                    }
                    kg8.o("ColorSpaceFilter", " getFilter EmptyFilter", null);
                    x76 = new x76();
                }
                oaa = x76;
            } else {
                if (Intrinsics.areEqual(colorSpace2, ColorSpace.get(ColorSpace.Named.DISPLAY_P3))) {
                    if (Intrinsics.areEqual(colorSpace, ColorSpace.get(ColorSpace.Named.DCI_P3))) {
                        x76 = new lk5();
                    } else if (Intrinsics.areEqual(colorSpace, ColorSpace.get(ColorSpace.Named.SRGB))) {
                        x76 = new mk5();
                    }
                    oaa = x76;
                }
                kg8.o("ColorSpaceFilter", " getFilter EmptyFilter", null);
                x76 = new x76();
                oaa = x76;
            }
        }
        if (oaa != null && b && (a2 = oaa.a(gLCanvas, zy1)) != -1) {
            if (gLCanvas.g()) {
                ThreadLocal<hzl> threadLocal = hzl.c;
                hzl a3 = hzl.a.a();
                int i = zy1.e;
                int j = zy1.j();
                int f = zy1.f();
                if (i != -1) {
                    a3.f5301a.put(z51.b(j, " + ", f), Integer.valueOf(i));
                }
            }
            zy1.e = a2;
            zy1.j = colorSpace;
            if (zy1.getTarget() == 36197) {
                zy1.d = true;
            }
        }
    }
}
