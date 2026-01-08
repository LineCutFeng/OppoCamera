package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.aiunit.vision.y9e;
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

/* compiled from: PickedYearLayouter.kt */
@SourceDebugExtension({"SMAP\nPickedYearLayouter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedYearLayouter.kt\ncom/oplus/gallery/timelinepage/layouter/PickedYearLayouter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,365:1\n1#2:366\n1855#3,2:367\n*S KotlinDebug\n*F\n+ 1 PickedYearLayouter.kt\ncom/oplus/gallery/timelinepage/layouter/PickedYearLayouter\n*L\n335#1:367,2\n*E\n"})
/* loaded from: classes10.dex */
public final class q6h extends BaseLayouter {
    public final String R;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public q6h(com.oplus.aiunit.vision.glb r3, com.oplus.aiunit.vision.y6h r4, kotlinx.coroutines.CoroutineScope r5) {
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
            java.lang.String r5 = "TIMELINE.PickedYearLayouter#"
            r4.<init>(r5)
            java.lang.String r3 = r3.f4628a
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.R = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q6h.<init>(com.oplus.aiunit.vision.glb, com.oplus.aiunit.vision.y6h, kotlinx.coroutines.CoroutineScope):void");
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final void G(int i, CoroutineScope coroutineScope) {
        int i2;
        boolean z;
        long nanoTime = System.nanoTime();
        int d = d(i, this.d);
        this.H = d;
        glb glb = this.d;
        this.J = d + glb.f;
        float float$default = ExtraMap.getFloat$default(glb.m, "slotRatio", 0.0f, 2, null);
        if (Float.compare(float$default, 0.0f) != 0) {
            i2 = MathKt.roundToInt(((float) this.H) / float$default);
        } else {
            i2 = this.H;
        }
        W(i2);
        int i3 = this.I;
        int i4 = this.i;
        boolean z2 = false;
        String str = this.R;
        if (i3 > i4) {
            float float$default2 = ExtraMap.getFloat$default(this.d.m, "heightMinRatio", 0.0f, 2, null);
            float f = (float) this.H;
            if (Float.compare(float$default2, 0.0f) == 0) {
                float$default2 = 1.0f;
            }
            float f2 = f / float$default2;
            W(RangesKt.coerceAtLeast(this.i - (ExtraMap.getInt$default(this.d.m, "constraintPadding", 0, 2, null) * 2), Math.min(MathKt.roundToInt(f2), this.i)));
            kg8.e(str, "layoutInternal adjust result slotHeight:" + this.I + " viewHeight:" + this.i + " heightMin:" + f2, null);
        }
        ArrayList arrayList = this.L;
        arrayList.clear();
        ReentrantReadWriteLock.ReadLock readLock = this.r.readLock();
        readLock.lock();
        ArrayList arrayList2 = this.q;
        try {
            int size = arrayList2.size();
            int i5 = 0;
            while (i5 < size) {
                if (coroutineScope == null || CoroutineScopeKt.isActive(coroutineScope)) {
                    z = z2;
                } else {
                    z = true;
                }
                if (z) {
                    kg8.e(str, "layoutInternal. layout cancelled.", null);
                    return;
                }
                gam gam = (gam) arrayList2.get(i5);
                okd okd = new okd();
                is1 is1 = new is1(gam.b);
                glb glb2 = this.d;
                Intrinsics.checkNotNullParameter(glb2, "<set-?>");
                is1.b = glb2;
                okd.q = is1;
                okd.a(gam.b);
                int first = gam.e.getFirst();
                okd.h = first;
                okd.i = first;
                okd.b(gam.j);
                if (this.E) {
                    glb glb3 = this.d;
                    int i6 = (i - glb3.l) - ((i5 % glb3.b) * this.J);
                    okd.e = i6;
                    okd.b = i6 - this.H;
                } else {
                    glb glb4 = this.d;
                    int i7 = ((i5 % glb4.b) * this.J) + glb4.l;
                    okd.b = i7;
                    okd.e = i7 + this.H;
                }
                glb glb5 = this.d;
                int i8 = (i5 / glb5.b) * this.K;
                okd.c = i8;
                okd.d = i8;
                int i9 = i8 + this.I;
                okd.f = i9;
                okd.g = i9 + glb5.g;
                arrayList.add(okd);
                i5++;
                z2 = false;
            }
            Unit unit = Unit.INSTANCE;
            readLock.unlock();
            M(arrayList);
            kg8.e(str, "layoutInternal. consume time=" + (System.nanoTime() - nanoTime) + ", timeNodeCount=" + arrayList.size(), null);
        } finally {
            readLock.unlock();
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final void N(boolean z, int i, Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
        okd o = o(i);
        if (o == null || !a0(i, o, rect)) {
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
            if (a0(i, (okd) this.s.get(((IntIterator) it).nextInt()), rect)) {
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
        boolean z4;
        boolean z5;
        Intrinsics.checkNotNullParameter(list, "nodeParams");
        int i3 = this.H;
        boolean z6 = false;
        if (!z && Math.abs(this.D - i) < i3) {
            return false;
        }
        this.D = i;
        int i4 = i - i3;
        int i5 = (i3 * 2) + this.i + i4;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = -1;
        Ref.IntRef intRef3 = new Ref.IntRef();
        intRef3.element = -1;
        Ref.IntRef intRef4 = new Ref.IntRef();
        intRef4.element = -1;
        if ((!list.isEmpty()) && ((okd) CollectionsKt.first((List<? extends Object>) list)).c >= i4 && ((okd) CollectionsKt.last((List<? extends Object>) list)).g <= i5) {
            intRef.element = 0;
            intRef3.element = ((okd) CollectionsKt.first((List<? extends Object>) list)).h;
            intRef2.element = list.size() - 1;
            intRef4.element = ((okd) CollectionsKt.last((List<? extends Object>) list)).i;
        }
        if (list == this.s) {
            i2 = RangesKt.coerceAtLeast(q(i4) - this.d.b, 0);
        } else {
            i2 = 0;
        }
        int size = list.size();
        while (i2 < size) {
            okd okd = list.get(i2);
            if (intRef.element == -1 && okd.g > i4 && okd.c <= i4) {
                intRef.element = i2;
                intRef3.element = okd.h;
            }
            int i6 = i2 + 1;
            if (i6 % this.d.b == 0 || i6 >= list.size()) {
                z4 = true;
            } else {
                z4 = z6;
            }
            if (okd.g < i5 || okd.c >= i5) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (z4 && intRef2.element == -1 && z5) {
                intRef2.element = i2;
                intRef4.element = okd.i;
            }
            if (okd.c > i5) {
                break;
            }
            i2 = i6;
            z6 = false;
        }
        List<okd> list2 = list;
        if (!(!list2.isEmpty()) || intRef.element != -1 || intRef2.element == -1) {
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

    public final int Z(int i, Rect rect) {
        boolean z;
        ArrayList arrayList = this.s;
        boolean isEmpty = arrayList.isEmpty();
        String str = this.R;
        int i2 = -1;
        if (isEmpty) {
            kg8.K(str, "findFinalItem nodeLayoutParams.isEmpty", null);
            return -1;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            }
            okd okd = (okd) CollectionsKt.getOrNull(arrayList, i3);
            if (okd != null) {
                int i4 = okd.c;
                if (i >= okd.g || i4 > i) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    i2 = okd.h;
                    break;
                }
            }
            i3++;
        }
        if (i2 < 0) {
            if (i <= ((okd) CollectionsKt.first((List<? extends Object>) arrayList)).g) {
                i2 = ((okd) CollectionsKt.first((List<? extends Object>) arrayList)).i;
            } else if (i >= ((okd) CollectionsKt.last((List<? extends Object>) arrayList)).c) {
                i2 = ((okd) CollectionsKt.last((List<? extends Object>) arrayList)).i;
            } else {
                kg8.e(str, "findFinalItem y:" + i + " can not find item index", null);
                i2 = 0;
            }
        }
        if (rect != null) {
            N(false, i2, rect);
        }
        return i2;
    }

    public final boolean a0(int i, okd okd, Rect rect) {
        boolean z;
        int i2 = okd.h;
        if (i > okd.i || i2 > i) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return false;
        }
        rect.left = okd.b;
        rect.top = okd.d;
        rect.right = okd.e;
        rect.bottom = okd.f;
        return true;
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final int d(int i, glb glb) {
        Intrinsics.checkNotNullParameter(glb, "config");
        int i2 = glb.f;
        int i3 = glb.b;
        return RangesKt.coerceAtLeast((int) ((float) Math.ceil((double) ((((float) ((i - ((i3 - 1) * i2)) - (glb.l * 2))) * 1.0f) / ((float) i3)))), 1);
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final void j(int i, int i2, boolean z, int i3, y9e y9e) {
        Pair s = BaseLayouter.s(this, i, i2, null, false, false, 60);
        int intValue = ((Number) s.component1()).intValue();
        int intValue2 = ((Number) s.component2()).intValue();
        if (intValue2 != -1 && y9e != null) {
            y9e.a.a(y9e, intValue, intValue2, "elementSlotItem");
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final List<Integer> l(int i, int i2) {
        boolean z;
        boolean z2;
        int i3;
        int i4;
        ArrayList arrayList = new ArrayList();
        int i5 = this.A;
        IntRange intRange = new IntRange(i + i5, i5 + i2);
        IntRange intRange2 = this.n;
        int first = intRange2.getFirst();
        int last = intRange2.getLast();
        if (first <= last) {
            while (true) {
                ArrayList arrayList2 = this.s;
                boolean z3 = true;
                if (first < 0 || first >= arrayList2.size()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    okd okd = (okd) arrayList2.get(first);
                    if (okd.j >= 1) {
                        int first2 = intRange.getFirst();
                        int last2 = intRange.getLast();
                        int i6 = okd.c;
                        if (first2 > i6 || i6 > last2) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z2) {
                            int first3 = intRange.getFirst();
                            int last3 = intRange.getLast();
                            int i7 = okd.g;
                            if (first3 > i7 || i7 > last3) {
                                z3 = false;
                            }
                            if (z3 && (i3 = okd.h) <= (i4 = okd.i)) {
                                while (true) {
                                    arrayList.add(Integer.valueOf(i3));
                                    if (i3 == i4) {
                                        break;
                                    }
                                    i3++;
                                }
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
        return arrayList;
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final Pair r(int i, int i2, Rect rect, boolean z, boolean z2) {
        boolean z3;
        gam gam;
        int i3 = i2 + this.A;
        if (i < 0 || i > this.h) {
            return new Pair(-1, -1);
        }
        if (rect == null) {
            rect = this.F;
        }
        ReentrantReadWriteLock.ReadLock readLock = this.r.readLock();
        readLock.lock();
        try {
            IntRange intRange = this.n;
            int first = intRange.getFirst();
            int last = intRange.getLast();
            if (first <= last) {
                while (true) {
                    okd okd = (okd) CollectionsKt.getOrNull(this.s, first);
                    if (okd != null) {
                        int i4 = okd.d;
                        if (i3 >= okd.f || i4 > i3) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (z3 && (gam = (gam) CollectionsKt.getOrNull(this.q, first)) != null) {
                            int i5 = gam.l;
                            a0(i5, okd, rect);
                            if (rect.contains(i, i3)) {
                                return new Pair(Integer.valueOf(first), Integer.valueOf(i5));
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
            readLock.unlock();
            return new Pair(-1, -1);
        } finally {
            readLock.unlock();
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final String v() {
        return this.R;
    }
}
