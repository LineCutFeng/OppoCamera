package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.fgi;
import com.oplus.aiunit.vision.gsi;
import com.oplus.aiunit.vision.ig2;
import com.oplus.aiunit.vision.o69;
import com.oplus.gallery.foundation.opengl2.canvas.GlCanvas;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RendererAdapter.kt */
/* loaded from: classes10.dex */
public final class isi extends Lambda implements Function0<Unit> {
    public static final isi INSTANCE = new isi();

    public isi() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.b("RendererAdapter", 3, "clearCache: is called.");
        gsi.d.getClass();
        gsi.b.a();
        GlCanvas.a aVar = GlCanvas.f13983a;
        kg8.b("GlCanvas", 3, "clean: is called.");
        GlCanvas.a aVar2 = GlCanvas.f13983a;
        neb<hz2, GlCanvas<?>> neb = aVar2.get();
        Intrinsics.checkNotNull(neb);
        neb.a();
        aVar2.remove();
        o69.a aVar3 = o69.e;
        o69.c.b();
        ig2.a aVar4 = ig2.e;
        ig2.c.a();
        fgi.a aVar5 = fgi.m;
        fgi.b.a();
        wjd<eri> wjd = eri.c;
        kg8.b("RenderArgs", 3, "clean: is called.");
        wjd<eri> wjd2 = eri.c;
        synchronized (wjd2) {
            for (oja oja : wjd2.c) {
                oja.recycle();
            }
            wjd2.c.clear();
        }
    }
}
