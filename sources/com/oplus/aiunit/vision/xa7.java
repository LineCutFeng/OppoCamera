package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EntityDepthTraversal.kt */
/* loaded from: classes8.dex */
public final /* synthetic */ class xa7 extends FunctionReferenceImpl implements Function1<ra7, Integer> {
    public xa7(Object obj) {
        super(1, obj, wa7.class, "queryEntityDepth", "queryEntityDepth(Lcom/oplus/gallery/cobox/ecs/entity/Entity;)I", 0);
    }

    public final Integer invoke(ra7 ra7) {
        Intrinsics.checkNotNullParameter(ra7, "p0");
        wa7 wa7 = (wa7) this.receiver;
        wa7.getClass();
        clb clb = (clb) pz9.c(ra7, clb.t);
        int i = 0;
        int i2 = clb != null ? clb.b : 0;
        if (i2 == 0) {
            while (true) {
                if (Intrinsics.areEqual(ra7.getParent(), "")) {
                    i2 = i;
                    break;
                }
                qa7 qa7 = wa7.d;
                if (qa7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("entityMgr");
                    qa7 = null;
                }
                ra7 = qa7.get(ra7.getParent());
                if (ra7 == null) {
                    i2 = -1;
                    break;
                }
                i++;
            }
        }
        return Integer.valueOf(i2);
    }
}
