package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: LayoutSystem.kt */
/* loaded from: classes8.dex */
public final class slb extends Lambda implements Function2<Boolean, Boolean, Unit> {
    final /* synthetic */ ra7 $entity;
    final /* synthetic */ olb this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public slb(olb olb, ra7 ra7) {
        super(2);
        this.this$0 = olb;
        this.$entity = ra7;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
        invoke(bool.booleanValue(), bool2.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, boolean z2) {
        if (z || z2) {
            olb olb = this.this$0;
            ra7 ra7 = this.$entity;
            olb.getClass();
            pt4 pt4 = (pt4) pz9.c(ra7, pt4.n);
            if (pt4 != null) {
                pt4.j = Float.NaN;
            }
        }
    }
}
