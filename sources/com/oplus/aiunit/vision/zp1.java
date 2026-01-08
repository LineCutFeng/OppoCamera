package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseHdrTransform.kt */
@SourceDebugExtension({"SMAP\nBaseHdrTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseHdrTransform.kt\ncom/oplus/gallery/foundation/hdrtransform/impl/BaseHdrTransform\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n"})
/* loaded from: classes9.dex */
public abstract class zp1 implements wba {
    public final void c(rqm rqm, kt9 kt9) {
        Intrinsics.checkNotNullParameter(kt9, "<this>");
        Intrinsics.checkNotNullParameter(rqm, "transformParam");
        kt9.b = d();
        kt9.o = rqm.b;
        kt9.p = rqm.c;
        kt9.q = rqm.d;
        kt9.r = rqm.e;
        kt9.s = rqm.f;
        kt9.t = rqm.g;
        kt9.u = rqm.h;
        kt9.y = rqm.k;
        Float f = rqm.j;
        if (f != null) {
            kt9.w = f.floatValue();
        }
        Integer num = rqm.i;
        if (num != null) {
            kt9.v = num.intValue();
        }
        float[] fArr = rqm.l;
        if (fArr != null) {
            kt9.x = fArr;
        }
    }

    public abstract int d();

    public abstract int e();

    public final ht9 f(l1b l1b) {
        Intrinsics.checkNotNullParameter(l1b, "<this>");
        ht9 ht9 = new ht9();
        ht9.b = e();
        ht9.c = l1b.f6583a;
        ht9.d = l1b.b;
        ht9.e = 0;
        ht9.f = ((Number) l1b.d.getValue()).intValue();
        return ht9;
    }
}
