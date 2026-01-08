package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.g38;
import com.oplus.aiunit.vision.q38;
import java.util.LinkedList;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PresentationTransformPrebuild.kt */
@SourceDebugExtension({"SMAP\nPresentationTransformPrebuild.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentationTransformPrebuild.kt\ncom/oplus/gallery/cobox/systems/rendering/PresentationTransformPrebuild\n+ 2 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n41#2,3:127\n45#2:131\n1#3:130\n*S KotlinDebug\n*F\n+ 1 PresentationTransformPrebuild.kt\ncom/oplus/gallery/cobox/systems/rendering/PresentationTransformPrebuild\n*L\n81#1:127,3\n81#1:131\n*E\n"})
/* loaded from: classes8.dex */
public final class fsh {

    /* renamed from: a  reason: collision with root package name */
    public final nph f4267a;
    public tii b = new tii();

    public fsh(nph nph) {
        Intrinsics.checkNotNullParameter(nph, "presentationManager");
        this.f4267a = nph;
    }

    /* JADX INFO: finally extract failed */
    public final boolean a(zri zri, boolean z) {
        Intrinsics.checkNotNullParameter(zri, "renderTarget");
        nph nph = this.f4267a;
        nph.i0(z);
        s34 b = nph.b();
        asi asi = zri.i;
        if (asi == null) {
            return false;
        }
        tii O = nph.O();
        Intrinsics.checkNotNullParameter(O, "<set-?>");
        zri.g = O;
        b.f(O);
        b.g(new k38(zri.g.m2(), zri.g.L1()));
        b.h(new k38((float) asi.getWidth(), (float) asi.getHeight()));
        boolean b2 = b.b(false);
        gj.a("calculateVisibleArea");
        try {
            s34 b3 = nph.b();
            g38 g38 = b3.c;
            LinkedList linkedList = g38.g;
            g38 Q = g38.Q(g38.a.a());
            tii c = b3.c();
            LinkedList linkedList2 = q38.c;
            q38 d = q38.a.d(0.0f, 0.0f, 4);
            float[] fArr = d.f8797a;
            g38.t0(Q, d);
            q38 d2 = q38.a.d(c.m2(), 0.0f, 4);
            float[] fArr2 = d2.f8797a;
            g38.t0(Q, d2);
            q38 d3 = q38.a.d(0.0f, c.L1(), 4);
            float[] fArr3 = d3.f8797a;
            g38.t0(Q, d3);
            q38 d4 = q38.a.d(c.m2(), c.L1(), 4);
            float[] fArr4 = d4.f8797a;
            g38.t0(Q, d4);
            g38.a.b(Q);
            float minOf = ComparisonsKt.minOf(fArr[0], fArr2[0], fArr3[0], fArr4[0]);
            float minOf2 = ComparisonsKt.minOf(fArr[1], fArr2[1], fArr3[1], fArr4[1]);
            float maxOf = ComparisonsKt.maxOf(fArr[0], fArr2[0], fArr3[0], fArr4[0]);
            float maxOf2 = ComparisonsKt.maxOf(fArr[1], fArr2[1], fArr3[1], fArr4[1]);
            q38.a.e(d);
            q38.a.e(d2);
            q38.a.e(d3);
            q38.a.e(d4);
            tii tii = new tii();
            tii.O3(Math.max(0.0f, minOf) * b3.e().b());
            tii.L4(Math.max(0.0f, minOf2) * b3.e().a());
            tii.V3(Math.min(1.0f, maxOf) * b3.e().b());
            tii.M3(Math.min(1.0f, maxOf2) * b3.e().a());
            cj.f("PresentationTransformPrebuild", new esh(tii));
            gj.c();
            this.b = tii;
            return b2;
        } catch (Throwable th) {
            gj.c();
            throw th;
        }
    }
}
