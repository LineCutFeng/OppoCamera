package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BrightenPreviewTransitionCompatLHDR.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.transition.BrightenPreviewTransitionCompatLHDR$sessionOpenWhenExitTransitionStart$1$1$1", f = "BrightenPreviewTransitionCompatLHDR.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class se2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ EdrFlags $edrFlags;
    int label;
    final /* synthetic */ je2 this$0;

    /* compiled from: BrightenPreviewTransitionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ EdrFlags $edrFlags;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EdrFlags edrFlags) {
            super(0);
            this.$edrFlags = edrFlags;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<sessionOpenWhenExitTransitionStart> end edrFlags=" + this.$edrFlags;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public se2(je2 je2, EdrFlags edrFlags, Continuation<? super se2> continuation) {
        super(2, continuation);
        this.this$0 = je2;
        this.$edrFlags = edrFlags;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new se2(this.this$0, this.$edrFlags, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            IBrightenSession iBrightenSession = this.this$0.h;
            if (iBrightenSession != null) {
                iBrightenSession.K2(this.$edrFlags);
                Boxing.boxBoolean(true);
            }
            kg8.c("BrightenPreviewTransitionCompatLHDR", 3, new a(this.$edrFlags));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((se2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
