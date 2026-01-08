package com.oplus.gallery.photo_page.viewmodel.liftandshift;

import android.graphics.PointF;
import android.util.Size;
import com.oplus.aiunit.vision.isb;
import com.oplus.aiunit.vision.nsb;
import com.oplus.aiunit.vision.opb;
import com.oplus.aiunit.vision.qlc;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoLnSViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.PhotoLnSViewModel$notifyLnsFocusSlot$1", f = "PhotoLnSViewModel.kt", i = {0}, l = {453}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes8.dex */
public final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ nsb $slotPoseRetriever;
    final /* synthetic */ PointF $touchPosition;
    final /* synthetic */ isb $viewFrameExtractor;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function4<Size, Size, Long, opb, Unit> {
        final /* synthetic */ nsb $slotPoseRetriever;
        final /* synthetic */ PointF $touchPosition;
        final /* synthetic */ b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(b bVar, PointF pointF, nsb nsb) {
            super(4);
            this.this$0 = bVar;
            this.$touchPosition = pointF;
            this.$slotPoseRetriever = nsb;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Size size, Size size2, Long l, opb opb) {
            invoke(size, size2, l.longValue(), opb);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0088, code lost:
            if (r2.isCancelled() == true) goto L_0x008c;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(android.util.Size r15, android.util.Size r16, long r17, com.oplus.aiunit.vision.opb r19) {
            /*
                r14 = this;
                r0 = r14
                java.lang.String r1 = "originBitmapSize"
                r2 = r15
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r1)
                java.lang.String r1 = "baseResCacheSize"
                r3 = r16
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
                java.lang.String r1 = "lnSDetectResult"
                r10 = r19
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
                com.oplus.gallery.photo_page.viewmodel.liftandshift.b r1 = r0.this$0
                android.graphics.PointF r4 = r0.$touchPosition
                com.oplus.aiunit.vision.nsb r0 = r0.$slotPoseRetriever
                com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r5 = r1.c
                com.oplus.gallery.photo_page.viewmodel.dataloading.j r5 = r5.H()
                com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r5 = com.oplus.aiunit.vision.e7j.f(r5)
                r11 = 3
                java.lang.String r12 = "PhotoLnSViewModel"
                if (r5 == 0) goto L_0x00c4
                java.lang.String r6 = r5.c
                if (r6 != 0) goto L_0x0031
                goto L_0x00c4
            L_0x0031:
                int r5 = r0.h
                float r5 = (float) r5
                int r7 = r15.getWidth()
                float r7 = (float) r7
                float r5 = r5 / r7
                float r7 = r0.e
                float r7 = r7 * r5
                r0.e = r7
                float r7 = r0.f
                float r7 = r7 * r5
                r0.f = r7
                android.graphics.Matrix r5 = r0.a()
                android.graphics.RectF r7 = new android.graphics.RectF
                int r8 = r15.getWidth()
                float r8 = (float) r8
                int r9 = r15.getHeight()
                float r9 = (float) r9
                r13 = 0
                r7.<init>(r13, r13, r8, r9)
                android.graphics.RectF r8 = new android.graphics.RectF
                r8.<init>()
                r5.mapRect(r8, r7)
                android.graphics.Rect r8 = com.oplus.aiunit.vision.tue.a(r8)
                int r2 = r15.getWidth()
                float r2 = (float) r2
                int r5 = r16.getWidth()
                float r5 = (float) r5
                float r2 = r2 / r5
                float r5 = r0.e
                float r5 = r5 * r2
                r0.e = r5
                float r5 = r0.f
                float r5 = r5 * r2
                r0.f = r5
                boolean r2 = kotlinx.coroutines.CoroutineScopeKt.isActive(r1)
                if (r2 == 0) goto L_0x00be
                kotlinx.coroutines.Job r2 = r1.f
                if (r2 == 0) goto L_0x008b
                boolean r2 = r2.isCancelled()
                r5 = 1
                if (r2 != r5) goto L_0x008b
                goto L_0x008c
            L_0x008b:
                r5 = 0
            L_0x008c:
                if (r5 == 0) goto L_0x008f
                goto L_0x00be
            L_0x008f:
                com.oplus.aiunit.vision.osb r9 = com.oplus.gallery.photo_page.viewmodel.liftandshift.b.x(r8, r4)
                if (r9 == 0) goto L_0x00b5
                androidx.lifecycle.MutableLiveData<com.oplus.aiunit.vision.yrb> r1 = r1.m
                com.oplus.aiunit.vision.yrb r13 = new com.oplus.aiunit.vision.yrb
                int r2 = r16.getWidth()
                int r3 = r16.getHeight()
                int r5 = r3 * r2
                android.graphics.Matrix r7 = r0.a()
                r2 = r13
                r3 = r17
                r10 = r19
                r2.<init>(r3, r5, r6, r7, r8, r9, r10)
                r1.postValue(r13)
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                goto L_0x00b6
            L_0x00b5:
                r0 = 0
            L_0x00b6:
                if (r0 != 0) goto L_0x00c9
                com.oplus.aiunit.vision.u1g r0 = com.oplus.aiunit.vision.u1g.INSTANCE
                com.oplus.aiunit.vision.kg8.H(r12, r11, r0)
                goto L_0x00c9
            L_0x00be:
                com.oplus.aiunit.vision.t1g r0 = com.oplus.aiunit.vision.t1g.INSTANCE
                com.oplus.aiunit.vision.kg8.c(r12, r11, r0)
                goto L_0x00c9
            L_0x00c4:
                com.oplus.aiunit.vision.v1g r0 = com.oplus.aiunit.vision.v1g.INSTANCE
                com.oplus.aiunit.vision.kg8.H(r12, r11, r0)
            L_0x00c9:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.liftandshift.f.a.invoke(android.util.Size, android.util.Size, long, com.oplus.aiunit.vision.opb):void");
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Pair<? extends qlc, ? extends isb>> {
        final /* synthetic */ qlc $it;
        final /* synthetic */ isb $viewFrameExtractor;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(qlc qlc, isb isb) {
            super(0);
            this.$it = qlc;
            this.$viewFrameExtractor = isb;
        }

        /* Return type fixed from 'kotlin.Pair<com.oplus.aiunit.vision.qlc, com.oplus.aiunit.vision.isb>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Pair<? extends qlc, ? extends isb> invoke() {
            return new Pair<>(this.$it, this.$viewFrameExtractor);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(qlc qlc, b bVar, isb isb, PointF pointF, nsb nsb, Continuation<? super f> continuation) {
        super(2, continuation);
        this.$mediaItem = qlc;
        this.this$0 = bVar;
        this.$viewFrameExtractor = isb;
        this.$touchPosition = pointF;
        this.$slotPoseRetriever = nsb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        f fVar = new f(this.$mediaItem, this.this$0, this.$viewFrameExtractor, this.$touchPosition, this.$slotPoseRetriever, continuation);
        fVar.L$0 = obj;
        return fVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0057, code lost:
        if (((com.oplus.aiunit.vision.opb) r15) == null) goto L_0x0059;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r14.label
            r2 = 1
            if (r1 == 0) goto L_0x001b
            if (r1 != r2) goto L_0x0013
            java.lang.Object r14 = r14.L$0
            kotlinx.coroutines.CoroutineScope r14 = (kotlinx.coroutines.CoroutineScope) r14
            kotlin.ResultKt.throwOnFailure(r15)
            goto L_0x0055
        L_0x0013:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L_0x001b:
            kotlin.ResultKt.throwOnFailure(r15)
            java.lang.Object r15 = r14.L$0
            kotlinx.coroutines.CoroutineScope r15 = (kotlinx.coroutines.CoroutineScope) r15
            com.oplus.aiunit.vision.qlc r1 = r14.$mediaItem
            com.oplus.aiunit.vision.qlc r1 = com.oplus.aiunit.vision.vlc.B(r1)
            if (r1 == 0) goto L_0x0059
            com.oplus.gallery.photo_page.viewmodel.liftandshift.b r3 = r14.this$0
            com.oplus.aiunit.vision.isb r4 = r14.$viewFrameExtractor
            android.graphics.PointF r5 = r14.$touchPosition
            com.oplus.aiunit.vision.nsb r6 = r14.$slotPoseRetriever
            com.oplus.gallery.photo_page.viewmodel.liftandshift.f$b r9 = new com.oplus.gallery.photo_page.viewmodel.liftandshift.f$b
            r9.<init>(r1, r4)
            kotlin.Lazy r1 = r3.A
            java.lang.Object r1 = r1.getValue()
            r7 = r1
            com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator r7 = (com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator) r7
            com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator$LnSActuatorType r8 = com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator.LnSActuatorType.RENDER
            r10 = 0
            com.oplus.gallery.photo_page.viewmodel.liftandshift.f$a r11 = new com.oplus.gallery.photo_page.viewmodel.liftandshift.f$a
            r11.<init>(r3, r5, r6)
            r13 = 4
            r14.L$0 = r15
            r14.label = r2
            r12 = r14
            java.lang.Object r15 = com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator.c(r7, r8, r9, r10, r11, r12, r13)
            if (r15 != r0) goto L_0x0055
            return r0
        L_0x0055:
            com.oplus.aiunit.vision.opb r15 = (com.oplus.aiunit.vision.opb) r15
            if (r15 != 0) goto L_0x0063
        L_0x0059:
            java.lang.String r14 = "[notifyLnsFocusSlot] origin mediaItem is null!"
            java.lang.String r15 = "PhotoLnSViewModel"
            r0 = 3
            com.oplus.aiunit.vision.kg8.G(r0, r15, r14)
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
        L_0x0063:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.liftandshift.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
