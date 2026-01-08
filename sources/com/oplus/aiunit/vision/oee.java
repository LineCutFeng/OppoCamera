package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.provider.GalleryProvider;
import com.oplus.gallery.photoeditor.editingvvm.operating.f;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OperatingVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.OperatingVM$confirm$1", f = "OperatingVM.kt", i = {}, l = {GalleryProvider.VERSION_1324}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class oee extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Boolean, Unit> $handleConfirm;
    Object L$0;
    int label;
    final /* synthetic */ f this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oee(Function1<? super Boolean, Unit> function1, f fVar, Continuation<? super oee> continuation) {
        super(2, continuation);
        this.$handleConfirm = function1;
        this.this$0 = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new oee(this.$handleConfirm, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function1<Boolean, Unit> function1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function1<Boolean, Unit> function12 = this.$handleConfirm;
            f fVar = this.this$0;
            this.L$0 = function12;
            this.label = 1;
            Object o = f.o(fVar, this);
            if (o == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = o;
            function1 = function12;
        } else if (i == 1) {
            function1 = (Function1) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        function1.invoke(obj);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((oee) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
