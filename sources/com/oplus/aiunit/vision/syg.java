package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.supertext.PhotoSuperTextSection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoSuperTextSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.supertext.PhotoSuperTextSection$refreshSelectionState$1", f = "PhotoSuperTextSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class syg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PhotoSuperTextSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public syg(PhotoSuperTextSection photoSuperTextSection, Continuation<? super syg> continuation) {
        super(2, continuation);
        this.this$0 = photoSuperTextSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new syg(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            PhotoPagerSection b0 = this.this$0.b0();
            if (b0 != null) {
                b0.D0(this.this$0.h);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((syg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
