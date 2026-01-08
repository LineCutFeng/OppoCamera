package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: RepairVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.repair.RepairVM$checkNetworkStatus$1", f = "RepairVM.kt", i = {}, l = {354}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class sti extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ rti this$0;

    /* compiled from: RepairVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkNetworkStatus] isWifiConnected";
        }
    }

    /* compiled from: RepairVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkNetworkStatus] DIALOG_MOBILE";
        }
    }

    /* compiled from: RepairVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkNetworkStatus] isMobileConnected";
        }
    }

    /* compiled from: RepairVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkNetworkStatus] DIALOG_NO_NETWORK";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sti(rti rti, Continuation<? super sti> continuation) {
        super(2, continuation);
        this.this$0 = rti;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new sti(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(1200, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (NetworkMonitor.d()) {
            kg8.c("RepairVM", 3, a.INSTANCE);
            this.this$0.r();
        } else if (!NetworkMonitor.b()) {
            kg8.c("RepairVM", 3, d.INSTANCE);
            this.this$0.t(4);
            return Unit.INSTANCE;
        } else if (!vid.c()) {
            kg8.c("RepairVM", 3, b.INSTANCE);
            ogc.a((zfi) this.this$0.l.getValue());
        } else {
            kg8.c("RepairVM", 3, c.INSTANCE);
            this.this$0.r();
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((sti) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
