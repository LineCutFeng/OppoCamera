package com.oplus.gallery.standard_lib.util.network;

import com.oplus.aiunit.vision.u4c;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: NetworkMonitor.kt */
@DebugMetadata(c = "com.oplus.gallery.standard_lib.util.network.NetworkMonitor$notifyNetworkChange$1", f = "NetworkMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nNetworkMonitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkMonitor.kt\ncom/oplus/gallery/standard_lib/util/network/NetworkMonitor$notifyNetworkChange$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,408:1\n1855#2,2:409\n*S KotlinDebug\n*F\n+ 1 NetworkMonitor.kt\ncom/oplus/gallery/standard_lib/util/network/NetworkMonitor$notifyNetworkChange$1\n*L\n272#1:409,2\n*E\n"})
/* loaded from: classes10.dex */
public final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    /* compiled from: NetworkMonitor.kt */
    /* renamed from: com.oplus.gallery.standard_lib.util.network.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C1022a extends Lambda implements Function0<String> {
        public static final C1022a INSTANCE = new C1022a();

        public C1022a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("notifyNetworkChange listeners.size:");
            u4c.b(NetworkMonitor.f15575a, sb, ", connectType:");
            ArrayList<NetworkMonitor.b> arrayList = NetworkMonitor.f15575a;
            sb.append(NetworkMonitor.c);
            sb.append(", isValidated:");
            sb.append(NetworkMonitor.d);
            return sb.toString();
        }
    }

    public a(Continuation<? super a> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a(continuation);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List, T] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r3.label
            if (r3 != 0) goto L_0x0049
            kotlin.jvm.internal.Ref$ObjectRef r3 = com.oplus.aiunit.vision.ou8.b(r4)
            java.util.ArrayList<com.oplus.gallery.standard_lib.util.network.NetworkMonitor$b> r4 = com.oplus.gallery.standard_lib.util.network.NetworkMonitor.f15575a
            monitor-enter(r4)
            boolean r0 = com.oplus.aiunit.vision.bi8.f2380a     // Catch: all -> 0x0046
            if (r0 == 0) goto L_0x001a
            java.lang.String r0 = "NetworkMonitor"
            com.oplus.gallery.standard_lib.util.network.a$a r1 = com.oplus.gallery.standard_lib.util.network.a.C1022a.INSTANCE     // Catch: all -> 0x0046
            r2 = 3
            com.oplus.aiunit.vision.kg8.c(r0, r2, r1)     // Catch: all -> 0x0046
        L_0x001a:
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r4)     // Catch: all -> 0x0046
            r3.element = r0     // Catch: all -> 0x0046
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0046
            monitor-exit(r4)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L_0x0043
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r3 = r0.iterator()
        L_0x002d:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0043
            java.lang.Object r4 = r3.next()
            com.oplus.gallery.standard_lib.util.network.NetworkMonitor$b r4 = (com.oplus.gallery.standard_lib.util.network.NetworkMonitor.b) r4
            java.util.ArrayList<com.oplus.gallery.standard_lib.util.network.NetworkMonitor$b> r0 = com.oplus.gallery.standard_lib.util.network.NetworkMonitor.f15575a
            com.oplus.gallery.standard_lib.util.network.NetworkMonitor$ConnectType r0 = com.oplus.gallery.standard_lib.util.network.NetworkMonitor.c
            boolean r1 = com.oplus.gallery.standard_lib.util.network.NetworkMonitor.d
            r4.l(r0, r1)
            goto L_0x002d
        L_0x0043:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        L_0x0046:
            r3 = move-exception
            monitor-exit(r4)
            throw r3
        L_0x0049:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.standard_lib.util.network.a.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
