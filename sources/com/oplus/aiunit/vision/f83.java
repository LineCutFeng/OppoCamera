package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: CastServiceOs13.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.CastServiceOs13$stopCast$1", f = "CastServiceOs13.kt", i = {}, l = {265}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class f83 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $castDisconnectCallback;
    final /* synthetic */ boolean $changeToMirrorIfNecessary;
    final /* synthetic */ boolean $fromUser;
    int label;
    final /* synthetic */ x73 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f83(x73 x73, boolean z, boolean z2, Function0<Unit> function0, Continuation<? super f83> continuation) {
        super(1, continuation);
        this.this$0 = x73;
        this.$fromUser = z;
        this.$changeToMirrorIfNecessary = z2;
        this.$castDisconnectCallback = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new f83(this.this$0, this.$fromUser, this.$changeToMirrorIfNecessary, this.$castDisconnectCallback, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x003a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x0034
        L_0x0010:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0018:
            kotlin.ResultKt.throwOnFailure(r8)
            com.oplus.aiunit.vision.x73 r8 = r7.this$0
            com.oplus.aiunit.vision.t5a r1 = r8.f10888a
            if (r1 == 0) goto L_0x0037
            boolean r4 = r7.$fromUser
            boolean r5 = r7.$changeToMirrorIfNecessary
            kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r7.$castDisconnectCallback
            com.oplus.aiunit.vision.p5a r8 = r8.s
            if (r8 == 0) goto L_0x0037
            r7.label = r2
            kotlin.Unit r7 = r8.A(r1, r4, r5, r6)
            if (r7 != r0) goto L_0x0034
            return r0
        L_0x0034:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            goto L_0x0038
        L_0x0037:
            r7 = r3
        L_0x0038:
            if (r7 != 0) goto L_0x0042
            java.lang.String r7 = "CastServiceOs13"
            java.lang.String r8 = "stopCast castDevice is null"
            com.oplus.aiunit.vision.kg8.o(r7, r8, r3)
        L_0x0042:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f83.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((f83) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
