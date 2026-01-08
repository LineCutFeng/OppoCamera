package com.oplus.dmp.sdk.aiask;

import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DmpCheckStateResponseCallback.kt */
@Metadata(d1 = {"\u00005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0006\b\u0016\u0018\u0000 \u00132\u00020\u0001:\u0003\u0013\u0014\u0015B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0011\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\u0012\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/DmpCheckStateResponseCallback;", "Lcom/oplus/dmp/sdk/aiask/DmpResponseCallback;", "()V", "aiAskCallback", "Lcom/oplus/dmp/sdk/aiask/interfaces/DmpAIAskCallback;", "dummyDmpAIAskCallback", "com/oplus/dmp/sdk/aiask/DmpCheckStateResponseCallback$dummyDmpAIAskCallback$1", "Lcom/oplus/dmp/sdk/aiask/DmpCheckStateResponseCallback$dummyDmpAIAskCallback$1;", "method", "", "onResult", "", "code", "", "result", "extra", "Landroid/os/Bundle;", "setUp", "tearDown", "Companion", "SycnCpDmpCheckState", "SyncDmpCheckState", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDmpCheckStateResponseCallback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DmpCheckStateResponseCallback.kt\ncom/oplus/dmp/sdk/aiask/DmpCheckStateResponseCallback\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,207:1\n1#2:208\n*E\n"})
/* loaded from: classes5.dex */
public class DmpCheckStateResponseCallback extends DmpResponseCallback {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "DmpCheckStateResponseCallback";
    private static volatile DmpCheckStateResponseCallback instance;
    private DmpAIAskCallback aiAskCallback;
    private DmpCheckStateResponseCallback$dummyDmpAIAskCallback$1 dummyDmpAIAskCallback;
    private String method;

    /* compiled from: DmpCheckStateResponseCallback.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/DmpCheckStateResponseCallback$Companion;", "", "()V", "TAG", "", "instance", "Lcom/oplus/dmp/sdk/aiask/DmpCheckStateResponseCallback;", "getInstance", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDmpCheckStateResponseCallback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DmpCheckStateResponseCallback.kt\ncom/oplus/dmp/sdk/aiask/DmpCheckStateResponseCallback$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,207:1\n1#2:208\n*E\n"})
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DmpCheckStateResponseCallback getInstance() {
            DmpCheckStateResponseCallback dmpCheckStateResponseCallback = DmpCheckStateResponseCallback.instance;
            if (dmpCheckStateResponseCallback == null) {
                synchronized (this) {
                    dmpCheckStateResponseCallback = DmpCheckStateResponseCallback.instance;
                    if (dmpCheckStateResponseCallback == null) {
                        dmpCheckStateResponseCallback = new DmpCheckStateResponseCallback(null);
                        DmpCheckStateResponseCallback.instance = dmpCheckStateResponseCallback;
                    }
                }
            }
            return dmpCheckStateResponseCallback;
        }

        private Companion() {
        }
    }

    /* compiled from: DmpCheckStateResponseCallback.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0007\u001a\u0010\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0012\u0002\b\u00030\bH@¢\u0006\u0002\u0010\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/DmpCheckStateResponseCallback$SycnCpDmpCheckState;", "", "()V", Constants.METHOD_CALLBACK, "Lcom/oplus/dmp/sdk/aiask/DmpCheckStateResponseCallback;", "mAIAskProxy", "Lcom/oplus/dmp/sdk/aiask/AIAskProxy;", "getCheckState", "Lcom/oplus/dmp/sdk/aiask/AIAskState;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class SycnCpDmpCheckState {
        public static final SycnCpDmpCheckState INSTANCE = new SycnCpDmpCheckState();
        private static final AIAskProxy mAIAskProxy = new AIAskProxy();
        private static final DmpCheckStateResponseCallback callback = new DmpCheckStateResponseCallback(null);

        private SycnCpDmpCheckState() {
        }

        /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0049  */
        /* JADX WARNING: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object getCheckState(kotlin.coroutines.Continuation<? super com.oplus.dmp.sdk.aiask.AIAskState<? extends java.lang.Object, ?>> r5) {
            /*
                r4 = this;
                boolean r0 = r5 instanceof com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback$SycnCpDmpCheckState$getCheckState$1
                if (r0 == 0) goto L_0x0013
                r0 = r5
                com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback$SycnCpDmpCheckState$getCheckState$1 r0 = (com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback$SycnCpDmpCheckState$getCheckState$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback$SycnCpDmpCheckState$getCheckState$1 r0 = new com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback$SycnCpDmpCheckState$getCheckState$1
                r0.<init>(r4, r5)
            L_0x0018:
                java.lang.Object r4 = r0.result
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r0.label
                r2 = 1
                if (r1 == 0) goto L_0x0031
                if (r1 != r2) goto L_0x0029
                kotlin.ResultKt.throwOnFailure(r4)
                goto L_0x0045
            L_0x0029:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L_0x0031:
                kotlin.ResultKt.throwOnFailure(r4)
                com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback$SycnCpDmpCheckState$getCheckState$state$1 r4 = new com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback$SycnCpDmpCheckState$getCheckState$state$1
                r1 = 0
                r4.<init>(r1)
                r0.label = r2
                r1 = 3000(0xbb8, double:1.482E-320)
                java.lang.Object r4 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r1, r4, r0)
                if (r4 != r5) goto L_0x0045
                return r5
            L_0x0045:
                com.oplus.dmp.sdk.aiask.AIAskState r4 = (com.oplus.dmp.sdk.aiask.AIAskState) r4
                if (r4 != 0) goto L_0x004b
                com.oplus.dmp.sdk.aiask.NotSupportState r4 = com.oplus.dmp.sdk.aiask.NotSupportState.INSTANCE
            L_0x004b:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback.SycnCpDmpCheckState.getCheckState(kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: DmpCheckStateResponseCallback.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0005\u001a\u0010\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0012\u0002\b\u00030\u0006H@¢\u0006\u0002\u0010\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/DmpCheckStateResponseCallback$SyncDmpCheckState;", "", "()V", Constants.METHOD_CALLBACK, "Lcom/oplus/dmp/sdk/aiask/DmpCheckStateResponseCallback;", "getCheckState", "Lcom/oplus/dmp/sdk/aiask/AIAskState;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class SyncDmpCheckState {
        public static final SyncDmpCheckState INSTANCE = new SyncDmpCheckState();
        private static final DmpCheckStateResponseCallback callback = new DmpCheckStateResponseCallback(null);

        private SyncDmpCheckState() {
        }

        /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0049  */
        /* JADX WARNING: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object getCheckState(kotlin.coroutines.Continuation<? super com.oplus.dmp.sdk.aiask.AIAskState<? extends java.lang.Object, ?>> r5) {
            /*
                r4 = this;
                boolean r0 = r5 instanceof com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback$SyncDmpCheckState$getCheckState$1
                if (r0 == 0) goto L_0x0013
                r0 = r5
                com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback$SyncDmpCheckState$getCheckState$1 r0 = (com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback$SyncDmpCheckState$getCheckState$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback$SyncDmpCheckState$getCheckState$1 r0 = new com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback$SyncDmpCheckState$getCheckState$1
                r0.<init>(r4, r5)
            L_0x0018:
                java.lang.Object r4 = r0.result
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r0.label
                r2 = 1
                if (r1 == 0) goto L_0x0031
                if (r1 != r2) goto L_0x0029
                kotlin.ResultKt.throwOnFailure(r4)
                goto L_0x0045
            L_0x0029:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L_0x0031:
                kotlin.ResultKt.throwOnFailure(r4)
                com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback$SyncDmpCheckState$getCheckState$state$1 r4 = new com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback$SyncDmpCheckState$getCheckState$state$1
                r1 = 0
                r4.<init>(r1)
                r0.label = r2
                r1 = 3000(0xbb8, double:1.482E-320)
                java.lang.Object r4 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r1, r4, r0)
                if (r4 != r5) goto L_0x0045
                return r5
            L_0x0045:
                com.oplus.dmp.sdk.aiask.AIAskState r4 = (com.oplus.dmp.sdk.aiask.AIAskState) r4
                if (r4 != 0) goto L_0x004b
                com.oplus.dmp.sdk.aiask.NotSupportState r4 = com.oplus.dmp.sdk.aiask.NotSupportState.INSTANCE
            L_0x004b:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback.SyncDmpCheckState.getCheckState(kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ DmpCheckStateResponseCallback(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ DmpCheckStateResponseCallback setUp$default(DmpCheckStateResponseCallback dmpCheckStateResponseCallback, String str, DmpAIAskCallback dmpAIAskCallback, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                dmpAIAskCallback = null;
            }
            return dmpCheckStateResponseCallback.setUp(str, dmpAIAskCallback);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setUp");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0049, code lost:
        if (r8 != false) goto L_0x004d;
     */
    @Override // com.oplus.dmp.sdk.IApiCallback
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onResult(int r12, java.lang.String r13, android.os.Bundle r14) {
        /*
        // Method dump skipped, instructions count: 434
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.dmp.sdk.aiask.DmpCheckStateResponseCallback.onResult(int, java.lang.String, android.os.Bundle):void");
    }

    public final DmpCheckStateResponseCallback setUp(String str, DmpAIAskCallback dmpAIAskCallback) {
        Intrinsics.checkNotNullParameter(str, "method");
        this.method = str;
        if (dmpAIAskCallback == null) {
            dmpAIAskCallback = this.dummyDmpAIAskCallback;
        }
        this.aiAskCallback = dmpAIAskCallback;
        return this;
    }

    public final void tearDown() {
        this.aiAskCallback = this.dummyDmpAIAskCallback;
    }

    private DmpCheckStateResponseCallback() {
        this.method = "";
        DmpCheckStateResponseCallback$dummyDmpAIAskCallback$1 dmpCheckStateResponseCallback$dummyDmpAIAskCallback$1 = new DmpCheckStateResponseCallback$dummyDmpAIAskCallback$1();
        this.dummyDmpAIAskCallback = dmpCheckStateResponseCallback$dummyDmpAIAskCallback$1;
        this.aiAskCallback = dmpCheckStateResponseCallback$dummyDmpAIAskCallback$1;
    }
}
