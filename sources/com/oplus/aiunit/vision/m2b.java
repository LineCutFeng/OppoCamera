package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: InputArgumentsVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.inputarguments.InputArgumentsVM$collectForThumbnail$1$1", f = "InputArgumentsVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class m2b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ f2b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m2b(f2b f2b, Continuation<? super m2b> continuation) {
        super(2, continuation);
        this.this$0 = f2b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new m2b(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0067  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            if (r0 != 0) goto L_0x0071
            kotlin.ResultKt.throwOnFailure(r13)
            com.oplus.aiunit.vision.f2b r13 = r12.this$0
            com.oplus.aiunit.vision.xpa r0 = r13.c
            java.lang.String r1 = "InputArgumentsVM"
            r2 = 0
            if (r0 == 0) goto L_0x005c
            java.lang.String r3 = "InputArgumentsVM/DataSource"
            java.lang.Object r0 = com.oplus.aiunit.vision.han.b(r0, r3)
            com.oplus.aiunit.vision.b65 r0 = (com.oplus.aiunit.vision.b65) r0
            if (r0 == 0) goto L_0x005c
            com.oplus.aiunit.vision.qlc r0 = com.oplus.aiunit.vision.f2b.r(r0)
            if (r0 != 0) goto L_0x002a
            r13 = 3
            java.lang.String r0 = "[collectForThumbnailFromUri] error, can't get mediaItem"
            com.oplus.aiunit.vision.kg8.l(r1, r13, r0, r2)
            goto L_0x005c
        L_0x002a:
            com.oplus.aiunit.vision.sxi r0 = com.oplus.aiunit.vision.txi.b(r0)
            if (r0 != 0) goto L_0x0031
            goto L_0x005c
        L_0x0031:
            com.oplus.aiunit.vision.rxi r11 = new com.oplus.aiunit.vision.rxi
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 63
            r3 = r11
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            int r3 = com.oplus.aiunit.vision.m6m.b()
            r11.f9686a = r3
            kotlin.Lazy r13 = r13.S
            java.lang.Object r13 = r13.getValue()
            com.oplus.aiunit.vision.dka r13 = (com.oplus.aiunit.vision.dka) r13
            if (r13 == 0) goto L_0x005c
            r3 = 12
            com.oplus.aiunit.vision.pxa r13 = com.oplus.aiunit.vision.dka.a.a(r13, r0, r11, r2, r3)
            if (r13 == 0) goto L_0x005c
            T r13 = r13.f8733a
            android.graphics.Bitmap r13 = (android.graphics.Bitmap) r13
            goto L_0x005d
        L_0x005c:
            r13 = r2
        L_0x005d:
            com.oplus.aiunit.vision.f2b r12 = r12.this$0
            if (r13 != 0) goto L_0x0067
            java.lang.String r12 = "[collectForThumbnail] thumbnail is null "
            com.oplus.aiunit.vision.kg8.o(r1, r12, r2)
            goto L_0x006e
        L_0x0067:
            com.oplus.aiunit.vision.k8i<android.graphics.Bitmap> r12 = r12.k
            if (r12 == 0) goto L_0x006e
            r12.a(r13)
        L_0x006e:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        L_0x0071:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m2b.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((m2b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
