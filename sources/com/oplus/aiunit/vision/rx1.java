package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BaseTimeNodeFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment$onDragEnd$1", f = "BaseTimeNodeFragment.kt", i = {}, l = {1720}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class rx1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $result;
    final /* synthetic */ WeakReference<TimelineViewModel> $timelineVmRef;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rx1(WeakReference<TimelineViewModel> weakReference, boolean z, Continuation<? super rx1> continuation) {
        super(2, continuation);
        this.$timelineVmRef = weakReference;
        this.$result = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new rx1(this.$timelineVmRef, this.$result, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x006b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            java.lang.String r2 = "key_video_count"
            java.lang.String r3 = "key_image_count"
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L_0x001c
            if (r1 != r4) goto L_0x0014
            kotlin.ResultKt.throwOnFailure(r13)
            goto L_0x0047
        L_0x0014:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x001c:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.ref.WeakReference<com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel> r13 = r12.$timelineVmRef
            java.lang.Object r13 = r13.get()
            com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel r13 = (com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel) r13
            if (r13 == 0) goto L_0x004a
            java.lang.String r1 = "key_olive_image_count"
            java.lang.String[] r1 = new java.lang.String[]{r3, r2, r1}
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)
            r12.label = r4
            kotlinx.coroutines.Dispatchers r4 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.CoroutineDispatcher r4 = com.oplus.aiunit.vision.tfj.b(r4)
            com.oplus.aiunit.vision.lgm r6 = new com.oplus.aiunit.vision.lgm
            r6.<init>(r13, r1, r5)
            java.lang.Object r13 = kotlinx.coroutines.BuildersKt.withContext(r4, r6, r12)
            if (r13 != r0) goto L_0x0047
            return r0
        L_0x0047:
            android.os.Bundle r13 = (android.os.Bundle) r13
            goto L_0x004b
        L_0x004a:
            r13 = r5
        L_0x004b:
            if (r13 == 0) goto L_0x0057
            int r0 = r13.getInt(r3)
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            r7 = r0
            goto L_0x0058
        L_0x0057:
            r7 = r5
        L_0x0058:
            if (r13 == 0) goto L_0x0062
            int r13 = r13.getInt(r2)
            java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r13)
        L_0x0062:
            r8 = r5
            boolean r12 = r12.$result
            java.lang.String r10 = "1"
            if (r12 == 0) goto L_0x006b
            r11 = r10
            goto L_0x006e
        L_0x006b:
            java.lang.String r12 = "2"
            r11 = r12
        L_0x006e:
            java.lang.String r9 = "0"
            java.lang.String r1 = "2006015001"
            com.oplus.aiunit.vision.s38 r5 = new com.oplus.aiunit.vision.s38
            r6 = r5
            r6.<init>(r7, r8, r9, r10, r11)
            com.oplus.aiunit.vision.ynm r0 = com.oplus.aiunit.vision.kom.b
            java.lang.String r2 = "2006015"
            r3 = 0
            r4 = 0
            r6 = 12
            com.oplus.aiunit.vision.ynm.c(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rx1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((rx1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
