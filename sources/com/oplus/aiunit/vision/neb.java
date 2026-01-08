package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import com.oplus.aiunit.vision.oja;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CachePool.kt */
@SourceDebugExtension({"SMAP\nCachePool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CachePool.kt\ncom/oplus/gallery/foundation/opengl2/KeyCachePool\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,212:1\n1#2:213\n1747#3,3:214\n1855#3:224\n1855#3,2:225\n1856#3:227\n372#4,7:217\n*S KotlinDebug\n*F\n+ 1 CachePool.kt\ncom/oplus/gallery/foundation/opengl2/KeyCachePool\n*L\n168#1:214,3\n194#1:224\n195#1:225,2\n194#1:227\n189#1:217,7\n*E\n"})
/* loaded from: classes9.dex */
public final class neb<K, V extends oja> {

    /* renamed from: a  reason: collision with root package name */
    public final int f7569a;
    public final Function1<K, V> b;
    public final Function1<V, Integer> c;
    public final ArrayMap<K, LinkedList<V>> d;
    public final LinkedList<K> e;
    public final leb f;
    public volatile int g;

    public neb() {
        throw null;
    }

    public neb(int i, Function1 function1) {
        jeb jeb = jeb.INSTANCE;
        Intrinsics.checkNotNullParameter(function1, "createFunc");
        Intrinsics.checkNotNullParameter(jeb, "sizeOf");
        this.f7569a = i;
        this.b = function1;
        this.c = jeb;
        this.d = new ArrayMap<>();
        this.e = new LinkedList<>();
        this.f = leb.INSTANCE;
    }

    public final synchronized void a() {
        Collection<LinkedList<V>> values = this.d.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        Iterator<T> it = values.iterator();
        while (it.hasNext()) {
            LinkedList<oja> linkedList = (LinkedList) it.next();
            Intrinsics.checkNotNull(linkedList);
            for (oja oja : linkedList) {
                oja.recycle();
            }
        }
        this.d.clear();
        this.g = 0;
    }

    public final synchronized V b(K k) {
        V v;
        LinkedList<K> linkedList = this.e;
        linkedList.remove(k);
        linkedList.addLast(k);
        LinkedList<V> linkedList2 = this.d.get(k);
        if (linkedList2 == null || (v = linkedList2.poll()) == null) {
            v = this.b.invoke(k);
        } else {
            this.g -= this.c.invoke(v).intValue();
        }
        return v;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x003b A[DONT_GENERATE] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x003d A[Catch: all -> 0x00cc, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0013, B:8:0x001a, B:9:0x001e, B:11:0x0024, B:24:0x003d, B:25:0x0049, B:27:0x0050, B:30:0x0059, B:32:0x0063, B:37:0x006f, B:39:0x0077, B:40:0x008b, B:42:0x0091, B:43:0x009c, B:44:0x00a7, B:46:0x00be, B:47:0x00c5), top: B:52:0x0001 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void c(K r9, V r10) {
        /*
            r8 = this;
            monitor-enter(r8)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)     // Catch: all -> 0x00cc
            androidx.collection.ArrayMap<K, java.util.LinkedList<V extends com.oplus.aiunit.vision.oja>> r0 = r8.d     // Catch: all -> 0x00cc
            java.lang.Object r0 = r0.get(r9)     // Catch: all -> 0x00cc
            java.util.LinkedList r0 = (java.util.LinkedList) r0     // Catch: all -> 0x00cc
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0038
            boolean r3 = r0.isEmpty()     // Catch: all -> 0x00cc
            if (r3 == 0) goto L_0x001a
            goto L_0x0033
        L_0x001a:
            java.util.Iterator r0 = r0.iterator()     // Catch: all -> 0x00cc
        L_0x001e:
            boolean r3 = r0.hasNext()     // Catch: all -> 0x00cc
            if (r3 == 0) goto L_0x0033
            java.lang.Object r3 = r0.next()     // Catch: all -> 0x00cc
            com.oplus.aiunit.vision.oja r3 = (com.oplus.aiunit.vision.oja) r3     // Catch: all -> 0x00cc
            if (r3 != r10) goto L_0x002e
            r3 = r1
            goto L_0x002f
        L_0x002e:
            r3 = r2
        L_0x002f:
            if (r3 == 0) goto L_0x001e
            r0 = r1
            goto L_0x0034
        L_0x0033:
            r0 = r2
        L_0x0034:
            if (r0 != r1) goto L_0x0038
            r0 = r1
            goto L_0x0039
        L_0x0038:
            r0 = r2
        L_0x0039:
            if (r0 == 0) goto L_0x003d
            monitor-exit(r8)
            return
        L_0x003d:
            kotlin.jvm.functions.Function1<V extends com.oplus.aiunit.vision.oja, java.lang.Integer> r0 = r8.c     // Catch: all -> 0x00cc
            java.lang.Object r0 = r0.invoke(r10)     // Catch: all -> 0x00cc
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: all -> 0x00cc
            int r0 = r0.intValue()     // Catch: all -> 0x00cc
        L_0x0049:
            int r3 = r8.g     // Catch: all -> 0x00cc
            int r3 = r3 + r0
            int r4 = r8.f7569a     // Catch: all -> 0x00cc
            if (r3 <= r4) goto L_0x00a7
            java.util.LinkedList<K> r3 = r8.e     // Catch: all -> 0x00cc
            java.lang.Object r3 = r3.peek()     // Catch: all -> 0x00cc
            if (r3 != 0) goto L_0x0059
            goto L_0x00a7
        L_0x0059:
            androidx.collection.ArrayMap<K, java.util.LinkedList<V extends com.oplus.aiunit.vision.oja>> r4 = r8.d     // Catch: all -> 0x00cc
            java.lang.Object r4 = r4.get(r3)     // Catch: all -> 0x00cc
            java.util.LinkedList r4 = (java.util.LinkedList) r4     // Catch: all -> 0x00cc
            if (r4 == 0) goto L_0x006c
            boolean r5 = r4.isEmpty()     // Catch: all -> 0x00cc
            r5 = r5 ^ r1
            if (r5 != r1) goto L_0x006c
            r5 = r1
            goto L_0x006d
        L_0x006c:
            r5 = r2
        L_0x006d:
            if (r5 == 0) goto L_0x009c
            java.lang.Object r5 = r4.pollLast()     // Catch: all -> 0x00cc
            com.oplus.aiunit.vision.oja r5 = (com.oplus.aiunit.vision.oja) r5     // Catch: all -> 0x00cc
            if (r5 == 0) goto L_0x008b
            int r6 = r8.g     // Catch: all -> 0x00cc
            kotlin.jvm.functions.Function1<V extends com.oplus.aiunit.vision.oja, java.lang.Integer> r7 = r8.c     // Catch: all -> 0x00cc
            java.lang.Object r7 = r7.invoke(r5)     // Catch: all -> 0x00cc
            java.lang.Number r7 = (java.lang.Number) r7     // Catch: all -> 0x00cc
            int r7 = r7.intValue()     // Catch: all -> 0x00cc
            int r6 = r6 - r7
            r8.g = r6     // Catch: all -> 0x00cc
            r5.recycle()     // Catch: all -> 0x00cc
        L_0x008b:
            boolean r4 = r4.isEmpty()     // Catch: all -> 0x00cc
            if (r4 == 0) goto L_0x0049
            java.util.LinkedList<K> r4 = r8.e     // Catch: all -> 0x00cc
            r4.remove(r3)     // Catch: all -> 0x00cc
            androidx.collection.ArrayMap<K, java.util.LinkedList<V extends com.oplus.aiunit.vision.oja>> r4 = r8.d     // Catch: all -> 0x00cc
            r4.remove(r3)     // Catch: all -> 0x00cc
            goto L_0x0049
        L_0x009c:
            java.util.LinkedList<K> r4 = r8.e     // Catch: all -> 0x00cc
            r4.remove(r3)     // Catch: all -> 0x00cc
            androidx.collection.ArrayMap<K, java.util.LinkedList<V extends com.oplus.aiunit.vision.oja>> r4 = r8.d     // Catch: all -> 0x00cc
            r4.remove(r3)     // Catch: all -> 0x00cc
            goto L_0x0049
        L_0x00a7:
            int r1 = r8.g     // Catch: all -> 0x00cc
            int r1 = r1 + r0
            r8.g = r1     // Catch: all -> 0x00cc
            java.util.LinkedList<K> r0 = r8.e     // Catch: all -> 0x00cc
            r0.remove(r9)     // Catch: all -> 0x00cc
            r0.addLast(r9)     // Catch: all -> 0x00cc
            androidx.collection.ArrayMap<K, java.util.LinkedList<V extends com.oplus.aiunit.vision.oja>> r0 = r8.d     // Catch: all -> 0x00cc
            com.oplus.aiunit.vision.leb r1 = r8.f     // Catch: all -> 0x00cc
            java.lang.Object r2 = r0.get(r9)     // Catch: all -> 0x00cc
            if (r2 != 0) goto L_0x00c5
            java.lang.Object r2 = r1.invoke()     // Catch: all -> 0x00cc
            r0.put(r9, r2)     // Catch: all -> 0x00cc
        L_0x00c5:
            java.util.LinkedList r2 = (java.util.LinkedList) r2     // Catch: all -> 0x00cc
            r2.offer(r10)     // Catch: all -> 0x00cc
            monitor-exit(r8)
            return
        L_0x00cc:
            r9 = move-exception
            monitor-exit(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.neb.c(java.lang.Object, com.oplus.aiunit.vision.oja):void");
    }
}
