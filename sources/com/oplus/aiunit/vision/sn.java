package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.rn;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsLoadingTemplate.kt */
/* loaded from: classes9.dex */
public final class sn extends Lambda implements Function1<rn.a, Unit> {
    public static final sn INSTANCE = new sn();

    public sn() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(rn.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(rn.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        aVar.onCancel();
    }
}
