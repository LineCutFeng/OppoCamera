package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoPagerSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection$subscribeLiveDataFromViewModel$3", f = "PhotoPagerSection.kt", i = {}, l = {1585}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class bpg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PhotoPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bpg(PhotoPagerSection photoPagerSection, Continuation<? super bpg> continuation) {
        super(2, continuation);
        this.this$0 = photoPagerSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new bpg(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<jj5> mutableStateFlow = PhotoPagerSection.a0(this.this$0).H().f;
            vng vng = this.this$0.u;
            this.label = 1;
            if (u38.b(mutableStateFlow, vng, this) == coroutine_suspended) {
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
        return ((bpg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
