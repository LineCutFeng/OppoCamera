package com.oplus.dmp.sdk.aiask;

import com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: DmpCheckStateResponseCallback.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback$SyncDmpCheckState", f = "DmpCheckStateResponseCallback.kt", i = {}, l = {76}, m = "getCheckState", n = {}, s = {})
/* loaded from: classes5.dex */
public final class DmpCheckStateResponseCallback$SyncDmpCheckState$getCheckState$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DmpCheckStateResponseCallback.SyncDmpCheckState this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DmpCheckStateResponseCallback$SyncDmpCheckState$getCheckState$1(DmpCheckStateResponseCallback.SyncDmpCheckState syncDmpCheckState, Continuation<? super DmpCheckStateResponseCallback$SyncDmpCheckState$getCheckState$1> continuation) {
        super(continuation);
        this.this$0 = syncDmpCheckState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getCheckState(this);
    }
}
