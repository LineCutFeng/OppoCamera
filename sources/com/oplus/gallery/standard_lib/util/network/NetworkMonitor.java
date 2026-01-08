package com.oplus.gallery.standard_lib.util.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.zt4;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* compiled from: NetworkMonitor.kt */
@SourceDebugExtension({"SMAP\nNetworkMonitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkMonitor.kt\ncom/oplus/gallery/standard_lib/util/network/NetworkMonitor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,408:1\n1#2:409\n*E\n"})
/* loaded from: classes10.dex */
public final class NetworkMonitor {

    /* renamed from: a  reason: collision with root package name */
    public static final ArrayList<b> f15575a = new ArrayList<>();
    public static final ConnectivityManager b;
    public static volatile ConnectType c;
    public static volatile boolean d;
    public static volatile int e;
    public static final MutableSharedFlow<c> f;

    /* compiled from: NetworkMonitor.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/standard_lib/util/network/NetworkMonitor$ConnectType;", "", "(Ljava/lang/String;I)V", "NONE", "MOBILE", EventRuleEntity.ACCEPT_NET_WIFI, "OTHER", "libutil_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class ConnectType extends Enum<ConnectType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ConnectType[] $VALUES;
        public static final ConnectType NONE = new ConnectType("NONE", 0);
        public static final ConnectType MOBILE = new ConnectType("MOBILE", 1);
        public static final ConnectType WIFI = new ConnectType(EventRuleEntity.ACCEPT_NET_WIFI, 2);
        public static final ConnectType OTHER = new ConnectType("OTHER", 3);

        private static final /* synthetic */ ConnectType[] $values() {
            return new ConnectType[]{NONE, MOBILE, WIFI, OTHER};
        }

        static {
            ConnectType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ConnectType(String str, int i) {
        }

        public static EnumEntries<ConnectType> getEntries() {
            return $ENTRIES;
        }

        public static ConnectType valueOf(String str) {
            return (ConnectType) Enum.valueOf(ConnectType.class, str);
        }

        public static ConnectType[] values() {
            return (ConnectType[]) $VALUES.clone();
        }
    }

    /* compiled from: NetworkMonitor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends ConnectivityManager.NetworkCallback {

        /* compiled from: NetworkMonitor.kt */
        /* renamed from: com.oplus.gallery.standard_lib.util.network.NetworkMonitor$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C1021a extends Lambda implements Function0<String> {
            public static final C1021a INSTANCE = new C1021a();

            public C1021a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onAvailable";
            }
        }

        /* compiled from: NetworkMonitor.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ Network $network;
            final /* synthetic */ NetworkCapabilities $networkCapabilities;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Network network, NetworkCapabilities networkCapabilities) {
                super(0);
                this.$network = network;
                this.$networkCapabilities = networkCapabilities;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onCapabilitiesChanged, network = " + this.$network + ", networkCapabilities = " + this.$networkCapabilities;
            }
        }

        /* compiled from: NetworkMonitor.kt */
        @DebugMetadata(c = "com.oplus.gallery.standard_lib.util.network.NetworkMonitor$1$onCapabilitiesChanged$2", f = "NetworkMonitor.kt", i = {}, l = {TsExtractor.TS_STREAM_TYPE_AC3}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ NetworkCapabilities $networkCapabilities;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(NetworkCapabilities networkCapabilities, Continuation<? super c> continuation) {
                super(2, continuation);
                this.$networkCapabilities = networkCapabilities;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.$networkCapabilities, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableSharedFlow<c> mutableSharedFlow = NetworkMonitor.f;
                    c cVar = new c(Boxing.boxInt(2), this.$networkCapabilities);
                    this.label = 1;
                    if (mutableSharedFlow.emit(cVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: NetworkMonitor.kt */
        /* loaded from: classes10.dex */
        public static final class d extends Lambda implements Function0<String> {
            final /* synthetic */ Network $network;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(Network network) {
                super(0);
                this.$network = network;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onLost, network = " + this.$network;
            }
        }

        /* compiled from: NetworkMonitor.kt */
        @DebugMetadata(c = "com.oplus.gallery.standard_lib.util.network.NetworkMonitor$1$onLost$2", f = "NetworkMonitor.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;

            public e(Continuation<? super e> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new e(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableSharedFlow<c> mutableSharedFlow = NetworkMonitor.f;
                    c cVar = new c(Boxing.boxInt(1), null);
                    this.label = 1;
                    if (mutableSharedFlow.emit(cVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: NetworkMonitor.kt */
        /* loaded from: classes10.dex */
        public static final class f extends Lambda implements Function0<String> {
            public static final f INSTANCE = new f();

            public f() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onUnavailable";
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            super.onAvailable(network);
            kg8.c("NetworkMonitor", 3, C1021a.INSTANCE);
            NetworkMonitor.e();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            Intrinsics.checkNotNullParameter(network, "network");
            Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
            super.onCapabilitiesChanged(network, networkCapabilities);
            kg8.c("NetworkMonitor", 3, new b(network, networkCapabilities));
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new c(networkCapabilities, null), 2, null);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            super.onLost(network);
            kg8.c("NetworkMonitor", 3, new d(network));
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new e(null), 2, null);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onUnavailable() {
            super.onUnavailable();
            kg8.c("NetworkMonitor", 3, f.INSTANCE);
        }
    }

    /* compiled from: NetworkMonitor.kt */
    /* loaded from: classes10.dex */
    public interface b {
        void l(ConnectType connectType, boolean z);
    }

    /* compiled from: NetworkMonitor.kt */
    /* loaded from: classes10.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final Integer f15576a;
        public final NetworkCapabilities b;

        public c(Integer num, NetworkCapabilities networkCapabilities) {
            this.f15576a = num;
            this.b = networkCapabilities;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.areEqual(this.f15576a, cVar.f15576a) && Intrinsics.areEqual(this.b, cVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2 = 0;
            Integer num = this.f15576a;
            if (num == null) {
                i = 0;
            } else {
                i = num.hashCode();
            }
            int i3 = i * 31;
            NetworkCapabilities networkCapabilities = this.b;
            if (networkCapabilities != null) {
                i2 = networkCapabilities.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            return "NetworkStatus(networkType=" + this.f15576a + ", networkCapabilities=" + this.b + ')';
        }
    }

    /* compiled from: NetworkMonitor.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z) {
            super(0);
            this.$result = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "addListener :" + this.$result;
        }
    }

    /* compiled from: NetworkMonitor.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "refreshNetState, connectivityManager is null";
        }
    }

    /* compiled from: NetworkMonitor.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ NetworkCapabilities $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(NetworkCapabilities networkCapabilities) {
            super(0);
            this.$it = networkCapabilities;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "refreshNetState, networkCapabilities:" + this.$it;
        }
    }

    /* compiled from: NetworkMonitor.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "refreshNetState, networkCapabilities is null";
        }
    }

    /* compiled from: NetworkMonitor.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "refreshNetState, activeNetwork is null";
        }
    }

    /* compiled from: NetworkMonitor.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeListener fail, " + qi8.a(10, new IllegalArgumentException("removeListener fail"));
        }
    }

    /* compiled from: NetworkMonitor.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("updateStatus, connectType=");
            ArrayList<b> arrayList = NetworkMonitor.f15575a;
            sb.append(NetworkMonitor.c);
            sb.append(", isValidated=");
            sb.append(NetworkMonitor.d);
            return sb.toString();
        }
    }

    static {
        ConnectivityManager connectivityManager;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Object systemService = context.getSystemService("connectivity");
        if (systemService instanceof ConnectivityManager) {
            connectivityManager = (ConnectivityManager) systemService;
        } else {
            connectivityManager = null;
        }
        b = connectivityManager;
        c = ConnectType.NONE;
        e = -1;
        f = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        e();
        if (connectivityManager != null) {
            connectivityManager.registerDefaultNetworkCallback(new a());
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new d(null), 2, null);
    }

    @JvmStatic
    public static final void a(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "listener");
        ArrayList<b> arrayList = f15575a;
        synchronized (arrayList) {
            if (!arrayList.contains(bVar)) {
                kg8.c("NetworkMonitor", 3, new d(arrayList.add(bVar)));
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @JvmStatic
    public static final boolean b() {
        if (c != ConnectType.MOBILE || !d) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean c() {
        if (c != ConnectType.NONE) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean d() {
        if (c != ConnectType.WIFI || !d) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void e() {
        Unit unit;
        ConnectivityManager connectivityManager = b;
        if (connectivityManager == null) {
            kg8.s("NetworkMonitor", 3, null, e.INSTANCE, 4);
            return;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork != null) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities != null) {
                kg8.c("NetworkMonitor", 3, new f(networkCapabilities));
                g(networkCapabilities);
                return;
            }
            kg8.s("NetworkMonitor", 3, null, g.INSTANCE, 4);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.s("NetworkMonitor", 3, null, h.INSTANCE, 4);
        }
        c = ConnectType.NONE;
    }

    @JvmStatic
    public static final void f(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "listener");
        ArrayList<b> arrayList = f15575a;
        synchronized (arrayList) {
            if (!arrayList.remove(bVar)) {
                kg8.H("NetworkMonitor", 3, i.INSTANCE);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0048, code lost:
        if (r0 == null) goto L_0x004a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void g(android.net.NetworkCapabilities r5) {
        /*
            r0 = -1
            r1 = 0
            if (r5 == 0) goto L_0x006f
            r2 = 12
            boolean r2 = r5.hasCapability(r2)
            if (r2 == 0) goto L_0x006f
            boolean r2 = com.oplus.aiunit.vision.bi8.f2380a
            if (r2 == 0) goto L_0x001c
            kotlin.Lazy r0 = com.oplus.aiunit.vision.ci8.i2
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
        L_0x001c:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r2 = r0.intValue()
            r3 = 1
            if (r2 < 0) goto L_0x0033
            kotlin.enums.EnumEntries r4 = com.oplus.gallery.standard_lib.util.network.NetworkMonitor.ConnectType.getEntries()
            int r4 = r4.size()
            if (r2 >= r4) goto L_0x0033
            r2 = r3
            goto L_0x0034
        L_0x0033:
            r2 = r1
        L_0x0034:
            if (r2 == 0) goto L_0x0037
            goto L_0x0038
        L_0x0037:
            r0 = 0
        L_0x0038:
            if (r0 == 0) goto L_0x004a
            int r0 = r0.intValue()
            kotlin.enums.EnumEntries r2 = com.oplus.gallery.standard_lib.util.network.NetworkMonitor.ConnectType.getEntries()
            java.lang.Object r0 = r2.get(r0)
            com.oplus.gallery.standard_lib.util.network.NetworkMonitor$ConnectType r0 = (com.oplus.gallery.standard_lib.util.network.NetworkMonitor.ConnectType) r0
            if (r0 != 0) goto L_0x005e
        L_0x004a:
            boolean r0 = r5.hasTransport(r1)
            if (r0 == 0) goto L_0x0053
            com.oplus.gallery.standard_lib.util.network.NetworkMonitor$ConnectType r0 = com.oplus.gallery.standard_lib.util.network.NetworkMonitor.ConnectType.MOBILE
            goto L_0x005e
        L_0x0053:
            boolean r0 = r5.hasTransport(r3)
            if (r0 == 0) goto L_0x005c
            com.oplus.gallery.standard_lib.util.network.NetworkMonitor$ConnectType r0 = com.oplus.gallery.standard_lib.util.network.NetworkMonitor.ConnectType.WIFI
            goto L_0x005e
        L_0x005c:
            com.oplus.gallery.standard_lib.util.network.NetworkMonitor$ConnectType r0 = com.oplus.gallery.standard_lib.util.network.NetworkMonitor.ConnectType.OTHER
        L_0x005e:
            com.oplus.gallery.standard_lib.util.network.NetworkMonitor.c = r0
            r0 = 16
            boolean r0 = r5.hasCapability(r0)
            com.oplus.gallery.standard_lib.util.network.NetworkMonitor.d = r0
            int r5 = r5.getLinkDownstreamBandwidthKbps()
            com.oplus.gallery.standard_lib.util.network.NetworkMonitor.e = r5
            goto L_0x0077
        L_0x006f:
            com.oplus.gallery.standard_lib.util.network.NetworkMonitor$ConnectType r5 = com.oplus.gallery.standard_lib.util.network.NetworkMonitor.ConnectType.NONE
            com.oplus.gallery.standard_lib.util.network.NetworkMonitor.c = r5
            com.oplus.gallery.standard_lib.util.network.NetworkMonitor.d = r1
            com.oplus.gallery.standard_lib.util.network.NetworkMonitor.e = r0
        L_0x0077:
            boolean r5 = com.oplus.aiunit.vision.bi8.f2380a
            if (r5 == 0) goto L_0x0083
            com.oplus.gallery.standard_lib.util.network.NetworkMonitor$j r5 = com.oplus.gallery.standard_lib.util.network.NetworkMonitor.j.INSTANCE
            java.lang.String r0 = "NetworkMonitor"
            r1 = 3
            com.oplus.aiunit.vision.kg8.c(r0, r1, r5)
        L_0x0083:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.standard_lib.util.network.NetworkMonitor.g(android.net.NetworkCapabilities):void");
    }
}
