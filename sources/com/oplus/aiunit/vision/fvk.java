package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlidingWindowManager.kt */
/* loaded from: classes8.dex */
public final class fvk extends Lambda implements Function1<a, Unit> {
    final /* synthetic */ boolean $isPositiveOrder;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fvk(boolean z) {
        super(1);
        this.$isPositiveOrder = z;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        aVar.m.setValue(aVar, a.A[0], Boolean.valueOf(this.$isPositiveOrder));
    }
}
