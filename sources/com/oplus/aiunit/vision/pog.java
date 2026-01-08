package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.PhotoExitExecutor;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoPagerSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection$laterExitFragment$1", f = "PhotoPagerSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class pog extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PhotoPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pog(PhotoPagerSection photoPagerSection, Continuation<? super pog> continuation) {
        super(2, continuation);
        this.this$0 = photoPagerSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new pog(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.d("PhotoPagerSection.laterExitFragment");
            PhotoPagerSection photoPagerSection = this.this$0;
            int i = photoPagerSection.P;
            cla<PageArch, PageViewModel> cla = photoPagerSection.f13946a;
            if (i == 1) {
                ((PhotoFragment) cla.w1()).N2();
            } else if (i == 2) {
                PhotoExitExecutor.b((PhotoExitExecutor) ((PhotoFragment) cla.w1()).j0.getValue());
            }
            PhotoPagerSection photoPagerSection2 = this.this$0;
            photoPagerSection2.P = 0;
            photoPagerSection2.R = null;
            qi8.g();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((pog) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
