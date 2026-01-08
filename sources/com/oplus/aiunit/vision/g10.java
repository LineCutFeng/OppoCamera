package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AiFilterHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.aifilter.common.AiFilterHelper$clearOldVersion$1", f = "AiFilterHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class g10 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $currentPath;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g10(String str, Continuation<? super g10> continuation) {
        super(2, continuation);
        this.$currentPath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new g10(this.$currentPath, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            t30 t30 = f10.b;
            String f = t30.f().f();
            String f2 = t30.j().f();
            if (Intrinsics.areEqual(this.$currentPath, f)) {
                pv7.p(f2);
            } else {
                pv7.p(f);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((g10) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
