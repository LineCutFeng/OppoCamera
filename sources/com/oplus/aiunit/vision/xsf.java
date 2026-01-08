package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoFuncViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.funcRecommend.PhotoFuncViewModel$focusViewDataCollector$1$1", f = "PhotoFuncViewModel.kt", i = {}, l = {AIProtocol.PROTOCOL_VERSION_AIGC_EXP}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class xsf extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ c this$0;

    /* compiled from: PhotoFuncViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "focusViewDataObserver, observer focusViewData";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xsf(c cVar, Continuation<? super xsf> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new xsf(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x00a2 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 1
            if (r1 == 0) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            kotlin.ResultKt.throwOnFailure(r12)
            goto L_0x00a3
        L_0x0010:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x0018:
            kotlin.ResultKt.throwOnFailure(r12)
            com.oplus.aiunit.vision.xsf$a r12 = com.oplus.aiunit.vision.xsf.a.INSTANCE
            java.lang.String r1 = "PhotoFuncViewModel"
            r3 = 3
            com.oplus.aiunit.vision.kg8.c(r1, r3, r12)
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.c r12 = r11.this$0
            kotlinx.coroutines.Job r12 = r12.e
            r4 = 0
            if (r12 == 0) goto L_0x002d
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r12, r4, r2, r4)
        L_0x002d:
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.c r12 = r11.this$0
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r12 = r12.o
            r5 = 0
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            com.oplus.aiunit.vision.bd2.g(r12, r6)
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.c r12 = r11.this$0
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r12 = r12.c
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r12 = r12.H()
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r12 = com.oplus.aiunit.vision.e7j.f(r12)
            if (r12 != 0) goto L_0x004e
            java.lang.String r12 = "shouldShowLoadingTip, focusItemViewData is null"
            com.oplus.aiunit.vision.kg8.l(r1, r3, r12, r4)
            goto L_0x005c
        L_0x004e:
            long r6 = r12.b()
            r8 = 1024(0x400, double:5.06E-321)
            long r6 = r6 & r8
            r8 = 0
            int r12 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r12 == 0) goto L_0x005c
            r5 = r2
        L_0x005c:
            if (r5 == 0) goto L_0x00a3
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.c r12 = r11.this$0
            r11.label = r2
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r1 = r12.c
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r1 = r1.H()
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r1 = com.oplus.aiunit.vision.e7j.f(r1)
            if (r1 == 0) goto L_0x0073
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData$ContentQuality r1 = r1.a()
            goto L_0x0074
        L_0x0073:
            r1 = r4
        L_0x0074:
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData$ContentQuality r2 = com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData.ContentQuality.HIGH
            if (r1 == r2) goto L_0x009e
            com.oplus.aiunit.vision.y41 r5 = com.oplus.aiunit.vision.y41.f12395a
            kotlinx.coroutines.Dispatchers r1 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.CoroutineDispatcher r6 = com.oplus.aiunit.vision.tfj.b(r1)
            r7 = 0
            com.oplus.aiunit.vision.psf r8 = new com.oplus.aiunit.vision.psf
            r8.<init>(r12, r4)
            r9 = 2
            r10 = 0
            kotlinx.coroutines.Job r1 = kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
            r12.e = r1
            if (r1 == 0) goto L_0x009e
            java.lang.Object r11 = r1.join(r11)
            java.lang.Object r12 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r11 != r12) goto L_0x009b
            goto L_0x00a0
        L_0x009b:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            goto L_0x00a0
        L_0x009e:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
        L_0x00a0:
            if (r11 != r0) goto L_0x00a3
            return r0
        L_0x00a3:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xsf.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xsf) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
