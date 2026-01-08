package com.oplus.dmp.sdk.aiask;

import com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: DmpCheckStateResponseCallback.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback$SycnCpDmpCheckState", f = "DmpCheckStateResponseCallback.kt", i = {}, l = {48}, m = "getCheckState", n = {}, s = {})
/* loaded from: classes5.dex */
public final class DmpCheckStateResponseCallback$SycnCpDmpCheckState$getCheckState$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DmpCheckStateResponseCallback.SycnCpDmpCheckState this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DmpCheckStateResponseCallback$SycnCpDmpCheckState$getCheckState$1(DmpCheckStateResponseCallback.SycnCpDmpCheckState sycnCpDmpCheckState, Continuation<? super DmpCheckStateResponseCallback$SycnCpDmpCheckState$getCheckState$1> continuation) {
        super(continuation);
        this.this$0 = sycnCpDmpCheckState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getCheckState(this);
    }
}
