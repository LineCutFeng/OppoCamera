package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoItemViewData.kt */
/* loaded from: classes7.dex */
public final class exf {

    /* compiled from: PhotoItemViewData.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewDataKt", f = "PhotoItemViewData.kt", i = {0}, l = {765}, m = "correctSupportCodecType", n = {"$this$correctSupportCodecType"}, s = {"L$0"})
    /* loaded from: classes7.dex */
    public static final class a extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return exf.a(null, this);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x006d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            boolean r0 = r6 instanceof com.oplus.aiunit.vision.exf.a
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.oplus.aiunit.vision.exf$a r0 = (com.oplus.aiunit.vision.exf.a) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.exf$a r0 = new com.oplus.aiunit.vision.exf$a
            r0.<init>(r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            java.lang.String r3 = "codecType"
            r4 = 1
            if (r2 == 0) goto L_0x0037
            if (r2 != r4) goto L_0x002f
            java.lang.Object r5 = r0.L$0
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r5 = (com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L_0x0066
        L_0x002f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0037:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = r5.n()
            if (r6 != 0) goto L_0x0043
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L_0x0043:
            com.oplus.gallery.foundation.util.collections.ExtraMap r6 = r5.k
            boolean r6 = r6.containsKey(r3)
            if (r6 == 0) goto L_0x004e
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L_0x004e:
            com.oplus.aiunit.vision.qlc r6 = r5.f14564a
            boolean r2 = r6 instanceof com.oplus.aiunit.vision.qlc
            if (r2 == 0) goto L_0x0055
            goto L_0x0056
        L_0x0055:
            r6 = 0
        L_0x0056:
            if (r6 != 0) goto L_0x005b
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L_0x005b:
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = com.oplus.aiunit.vision.kkn.a(r6, r0)
            if (r6 != r1) goto L_0x0066
            return r1
        L_0x0066:
            java.lang.String r6 = (java.lang.String) r6
            if (r6 != 0) goto L_0x006d
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L_0x006d:
            com.oplus.gallery.foundation.util.collections.ExtraMap r5 = r5.k
            r5.putString(r3, r6)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.exf.a(com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final boolean b(PhotoItemViewData photoItemViewData) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "<this>");
        if (!photoItemViewData.k() || !t0d.h(photoItemViewData.h)) {
            return false;
        }
        return true;
    }
}
