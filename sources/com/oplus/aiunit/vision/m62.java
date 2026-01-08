package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BlockCacheService.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.cache.diskcache.BlockCacheService$destroy$1", f = "BlockCacheService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class m62 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ l62 this$0;

    /* compiled from: BlockCacheService.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ l62 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(l62 l62) {
            super(0);
            this.this$0 = l62;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "destroy, type: " + this.this$0.i();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m62(l62 l62, Continuation<? super m62> continuation) {
        super(2, continuation);
        this.this$0 = l62;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new m62(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            kg8.z("BlockCacheService", null, new a(this.this$0));
            this.this$0.g.evictAll();
            l62 l62 = this.this$0;
            synchronized (l62.h) {
                l62.h.evictAll();
                l62.i.clear();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((m62) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
