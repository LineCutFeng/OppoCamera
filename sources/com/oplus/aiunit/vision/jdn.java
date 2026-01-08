package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: VideoEditVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.vm.VideoEditVM$reapplyEffects$2", f = "VideoEditVM.kt", i = {}, l = {1095}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class jdn extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ cdn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jdn(cdn cdn, Continuation<? super jdn> continuation) {
        super(2, continuation);
        this.this$0 = cdn;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        jdn jdn = new jdn(this.this$0, continuation);
        jdn.L$0 = obj;
        return jdn;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0068  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r3.label
            r2 = 1
            if (r1 == 0) goto L_0x0017
            if (r1 != r2) goto L_0x000f
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: all -> 0x0038
            goto L_0x002f
        L_0x000f:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L_0x0017:
            kotlin.ResultKt.throwOnFailure(r4)
            java.lang.Object r4 = r3.L$0
            kotlinx.coroutines.CoroutineScope r4 = (kotlinx.coroutines.CoroutineScope) r4
            com.oplus.aiunit.vision.cdn r4 = r3.this$0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x0038
            kotlinx.coroutines.Job r4 = r4.T     // Catch: all -> 0x0038
            if (r4 == 0) goto L_0x0032
            r3.label = r2     // Catch: all -> 0x0038
            java.lang.Object r4 = r4.join(r3)     // Catch: all -> 0x0038
            if (r4 != r0) goto L_0x002f
            return r0
        L_0x002f:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0038
            goto L_0x0033
        L_0x0032:
            r4 = 0
        L_0x0033:
            java.lang.Object r4 = kotlin.Result.m99constructorimpl(r4)     // Catch: all -> 0x0038
            goto L_0x0043
        L_0x0038:
            r4 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m99constructorimpl(r4)
        L_0x0043:
            java.lang.Throwable r4 = kotlin.Result.m102exceptionOrNullimpl(r4)
            if (r4 == 0) goto L_0x0062
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "reapplyEffects failed! "
            r0.<init>(r1)
            r0.append(r4)
            r4 = 32
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r0 = "VideoEditVM"
            r1 = 3
            com.oplus.aiunit.vision.kg8.b(r0, r1, r4)
        L_0x0062:
            com.oplus.aiunit.vision.cdn r3 = r3.this$0
            com.oplus.aiunit.vision.k8i<java.lang.Integer> r3 = r3.k
            if (r3 == 0) goto L_0x006f
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
            r3.a(r4)
        L_0x006f:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jdn.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((jdn) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
