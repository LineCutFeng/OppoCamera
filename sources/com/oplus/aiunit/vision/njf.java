package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoContainerSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection$waitRecoverScreenBrightenUniformityIfNeed$1", f = "PhotoContainerSection.kt", i = {}, l = {2679}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class njf extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    int label;
    final /* synthetic */ PhotoContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public njf(PhotoContainerSection photoContainerSection, Continuation<? super njf> continuation) {
        super(2, continuation);
        this.this$0 = photoContainerSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new njf(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x007a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 1
            if (r1 == 0) goto L_0x001f
            if (r1 != r2) goto L_0x0017
            int r1 = r8.I$1
            int r3 = r8.I$0
            java.lang.Object r4 = r8.L$0
            com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection r4 = (com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection) r4
            kotlin.ResultKt.throwOnFailure(r9)
            goto L_0x0078
        L_0x0017:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x001f:
            kotlin.ResultKt.throwOnFailure(r9)
            com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection r9 = r8.this$0
            r1 = 5
            r3 = 0
            r4 = r9
            r7 = r3
            r3 = r1
            r1 = r7
        L_0x002a:
            if (r1 >= r3) goto L_0x007a
            androidx.lifecycle.Lifecycle r9 = r4.getLifecycle()
            androidx.lifecycle.Lifecycle$State r9 = r9.getCurrentState()
            androidx.lifecycle.Lifecycle$State r5 = androidx.lifecycle.Lifecycle.State.RESUMED
            int r9 = r9.compareTo(r5)
            if (r9 >= 0) goto L_0x0067
            java.lang.Object r9 = r4.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r9 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r9
            com.oplus.aiunit.vision.i9f r9 = r9.C()
            androidx.lifecycle.MutableLiveData<java.lang.Float> r9 = r9.F
            java.lang.Object r9 = r9.getValue()
            java.lang.Float r9 = (java.lang.Float) r9
            if (r9 != 0) goto L_0x0056
            r9 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r9 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r9)
        L_0x0056:
            float r9 = r9.floatValue()
            r5 = 1065361605(0x3f8020c5, float:1.001)
            int r9 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r9 > 0) goto L_0x0067
            r4.C0()
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L_0x0067:
            r8.L$0 = r4
            r8.I$0 = r3
            r8.I$1 = r1
            r8.label = r2
            r5 = 100
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r5, r8)
            if (r9 != r0) goto L_0x0078
            return r0
        L_0x0078:
            int r1 = r1 + r2
            goto L_0x002a
        L_0x007a:
            com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection r9 = r8.this$0
            androidx.lifecycle.Lifecycle r9 = r9.getLifecycle()
            androidx.lifecycle.Lifecycle$State r9 = r9.getCurrentState()
            androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.RESUMED
            int r9 = r9.compareTo(r0)
            if (r9 >= 0) goto L_0x0091
            com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection r8 = r8.this$0
            r8.C0()
        L_0x0091:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.njf.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((njf) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
