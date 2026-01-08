package com.oplus.aiunit.vision;

import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ShareInnerViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel$trackAlbumShareDetailOperation$1", f = "ShareInnerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class a8k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $packagesName;
    int label;
    final /* synthetic */ ShareInnerViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a8k(ShareInnerViewModel shareInnerViewModel, String str, Continuation<? super a8k> continuation) {
        super(2, continuation);
        this.this$0 = shareInnerViewModel;
        this.$packagesName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a8k(this.this$0, this.$packagesName, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:90:0x02b1, code lost:
        if (r8.O(1024) == 1024) goto L_0x02b5;
     */
    /* JADX WARNING: Removed duplicated region for block: B:217:0x0301 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:219:0x02d4 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:222:0x034b A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:224:0x031e A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x0396 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:229:0x0368 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:237:0x0421 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:239:0x03f3 A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
        // Method dump skipped, instructions count: 1131
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.a8k.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((a8k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
