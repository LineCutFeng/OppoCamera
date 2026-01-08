package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: GifSynthesisPreviewOperator.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisPreviewOperator$startPlay$1$1", f = "GifSynthesisPreviewOperator.kt", i = {0, 0}, l = {266}, m = "invokeSuspend", n = {"$this$produce", "index"}, s = {"L$0", "I$0"})
/* loaded from: classes10.dex */
public final class m39 extends SuspendLambda implements Function2<ProducerScope<? super Integer>, Continuation<? super Unit>, Object> {
    int I$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ l39<Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m39(l39<Object> l39, Continuation<? super m39> continuation) {
        super(2, continuation);
        this.this$0 = l39;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        m39 m39 = new m39(this.this$0, continuation);
        m39.L$0 = obj;
        return m39;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:57)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:15)
        */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0058 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            java.lang.String r2 = " orderIndexProvider="
            r3 = 1
            if (r1 == 0) goto L_0x001f
            if (r1 != r3) goto L_0x0017
            int r1 = r7.I$0
            java.lang.Object r4 = r7.L$0
            kotlinx.coroutines.channels.ProducerScope r4 = (kotlinx.coroutines.channels.ProducerScope) r4
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x0059
        L_0x0017:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x001f:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.L$0
            kotlinx.coroutines.channels.ProducerScope r8 = (kotlinx.coroutines.channels.ProducerScope) r8
            r4 = r8
        L_0x0027:
            com.oplus.aiunit.vision.l39<java.lang.Object> r8 = r7.this$0
            com.oplus.aiunit.vision.l39$a r8 = r8.o
            int r1 = r8.a()
            com.oplus.aiunit.vision.l39<java.lang.Object> r8 = r7.this$0
            java.lang.String r5 = "startPlay produce before send index="
            java.lang.StringBuilder r5 = com.oplus.aiunit.vision.be8.a(r5, r1, r2)
            com.oplus.aiunit.vision.l39<java.lang.Object> r6 = r7.this$0
            com.oplus.aiunit.vision.l39$a r6 = r6.o
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r8.getClass()
            com.oplus.aiunit.vision.l39.f(r5)
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
            r7.L$0 = r4
            r7.I$0 = r1
            r7.label = r3
            java.lang.Object r8 = r4.send(r8, r7)
            if (r8 != r0) goto L_0x0059
            return r0
        L_0x0059:
            com.oplus.aiunit.vision.l39<java.lang.Object> r8 = r7.this$0
            r8.n = r1
            java.lang.String r8 = "startPlay produce after send index="
            java.lang.StringBuilder r8 = com.oplus.aiunit.vision.be8.a(r8, r1, r2)
            com.oplus.aiunit.vision.l39<java.lang.Object> r1 = r7.this$0
            com.oplus.aiunit.vision.l39$a r1 = r1.o
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            com.oplus.aiunit.vision.l39.f(r8)
            goto L_0x0027
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m39.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(ProducerScope<? super Integer> producerScope, Continuation<? super Unit> continuation) {
        return ((m39) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
