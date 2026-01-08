package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.cache.ICacheable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CacheRouter.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.editingability.cache.control.CacheRouter$putContent$2", f = "CacheRouter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class iv2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ICacheable $content;
    final /* synthetic */ String $key;
    int label;
    final /* synthetic */ mv2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iv2(mv2 mv2, String str, ICacheable iCacheable, Continuation<? super iv2> continuation) {
        super(2, continuation);
        this.this$0 = mv2;
        this.$key = str;
        this.$content = iCacheable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new iv2(this.this$0, this.$key, this.$content, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            mv2.a(this.this$0, this.$key, this.$content);
            this.$content.recycle();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((iv2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
