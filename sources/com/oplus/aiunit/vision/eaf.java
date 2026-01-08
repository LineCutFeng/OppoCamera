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

/* compiled from: PhotoBrightenViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.brighten.PhotoBrightenViewModel$releaseHdrSdrManager$1", f = "PhotoBrightenViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class eaf extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ i9f this$0;

    /* compiled from: PhotoBrightenViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ i9f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(i9f i9f) {
            super(0);
            this.this$0 = i9f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            i9f i9f = this.this$0;
            xs9 xs9 = i9f.D;
            if (xs9 != null) {
                xs9.b(i9f.O);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eaf(i9f i9f, Continuation<? super eaf> continuation) {
        super(2, continuation);
        this.this$0 = i9f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new eaf(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.b("PhotoBrightenViewModel.unregisterBrightnessScaleListener", new a(this.this$0));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((eaf) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
