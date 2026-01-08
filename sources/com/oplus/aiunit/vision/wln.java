package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ViewExposureCount.kt */
@DebugMetadata(c = "com.oplus.gallery.foundation.ui.exposure.ViewExposureCount$exposure$1", f = "ViewExposureCount.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class wln extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RecyclerView $horizontalListView;
    int label;
    final /* synthetic */ xln this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wln(xln xln, RecyclerView recyclerView, Continuation<? super wln> continuation) {
        super(2, continuation);
        this.this$0 = xln;
        this.$horizontalListView = recyclerView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new wln(this.this$0, this.$horizontalListView, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:48:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
        // Method dump skipped, instructions count: 227
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wln.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((wln) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
