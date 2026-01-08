package com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy;

import com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ScrollablePresentationTransformStrategy.kt */
/* loaded from: classes8.dex */
public final class i extends Lambda implements Function1<a.c, Unit> {
    public static final i INSTANCE = new i();

    public i() {
        super(1);
    }

    public final void invoke(a.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "it");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }
}
