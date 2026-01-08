package com.oplus.aiunit.vision;

import androidx.hardware.SyncFenceCompat;
import com.oplus.aiunit.vision.asi;
import com.oplus.aiunit.vision.g38;
import com.oplus.aiunit.vision.oi9;
import com.oplus.aiunit.vision.vj9;
import com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager;
import com.oplus.gallery.cobox.technologies.ImageRenderingScope;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: PresentationSystem.kt */
/* loaded from: classes8.dex */
public final class urh extends Lambda implements Function3<ImageRenderingScope, oi9, si9, Unit> {
    final /* synthetic */ zri $renderTarget;
    final /* synthetic */ nrh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public urh(nrh nrh, zri zri) {
        super(3);
        this.this$0 = nrh;
        this.$renderTarget = zri;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ImageRenderingScope imageRenderingScope, oi9 oi9, si9 si9) {
        invoke(imageRenderingScope, oi9, si9);
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: com.oplus.aiunit.vision.asi */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Throwable, androidx.hardware.SyncFenceCompat] */
    public final void invoke(ImageRenderingScope imageRenderingScope, oi9 oi9, si9 si9) {
        Intrinsics.checkNotNullParameter(imageRenderingScope, "$this$withPresentationRendering");
        Intrinsics.checkNotNullParameter(oi9, "frameBuffer");
        Intrinsics.checkNotNullParameter(si9, "bufferDesc");
        nrh nrh = this.this$0;
        KProperty<Object>[] kPropertyArr = nrh.w;
        vj9.a.a(nrh.l().F().getResources(), asi.b.a.c, this.$renderTarget.h, null, null, 26);
        nrh nrh2 = this.this$0;
        zri zri = this.$renderTarget;
        nrh2.getClass();
        asi asi = zri.i;
        if (asi != 0) {
            int width = oi9.c.f8068a.getWidth();
            oi9.a aVar = oi9.c;
            int height = aVar.f8068a.getHeight();
            s34 b = nrh2.l().b();
            boolean z = false;
            imageRenderingScope.u().r3(0, 0, width, height);
            imageRenderingScope.getBound().e3(zri.g);
            imageRenderingScope.v().m(b.c);
            imageRenderingScope.q(asi.h());
            imageRenderingScope.g(ImageRenderingScope.Usage.Presentation);
            ipm ipm = zri.s;
            g38 g38 = ipm.f5595a;
            g38 g382 = b.c;
            g38.m(g382);
            LayoutManager layoutManager = (LayoutManager) nrh2.h.getValue();
            th = 0;
            if (layoutManager != null) {
                LinkedList linkedList = g38.g;
                g38 a2 = g38.a.a();
                try {
                    b.f9745a.Q(a2);
                    a2.a1(layoutManager.x().b(), layoutManager.x().a(), 1.0f);
                    float[] fArr = zri.g.f8797a;
                    a2.F2(-fArr[0], -fArr[1], 0.0f);
                    ipm.b.m(a2);
                    a2.Q(ipm.c);
                    CloseableKt.closeFinally(a2, th);
                    a2 = g38.a.a();
                    try {
                        g382.Q(a2);
                        a2.a1(layoutManager.x().b(), layoutManager.x().a(), 1.0f);
                        float[] fArr2 = zri.g.f8797a;
                        a2.F2(-fArr2[0], -fArr2[1], 0.0f);
                        ipm.e.m(a2);
                        a2.Q(ipm.f);
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            g38 g383 = ipm.d;
            g383.s();
            float[] fArr3 = zri.f.f8797a;
            g383.a1(fArr3[0], fArr3[1], fArr3[2]);
            SyncFenceCompat e = asi.e();
            if (e != null && e.getSignalTimeNanos() == Long.MAX_VALUE) {
                z = true;
            }
            if (z) {
                gj.a("waitRenderingBuffer");
                try {
                    SyncFenceCompat e2 = asi.e();
                    if (e2 != null) {
                        e2.awaitForever();
                    }
                } finally {
                    gj.c();
                }
            }
            SyncFenceCompat e3 = asi.e();
            if (e3 != null) {
                e3.close();
            }
            asi.m(th);
            cj.e("PresentationSystem", new csh(nrh2, zri, imageRenderingScope.y(aVar.b)));
        }
    }
}
