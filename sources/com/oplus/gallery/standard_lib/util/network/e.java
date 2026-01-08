package com.oplus.gallery.standard_lib.util.network;

import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: NetworkMonitor.kt */
@DebugMetadata(c = "com.oplus.gallery.standard_lib.util.network.NetworkMonitor$startValidatedNetworkSwitchedListening$2", f = "NetworkMonitor.kt", i = {0, 0, 0, 0}, l = {368}, m = "invokeSuspend", n = {"$this$launch", "isNetworkChanged", "listener", "currentPollingCount"}, s = {"L$0", "L$1", "L$2", "I$0"})
@SourceDebugExtension({"SMAP\nNetworkMonitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkMonitor.kt\ncom/oplus/gallery/standard_lib/util/network/NetworkMonitor$startValidatedNetworkSwitchedListening$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,408:1\n1#2:409\n*E\n"})
/* loaded from: classes10.dex */
public final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Boolean, Unit> $onValidatedNetworkSwitched;
    final /* synthetic */ int $pollingCount;
    final /* synthetic */ long $pollingIntervalMs;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* compiled from: NetworkMonitor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "startValidatedNetworkSwitchedListening, cancelled";
        }
    }

    /* compiled from: NetworkMonitor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "startValidatedNetworkSwitchedListening, switched to new validated network";
        }
    }

    /* compiled from: NetworkMonitor.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "startValidatedNetworkSwitchedListening, no validated network switch detected";
        }
    }

    /* compiled from: NetworkMonitor.kt */
    /* loaded from: classes10.dex */
    public static final class d implements NetworkMonitor.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Ref.BooleanRef f15578a;
        public final /* synthetic */ NetworkMonitor.ConnectType b;
        public final /* synthetic */ boolean c;

        /* compiled from: NetworkMonitor.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("startValidatedNetworkSwitchedListening, onNetworkChange, connectType: ");
                ArrayList<NetworkMonitor.b> arrayList = NetworkMonitor.f15575a;
                sb.append(NetworkMonitor.c);
                sb.append(", isValidated: ");
                sb.append(NetworkMonitor.d);
                return sb.toString();
            }
        }

        public d(Ref.BooleanRef booleanRef, NetworkMonitor.ConnectType connectType, boolean z) {
            this.f15578a = booleanRef;
            this.b = connectType;
            this.c = z;
        }

        @Override // com.oplus.gallery.standard_lib.util.network.NetworkMonitor.b
        public final void l(NetworkMonitor.ConnectType connectType, boolean z) {
            boolean z2;
            Intrinsics.checkNotNullParameter(connectType, "connectType");
            kg8.c("NetworkMonitor", 3, a.INSTANCE);
            if (this.b == connectType && this.c == z) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.f15578a.element = z2;
            if (z2) {
                NetworkMonitor.f(this);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(int i, long j, Function1<? super Boolean, Unit> function1, Continuation<? super e> continuation) {
        super(2, continuation);
        this.$pollingCount = i;
        this.$pollingIntervalMs = j;
        this.$onValidatedNetworkSwitched = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        e eVar = new e(this.$pollingCount, this.$pollingIntervalMs, this.$onValidatedNetworkSwitched, continuation);
        eVar.L$0 = obj;
        return eVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x008a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 0
            r3 = 3
            java.lang.String r4 = "NetworkMonitor"
            r5 = 1
            if (r1 == 0) goto L_0x0029
            if (r1 != r5) goto L_0x0021
            int r1 = r11.I$0
            java.lang.Object r6 = r11.L$2
            com.oplus.gallery.standard_lib.util.network.e$d r6 = (com.oplus.gallery.standard_lib.util.network.e.d) r6
            java.lang.Object r7 = r11.L$1
            kotlin.jvm.internal.Ref$BooleanRef r7 = (kotlin.jvm.internal.Ref.BooleanRef) r7
            java.lang.Object r8 = r11.L$0
            kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
            kotlin.ResultKt.throwOnFailure(r12)
            goto L_0x005e
        L_0x0021:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x0029:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.L$0
            kotlinx.coroutines.CoroutineScope r12 = (kotlinx.coroutines.CoroutineScope) r12
            kotlin.jvm.internal.Ref$BooleanRef r1 = new kotlin.jvm.internal.Ref$BooleanRef
            r1.<init>()
            java.util.ArrayList<com.oplus.gallery.standard_lib.util.network.NetworkMonitor$b> r6 = com.oplus.gallery.standard_lib.util.network.NetworkMonitor.f15575a
            com.oplus.gallery.standard_lib.util.network.NetworkMonitor$ConnectType r6 = com.oplus.gallery.standard_lib.util.network.NetworkMonitor.c
            boolean r7 = com.oplus.gallery.standard_lib.util.network.NetworkMonitor.d
            com.oplus.gallery.standard_lib.util.network.e$d r8 = new com.oplus.gallery.standard_lib.util.network.e$d
            r8.<init>(r1, r6, r7)
            com.oplus.gallery.standard_lib.util.network.NetworkMonitor.a(r8)
            r7 = r1
            r1 = r2
            r6 = r8
            r8 = r12
        L_0x0047:
            int r12 = r11.$pollingCount
            if (r1 >= r12) goto L_0x008a
            long r9 = r11.$pollingIntervalMs
            r11.L$0 = r8
            r11.L$1 = r7
            r11.L$2 = r6
            r11.I$0 = r1
            r11.label = r5
            java.lang.Object r12 = kotlinx.coroutines.DelayKt.delay(r9, r11)
            if (r12 != r0) goto L_0x005e
            return r0
        L_0x005e:
            boolean r12 = kotlinx.coroutines.CoroutineScopeKt.isActive(r8)
            if (r12 != 0) goto L_0x006f
            com.oplus.gallery.standard_lib.util.network.e$a r11 = com.oplus.gallery.standard_lib.util.network.e.a.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r4, r3, r11)
            com.oplus.gallery.standard_lib.util.network.NetworkMonitor.f(r6)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L_0x006f:
            boolean r12 = r7.element
            if (r12 == 0) goto L_0x0088
            boolean r12 = com.oplus.gallery.standard_lib.util.network.NetworkMonitor.d
            if (r12 == 0) goto L_0x0088
            com.oplus.gallery.standard_lib.util.network.e$b r12 = com.oplus.gallery.standard_lib.util.network.e.b.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r4, r3, r12)
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r11 = r11.$onValidatedNetworkSwitched
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            r11.invoke(r12)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L_0x0088:
            int r1 = r1 + r5
            goto L_0x0047
        L_0x008a:
            com.oplus.gallery.standard_lib.util.network.NetworkMonitor.f(r6)
            com.oplus.gallery.standard_lib.util.network.e$c r12 = com.oplus.gallery.standard_lib.util.network.e.c.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r4, r3, r12)
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r11 = r11.$onValidatedNetworkSwitched
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            r11.invoke(r12)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.standard_lib.util.network.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
