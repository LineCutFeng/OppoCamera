package com.oplus.aiunit.vision;

import com.oplus.backup.sdk.common.utils.ModuleType;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PageManagementVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.pagecontainer.PageManagementVM$onStrategySelected$2", f = "PageManagementVM.kt", i = {0, 1, 1, 2, 3, 4, 5}, l = {271, 274, 281, ModuleType.TYPE_CLOCK, 295, 302}, m = "invokeSuspend", n = {"curStrategyID", "curStrategyID", "detectingResult", "curStrategyID", "curStrategyID", "curStrategyID", "curStrategyID"}, s = {"L$0", "L$0", "L$1", "L$0", "L$0", "L$0", "L$0"})
/* loaded from: classes10.dex */
public final class ppe extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $strategyID;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ npe this$0;

    /* compiled from: PageManagementVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Integer $curStrategyID;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Integer num) {
            super(0);
            this.$curStrategyID = num;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onStrategySelected: curStrategyID = " + this.$curStrategyID;
        }
    }

    /* compiled from: PageManagementVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Integer $curPageLevel;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Integer num) {
            super(0);
            this.$curPageLevel = num;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onStrategySelected] is same level page, curPageLevel = " + this.$curPageLevel;
        }
    }

    /* compiled from: PageManagementVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onStrategySelected: intercepted by HDR Loss Warning.";
        }
    }

    /* compiled from: PageManagementVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onStrategySelected: intercepted by Common Supportability Checking.";
        }
    }

    /* compiled from: PageManagementVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onStrategySelected: intercepted by Component Supportability Checking.";
        }
    }

    /* compiled from: PageManagementVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onStrategySelected: intercepted by olive Loss Warning.";
        }
    }

    /* compiled from: PageManagementVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onStrategySelected: intercepted by Watermark Removing.";
        }
    }

    /* compiled from: PageManagementVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ Integer $curStrategyID;
        final /* synthetic */ Integer $newStrategyID;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Integer num, Integer num2) {
            super(0);
            this.$curStrategyID = num;
            this.$newStrategyID = num2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onStrategySelected: curId: " + this.$curStrategyID + " vs newId: " + this.$newStrategyID;
        }
    }

    /* compiled from: PageManagementVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onStrategySelected: Switching to same page or old page is changed, ignore enter sub.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ppe(npe npe, int i2, Continuation<? super ppe> continuation) {
        super(2, continuation);
        this.this$0 = npe;
        this.$strategyID = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ppe(this.this$0, this.$strategyID, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:116:0x0296  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x029e  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x02e8  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x02f0  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x033a  */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x0342  */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x038d  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x0395  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0140  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0145 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x014e  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0156  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
        // Method dump skipped, instructions count: 1010
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ppe.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ppe) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
