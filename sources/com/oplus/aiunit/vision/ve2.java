package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: BrightenPreviewTransitionCompatLHDR.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.transition.BrightenPreviewTransitionCompatLHDR$updateHdrContent$1$1", f = "BrightenPreviewTransitionCompatLHDR.kt", i = {0}, l = {634, 642}, m = "invokeSuspend", n = {"isSuccess"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class ve2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ rba $hdrContent;
    final /* synthetic */ IBrightenSession $session;
    Object L$0;
    int label;
    final /* synthetic */ je2 this$0;

    /* compiled from: BrightenPreviewTransitionCompatLHDR.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.transition.BrightenPreviewTransitionCompatLHDR$updateHdrContent$1$1$1", f = "BrightenPreviewTransitionCompatLHDR.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.BooleanRef $isSuccess;
        final /* synthetic */ IBrightenSession $session;
        final /* synthetic */ Bitmap $sharedBitmap;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.BooleanRef booleanRef, IBrightenSession iBrightenSession, Bitmap bitmap, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$isSuccess = booleanRef;
            this.$session = iBrightenSession;
            this.$sharedBitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$isSuccess, this.$session, this.$sharedBitmap, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$isSuccess.element = IBrightenSession.a.b(this.$session, this.$sharedBitmap, null, 5);
                if (this.$isSuccess.element) {
                    return Unit.INSTANCE;
                }
                kg8.l("BrightenPreviewTransitionCompatLHDR", 3, "<updateHdrContent> Enter Session set grayImage failed.", null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BrightenPreviewTransitionCompatLHDR.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.transition.BrightenPreviewTransitionCompatLHDR$updateHdrContent$1$1$2", f = "BrightenPreviewTransitionCompatLHDR.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ rba $hdrContent;
        final /* synthetic */ Ref.BooleanRef $isSuccess;
        final /* synthetic */ IBrightenSession $session;
        int label;
        final /* synthetic */ je2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.BooleanRef booleanRef, IBrightenSession iBrightenSession, rba rba, je2 je2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$isSuccess = booleanRef;
            this.$session = iBrightenSession;
            this.$hdrContent = rba;
            this.this$0 = je2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$isSuccess, this.$session, this.$hdrContent, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.$isSuccess.element || IBrightenSession.a.c(this.$session, this.$hdrContent.getMetadata(), null, 5)) {
                    this.this$0.e().c(this.this$0.k);
                    kg8.b("BrightenPreviewTransitionCompatLHDR", 3, "<updateHdrContent> end");
                    return Unit.INSTANCE;
                }
                kg8.l("BrightenPreviewTransitionCompatLHDR", 3, "<updateHdrContent> Enter Session Set metaData failed.", null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ve2(IBrightenSession iBrightenSession, rba rba, je2 je2, Continuation<? super ve2> continuation) {
        super(2, continuation);
        this.$session = iBrightenSession;
        this.$hdrContent = rba;
        this.this$0 = je2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ve2(this.$session, this.$hdrContent, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.BooleanRef booleanRef;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.$session.a5(this.$hdrContent.getMetadata())) {
                kg8.l("BrightenPreviewTransitionCompatLHDR", 3, "<updateHdrContent> Do not display local hdr effect picture!", null);
                return Unit.INSTANCE;
            }
            Bitmap asShared = this.$hdrContent.f().asShared();
            Intrinsics.checkNotNullExpressionValue(asShared, "asShared(...)");
            booleanRef = new Ref.BooleanRef();
            MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
            a aVar = new a(booleanRef, this.$session, asShared, null);
            this.L$0 = booleanRef;
            this.label = 1;
            if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            booleanRef = (Ref.BooleanRef) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        MainCoroutineDispatcher i3 = tfj.i(Dispatchers.INSTANCE);
        b bVar = new b(booleanRef, this.$session, this.$hdrContent, this.this$0, null);
        this.L$0 = null;
        this.label = 2;
        if (BuildersKt.withContext(i3, bVar, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ve2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
