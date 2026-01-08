package com.oplus.gallery.framework.editingability.pipeline.frame;

import android.graphics.Bitmap;
import android.util.Size;
import com.oplus.aiunit.vision.gzl;
import com.oplus.aiunit.vision.i89;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.se8;
import com.oplus.aiunit.vision.w52;
import com.oplus.aiunit.vision.x58;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GpuFrame.kt */
@SourceDebugExtension({"SMAP\nGpuFrame.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GpuFrame.kt\ncom/oplus/gallery/framework/editingability/pipeline/frame/GpuFrameKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,251:1\n1#2:252\n*E\n"})
/* loaded from: classes9.dex */
public final class e {

    /* compiled from: GpuFrame.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[downloadToCpuFrame], performDownTransformation fail";
        }
    }

    public static final d a(d dVar, se8 se8) {
        d a2;
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(se8, "glEngine");
        d a3 = se8.f9870a.a(dVar.c, dVar.d, 1.0f);
        d dVar2 = null;
        if (a3 != null) {
            se8.b(dVar, a3);
        } else {
            a3 = null;
        }
        BaseFrame baseFrame = dVar.j;
        if (!(baseFrame == null || (a2 = se8.f9870a.a(baseFrame.getSize(), baseFrame.v(), 1.0f)) == null)) {
            se8.b((d) baseFrame, a2);
            dVar2 = a2;
        }
        if (a3 != null) {
            a3.j = dVar2;
            a.c(a3, dVar);
            a3.q = dVar.q;
        }
        return a3;
    }

    public static final b b(d dVar, se8 se8, x58 x58) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(se8, "glEngine");
        Intrinsics.checkNotNullParameter(x58, "bitmapPool");
        if (dVar.p) {
            Pair<Boolean, d> g = se8.g(dVar);
            boolean booleanValue = g.component1().booleanValue();
            d component2 = g.component2();
            if (!booleanValue || component2 == null) {
                kg8.s("GpuFrame", 3, null, a.INSTANCE, 4);
                return null;
            }
            b b = b(component2, se8, x58);
            if (b == null) {
                return null;
            }
            component2.l();
            return b;
        }
        Bitmap c = se8.c(dVar);
        if (c == null) {
            return null;
        }
        w52.I(c, dVar.e, "prepareFrame init cpuFrame colorSpace");
        b bVar = new b(c, x58);
        a.e(bVar, se8, x58, dVar);
        return bVar;
    }

    public static final i89 c(d dVar) {
        int i;
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        int i2 = dVar.b;
        Size size = dVar.c;
        int width = size.getWidth();
        int height = size.getHeight();
        TexConfig b = gzl.b(a.f(dVar.d));
        Intrinsics.checkNotNullParameter(b, "<this>");
        if (b == TexConfig.ALPHA_8) {
            i = 33321;
        } else if (b == TexConfig.ARGB_8888) {
            i = 6408;
        } else if (b == TexConfig.RGBA_F16) {
            i = 34842;
        } else if (b == TexConfig.RGB_32F) {
            i = 34837;
        } else if (b == TexConfig.RGBA_1010102) {
            i = 32857;
        } else {
            i = -1;
        }
        return new i89(i2, width, height, i, dVar.k);
    }
}
