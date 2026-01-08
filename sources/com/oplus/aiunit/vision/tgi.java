package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.text.TextUtils;
import android.util.ArraySet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ReceiverStore.kt */
@SourceDebugExtension({"SMAP\nReceiverStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReceiverStore.kt\ncom/oplus/gallery/foundation/uikit/broadcast/bus/ReceiverStore\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,162:1\n372#2,7:163\n1#3:170\n215#4,2:171\n1855#5,2:173\n*S KotlinDebug\n*F\n+ 1 ReceiverStore.kt\ncom/oplus/gallery/foundation/uikit/broadcast/bus/ReceiverStore\n*L\n40#1:163,7\n142#1:171,2\n155#1:173,2\n*E\n"})
/* loaded from: classes9.dex */
public final class tgi {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f10345a = new LinkedHashMap();
    public final LinkedHashSet b = new LinkedHashSet();

    public final void a(ske ske) {
        Intrinsics.checkNotNullParameter(ske, "originalReceiver");
        synchronized (this.b) {
            if (!TextUtils.isEmpty(ske.b)) {
                CollectionsKt.removeAll(this.b, new rgi(ske));
            } else if (ske.c != null) {
                CollectionsKt.removeAll(this.b, new sgi(ske));
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0022, code lost:
        if ((!r3.isEmpty()) == true) goto L_0x0026;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(java.lang.String r4) {
        /*
            r3 = this;
            java.util.LinkedHashMap r0 = r3.f10345a
            monitor-enter(r0)
            boolean r1 = android.text.TextUtils.isEmpty(r4)     // Catch: all -> 0x0028
            r2 = 1
            if (r1 == 0) goto L_0x0013
            java.util.LinkedHashMap r3 = r3.f10345a     // Catch: all -> 0x0028
            boolean r3 = r3.isEmpty()     // Catch: all -> 0x0028
            if (r3 != 0) goto L_0x0025
            goto L_0x0026
        L_0x0013:
            java.util.LinkedHashMap r3 = r3.f10345a     // Catch: all -> 0x0028
            java.lang.Object r3 = r3.get(r4)     // Catch: all -> 0x0028
            android.util.ArraySet r3 = (android.util.ArraySet) r3     // Catch: all -> 0x0028
            if (r3 == 0) goto L_0x0025
            boolean r3 = r3.isEmpty()     // Catch: all -> 0x0028
            r3 = r3 ^ r2
            if (r3 != r2) goto L_0x0025
            goto L_0x0026
        L_0x0025:
            r2 = 0
        L_0x0026:
            monitor-exit(r0)
            return r2
        L_0x0028:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tgi.b(java.lang.String):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x004f A[EDGE_INSN: B:32:0x004f->B:24:0x004f ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean c(com.oplus.aiunit.vision.ske r8) {
        /*
            r7 = this;
            java.lang.String r0 = "originalReceiver"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.util.LinkedHashSet r0 = r7.b
            monitor-enter(r0)
            java.util.LinkedHashSet r7 = r7.b     // Catch: all -> 0x0055
            java.util.Iterator r7 = r7.iterator()     // Catch: all -> 0x0055
        L_0x000e:
            boolean r1 = r7.hasNext()     // Catch: all -> 0x0055
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x004e
            java.lang.Object r1 = r7.next()     // Catch: all -> 0x0055
            r4 = r1
            com.oplus.aiunit.vision.ske r4 = (com.oplus.aiunit.vision.ske) r4     // Catch: all -> 0x0055
            java.lang.String r5 = r4.b     // Catch: all -> 0x0055
            boolean r5 = android.text.TextUtils.isEmpty(r5)     // Catch: all -> 0x0055
            if (r5 != 0) goto L_0x003c
            java.lang.String r5 = r4.b     // Catch: all -> 0x0055
            java.lang.String r6 = r8.b     // Catch: all -> 0x0055
            boolean r5 = android.text.TextUtils.equals(r5, r6)     // Catch: all -> 0x0055
            if (r5 == 0) goto L_0x004a
            android.content.BroadcastReceiver r4 = r4.c     // Catch: all -> 0x0055
            if (r4 == 0) goto L_0x0048
            android.content.BroadcastReceiver r5 = r8.c     // Catch: all -> 0x0055
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)     // Catch: all -> 0x0055
            if (r4 == 0) goto L_0x004a
            goto L_0x0048
        L_0x003c:
            android.content.BroadcastReceiver r5 = r8.c     // Catch: all -> 0x0055
            if (r5 == 0) goto L_0x004a
            android.content.BroadcastReceiver r4 = r4.c     // Catch: all -> 0x0055
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)     // Catch: all -> 0x0055
            if (r4 == 0) goto L_0x004a
        L_0x0048:
            r4 = r2
            goto L_0x004b
        L_0x004a:
            r4 = r3
        L_0x004b:
            if (r4 == 0) goto L_0x000e
            goto L_0x004f
        L_0x004e:
            r1 = 0
        L_0x004f:
            if (r1 == 0) goto L_0x0052
            goto L_0x0053
        L_0x0052:
            r2 = r3
        L_0x0053:
            monitor-exit(r0)
            return r2
        L_0x0055:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tgi.c(com.oplus.aiunit.vision.ske):boolean");
    }

    public final void d(String str, BroadcastReceiver broadcastReceiver) {
        Intrinsics.checkNotNullParameter(str, "hostId");
        Intrinsics.checkNotNullParameter(broadcastReceiver, "receiver");
        synchronized (this.f10345a) {
            ArraySet arraySet = (ArraySet) this.f10345a.get(str);
            if (arraySet != null && arraySet.remove(broadcastReceiver) && arraySet.isEmpty()) {
                this.f10345a.remove(str);
            }
        }
    }
}
