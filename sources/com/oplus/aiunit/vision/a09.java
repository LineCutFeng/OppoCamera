package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: GestureStateMachine.kt */
/* loaded from: classes10.dex */
public final class a09 extends Lambda implements Function2<Boolean, Boolean, Unit> {
    final /* synthetic */ sz8 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a09(sz8 sz8) {
        super(2);
        this.this$0 = sz8;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
        invoke(bool.booleanValue(), bool2.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, boolean z2) {
        sz8 sz8 = this.this$0;
        sz8.d.invoke(sz8);
    }
}
