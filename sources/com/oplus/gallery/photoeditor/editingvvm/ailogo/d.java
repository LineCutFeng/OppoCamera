package com.oplus.gallery.photoeditor.editingvvm.ailogo;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AILogoVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.ailogo.AILogoVM$saveInterceptor$1$1", f = "AILogoVM.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ hca.a<Bundle, Unit> $it;
    int label;
    final /* synthetic */ c this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(c cVar, hca.a<Bundle, Unit> aVar, Continuation<? super d> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$it = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d(this.this$0, this.$it, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x006a A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L_0x0017
            if (r1 != r2) goto L_0x000f
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x006b
        L_0x000f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0017:
            kotlin.ResultKt.throwOnFailure(r8)
            com.oplus.gallery.photoeditor.editingvvm.ailogo.c r8 = r7.this$0
            r7.label = r2
            java.util.List<java.lang.Integer> r1 = com.oplus.gallery.photoeditor.editingvvm.ailogo.c.r
            r8.getClass()
            java.lang.String r1 = "first_using_ai_logo_introduction"
            r3 = 4
            boolean r1 = com.oplus.aiunit.vision.bq4.e(r1, r2, r3)
            java.util.List<java.lang.Integer> r3 = com.oplus.gallery.photoeditor.editingvvm.ailogo.c.s
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            r4 = 0
            com.oplus.aiunit.vision.xpa r5 = r8.c
            if (r5 == 0) goto L_0x003c
            java.lang.String r6 = "PageManagementVM/StrategyID"
            java.lang.Object r5 = com.oplus.aiunit.vision.han.b(r5, r6)
            java.lang.Integer r5 = (java.lang.Integer) r5
            goto L_0x003d
        L_0x003c:
            r5 = r4
        L_0x003d:
            boolean r3 = kotlin.collections.CollectionsKt.contains(r3, r5)
            if (r3 == 0) goto L_0x0066
            if (r1 == 0) goto L_0x0066
            boolean r1 = r8.p()
            if (r1 == 0) goto L_0x0066
            com.oplus.aiunit.vision.bf r1 = com.oplus.aiunit.vision.bf.INSTANCE
            r8.r(r1)
            kotlinx.coroutines.CompletableDeferred r1 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred$default(r4, r2, r4)
            r8.p = r1
            if (r1 == 0) goto L_0x0066
            java.lang.Object r8 = r1.await(r7)
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r1) goto L_0x0063
            goto L_0x0068
        L_0x0063:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            goto L_0x0068
        L_0x0066:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
        L_0x0068:
            if (r8 != r0) goto L_0x006b
            return r0
        L_0x006b:
            com.oplus.gallery.photoeditor.editingvvm.ailogo.c r8 = r7.this$0
            com.oplus.aiunit.vision.hca$a<android.os.Bundle, kotlin.Unit> r7 = r7.$it
            com.oplus.gallery.photoeditor.editingvvm.ailogo.c.o(r8, r7)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.ailogo.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
