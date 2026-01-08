package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: Query.kt */
/* loaded from: classes8.dex */
public final class n9i extends Lambda implements Function1<m9i, Unit> {
    public static final n9i INSTANCE = new n9i();

    public n9i() {
        super(1);
    }

    public final void invoke(m9i m9i) {
        Intrinsics.checkNotNullParameter(m9i, "it");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(m9i m9i) {
        invoke(m9i);
        return Unit.INSTANCE;
    }
}
