package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: LoadingDialogExt.kt */
/* loaded from: classes10.dex */
public final class ntb extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ mtb $dialog;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ntb(mtb mtb) {
        super(1);
        this.$dialog = mtb;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke(th);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        this.$dialog.b();
    }
}
