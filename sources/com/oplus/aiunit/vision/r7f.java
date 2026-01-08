package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.photo_page.ui.section.brighten.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoBrightenPreviewRelay.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenPreviewRelay$initBrightenParams$2$1$2", f = "PhotoBrightenPreviewRelay.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class r7f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r7f(a aVar, Continuation<? super r7f> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new r7f(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            IBrightenSession iBrightenSession = this.this$0.g;
            if (iBrightenSession != null) {
                iBrightenSession.K2(EdrFlags.ENABLE_HDR_IMAGE_ANIMATED);
                Boxing.boxBoolean(true);
            }
            a.b(this.this$0);
            this.this$0.e();
            a aVar = this.this$0;
            aVar.h = true;
            a.a(aVar);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((r7f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
