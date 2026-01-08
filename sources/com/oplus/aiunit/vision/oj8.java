package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.aca;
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

/* compiled from: GalleryLifecycleListener.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.bridge.GalleryLifecycleListener$notifyExitingGallery$1", f = "GalleryLifecycleListener.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class oj8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ mj8 this$0;

    /* compiled from: GalleryLifecycleListener.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ mj8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(mj8 mj8) {
            super(0);
            this.this$0 = mj8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            aca.a J0;
            if (this.this$0.c) {
                aca aca = (aca) this.this$0.b.getValue();
                if (!(aca == null || (J0 = aca.J0()) == null)) {
                    J0.N6(this.this$0.f7202a);
                }
                this.this$0.c = false;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oj8(mj8 mj8, Continuation<? super oj8> continuation) {
        super(2, continuation);
        this.this$0 = mj8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new oj8(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.b("GalleryLifecycleListener.notifyExitingGallery", new a(this.this$0));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((oj8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
