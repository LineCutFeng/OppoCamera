package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: IntentFilter.kt */
/* loaded from: classes9.dex */
public final class g6b extends Lambda implements Function1<Integer, Unit> {
    public static final g6b INSTANCE = new g6b();

    public g6b() {
        super(1);
    }

    public final void invoke(int i) {
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
