package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: EditorGroupPhotoUIController.kt */
/* loaded from: classes10.dex */
public final /* synthetic */ class gj6 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public gj6(Object obj) {
        super(1, obj, bj6.class, "notifyOptimizationCanOperate", "notifyOptimizationCanOperate(Z)V", 0);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        bj6.D0((bj6) this.receiver, z);
    }
}
