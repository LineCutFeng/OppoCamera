package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BaseAlbumFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment$onDragEnd$3", f = "BaseAlbumFragment.kt", i = {}, l = {2719}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class tl1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ WeakReference<ListViewModel<qlc, vbb>> $listViewVmRef;
    final /* synthetic */ boolean $result;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tl1(WeakReference<ListViewModel<qlc, vbb>> weakReference, boolean z, Continuation<? super tl1> continuation) {
        super(2, continuation);
        this.$listViewVmRef = weakReference;
        this.$result = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new tl1(this.$listViewVmRef, this.$result, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0059  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r0 = r18
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x001c
            if (r2 != r3) goto L_0x0014
            kotlin.ResultKt.throwOnFailure(r19)
            r2 = r19
            goto L_0x0032
        L_0x0014:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x001c:
            kotlin.ResultKt.throwOnFailure(r19)
            java.lang.ref.WeakReference<com.oplus.gallery.business_lib.viewmodel.base.ListViewModel<com.oplus.aiunit.vision.qlc, com.oplus.aiunit.vision.vbb>> r2 = r0.$listViewVmRef
            java.lang.Object r2 = r2.get()
            com.oplus.gallery.business_lib.viewmodel.base.ListViewModel r2 = (com.oplus.gallery.business_lib.viewmodel.base.ListViewModel) r2
            if (r2 == 0) goto L_0x0035
            r0.label = r3
            java.lang.Object r2 = r2.getSelectedItemImageAndVideoCountAsync(r0)
            if (r2 != r1) goto L_0x0032
            return r1
        L_0x0032:
            android.os.Bundle r2 = (android.os.Bundle) r2
            goto L_0x0036
        L_0x0035:
            r2 = r4
        L_0x0036:
            if (r2 == 0) goto L_0x0044
            java.lang.String r1 = "key_image_count"
            int r1 = r2.getInt(r1)
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
            r6 = r1
            goto L_0x0045
        L_0x0044:
            r6 = r4
        L_0x0045:
            if (r2 == 0) goto L_0x0051
            java.lang.String r1 = "key_video_count"
            int r1 = r2.getInt(r1)
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
        L_0x0051:
            r7 = r4
            boolean r0 = r0.$result
            if (r0 == 0) goto L_0x0059
            java.lang.String r0 = "1"
            goto L_0x005b
        L_0x0059:
            java.lang.String r0 = "2"
        L_0x005b:
            r10 = r0
            java.lang.String r9 = "0"
            java.lang.String r8 = "0"
            java.lang.String r12 = "2006015001"
            com.oplus.aiunit.vision.s38 r16 = new com.oplus.aiunit.vision.s38
            r5 = r16
            r5.<init>(r6, r7, r8, r9, r10)
            com.oplus.aiunit.vision.ynm r11 = com.oplus.aiunit.vision.kom.b
            java.lang.String r13 = "2006015"
            r14 = 0
            r15 = 0
            r17 = 12
            com.oplus.aiunit.vision.ynm.c(r11, r12, r13, r14, r15, r16, r17)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tl1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((tl1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
