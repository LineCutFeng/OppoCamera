package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExportReply.kt */
/* loaded from: classes8.dex */
public final class hz3 extends Lambda implements Function1<zi7, Unit> {
    public static final hz3 INSTANCE = new hz3();

    public hz3() {
        super(1);
    }

    public final void invoke(zi7 zi7) {
        Intrinsics.checkNotNullParameter(zi7, "it");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(zi7 zi7) {
        invoke(zi7);
        return Unit.INSTANCE;
    }
}
