package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: TimelineInfo.kt */
@SourceDebugExtension({"SMAP\nTimelineInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineInfo.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelineInfo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,390:1\n1855#2,2:391\n1#3:393\n*S KotlinDebug\n*F\n+ 1 TimelineInfo.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelineInfo\n*L\n167#1:391,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ybm {
    public static final Calendar q = Calendar.getInstance();

    /* renamed from: a  reason: collision with root package name */
    public final x8j f12487a;
    public final List<gam> b;
    public final x62[] c;
    public final vam[] d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final ReentrantReadWriteLock h;
    public volatile boolean i;
    public final ConcurrentHashMap j;
    public int k;
    public int l;
    public final ConcurrentHashMap m;
    public int n;
    public int o;
    public b p;

    /* compiled from: TimelineInfo.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static int a(long j) {
            Calendar calendar = ybm.q;
            calendar.setTimeInMillis(j);
            return (calendar.get(5) * 1) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
        }
    }

    /* compiled from: TimelineInfo.kt */
    /* loaded from: classes8.dex */
    public interface b {
        void e();
    }

    /* compiled from: TimelineInfo.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<gam, Integer> {
        final /* synthetic */ int $order;
        final /* synthetic */ long $timestamp;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j, int i) {
            super(1);
            this.$timestamp = j;
            this.$order = i;
        }

        public final Integer invoke(gam gam) {
            Intrinsics.checkNotNullParameter(gam, "it");
            return Integer.valueOf(MathKt.getSign(gam.c - this.$timestamp) * this.$order);
        }
    }

    public ybm() {
        this(null, null, null, null, false, 63);
    }

    public final int a() {
        ReentrantReadWriteLock.ReadLock readLock = this.h.readLock();
        readLock.lock();
        try {
            int n = n();
            int i = this.f12487a.u;
            return ((n + i) - 1) / RangesKt.coerceAtLeast(i, 1);
        } finally {
            readLock.unlock();
        }
    }

    public final int b(int i) {
        return i / RangesKt.coerceAtLeast(this.f12487a.u, 1);
    }

    public final void c(int i) {
        vam e = e(i);
        if (e != null) {
            vam vam = (vam) this.j.remove(e.getId());
        }
        k(i, null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x004e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int d(int r6, int r7, int r8) {
        /*
            r5 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r5.h
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.lock()
            if (r6 > r7) goto L_0x00ab
            r1 = 1
            r2 = 0
            java.util.List<com.oplus.aiunit.vision.gam> r3 = r5.b
            if (r6 < 0) goto L_0x001c
            int r4 = r3.size()     // Catch: all -> 0x0019
            if (r6 >= r4) goto L_0x001c
            r4 = r1
            goto L_0x001d
        L_0x0019:
            r5 = move-exception
            goto L_0x00a7
        L_0x001c:
            r4 = r2
        L_0x001d:
            if (r4 == 0) goto L_0x00ab
            java.lang.Object r4 = r3.get(r6)     // Catch: all -> 0x0019
            com.oplus.aiunit.vision.gam r4 = (com.oplus.aiunit.vision.gam) r4     // Catch: all -> 0x0019
            kotlin.ranges.IntRange r4 = r4.e     // Catch: all -> 0x0019
            int r4 = r4.getFirst()     // Catch: all -> 0x0019
            if (r8 < r4) goto L_0x00ab
            if (r7 < 0) goto L_0x0036
            int r4 = r3.size()     // Catch: all -> 0x0019
            if (r7 >= r4) goto L_0x0036
            goto L_0x0037
        L_0x0036:
            r1 = r2
        L_0x0037:
            if (r1 == 0) goto L_0x00ab
            java.lang.Object r1 = r3.get(r7)     // Catch: all -> 0x0019
            com.oplus.aiunit.vision.gam r1 = (com.oplus.aiunit.vision.gam) r1     // Catch: all -> 0x0019
            kotlin.ranges.IntRange r1 = r1.e     // Catch: all -> 0x0019
            int r1 = r1.getLast()     // Catch: all -> 0x0019
            if (r8 <= r1) goto L_0x0048
            goto L_0x00ab
        L_0x0048:
            if (r6 != r7) goto L_0x004e
            r0.unlock()
            return r6
        L_0x004e:
            int r1 = r7 - r6
            java.lang.Object r2 = r3.get(r6)     // Catch: all -> 0x0019
            com.oplus.aiunit.vision.gam r2 = (com.oplus.aiunit.vision.gam) r2     // Catch: all -> 0x0019
            kotlin.ranges.IntRange r2 = r2.e     // Catch: all -> 0x0019
            int r2 = r2.getFirst()     // Catch: all -> 0x0019
            int r2 = r8 - r2
            int r2 = r2 * r1
            java.lang.Object r1 = r3.get(r7)     // Catch: all -> 0x0019
            com.oplus.aiunit.vision.gam r1 = (com.oplus.aiunit.vision.gam) r1     // Catch: all -> 0x0019
            kotlin.ranges.IntRange r1 = r1.e     // Catch: all -> 0x0019
            int r1 = r1.getLast()     // Catch: all -> 0x0019
            java.lang.Object r4 = r3.get(r6)     // Catch: all -> 0x0019
            com.oplus.aiunit.vision.gam r4 = (com.oplus.aiunit.vision.gam) r4     // Catch: all -> 0x0019
            kotlin.ranges.IntRange r4 = r4.e     // Catch: all -> 0x0019
            int r4 = r4.getFirst()     // Catch: all -> 0x0019
            int r1 = r1 - r4
            int r2 = r2 / r1
            int r2 = r2 + r6
            java.lang.Object r1 = r3.get(r2)     // Catch: all -> 0x0019
            com.oplus.aiunit.vision.gam r1 = (com.oplus.aiunit.vision.gam) r1     // Catch: all -> 0x0019
            kotlin.ranges.IntRange r1 = r1.e     // Catch: all -> 0x0019
            int r1 = r1.getLast()     // Catch: all -> 0x0019
            if (r8 <= r1) goto L_0x008f
            int r2 = r2 + 1
            int r2 = r5.d(r2, r7, r8)     // Catch: all -> 0x0019
            goto L_0x00a3
        L_0x008f:
            java.lang.Object r7 = r3.get(r2)     // Catch: all -> 0x0019
            com.oplus.aiunit.vision.gam r7 = (com.oplus.aiunit.vision.gam) r7     // Catch: all -> 0x0019
            kotlin.ranges.IntRange r7 = r7.e     // Catch: all -> 0x0019
            int r7 = r7.getFirst()     // Catch: all -> 0x0019
            if (r8 >= r7) goto L_0x00a3
            int r2 = r2 + -1
            int r2 = r5.d(r6, r2, r8)     // Catch: all -> 0x0019
        L_0x00a3:
            r0.unlock()
            return r2
        L_0x00a7:
            r0.unlock()
            throw r5
        L_0x00ab:
            r0.unlock()
            r5 = -1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ybm.d(int, int, int):int");
    }

    public final vam e(int i) {
        boolean z;
        if (i < 0) {
            return null;
        }
        vam[] vamArr = this.d;
        vam vam = vamArr[i % vamArr.length];
        if (vam == null) {
            return null;
        }
        if (vam.getPosition() == i) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return vam;
        }
        return null;
    }

    /* JADX INFO: finally extract failed */
    public final gam f(long j) {
        gam gam;
        List<gam> list = this.b;
        ReentrantReadWriteLock.ReadLock readLock = this.h.readLock();
        readLock.lock();
        try {
            if (list.isEmpty()) {
                readLock.unlock();
                return null;
            } else if (list.size() == 1) {
                gam gam2 = list.get(0);
                readLock.unlock();
                return gam2;
            } else {
                int i = CollectionsKt__CollectionsKt.binarySearch$default(list, 0, 0, new c(j, MathKt.getSign(((gam) CollectionsKt.last((List<? extends Object>) list)).c - ((gam) CollectionsKt.first((List<? extends Object>) list)).c)), 3, (Object) null);
                if (i < 0) {
                    i = -(i + 1);
                }
                if (i <= 0) {
                    gam = (gam) CollectionsKt.first((List<? extends Object>) list);
                } else if (i >= list.size()) {
                    gam = (gam) CollectionsKt.last((List<? extends Object>) list);
                } else {
                    int a2 = a.a(j);
                    int i2 = i - 1;
                    if (Math.min(Math.abs(a.a(list.get(i2).d.getFirst()) - a2), Math.abs(a.a(list.get(i2).d.getLast()) - a2)) <= Math.min(Math.abs(a.a(list.get(i).d.getFirst()) - a2), Math.abs(a.a(list.get(i).d.getLast()) - a2))) {
                        i = i2;
                    }
                    gam = (gam) CollectionsKt.getOrNull(list, i);
                }
                readLock.unlock();
                return gam;
            }
        } catch (Throwable th) {
            readLock.unlock();
            throw th;
        }
    }

    public final gam g(int i) {
        ReentrantReadWriteLock.ReadLock readLock = this.h.readLock();
        readLock.lock();
        try {
            return (gam) CollectionsKt.getOrNull(this.b, i);
        } finally {
            readLock.unlock();
        }
    }

    public final List<gam> h() {
        ReentrantReadWriteLock.ReadLock readLock = this.h.readLock();
        readLock.lock();
        try {
            return CollectionsKt.toList(this.b);
        } finally {
            readLock.unlock();
        }
    }

    public final int i(int i, int i2) {
        IntRange j = j(i2);
        if (w65.j(j)) {
            return -1;
        }
        boolean z = false;
        if (this.f) {
            int k = w65.k(j);
            x8j x8j = this.f12487a;
            int i3 = x8j.c;
            int i4 = ((k + i3) - 1) / i3;
            int first = j.getFirst();
            if (i <= j.getLast() && first <= i) {
                z = true;
            }
            if (z) {
                return ((i4 * x8j.c) - 1) - (i - j.getFirst());
            }
            return -1;
        }
        int first2 = j.getFirst();
        if (i <= j.getLast() && first2 <= i) {
            z = true;
        }
        if (z) {
            return i - j.getFirst();
        }
        return -1;
    }

    public final IntRange j(int i) {
        int i2 = this.f12487a.u;
        return new IntRange(i * i2, RangesKt.coerceAtMost(((i + 1) * i2) - 1, n() - 1));
    }

    public final void k(int i, vam vam) {
        if (i >= 0) {
            vam[] vamArr = this.d;
            vam vam2 = vamArr[i % vamArr.length];
            ConcurrentHashMap concurrentHashMap = this.j;
            if (vam2 != null) {
                vam vam3 = (vam) concurrentHashMap.remove(vam2.getId());
            }
            if (vam != null) {
                concurrentHashMap.put(vam.getId(), vam);
            }
            vamArr[i % vamArr.length] = vam;
        }
    }

    public final void l(int i) {
        if (this.o != i) {
            this.o = i;
            b bVar = this.p;
            if (bVar != null) {
                bVar.e();
            }
        }
    }

    public final gam m(int i) {
        boolean z;
        gam gam;
        boolean z2;
        List<gam> list = this.b;
        ReentrantReadWriteLock.ReadLock readLock = this.h.readLock();
        readLock.lock();
        try {
            int size = list.size();
            int i2 = this.k;
            boolean z3 = true;
            if (i2 < 0 || i2 >= size) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                gam gam2 = list.get(i2);
                IntRange intRange = gam2.e;
                int first = intRange.getFirst();
                if (i > intRange.getLast() || first > i) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    return gam2;
                }
            }
            this.k = d(0, list.size() - 1, i);
            int size2 = list.size();
            int i3 = this.k;
            if (i3 < 0 || i3 >= size2) {
                z3 = false;
            }
            if (z3) {
                gam = list.get(i3);
            } else {
                gam = null;
            }
            return gam;
        } finally {
            readLock.unlock();
        }
    }

    public final int n() {
        int i;
        List<gam> list = this.b;
        ReentrantReadWriteLock.ReadLock readLock = this.h.readLock();
        readLock.lock();
        try {
            if (list.isEmpty()) {
                i = 0;
            } else {
                i = ((gam) CollectionsKt.last((List<? extends Object>) list)).e.getLast() + 1;
            }
            return i;
        } finally {
            readLock.unlock();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("type:");
        sb.append(this.f12487a);
        sb.append(", revert:");
        sb.append(this.f);
        sb.append(", nodeSize:");
        return dic.a(this.b, sb);
    }

    public ybm(x8j x8j, ArrayList arrayList, x62[] x62Arr, vam[] vamArr, boolean z, int i) {
        x8j x8j2 = (i & 1) != 0 ? new x8j(null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, 0, 0, 1048575) : x8j;
        ArrayList arrayList2 = (i & 2) != 0 ? new ArrayList() : arrayList;
        x62[] x62Arr2 = (i & 4) != 0 ? new x62[0] : x62Arr;
        vam[] vamArr2 = (i & 8) != 0 ? new vam[0] : vamArr;
        boolean z2 = (i & 32) != 0 ? true : z;
        Intrinsics.checkNotNullParameter(x8j2, "swConfig");
        Intrinsics.checkNotNullParameter(arrayList2, "timeNodes");
        Intrinsics.checkNotNullParameter(x62Arr2, "activeBlockArray");
        Intrinsics.checkNotNullParameter(vamArr2, "activeViewArray");
        this.f12487a = x8j2;
        this.b = arrayList2;
        this.c = x62Arr2;
        this.d = vamArr2;
        this.e = false;
        this.f = z2;
        this.h = new ReentrantReadWriteLock();
        this.j = new ConcurrentHashMap();
        this.m = new ConcurrentHashMap();
        this.n = -1;
        this.o = -1;
    }
}
