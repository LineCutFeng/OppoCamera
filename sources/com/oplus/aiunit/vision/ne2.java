package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: BrightenPreviewTransitionCompatLHDR.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.transition.BrightenPreviewTransitionCompatLHDR$initEdrParametersWhenEnterTransitionStart$3", f = "BrightenPreviewTransitionCompatLHDR.kt", i = {}, l = {402, 403}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class ne2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ IBrightenSession $session;
    int label;
    final /* synthetic */ je2 this$0;

    /* compiled from: BrightenPreviewTransitionCompatLHDR.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.transition.BrightenPreviewTransitionCompatLHDR$initEdrParametersWhenEnterTransitionStart$3$1", f = "BrightenPreviewTransitionCompatLHDR.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ EdrFlags $edrFlags;
        final /* synthetic */ IBrightenSession $session;
        int label;
        final /* synthetic */ je2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(IBrightenSession iBrightenSession, EdrFlags edrFlags, je2 je2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$session = iBrightenSession;
            this.$edrFlags = edrFlags;
            this.this$0 = je2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$session, this.$edrFlags, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$session.K2(this.$edrFlags);
                this.this$0.d().b();
                IBrightenSession.a.a(this.$session, this.this$0.d(), null, 6);
                this.this$0.h = this.$session;
                kg8.b("BrightenPreviewTransitionCompatLHDR", 3, "initEdrParametersWhenEnterTransitionStart end");
                if (this.this$0.b.S().C.getValue() == PhotoPageManagementViewModel.PageTransitionState.PRESENTED) {
                    kg8.w("BrightenPreviewTransitionCompatLHDR", 3, "initEdrParametersWhenEnterTransitionStart and transition finished.");
                    this.this$0.h();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ne2(je2 je2, qlc qlc, IBrightenSession iBrightenSession, Continuation<? super ne2> continuation) {
        super(2, continuation);
        this.this$0 = je2;
        this.$mediaItem = qlc;
        this.$session = iBrightenSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ne2(this.this$0, this.$mediaItem, this.$session, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.d("BrightenPreviewTransitionCompatLHDR.initEdrParametersWhenEnterTransitionStart");
            je2 je2 = this.this$0;
            qlc qlc = this.$mediaItem;
            this.label = 1;
            je2.getClass();
            obj = BuildersKt.withContext(Dispatchers.getIO(), new le2(qlc, je2, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            qi8.g();
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        MainCoroutineDispatcher immediate = tfj.i(Dispatchers.INSTANCE).getImmediate();
        a aVar = new a(this.$session, (EdrFlags) obj, this.this$0, null);
        this.label = 2;
        if (BuildersKt.withContext(immediate, aVar, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        qi8.g();
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ne2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
