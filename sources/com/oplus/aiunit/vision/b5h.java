package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import com.oplus.gallery.business_lib.seniorpicked.layout.data.Grid;
import com.oplus.gallery.business_lib.seniorpicked.layout.data.PickedDayTypesettingConfig;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;

/* compiled from: PickedDayLayouter.kt */
@SourceDebugExtension({"SMAP\nPickedDayLayouter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedDayLayouter.kt\ncom/oplus/gallery/timelinepage/layouter/PickedDayLayouter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,593:1\n1855#2,2:594\n1045#2:596\n*S KotlinDebug\n*F\n+ 1 PickedDayLayouter.kt\ncom/oplus/gallery/timelinepage/layouter/PickedDayLayouter\n*L\n260#1:594,2\n403#1:596\n*E\n"})
/* loaded from: classes10.dex */
public final class b5h extends BaseLayouter {
    public static final Lazy<ExecutorCoroutineDispatcher> U = LazyKt.lazy(a.INSTANCE);
    public final String R;
    public boolean S;
    public PickedDayTypesettingConfig T;

    /* compiled from: PickedDayLayouter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorCoroutineDispatcher invoke() {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new lwh("TIMELINE.PickedDayLayouter", 0));
            Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            return ExecutorsKt.from(newSingleThreadExecutor);
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public b5h(com.oplus.aiunit.vision.glb r3, kotlinx.coroutines.CoroutineScope r4) {
        /*
            r2 = this;
            kotlinx.coroutines.Dispatchers r0 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlin.Lazy<kotlinx.coroutines.ExecutorCoroutineDispatcher> r0 = com.oplus.aiunit.vision.b5h.U
            java.lang.Object r0 = r0.getValue()
            kotlinx.coroutines.CoroutineDispatcher r0 = (kotlinx.coroutines.CoroutineDispatcher) r0
            java.lang.String r1 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            java.lang.String r1 = "coroutineScope"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            java.lang.String r1 = "dispatcher"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r1 = 0
            r2.<init>(r3, r1, r4, r0)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "TIMELINE.PickedDayLayouter."
            r4.<init>(r0)
            java.lang.String r3 = r3.f4628a
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.R = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.b5h.<init>(com.oplus.aiunit.vision.glb, kotlinx.coroutines.CoroutineScope):void");
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final void G(int i, CoroutineScope coroutineScope) {
        boolean z;
        Number number;
        long nanoTime = System.nanoTime();
        int d = d(i, this.d);
        this.H = d;
        this.J = this.d.f + d;
        W(d);
        ArrayList arrayList = this.L;
        arrayList.clear();
        ReentrantReadWriteLock.ReadLock readLock = this.r.readLock();
        readLock.lock();
        try {
            Iterator it = this.q.iterator();
            int i2 = 0;
            while (true) {
                boolean hasNext = it.hasNext();
                String str = this.R;
                if (hasNext) {
                    gam gam = (gam) it.next();
                    if (coroutineScope == null || CoroutineScopeKt.isActive(coroutineScope)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        kg8.e(str, "layoutInternal. layout cancelled.", null);
                        return;
                    }
                    okd okd = new okd();
                    IntRange intRange = gam.e;
                    int i3 = gam.b;
                    int first = intRange.getFirst();
                    okd.h = first;
                    okd.i = first;
                    okd.b(w65.k(gam.e));
                    okd.b = 0;
                    okd.c = i2;
                    okd.d = i2;
                    okd.e = i;
                    PickedDayTypesettingConfig b0 = b0();
                    if (b0 != null) {
                        number = Float.valueOf(b0.getTotalHeight(okd.j) * ((float) this.J));
                    } else {
                        number = 0;
                    }
                    int intValue = okd.d + number.intValue();
                    okd.f = intValue;
                    okd.g = intValue + this.d.k;
                    f5h f5h = new f5h(i3);
                    glb glb = this.d;
                    Intrinsics.checkNotNullParameter(glb, "<set-?>");
                    f5h.b = glb;
                    f5h.c.set(okd.b, okd.c, okd.e, okd.g);
                    okd.q = f5h;
                    okd.a(i3);
                    i2 = okd.g;
                    arrayList.add(okd);
                } else {
                    Unit unit = Unit.INSTANCE;
                    readLock.unlock();
                    kg8.e(str, "layoutInternal. consume time=" + (System.nanoTime() - nanoTime) + ", timeNodeCount=" + arrayList.size(), null);
                    return;
                }
            }
        } finally {
            readLock.unlock();
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final void N(boolean z, int i, Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
        okd o = o(i);
        if (o == null || !e0(i, o, rect)) {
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
        boolean z2;
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Iterator<Integer> it = this.n.iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            ArrayList arrayList = this.s;
            if (nextInt < 0 || nextInt >= arrayList.size()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 && e0(i, (okd) arrayList.get(nextInt), rect)) {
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
    public final void V(boolean z) {
        if (this.S != z) {
            this.S = z;
            D(this.h, this.i, true);
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    @VisibleForTesting
    public final boolean X(int i, List<okd> list, boolean z) {
        int i2;
        boolean z2;
        IntRange intRange;
        IntRange intRange2;
        boolean z3;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(list, "nodeParams");
        if (list.isEmpty()) {
            return false;
        }
        int roundToInt = MathKt.roundToInt(((float) this.I) * 2.0f);
        if (!z && Math.abs(this.D - i) < roundToInt) {
            return false;
        }
        this.D = i;
        int i5 = i - roundToInt;
        int i6 = (roundToInt * 2) + this.i + i5;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = -1;
        Ref.IntRef intRef3 = new Ref.IntRef();
        intRef3.element = -1;
        Ref.IntRef intRef4 = new Ref.IntRef();
        intRef4.element = -1;
        okd okd = (okd) CollectionsKt.last((List<? extends Object>) list);
        if (((okd) CollectionsKt.first((List<? extends Object>) list)).c >= i5 && okd.g <= i6) {
            intRef.element = 0;
            intRef3.element = ((okd) CollectionsKt.first((List<? extends Object>) list)).h;
            intRef2.element = list.size() - 1;
            intRef4.element = ((okd) CollectionsKt.last((List<? extends Object>) list)).i;
        }
        if (list == this.s) {
            i2 = RangesKt.coerceAtLeast(q(i5), 0);
        } else {
            i2 = 0;
        }
        int size = list.size();
        while (i2 < size) {
            okd okd2 = list.get(i2);
            if (intRef.element == -1 && okd2.g > i5 && okd2.c <= i5) {
                intRef.element = i2;
                float f = ((float) (i5 - okd2.d)) / ((float) this.K);
                int i7 = okd2.h;
                PickedDayTypesettingConfig b0 = b0();
                if (b0 != null) {
                    i4 = b0.findFirstItemBelowByOffset(f, okd2.j);
                } else {
                    i4 = 0;
                }
                int i8 = i7 + i4;
                intRef3.element = i8;
                intRef3.element = RangesKt.coerceAtMost(i8, okd2.i);
            }
            if (intRef2.element == -1 && okd2.g >= i6 && okd2.c < i6) {
                intRef2.element = i2;
                float f2 = ((float) (i6 - okd2.d)) / ((float) this.K);
                int i9 = okd2.h;
                PickedDayTypesettingConfig b02 = b0();
                if (b02 != null) {
                    i3 = b02.findLastItemAboveByOffset(f2, okd2.j);
                } else {
                    i3 = 0;
                }
                int i10 = i9 + i3;
                intRef4.element = i10;
                intRef4.element = RangesKt.coerceAtMost(i10, okd2.i);
            }
            if (intRef2.element != -1) {
                break;
            }
            i2++;
        }
        if (intRef.element != -1 || intRef2.element == -1) {
            z2 = false;
        } else {
            z2 = false;
            intRef.element = 0;
            intRef3.element = ((okd) CollectionsKt.first((List<? extends Object>) list)).h;
        }
        if (intRef.element != -1 && intRef2.element == -1) {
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

    public final int Z(int i, int i2, okd okd) {
        float f;
        int i3;
        if (this.E) {
            int i4 = okd.e;
            int i5 = okd.b;
            f = (float) ((i4 - i5) - (i - i5));
            i3 = this.J;
        } else {
            f = (float) (i - okd.b);
            i3 = this.J;
        }
        float f2 = f / ((float) i3);
        float f3 = ((float) (i2 - okd.d)) / ((float) this.K);
        PickedDayTypesettingConfig b0 = b0();
        if (b0 != null) {
            return b0.findItemIndexByLayoutPosition(f2, f3, okd.j);
        }
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:52:0x012a, code lost:
        r13 = r6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int a0(int r17) {
        /*
        // Method dump skipped, instructions count: 311
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.b5h.a0(int):int");
    }

    public final PickedDayTypesettingConfig b0() {
        if (this.T == null) {
            glb glb = this.d;
            this.T = t5h.b.getValue().b(ExtraMap.getFloat$default(glb.m, "screenRatio", 0.0f, 2, null), glb.b);
        }
        return this.T;
    }

    @VisibleForTesting
    public final boolean c0(int i, Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "itemRect");
        if (rect.width() >= (i - 1) - (this.d.f * 2)) {
            return true;
        }
        return false;
    }

    @VisibleForTesting
    public final boolean d0(int i, Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "itemRect");
        if (rect.width() <= i / 2 || rect.height() < this.H * 2) {
            return false;
        }
        return true;
    }

    public final boolean e0(int i, okd okd, Rect rect) {
        boolean z;
        Grid grid;
        int i2;
        int i3 = okd.h;
        if (i > okd.i || i3 > i) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return false;
        }
        int i4 = i - i3;
        PickedDayTypesettingConfig b0 = b0();
        if (b0 == null || (grid = b0.getGrid(i4, okd.j)) == null) {
            return true;
        }
        float x = grid.getX();
        float y = grid.getY();
        float width = grid.getWidth();
        float height = grid.getHeight();
        if (this.E) {
            int i5 = this.J;
            i2 = (int) (((((float) (okd.e - okd.b)) - (x * ((float) i5))) - (((float) i5) * width)) + ((float) this.d.f));
        } else {
            i2 = (int) (x * ((float) this.J));
        }
        rect.left = i2;
        int i6 = okd.d;
        int i7 = this.K;
        int i8 = i6 + ((int) (y * ((float) i7)));
        rect.top = i8;
        int i9 = i2 + ((int) (width * ((float) this.J)));
        glb glb = this.d;
        rect.right = i9 - glb.f;
        int i10 = i8 + ((int) (height * ((float) i7)));
        rect.bottom = i10;
        if (okd.f - i10 <= this.I) {
            return true;
        }
        rect.bottom = i10 - glb.g;
        return true;
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final void g(int i, int i2) {
        if (!e01.j().e()) {
            this.B = f();
        } else if (i - i2 < this.i) {
            this.A = (S() - i) + this.A;
            this.B = f() + (S() - i);
        } else {
            this.B = f();
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final void j(int i, int i2, boolean z, int i3, y9e y9e) {
        okd okd;
        boolean z2;
        Rect rect = this.F;
        if (i >= 0 && i <= this.h) {
            int i4 = i2 + this.A;
            ReentrantReadWriteLock.ReadLock readLock = this.r.readLock();
            readLock.lock();
            try {
                IntRange intRange = this.n;
                int first = intRange.getFirst();
                int last = intRange.getLast();
                if (first <= last) {
                    while (true) {
                        gam gam = (gam) CollectionsKt.getOrNull(this.q, first);
                        if (!(gam == null || (okd = (okd) CollectionsKt.getOrNull(this.s, first)) == null)) {
                            int i5 = okd.d;
                            if (i4 >= okd.f || i5 > i4) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                is1 is1 = okd.q;
                                Intrinsics.checkNotNull(is1, "null cannot be cast to non-null type com.oplus.gallery.timelinepage.layouter.PickedDayNodeDecoration");
                                f5h f5h = (f5h) is1;
                                O(false, first, rect);
                                int i6 = i - rect.left;
                                int i7 = i4 - rect.top;
                                if (f5h.d.contains(i6, i7)) {
                                    if (y9e != null) {
                                        y9e.G1(first, -1, "elementTitle", new Bundle());
                                    }
                                    return;
                                } else if (f5h.e.contains(i6, i7)) {
                                    if (y9e != null) {
                                        y9e.G1(first, -1, "elementSubTitle", new Bundle());
                                    }
                                    return;
                                } else if (rmn.b(i3) || !gam.a() || !f5h.a(f5h.c).contains(i6, i7)) {
                                    int Z = okd.h + Z(i, i4, okd);
                                    if (Z != -1) {
                                        if (y9e != null) {
                                            y9e.G1(first, Z, "elementSlotItem", new Bundle());
                                        }
                                        return;
                                    }
                                } else {
                                    if (y9e != null) {
                                        y9e.G1(first, -1, "elementRemainButton", new Bundle());
                                    }
                                    return;
                                }
                            }
                        }
                        if (first == last) {
                            break;
                        }
                        first++;
                    }
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                readLock.unlock();
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final List<Integer> l(int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        PickedDayTypesettingConfig b0 = b0();
        if (b0 == null) {
            return new ArrayList();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int first = this.p.getFirst();
        int i3 = this.A;
        IntRange intRange = new IntRange(i3 + i, i3 + i2);
        int i4 = (int) ((((double) this.i) * 0.45d) + ((double) this.A));
        IntRange intRange2 = this.n;
        int first2 = intRange2.getFirst();
        int last = intRange2.getLast();
        if (first2 <= last) {
            while (true) {
                ArrayList arrayList = this.s;
                if (first2 < 0 || first2 >= arrayList.size()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    okd okd = (okd) arrayList.get(first2);
                    int i5 = okd.h;
                    int i6 = okd.i;
                    if (first > i6 || i5 > first) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        int i7 = first - i5;
                        int min = Math.min(i6, this.p.getLast());
                        for (Integer num : b0.findHighScoreIndex(new IntRange(i7, min - okd.h), okd.j)) {
                            int intValue = num.intValue();
                            int i8 = okd.h + intValue;
                            Grid grid = b0.getGrid(intValue, okd.j);
                            int y = (int) ((grid.getY() * ((float) this.K)) + ((float) okd.d));
                            int height = (int) (((grid.getHeight() + grid.getY()) * ((float) this.K)) + ((float) okd.d));
                            int abs = Math.abs(i4 - ((int) (((grid.getHeight() * ((float) this.K)) / ((float) 2)) + ((float) y))));
                            int first3 = intRange.getFirst();
                            if (y > intRange.getLast() || first3 > y) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            if (z3) {
                                int first4 = intRange.getFirst();
                                if (height > intRange.getLast() || first4 > height) {
                                    z4 = false;
                                } else {
                                    z4 = true;
                                }
                                if (z4) {
                                    linkedHashMap.put(Integer.valueOf(i8), Integer.valueOf(abs));
                                }
                            }
                        }
                        first = min + 1;
                    }
                    if (first > this.p.getLast()) {
                        break;
                    }
                }
                if (first2 == last) {
                    break;
                }
                first2++;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (!linkedHashMap.isEmpty()) {
            for (Map.Entry entry : CollectionsKt.sortedWith(linkedHashMap.entrySet(), new c5h())) {
                arrayList2.add(entry.getKey());
            }
        }
        return arrayList2;
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final int m(int i) {
        Integer num;
        Grid grid;
        okd o = o(i);
        if (o != null) {
            PickedDayTypesettingConfig b0 = b0();
            if (b0 == null || (grid = b0.getGrid(i - o.h, o.j)) == null) {
                num = null;
            } else {
                num = Integer.valueOf(grid.getType());
            }
            if (num != null) {
                return num.intValue();
            }
        }
        return -1;
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final Pair r(int i, int i2, Rect rect, boolean z, boolean z2) {
        okd okd;
        boolean z3;
        if (i < 0 || i > this.h) {
            if (rect != null) {
                Intrinsics.checkNotNullParameter(rect, "<this>");
                rect.left = -10000000;
                rect.top = -10000000;
                rect.right = -10000000;
                rect.bottom = -10000000;
            }
            return new Pair(-1, -1);
        }
        int i3 = i2 + this.A;
        IntRange intRange = this.n;
        int first = intRange.getFirst();
        int last = intRange.getLast();
        if (first <= last) {
            while (true) {
                ArrayList arrayList = this.s;
                boolean z4 = true;
                if (first < 0 || first >= arrayList.size()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3) {
                    okd = (okd) arrayList.get(first);
                    int i4 = okd.d;
                    if (i3 >= okd.f || i4 > i3) {
                        z4 = false;
                    }
                    if (z4) {
                        break;
                    }
                }
                if (first == last) {
                    break;
                }
                first++;
            }
        }
        okd = null;
        if (okd != null) {
            int Z = Z(i, i3, okd) + okd.h;
            if (rect != null) {
                e0(Z, okd, rect);
            }
            return new Pair(Integer.valueOf(okd.f8095a), Integer.valueOf(Z));
        }
        if (rect != null) {
            Intrinsics.checkNotNullParameter(rect, "<this>");
            rect.left = -10000000;
            rect.top = -10000000;
            rect.right = -10000000;
            rect.bottom = -10000000;
        }
        return new Pair(-1, -1);
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final boolean u() {
        return this.S;
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final String v() {
        return this.R;
    }
}
