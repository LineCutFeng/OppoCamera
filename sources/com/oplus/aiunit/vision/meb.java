package com.oplus.aiunit.vision;

import android.util.ArrayMap;
import com.oplus.aiunit.vision.nja;
import java.util.LinkedList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CachePool.kt */
@SourceDebugExtension({"SMAP\nCachePool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CachePool.kt\ncom/oplus/tbluniformeditor/common/opengl2/KeyCachePool\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,199:1\n1747#2,3:200\n1855#2:210\n1855#2,2:211\n1856#2:213\n361#3,7:203\n*S KotlinDebug\n*F\n+ 1 CachePool.kt\ncom/oplus/tbluniformeditor/common/opengl2/KeyCachePool\n*L\n168#1:200,3\n191#1:210\n192#1:211,2\n191#1:213\n186#1:203,7\n*E\n"})
/* loaded from: classes12.dex */
public final class meb<K, V extends nja> {

    /* renamed from: a  reason: collision with root package name */
    public final int f7149a;
    public final Function1<K, V> b;
    public final Function1<V, Integer> c;
    public final ArrayMap<K, LinkedList<V>> d;
    public final keb e;
    public volatile int f;

    public meb() {
        throw null;
    }

    public meb(int i, Function1 function1) {
        ieb ieb = ieb.INSTANCE;
        Intrinsics.checkNotNullParameter(function1, "createFunc");
        Intrinsics.checkNotNullParameter(ieb, "sizeOf");
        this.f7149a = i;
        this.b = function1;
        this.c = ieb;
        this.d = new ArrayMap<>();
        this.e = keb.INSTANCE;
    }

    public final synchronized V a(K k) {
        V v;
        LinkedList<V> linkedList = this.d.get(k);
        if (linkedList == null || (v = linkedList.poll()) == null) {
            v = this.b.invoke(k);
        } else {
            this.f -= this.c.invoke(v).intValue();
        }
        return v;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: android.util.ArrayMap<K, java.util.LinkedList<V extends com.oplus.aiunit.vision.nja>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0033, code lost:
        if (r0 == true) goto L_0x0037;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void b(K r7, V r8) {
        /*
            r6 = this;
            monitor-enter(r6)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)     // Catch: all -> 0x00a7
            android.util.ArrayMap<K, java.util.LinkedList<V extends com.oplus.aiunit.vision.nja>> r0 = r6.d     // Catch: all -> 0x00a7
            java.lang.Object r0 = r0.get(r7)     // Catch: all -> 0x00a7
            java.util.LinkedList r0 = (java.util.LinkedList) r0     // Catch: all -> 0x00a7
            r1 = 0
            if (r0 == 0) goto L_0x0036
            boolean r2 = r0.isEmpty()     // Catch: all -> 0x00a7
            r3 = 1
            if (r2 == 0) goto L_0x0019
            goto L_0x0032
        L_0x0019:
            java.util.Iterator r0 = r0.iterator()     // Catch: all -> 0x00a7
        L_0x001d:
            boolean r2 = r0.hasNext()     // Catch: all -> 0x00a7
            if (r2 == 0) goto L_0x0032
            java.lang.Object r2 = r0.next()     // Catch: all -> 0x00a7
            com.oplus.aiunit.vision.nja r2 = (com.oplus.aiunit.vision.nja) r2     // Catch: all -> 0x00a7
            if (r2 != r8) goto L_0x002d
            r2 = r3
            goto L_0x002e
        L_0x002d:
            r2 = r1
        L_0x002e:
            if (r2 == 0) goto L_0x001d
            r0 = r3
            goto L_0x0033
        L_0x0032:
            r0 = r1
        L_0x0033:
            if (r0 != r3) goto L_0x0036
            goto L_0x0037
        L_0x0036:
            r3 = r1
        L_0x0037:
            if (r3 == 0) goto L_0x003b
            monitor-exit(r6)
            return
        L_0x003b:
            kotlin.jvm.functions.Function1<V extends com.oplus.aiunit.vision.nja, java.lang.Integer> r0 = r6.c     // Catch: all -> 0x00a7
            java.lang.Object r0 = r0.invoke(r8)     // Catch: all -> 0x00a7
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: all -> 0x00a7
            int r0 = r0.intValue()     // Catch: all -> 0x00a7
        L_0x0047:
            int r2 = r6.f     // Catch: all -> 0x00a7
            int r2 = r2 + r0
            int r3 = r6.f7149a     // Catch: all -> 0x00a7
            if (r2 <= r3) goto L_0x008a
            android.util.ArrayMap<K, java.util.LinkedList<V extends com.oplus.aiunit.vision.nja>> r2 = r6.d     // Catch: all -> 0x00a7
            java.lang.Object r2 = r2.valueAt(r1)     // Catch: all -> 0x00a7
            java.util.LinkedList r2 = (java.util.LinkedList) r2     // Catch: all -> 0x00a7
            int r3 = r2.size()     // Catch: all -> 0x00a7
            if (r3 <= 0) goto L_0x0084
            java.lang.Object r3 = r2.pollLast()     // Catch: all -> 0x00a7
            com.oplus.aiunit.vision.nja r3 = (com.oplus.aiunit.vision.nja) r3     // Catch: all -> 0x00a7
            if (r3 == 0) goto L_0x0078
            int r4 = r6.f     // Catch: all -> 0x00a7
            kotlin.jvm.functions.Function1<V extends com.oplus.aiunit.vision.nja, java.lang.Integer> r5 = r6.c     // Catch: all -> 0x00a7
            java.lang.Object r5 = r5.invoke(r3)     // Catch: all -> 0x00a7
            java.lang.Number r5 = (java.lang.Number) r5     // Catch: all -> 0x00a7
            int r5 = r5.intValue()     // Catch: all -> 0x00a7
            int r4 = r4 - r5
            r6.f = r4     // Catch: all -> 0x00a7
            r3.recycle()     // Catch: all -> 0x00a7
        L_0x0078:
            boolean r2 = r2.isEmpty()     // Catch: all -> 0x00a7
            if (r2 == 0) goto L_0x0047
            android.util.ArrayMap<K, java.util.LinkedList<V extends com.oplus.aiunit.vision.nja>> r2 = r6.d     // Catch: all -> 0x00a7
            r2.removeAt(r1)     // Catch: all -> 0x00a7
            goto L_0x0047
        L_0x0084:
            android.util.ArrayMap<K, java.util.LinkedList<V extends com.oplus.aiunit.vision.nja>> r2 = r6.d     // Catch: all -> 0x00a7
            r2.removeAt(r1)     // Catch: all -> 0x00a7
            goto L_0x0047
        L_0x008a:
            int r1 = r6.f     // Catch: all -> 0x00a7
            int r1 = r1 + r0
            r6.f = r1     // Catch: all -> 0x00a7
            android.util.ArrayMap<K, java.util.LinkedList<V extends com.oplus.aiunit.vision.nja>> r0 = r6.d     // Catch: all -> 0x00a7
            com.oplus.aiunit.vision.keb r1 = r6.e     // Catch: all -> 0x00a7
            java.lang.Object r2 = r0.get(r7)     // Catch: all -> 0x00a7
            if (r2 != 0) goto L_0x00a0
            java.lang.Object r2 = r1.invoke()     // Catch: all -> 0x00a7
            r0.put(r7, r2)     // Catch: all -> 0x00a7
        L_0x00a0:
            java.util.LinkedList r2 = (java.util.LinkedList) r2     // Catch: all -> 0x00a7
            r2.offer(r8)     // Catch: all -> 0x00a7
            monitor-exit(r6)
            return
        L_0x00a7:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.meb.b(java.lang.Object, com.oplus.aiunit.vision.nja):void");
    }
}
