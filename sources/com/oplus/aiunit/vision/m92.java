package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.border.BorderSection;
import com.oplus.gallery.photoeditor.editingvvm.border.caption.CaptionTextView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BorderSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.border.BorderSection$removeCaptionTextView$1", f = "BorderSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class m92 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BorderSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m92(BorderSection borderSection, Continuation<? super m92> continuation) {
        super(2, continuation);
        this.this$0 = borderSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new m92(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            BorderSection borderSection = this.this$0;
            CaptionTextView captionTextView = borderSection.v;
            Intrinsics.checkNotNull(captionTextView);
            borderSection.u0(captionTextView);
            this.this$0.v = null;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((m92) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
