package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PageNavigatorImpl.kt */
/* loaded from: classes9.dex */
public final class xpe extends Lambda implements Function1<Boolean, Unit> {
    public static final xpe INSTANCE = new xpe();

    public xpe() {
        super(1);
    }

    public final void invoke(boolean z) {
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
