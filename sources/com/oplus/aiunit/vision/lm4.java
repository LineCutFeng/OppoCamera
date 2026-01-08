package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hm4;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CommonModelLoadingTemplate.kt */
/* loaded from: classes9.dex */
public final class lm4 extends Lambda implements Function1<hm4.a, Unit> {
    public static final lm4 INSTANCE = new lm4();

    public lm4() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(hm4.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(hm4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        aVar.a();
    }
}
