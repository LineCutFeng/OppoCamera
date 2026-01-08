package com.oplus.aiunit.vision;

import kotlin.UInt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EntityDepthTraversal.kt */
/* loaded from: classes8.dex */
public final /* synthetic */ class ya7 extends FunctionReferenceImpl implements Function1<ra7, Integer> {
    public static final ya7 INSTANCE = new ya7();

    public ya7() {
        super(1, Intrinsics.Kotlin.class, "queryOverlayDepth", "traverseEntitiesWithOverlay$queryOverlayDepth(Lcom/oplus/gallery/cobox/ecs/entity/Entity;)I", 0);
    }

    public final Integer invoke(ra7 ra7) {
        clb clb;
        Intrinsics.checkNotNullParameter(ra7, "p0");
        jcc jcc = (jcc) pz9.c(ra7, jcc.l);
        return Integer.valueOf((!(jcc != null && (jcc.g || jcc.h || jcc.i || jcc.j)) || (clb = (clb) pz9.c(ra7, clb.t)) == null) ? -1 : ((UInt) clb.k.a(clb.u[0])).m246unboximpl());
    }
}
