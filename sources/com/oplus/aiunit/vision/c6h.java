package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: PickedMonthLayouter.kt */
@SourceDebugExtension({"SMAP\nPickedMonthLayouter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedMonthLayouter.kt\ncom/oplus/gallery/timelinepage/layouter/PickedMonthLayouter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,357:1\n1855#2,2:358\n1#3:360\n*S KotlinDebug\n*F\n+ 1 PickedMonthLayouter.kt\ncom/oplus/gallery/timelinepage/layouter/PickedMonthLayouter\n*L\n256#1:358,2\n*E\n"})
/* loaded from: classes10.dex */
public final class c6h extends BaseLayouter {
    public final String R;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public c6h(com.oplus.aiunit.vision.glb r3, com.oplus.aiunit.vision.d6h r4, kotlinx.coroutines.CoroutineScope r5) {
        /*
            r2 = this;
            kotlinx.coroutines.Dispatchers r0 = kotlinx.coroutines.Dispatchers.INSTANCE
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            kotlin.Lazy<kotlinx.coroutines.ExecutorCoroutineDispatcher> r0 = com.oplus.gallery.business_lib.timeline.layout.BaseLayouter.Q
            java.lang.Object r0 = r0.getValue()
            kotlinx.coroutines.CoroutineDispatcher r0 = (kotlinx.coroutines.CoroutineDispatcher) r0
            java.lang.String r1 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            java.lang.String r1 = "coroutineScope"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            java.lang.String r1 = "dispatcher"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r2.<init>(r3, r4, r5, r0)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "TIMELINE.PickedMonthLayouter#"
            r4.<init>(r5)
            java.lang.String r3 = r3.f4628a
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.R = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.c6h.<init>(com.oplus.aiunit.vision.glb, com.oplus.aiunit.vision.d6h, kotlinx.coroutines.CoroutineScope):void");
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final void G(int i, CoroutineScope coroutineScope) {
        int i2;
        boolean z;
        Rect rect;
        long nanoTime = System.nanoTime();
        int d = d(i, this.d);
        this.H = d;
        glb glb = this.d;
        this.J = d + glb.f;
        Throwable th = null;
        float float$default = ExtraMap.getFloat$default(glb.m, "slotRatio", 0.0f, 2, null);
        if (Float.compare(float$default, 0.0f) != 0) {
            i2 = MathKt.roundToInt(((float) this.H) / float$default);
        } else {
            i2 = this.H;
        }
        W(i2);
        ArrayList arrayList = this.L;
        arrayList.clear();
        ReentrantReadWriteLock.ReadLock readLock = this.r.readLock();
        readLock.lock();
        ArrayList arrayList2 = this.q;
        try {
            int size = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                String str = this.R;
                if (i3 < size) {
                    if (coroutineScope == null || CoroutineScopeKt.isActive(coroutineScope)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        kg8.e(str, "layoutInternal. layout cancelled.", th);
                        return;
                    }
                    gam gam = (gam) arrayList2.get(i3);
                    okd okd = new okd();
                    okd.c = i4;
                    int i5 = gam.b;
                    IntRange intRange = gam.e;
                    is1 is1 = new is1(i5);
                    glb glb2 = this.d;
                    Intrinsics.checkNotNullParameter(glb2, "<set-?>");
                    is1.b = glb2;
                    okd.q = is1;
                    okd.a(gam.b);
                    int first = intRange.getFirst();
                    okd.h = first;
                    okd.i = first;
                    okd.b(w65.k(intRange));
                    int ceil = (int) ((float) Math.ceil((double) (((float) okd.j) / ((float) this.d.b))));
                    okd.p = ceil;
                    okd.o = (okd.n + ceil) - 1;
                    glb glb3 = this.d;
                    int i6 = glb3.l;
                    okd.b = i6;
                    int i7 = i4 + glb3.i;
                    okd.d = i7;
                    okd.e = i - i6;
                    int coerceAtLeast = i7 + RangesKt.coerceAtLeast((this.K * ceil) - glb3.g, 0);
                    okd.f = coerceAtLeast;
                    i4 = coerceAtLeast + this.d.k;
                    okd.g = i4;
                    is1 is12 = okd.q;
                    if (!(is12 == null || (rect = is12.c) == null)) {
                        rect.set(okd.b, okd.c, okd.e, i4);
                    }
                    arrayList.add(okd);
                    i3++;
                    th = null;
                } else {
                    Unit unit = Unit.INSTANCE;
                    readLock.unlock();
                    M(arrayList);
                    kg8.e(str, "layoutInternal. consume time=" + (System.nanoTime() - nanoTime) + ", timeNodeCount=" + arrayList.size(), null);
                    return;
                }
            }
        } finally {
            readLock.unlock();
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final kq1 K(int i) {
        return new v6h(i);
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final void N(boolean z, int i, Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
        okd o = o(i);
        if (o == null || !Z(i, o, rect)) {
            Intrinsics.checkNotNullParameter(rect, "<this>");
            rect.left = -10000000;
            rect.top = -10000000;
            rect.right = -10000000;
            rect.bottom = -10000000;
        } else if (z) {
            rect.offset(0, -this.A);
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final void P(boolean z, int i, Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Iterator<Integer> it = this.n.iterator();
        while (it.hasNext()) {
            if (Z(i, (okd) this.s.get(((IntIterator) it).nextInt()), rect)) {
                if (z) {
                    rect.offset(0, -this.A);
                    return;
                }
                return;
            }
        }
        Intrinsics.checkNotNullParameter(rect, "<this>");
        rect.left = -10000000;
        rect.top = -10000000;
        rect.right = -10000000;
        rect.bottom = -10000000;
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final boolean X(int i, List<okd> list, boolean z) {
        int i2;
        boolean z2;
        IntRange intRange;
        IntRange intRange2;
        boolean z3;
        Intrinsics.checkNotNullParameter(list, "nodeParams");
        int i3 = this.H;
        if (!z && Math.abs(this.D - i) < i3) {
            return false;
        }
        this.D = i;
        int i4 = i - i3;
        int i5 = (i3 * 2) + this.i + i4;
        Ref.IntRef intRef = new Ref.IntRef();
        int i6 = -1;
        intRef.element = -1;
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = -1;
        Ref.IntRef intRef3 = new Ref.IntRef();
        intRef3.element = -1;
        Ref.IntRef intRef4 = new Ref.IntRef();
        intRef4.element = -1;
        int i7 = 1;
        if ((!list.isEmpty()) && ((okd) CollectionsKt.first((List<? extends Object>) list)).c >= i4 && ((okd) CollectionsKt.last((List<? extends Object>) list)).g <= i5) {
            intRef.element = 0;
            intRef3.element = ((okd) CollectionsKt.first((List<? extends Object>) list)).h;
            intRef2.element = list.size() - 1;
            intRef4.element = ((okd) CollectionsKt.last((List<? extends Object>) list)).i;
        }
        if (list == this.s) {
            i2 = RangesKt.coerceAtLeast(q(i4), 0);
        } else {
            i2 = 0;
        }
        int size = list.size();
        while (i2 < size) {
            okd okd = list.get(i2);
            if (intRef.element == i6 && okd.g > i4 && okd.c <= i4) {
                intRef.element = i2;
                int intValue = (((Number) tgc.f(Integer.valueOf((i4 - okd.d) / this.K), 0, Integer.valueOf(okd.p - i7))).intValue() * this.d.b) + okd.h;
                intRef3.element = intValue;
                intRef3.element = RangesKt.coerceAtMost(intValue, okd.i);
            }
            if (intRef2.element == i6 && okd.g >= i5 && okd.c < i5) {
                intRef2.element = i2;
                int intValue2 = (((((Number) tgc.f(Integer.valueOf((i5 - okd.d) / this.K), 0, Integer.valueOf(okd.p - 1))).intValue() + 1) * this.d.b) + okd.h) - 1;
                intRef4.element = intValue2;
                intRef4.element = RangesKt.coerceAtMost(intValue2, okd.i);
            }
            i6 = -1;
            if (intRef2.element != -1) {
                break;
            }
            i2++;
            i7 = 1;
        }
        List<okd> list2 = list;
        if (!(!list2.isEmpty()) || intRef.element != i6 || intRef2.element == i6) {
            z2 = false;
        } else {
            z2 = false;
            intRef.element = 0;
            intRef3.element = ((okd) CollectionsKt.first((List<? extends Object>) list)).h;
        }
        if ((!list2.isEmpty()) && intRef.element != -1 && intRef2.element == -1) {
            intRef2.element = list.size() - 1;
            intRef4.element = ((okd) CollectionsKt.last((List<? extends Object>) list)).i;
        }
        if (intRef.element == -1 || intRef2.element == -1) {
            IntRange.Companion companion = IntRange.Companion;
            IntRange empty = companion.getEMPTY();
            intRange = companion.getEMPTY();
            intRange2 = empty;
        } else {
            intRange2 = new IntRange(intRef.element, intRef2.element);
            intRange = new IntRange(intRef3.element, intRef4.element);
        }
        if (!Intrinsics.areEqual(this.n, intRange2)) {
            Intrinsics.checkNotNullParameter(intRange2, "<set-?>");
            this.n = intRange2;
            z3 = true;
        } else {
            z3 = z2;
        }
        if (!Intrinsics.areEqual(this.p, intRange)) {
            Intrinsics.checkNotNullParameter(intRange, "<set-?>");
            this.p = intRange;
            z3 = true;
        }
        if (z3 || z) {
            return true;
        }
        return z2;
    }

    public final boolean Z(int i, okd okd, Rect rect) {
        boolean z;
        int i2;
        int i3 = okd.h;
        int i4 = okd.i;
        if (i > i4 || i3 > i) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return false;
        }
        int i5 = i - i3;
        glb glb = this.d;
        int i6 = glb.b;
        int i7 = i5 % i6;
        int i8 = i5 / i6;
        if (i6 == 2 && i == i4 && i7 == 0) {
            rect.left = okd.b;
            int i9 = okd.d;
            int i10 = this.K;
            int i11 = (i8 * i10) + i9;
            rect.top = i11;
            rect.right = okd.e;
            rect.bottom = (i10 - glb.g) + i11;
            return true;
        }
        if (this.E) {
            i2 = (okd.e - (i7 * this.J)) - this.H;
        } else {
            i2 = okd.b + (i7 * this.J);
        }
        rect.left = i2;
        int i12 = okd.d;
        int i13 = this.K;
        int i14 = (i8 * i13) + i12;
        rect.top = i14;
        rect.right = i2 + this.H;
        rect.bottom = (i13 - glb.g) + i14;
        return true;
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final int d(int i, glb glb) {
        Intrinsics.checkNotNullParameter(glb, "config");
        int i2 = glb.f;
        int i3 = glb.b;
        return RangesKt.coerceAtLeast((int) ((float) Math.ceil((double) ((((float) ((i - ((i3 - 1) * i2)) - (glb.l * 2))) * 1.0f) / ((float) i3)))), 1);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0042, code lost:
        if (r7 == true) goto L_0x0046;
     */
    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(int r8, int r9, boolean r10, int r11, com.oplus.aiunit.vision.y9e r12) {
        /*
            r7 = this;
            int r10 = r7.A
            int r10 = r10 + r9
            android.graphics.Rect r3 = r7.F
            r4 = 0
            r5 = 0
            r6 = 56
            r0 = r7
            r1 = r8
            r2 = r9
            kotlin.Pair r9 = com.oplus.gallery.business_lib.timeline.layout.BaseLayouter.s(r0, r1, r2, r3, r4, r5, r6)
            java.lang.Object r11 = r9.component1()
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            java.lang.Object r9 = r9.component2()
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r0 = -1
            if (r9 == r0) goto L_0x0057
            com.oplus.aiunit.vision.kq1 r0 = r7.h(r9)
            com.oplus.aiunit.vision.v6h r0 = (com.oplus.aiunit.vision.v6h) r0
            if (r0 == 0) goto L_0x0032
            android.graphics.Rect r0 = r0.c
            goto L_0x0033
        L_0x0032:
            r0 = 0
        L_0x0033:
            if (r0 == 0) goto L_0x0045
            android.graphics.Rect r7 = r7.F
            int r1 = r7.left
            int r8 = r8 - r1
            int r7 = r7.top
            int r10 = r10 - r7
            boolean r7 = r0.contains(r8, r10)
            r8 = 1
            if (r7 != r8) goto L_0x0045
            goto L_0x0046
        L_0x0045:
            r8 = 0
        L_0x0046:
            if (r8 == 0) goto L_0x0050
            if (r12 == 0) goto L_0x004f
            java.lang.String r7 = "elementTitle"
            com.oplus.aiunit.vision.y9e.a.a(r12, r11, r9, r7)
        L_0x004f:
            return
        L_0x0050:
            if (r12 == 0) goto L_0x0057
            java.lang.String r7 = "elementSlotItem"
            com.oplus.aiunit.vision.y9e.a.a(r12, r11, r9, r7)
        L_0x0057:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.c6h.j(int, int, boolean, int, com.oplus.aiunit.vision.y9e):void");
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final List<Integer> l(int i, int i2) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        IntRange intRange = new IntRange(i, i2);
        IntRange intRange2 = this.p;
        int first = intRange2.getFirst();
        int last = intRange2.getLast();
        if (first <= last) {
            while (true) {
                boolean z2 = true;
                Rect rect = this.F;
                N(true, first, rect);
                int first2 = intRange.getFirst();
                int last2 = intRange.getLast();
                int i3 = rect.top;
                if (first2 > i3 || i3 > last2) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    int first3 = intRange.getFirst();
                    int last3 = intRange.getLast();
                    int i4 = rect.bottom;
                    if (first3 > i4 || i4 > last3) {
                        z2 = false;
                    }
                    if (z2) {
                        arrayList.add(Integer.valueOf(first));
                    }
                }
                if (first == last) {
                    break;
                }
                first++;
            }
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final Pair r(int i, int i2, Rect rect, boolean z, boolean z2) {
        boolean z3;
        int i3;
        int i4;
        int i5 = i2 + this.A;
        if (i < 0 || i > this.h) {
            return new Pair(-1, -1);
        }
        if (rect == null) {
            rect = this.F;
        }
        IntRange intRange = this.n;
        int first = intRange.getFirst();
        int last = intRange.getLast();
        if (first <= last) {
            while (true) {
                okd okd = (okd) CollectionsKt.getOrNull(this.s, first);
                if (okd != null) {
                    int i6 = okd.d;
                    if (i5 >= okd.f || i6 > i5) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3 && (i3 = okd.h) <= (i4 = okd.i)) {
                        while (true) {
                            Z(i3, okd, rect);
                            if (!rect.contains(i, i5)) {
                                if (i3 == i4) {
                                    break;
                                }
                                i3++;
                            } else {
                                return new Pair(Integer.valueOf(first), Integer.valueOf(i3));
                            }
                        }
                    }
                }
                if (first == last) {
                    break;
                }
                first++;
            }
        }
        return new Pair(-1, -1);
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final String v() {
        return this.R;
    }
}
