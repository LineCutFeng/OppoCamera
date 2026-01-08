package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ModelDownloadScanner.kt */
/* loaded from: classes9.dex */
public final class n2d extends Lambda implements Function1<Boolean, Unit> {
    public static final n2d INSTANCE = new n2d();

    public n2d() {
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
