package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AlbumSetSyncManager.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.album.AlbumSetSyncManager$checkAlbumDirty$1", f = "AlbumSetSyncManager.kt", i = {}, l = {2310}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class wj0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public wj0(Continuation<? super wj0> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new wj0(continuation);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:40:0x010d */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: java.lang.Boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r8v2, resolved type: java.lang.Integer */
    /* JADX DEBUG: Multi-variable search result rejected for r8v3, resolved type: java.lang.Integer */
    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: java.lang.Boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x012a  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x01dc  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x01e5  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
        // Method dump skipped, instructions count: 555
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wj0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((wj0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
