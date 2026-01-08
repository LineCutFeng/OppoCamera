package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.aiunit.vision.f47;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EliminateVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateVM$EliminateVMImpl$postRequestEliminate$2", f = "EliminateVM.kt", i = {}, l = {735}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class e57 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isEliminateAllPasserby;
    final /* synthetic */ u17 $path;
    int label;
    final /* synthetic */ f47 this$0;
    final /* synthetic */ f47.d this$1;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e57(f47 f47, f47.d dVar, u17 u17, boolean z, Continuation<? super e57> continuation) {
        super(2, continuation);
        this.this$0 = f47;
        this.this$1 = dVar;
        this.$path = u17;
        this.$isEliminateAllPasserby = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e57(this.this$0, this.this$1, this.$path, this.$isEliminateAllPasserby, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Size o = f47.o(this.this$0);
            f47.d dVar = this.this$1;
            u17 u17 = this.$path;
            int width = o.getWidth();
            int height = o.getHeight();
            boolean z = this.$isEliminateAllPasserby;
            this.label = 1;
            if (dVar.p(u17, width, height, z, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((e57) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
