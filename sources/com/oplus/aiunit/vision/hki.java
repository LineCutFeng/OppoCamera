package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: RecycleBinModule.kt */
@DebugMetadata(c = "com.oplus.gallery.recyclebinpage.RecycleBinModule$onCPUIdle$1", f = "RecycleBinModule.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class hki extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public hki(Continuation<? super hki> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new hki(continuation);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Throwable, android.os.CancellationSignal, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00ce, code lost:
        if (r0 != null) goto L_0x00ec;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00e5, code lost:
        if (r0 == null) goto L_0x00e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00e8, code lost:
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("context");
        r0 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00ec, code lost:
        com.oplus.aiunit.vision.r8j.k(r0, r4, "recycle_pref_last_user_track_static_key", java.lang.System.currentTimeMillis());
     */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
        // Method dump skipped, instructions count: 868
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hki.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((hki) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
