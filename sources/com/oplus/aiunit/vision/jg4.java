package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageSessionManager.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class jg4 extends FunctionReferenceImpl implements Function1<fg4, Unit> {
    public jg4(Object obj) {
        super(1, obj, hg4.class, "closeSession", "closeSession(Lcom/oplus/gallery/framework/abilities/collage/session/CollageSession;)V", 0);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(fg4 fg4) {
        invoke(fg4);
        return Unit.INSTANCE;
    }

    public final void invoke(fg4 fg4) {
        Intrinsics.checkNotNullParameter(fg4, "p0");
        ((hg4) this.receiver).e6(fg4);
    }
}
