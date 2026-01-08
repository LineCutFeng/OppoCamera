package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ReleaseCShotHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.cshot.ExportCShotTask$copySelectFiles$3$1$3", f = "ReleaseCShotHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class oh7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ cq1 $imageInfo;
    final /* synthetic */ long $parseID;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oh7(long j, cq1 cq1, Continuation<? super oh7> continuation) {
        super(2, continuation);
        this.$parseID = j;
        this.$imageInfo = cq1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new oh7(this.$parseID, this.$imageInfo, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            long j = this.$parseID;
            long j2 = this.$imageInfo.b;
            uci uci = uci.f10755a;
            qi8.b("notifyQuickCopied", new idi(j, j2));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((oh7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
