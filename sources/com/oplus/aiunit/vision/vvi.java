package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: RescanTaskManager.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.mediadbsync.sync.RescanTaskManager$request$1", f = "RescanTaskManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class vvi extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public vvi(Continuation<? super vvi> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new vvi(continuation);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:159:0x02ae */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARNING: Can't wrap try/catch for region: R(10:143|53|(1:55)(2:56|(1:58)(7:60|(1:62)(2:64|65)|63|141|66|67|(2:99|161)(5:100|(2:102|(4:104|(1:106)|107|(1:109))(1:110))|(11:145|112|(1:114)(1:115)|116|(1:118)(1:119)|120|(1:122)(1:123)|124|127|(1:129)|130)(1:131)|132|159)))|59|(0)(0)|63|141|66|67|(0)(0)) */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0174, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01b3, code lost:
        r10 = true;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x01d6  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0167  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x016a A[Catch: all -> 0x0176, TRY_LEAVE, TryCatch #3 {all -> 0x0176, blocks: (B:53:0x012f, B:55:0x0153, B:58:0x015d, B:64:0x016a), top: B:143:0x012f }] */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x01c5  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x01cd  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
        // Method dump skipped, instructions count: 714
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vvi.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((vvi) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
