package com.oplus.aiunit.vision;

import com.oplus.aiunit.breakframe.request.BreakFrameRequest;
import com.oplus.gallery.collagepage.viewmodel.popout.SourceType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PopoutFetcher.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.popout.PopoutFetcher$fetch$2$1", f = "PopoutFetcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class zhh extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ dih<Object> $it;
    final /* synthetic */ BreakFrameRequest $request;
    int label;
    final /* synthetic */ cih this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zhh(cih cih, BreakFrameRequest breakFrameRequest, dih<Object> dih, Continuation<? super zhh> continuation) {
        super(2, continuation);
        this.this$0 = cih;
        this.$request = breakFrameRequest;
        this.$it = dih;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new zhh(this.this$0, this.$request, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            cih cih = this.this$0;
            BreakFrameRequest breakFrameRequest = this.$request;
            dih<Object> dih = this.$it;
            cih.getClass();
            String srcType = breakFrameRequest.getSrcType();
            if (srcType == null) {
                srcType = SourceType.IMAGE.getValue();
            }
            Intrinsics.checkNotNull(srcType);
            cjh cjh = new cjh(srcType);
            String srcType2 = breakFrameRequest.getSrcType();
            if (srcType2 == null) {
                srcType2 = SourceType.IMAGE.getValue();
            }
            Intrinsics.checkNotNull(srcType2);
            zih zih = new zih(srcType2);
            bih bih = new bih(dih);
            Intrinsics.checkNotNullParameter(bih, "function");
            zih.d = bih;
            cih.c.createBreakFrame(breakFrameRequest, new aih(breakFrameRequest, dih, zih, cih, cjh));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((zhh) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
