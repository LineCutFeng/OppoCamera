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

/* compiled from: AiFilterModelLoader.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.component.aifilter.AiFilterModelLoader$clearOldVersion$1", f = "AiFilterModelLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class u30 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $currentPath;
    int label;
    final /* synthetic */ v30 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u30(v30 v30, String str, Continuation<? super u30> continuation) {
        super(2, continuation);
        this.this$0 = v30;
        this.$currentPath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new u30(this.this$0, this.$currentPath, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String f = this.this$0.f.f().f();
            String f2 = this.this$0.f.j().f();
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
        return ((u30) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
