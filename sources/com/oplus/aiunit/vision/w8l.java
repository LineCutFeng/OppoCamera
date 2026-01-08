package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: StdIdManager.kt */
/* loaded from: classes9.dex */
public final class w8l extends Lambda implements Function1<Function0<? extends Unit>, Boolean> {
    public static final w8l INSTANCE = new w8l();

    public w8l() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Function0<? extends Unit> function0) {
        return invoke((Function0<Unit>) function0);
    }

    public final Boolean invoke(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "it");
        function0.invoke();
        return Boolean.TRUE;
    }
}
