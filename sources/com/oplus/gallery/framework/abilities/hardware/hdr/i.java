package com.oplus.gallery.framework.abilities.hardware.hdr;

import com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: MultiBrightenAreaStateMachine.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine$PhotoState", f = "MultiBrightenAreaStateMachine.kt", i = {0, 0}, l = {455}, m = "assignIndexForSessions", n = {"scene", "session"}, s = {"L$0", "L$3"})
/* loaded from: classes9.dex */
public final class i extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MultiBrightenAreaStateMachine.d this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i(MultiBrightenAreaStateMachine.d dVar, Continuation<? super i> continuation) {
        super(continuation);
        this.this$0 = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return MultiBrightenAreaStateMachine.d.e(this.this$0, null, this);
    }
}
