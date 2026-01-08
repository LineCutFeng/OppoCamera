package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlidingWindowManager.kt */
/* loaded from: classes8.dex */
public final class evk extends Lambda implements Function1<a, Unit> {
    public static final evk INSTANCE = new evk();

    public evk() {
        super(1);
    }

    public final void invoke(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        if (aVar.p) {
            aVar.p = false;
            aVar.G();
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }
}
