package com.oplus.aiunit.vision;

import com.oplus.gallery.photopager.PhotoPager;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PresentationContentView.kt */
@DebugMetadata(c = "com.oplus.gallery.cast_page.ui.PresentationContentView$updateSlotSelection$3", f = "PresentationContentView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class noh extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $slot;
    int label;
    final /* synthetic */ ynh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public noh(int i, ynh ynh, Continuation<? super noh> continuation) {
        super(2, continuation);
        this.$slot = i;
        this.this$0 = ynh;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new noh(this.$slot, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            d3c.a(kj1.b(obj, "updateSlotSelection slot="), this.$slot, "PresentationContentView", null);
            PhotoPager photoPager = this.this$0.f;
            if (photoPager != null) {
                photoPager.o(this.$slot, false);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((noh) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
