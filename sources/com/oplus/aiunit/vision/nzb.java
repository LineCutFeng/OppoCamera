package com.oplus.aiunit.vision;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: LogExt.kt */
@DebugMetadata(c = "com.oplus.tbluniformeditor.common.ext.LogExtKt", f = "LogExt.kt", i = {0, 0, 0}, l = {49}, m = "logCostSuspend", n = {TriggerEvent.NOTIFICATION_TAG, "method", "start"}, s = {"L$0", "L$1", "J$0"})
/* loaded from: classes12.dex */
public final class nzb<T> extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public nzb(Continuation<? super nzb> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ozb.b(null, null, null, this);
    }
}
