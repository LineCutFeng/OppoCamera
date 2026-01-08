package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.aiunit.vision.cke;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OrigDownloadTaskCreator.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.fileprocessor.origdownload.OrigDownloadTaskCreator$FinishListenerWrapper$onFinished$1", f = "OrigDownloadTaskCreator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class bke extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $errCode;
    final /* synthetic */ String $errMsg;
    final /* synthetic */ boolean $success;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ cke.a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bke(cke.a aVar, boolean z, int i, String str, Continuation<? super bke> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$success = z;
        this.$errCode = i;
        this.$errMsg = str;
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1$lambda$0(cke.a aVar, int i, String str, DialogInterface dialogInterface) {
        y18 y18 = aVar.f2830a;
        if (y18 != null) {
            y18.a(i, str, true);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        bke bke = new bke(this.this$0, this.$success, this.$errCode, this.$errMsg, continuation);
        bke.L$0 = obj;
        return bke;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0042, code lost:
        if (r7 != null) goto L_0x0055;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            if (r0 != 0) goto L_0x0058
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = r6.L$0
            kotlinx.coroutines.CoroutineScope r7 = (kotlinx.coroutines.CoroutineScope) r7
            com.oplus.aiunit.vision.cke$a r7 = r6.this$0
            com.oplus.aiunit.vision.czk r0 = r7.b
            if (r0 == 0) goto L_0x0044
            boolean r1 = r6.$success
            int r2 = r6.$errCode
            java.lang.String r3 = r6.$errMsg
            if (r1 == 0) goto L_0x0033
            com.oplus.aiunit.vision.h6i r4 = r0.b
            boolean r5 = r4.f()
            if (r5 == 0) goto L_0x0033
            com.oplus.aiunit.vision.ake r1 = new com.oplus.aiunit.vision.ake
            r1.<init>(r2, r3)
            r4.j(r1)
            r7 = 1
            r0.a(r7)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            goto L_0x0042
        L_0x0033:
            r4 = 0
            r0.a(r4)
            com.oplus.aiunit.vision.y18 r7 = r7.f2830a
            if (r7 == 0) goto L_0x0041
            r7.a(r2, r3, r1)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            goto L_0x0042
        L_0x0041:
            r7 = 0
        L_0x0042:
            if (r7 != 0) goto L_0x0055
        L_0x0044:
            com.oplus.aiunit.vision.cke$a r7 = r6.this$0
            boolean r0 = r6.$success
            int r1 = r6.$errCode
            java.lang.String r6 = r6.$errMsg
            com.oplus.aiunit.vision.y18 r7 = r7.f2830a
            if (r7 == 0) goto L_0x0055
            r7.a(r1, r6, r0)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
        L_0x0055:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x0058:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bke.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((bke) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
