package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: IExport.kt */
/* loaded from: classes10.dex */
public final class oj7 extends Lambda implements Function1<Integer, Unit> {
    public static final oj7 INSTANCE = new oj7();

    public oj7() {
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
