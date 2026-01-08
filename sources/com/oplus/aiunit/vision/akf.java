package com.oplus.aiunit.vision;

import android.graphics.drawable.ColorDrawable;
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

/* compiled from: PhotoContentLoadingViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.contentloading.PhotoContentLoadingViewModel$preLoadResourcesAsync$1", f = "PhotoContentLoadingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class akf extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ tjf this$0;

    /* compiled from: PhotoContentLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ tjf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(tjf tjf) {
            super(0);
            this.this$0 = tjf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            tjf tjf = this.this$0;
            ColorDrawable colorDrawable = tjf.u;
            tjf.i();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public akf(tjf tjf, Continuation<? super akf> continuation) {
        super(2, continuation);
        this.this$0 = tjf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new akf(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.b("PhotoContentLoadingViewModel.preLoadResourcesAsync", new a(this.this$0));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((akf) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
