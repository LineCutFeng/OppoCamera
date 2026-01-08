package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DetectingVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.detect.DetectingVM$detectingByStrategy$1$1", f = "DetectingVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ah5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ lg5 $arg;
    int label;
    final /* synthetic */ vg5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ah5(lg5 lg5, vg5 vg5, Continuation<? super ah5> continuation) {
        super(2, continuation);
        this.$arg = lg5;
        this.this$0 = vg5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ah5(this.$arg, this.this$0, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0083, code lost:
        if (r8 == true) goto L_0x0087;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
        // Method dump skipped, instructions count: 313
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ah5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ah5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
