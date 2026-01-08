package com.oplus.aiunit.vision;

import android.content.Intent;
import com.oplus.gallery.sharepage.SendMediaFragment;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SendMediaFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.SendMediaFragment$updateShareIntentAndSendOptionInfo$1", f = "SendMediaFragment.kt", i = {}, l = {867}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class owj extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $endCallback;
    final /* synthetic */ boolean $forceReloadMediaObject;
    final /* synthetic */ boolean $isNeedSendOption;
    int label;
    final /* synthetic */ SendMediaFragment this$0;

    /* compiled from: SendMediaFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharepage.SendMediaFragment$updateShareIntentAndSendOptionInfo$1$1", f = "SendMediaFragment.kt", i = {}, l = {889}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $endCallback;
        final /* synthetic */ boolean $isNeedSendOption;
        final /* synthetic */ Set<fue> $selectedItemsSet;
        final /* synthetic */ Intent $shareIntent;
        int label;
        final /* synthetic */ SendMediaFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Intent intent, SendMediaFragment sendMediaFragment, boolean z, Set<fue> set, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$shareIntent = intent;
            this.this$0 = sendMediaFragment;
            this.$isNeedSendOption = z;
            this.$selectedItemsSet = set;
            this.$endCallback = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$shareIntent, this.this$0, this.$isNeedSendOption, this.$selectedItemsSet, this.$endCallback, continuation);
        }

        /* JADX WARNING: Removed duplicated region for block: B:110:0x01a9  */
        /* JADX WARNING: Removed duplicated region for block: B:115:0x01b7  */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x005e  */
        /* JADX WARNING: Removed duplicated region for block: B:72:0x010e  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
            // Method dump skipped, instructions count: 445
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.owj.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public owj(SendMediaFragment sendMediaFragment, boolean z, boolean z2, Function0<Unit> function0, Continuation<? super owj> continuation) {
        super(2, continuation);
        this.this$0 = sendMediaFragment;
        this.$forceReloadMediaObject = z;
        this.$isNeedSendOption = z2;
        this.$endCallback = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new owj(this.this$0, this.$forceReloadMediaObject, this.$isNeedSendOption, this.$endCallback, continuation);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005b, code lost:
        if (r4 != null) goto L_0x005d;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 1
            if (r1 == 0) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            kotlin.ResultKt.throwOnFailure(r11)
            goto L_0x0082
        L_0x0010:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x0018:
            kotlin.ResultKt.throwOnFailure(r11)
            com.oplus.gallery.sharepage.SendMediaFragment r11 = r10.this$0
            int r1 = com.oplus.gallery.sharepage.SendMediaFragment.j0
            com.oplus.gallery.sharepage.viewmodel.ShareViewModel r11 = r11.M2()
            java.util.Set r7 = r11.getSelectedItems()
            com.oplus.gallery.sharepage.SendMediaFragment r11 = r10.this$0
            r11.getClass()
            if (r7 != 0) goto L_0x002f
            goto L_0x005d
        L_0x002f:
            java.util.Iterator r1 = r7.iterator()
        L_0x0033:
            boolean r3 = r1.hasNext()
            r4 = 0
            r5 = 0
            if (r3 == 0) goto L_0x005b
            java.lang.Object r3 = r1.next()
            r6 = r3
            com.oplus.aiunit.vision.fue r6 = (com.oplus.aiunit.vision.fue) r6
            com.oplus.gallery.business_lib.model.data.base.MediaObject r6 = r6.f()
            boolean r8 = r6 instanceof com.oplus.aiunit.vision.qwb
            if (r8 == 0) goto L_0x004d
            r4 = r6
            com.oplus.aiunit.vision.qwb r4 = (com.oplus.aiunit.vision.qwb) r4
        L_0x004d:
            if (r4 == 0) goto L_0x0057
            int r4 = r4.F()
            if (r4 != 0) goto L_0x0057
            r4 = r2
            goto L_0x0058
        L_0x0057:
            r4 = r5
        L_0x0058:
            if (r4 == 0) goto L_0x0033
            r4 = r3
        L_0x005b:
            if (r4 == 0) goto L_0x005e
        L_0x005d:
            r5 = r2
        L_0x005e:
            r11.a0 = r5
            boolean r11 = r10.$forceReloadMediaObject
            android.content.Intent r4 = com.oplus.gallery.business_lib.util.ShareUtils.j(r7, r11)
            kotlinx.coroutines.Dispatchers r11 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.MainCoroutineDispatcher r11 = com.oplus.aiunit.vision.tfj.i(r11)
            com.oplus.aiunit.vision.owj$a r1 = new com.oplus.aiunit.vision.owj$a
            com.oplus.gallery.sharepage.SendMediaFragment r5 = r10.this$0
            boolean r6 = r10.$isNeedSendOption
            kotlin.jvm.functions.Function0<kotlin.Unit> r8 = r10.$endCallback
            r9 = 0
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10.label = r2
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r11, r1, r10)
            if (r10 != r0) goto L_0x0082
            return r0
        L_0x0082:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.owj.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((owj) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
