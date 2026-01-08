package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import com.oplus.aiunit.vision.hsi;
import com.oplus.aiunit.vision.teb;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RenderHelper.kt */
/* loaded from: classes12.dex */
public final class mri {
    public static void a(fri fri, joa joa, ColorSpace colorSpace, joa joa2) {
        Intrinsics.checkNotNullParameter(fri, "renderArgs");
        Intrinsics.checkNotNullParameter(joa, "inputTexture");
        Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
        fri.f(qkd.e);
        hsi.a aVar = hsi.c;
        teb.m mVar = teb.d;
        fri.j(teb.m.b(), joa);
        fri.j(teb.p.getValue(), colorSpace);
        fri.j(teb.m.a(), joa2);
        hsi.i((tu8) hsi.c.a(tu8.class), fri);
        joa joa3 = (joa) fri.i(teb.m.b());
    }
}
