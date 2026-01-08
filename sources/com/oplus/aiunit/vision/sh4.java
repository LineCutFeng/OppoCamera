package com.oplus.aiunit.vision;

import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.CollageViewModel$collectPopoutArtifacts$1$1$1", f = "CollageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class sh4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Set<vhh> $popoutArtifacts;
    int label;
    final /* synthetic */ CollageViewModel this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Set<? extends com.oplus.aiunit.vision.vhh> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sh4(CollageViewModel collageViewModel, Set<? extends vhh> set, Continuation<? super sh4> continuation) {
        super(2, continuation);
        this.this$0 = collageViewModel;
        this.$popoutArtifacts = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new sh4(this.this$0, this.$popoutArtifacts, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00c9, code lost:
        if (r4.b() == r2.b()) goto L_0x010d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0102, code lost:
        if (r4.b() == r2.b()) goto L_0x010d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0109, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4, r2) == false) goto L_0x010b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x010d, code lost:
        r8 = false;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
        // Method dump skipped, instructions count: 418
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sh4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((sh4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
