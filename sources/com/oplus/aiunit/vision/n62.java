package com.oplus.aiunit.vision;

import java.io.PrintWriter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BlockCacheService.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.cache.diskcache.BlockCacheService$dump$1", f = "BlockCacheService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class n62 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PrintWriter $writer;
    int label;
    final /* synthetic */ l62 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n62(PrintWriter printWriter, l62 l62, Continuation<? super n62> continuation) {
        super(2, continuation);
        this.$writer = printWriter;
        this.this$0 = l62;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new n62(this.$writer, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$writer.checkError()) {
                return Unit.INSTANCE;
            }
            this.$writer.println("--------------------cacheInfo--------------------");
            this.this$0.h().dump(this.$writer);
            this.$writer.println("");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((n62) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
