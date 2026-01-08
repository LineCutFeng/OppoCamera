package com.oplus.aiunit.vision;

import android.graphics.Rect;
import androidx.annotation.CheckResult;
import androidx.annotation.VisibleForTesting;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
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
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: BlockLayouter.kt */
@SourceDebugExtension({"SMAP\nBlockLayouter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockLayouter.kt\ncom/oplus/gallery/business_lib/timeline/layout/BlockLayouter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,825:1\n1#2:826\n1855#3,2:827\n1855#3,2:829\n*S KotlinDebug\n*F\n+ 1 BlockLayouter.kt\ncom/oplus/gallery/business_lib/timeline/layout/BlockLayouter\n*L\n623#1:827,2\n645#1:829,2\n*E\n"})
/* loaded from: classes8.dex */
public class e72 extends BaseLayouter {
    public final String R;
    public final ArrayList S;

    /* compiled from: BlockLayouter.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;
        final /* synthetic */ e72 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, e72 e72) {
            super(0);
            this.$startTime = j;
            this.this$0 = e72;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("layoutInternal. consume time=");
            mu7.b(System.nanoTime(), this.$startTime, sb, ", timeNodeCount=");
            return z53.b(this.this$0.L, sb);
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e72(com.oplus.aiunit.vision.glb r3, com.oplus.aiunit.vision.bme r4, kotlinx.coroutines.CoroutineScope r5, int r6) {
        /*
            r2 = this;
            r0 = r6 & 2
            r1 = 0
            if (r0 == 0) goto L_0x0006
            r4 = r1
        L_0x0006:
            r0 = r6 & 4
            if (r0 == 0) goto L_0x000c
            com.oplus.aiunit.vision.y41 r5 = com.oplus.aiunit.vision.y41.f12395a
        L_0x000c:
            r6 = r6 & 8
            if (r6 == 0) goto L_0x0020
            kotlinx.coroutines.Dispatchers r6 = kotlinx.coroutines.Dispatchers.INSTANCE
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.Lazy<kotlinx.coroutines.ExecutorCoroutineDispatcher> r6 = com.oplus.gallery.business_lib.timeline.layout.BaseLayouter.Q
            java.lang.Object r6 = r6.getValue()
            r1 = r6
            kotlinx.coroutines.CoroutineDispatcher r1 = (kotlinx.coroutines.CoroutineDispatcher) r1
        L_0x0020:
            r2.<init>(r3, r4, r5, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.e72.<init>(com.oplus.aiunit.vision.glb, com.oplus.aiunit.vision.bme, kotlinx.coroutines.CoroutineScope, int):void");
    }

    public static final void u0(List list, Ref.IntRef intRef, Ref.IntRef intRef2, Ref.IntRef intRef3) {
        intRef.element = list.size() - 1;
        intRef2.element = ((okd) CollectionsKt.last((List<? extends Object>) list)).l;
        intRef3.element = ((okd) CollectionsKt.last((List<? extends Object>) list)).i;
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public void G(int i, CoroutineScope coroutineScope) {
        IntProgression intProgression;
        Rect rect;
        boolean z;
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
            int i3 = 0;
            while (it.hasNext()) {
                gam gam = (gam) it.next();
                if (coroutineScope == null || CoroutineScopeKt.isActive(coroutineScope)) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    kg8.e(v(), "layoutInternal. layout cancelled.", null);
                    return;
                }
                okd okd = new okd();
                int i4 = gam.b;
                IntRange intRange = gam.e;
                ocm ocm = new ocm(i4);
                glb glb = this.d;
                Intrinsics.checkNotNullParameter(glb, "<set-?>");
                ocm.b = glb;
                okd.q = ocm;
                okd.a(gam.b);
                int first = intRange.getFirst();
                okd.h = first;
                okd.i = first;
                okd.b(w65.k(intRange));
                okd.k = i2;
                okd.l = i2;
                glb glb2 = this.d;
                int ceil = (int) ((float) Math.ceil((double) (((float) okd.j) / ((float) (glb2.b * glb2.c)))));
                okd.m = ceil;
                okd.l = (okd.k + ceil) - 1;
                i2 += ceil;
                okd.n = i3;
                okd.o = i3;
                int ceil2 = (int) ((float) Math.ceil((double) (((float) okd.j) / ((float) this.d.b))));
                okd.p = ceil2;
                okd.o = (okd.n + ceil2) - 1;
                i3 += ceil2;
                arrayList.add(okd);
            }
            Unit unit = Unit.INSTANCE;
            readLock.unlock();
            if (this.f) {
                intProgression = RangesKt___RangesKt.reversed(CollectionsKt.getIndices(arrayList));
            } else {
                intProgression = CollectionsKt.getIndices(arrayList);
            }
            int first2 = intProgression.getFirst();
            int last = intProgression.getLast();
            int step = intProgression.getStep();
            if ((step > 0 && first2 <= last) || (step < 0 && last <= first2)) {
                int i5 = 0;
                while (true) {
                    okd okd2 = (okd) arrayList.get(first2);
                    okd2.b = 0;
                    okd2.c = i5;
                    glb glb3 = this.d;
                    int i6 = i5 + glb3.i;
                    okd2.d = i6;
                    okd2.e = i;
                    int i7 = this.I;
                    int i8 = okd2.p;
                    int i9 = glb3.g;
                    int coerceAtLeast = RangesKt.coerceAtLeast(((i7 + i9) * i8) - i9, 0) + i6;
                    okd2.f = coerceAtLeast;
                    okd2.g = coerceAtLeast;
                    if (first2 == intProgression.getLast()) {
                        okd2.g += this.d.k;
                    }
                    is1 is1 = okd2.q;
                    if (!(is1 == null || (rect = is1.c) == null)) {
                        rect.set(okd2.b, okd2.c, okd2.e, okd2.g);
                    }
                    i5 = okd2.g;
                    if (first2 == last) {
                        break;
                    }
                    first2 += step;
                }
            }
            M(arrayList);
            kg8.c(v(), 3, new a(nanoTime, this));
        } finally {
            readLock.unlock();
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public void N(boolean z, int i, Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
        okd o = o(i);
        if (o == null || !n0(i, o, rect)) {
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
    public void P(boolean z, int i, Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Iterator<Integer> it = this.n.iterator();
        while (it.hasNext()) {
            if (n0(i, (okd) this.s.get(((IntIterator) it).nextInt()), rect)) {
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
    @VisibleForTesting
    public boolean X(int i, List<okd> list, boolean z) {
        int i2;
        int i3;
        int i4;
        boolean z2;
        int i5;
        IntRange intRange;
        IntRange intRange2;
        IntRange intRange3;
        boolean z3;
        int i6;
        int i7;
        Object obj;
        Object obj2;
        List<okd> list2 = list;
        Intrinsics.checkNotNullParameter(list2, "nodeParams");
        int roundToInt = MathKt.roundToInt(x() * ((float) this.I));
        if (!z && Math.abs(this.D - i) < roundToInt) {
            return false;
        }
        this.D = i;
        int i8 = i - roundToInt;
        int i9 = (roundToInt * 2) + this.i + i8;
        Ref.IntRef intRef = new Ref.IntRef();
        int i10 = -1;
        intRef.element = -1;
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = -1;
        Ref.IntRef intRef3 = new Ref.IntRef();
        intRef3.element = -1;
        Ref.IntRef intRef4 = new Ref.IntRef();
        intRef4.element = -1;
        Ref.IntRef intRef5 = new Ref.IntRef();
        intRef5.element = -1;
        Ref.IntRef intRef6 = new Ref.IntRef();
        intRef6.element = -1;
        if (!list2.isEmpty()) {
            if (this.f) {
                obj = CollectionsKt.last((List<? extends Object>) list);
            } else {
                obj = CollectionsKt.first((List<? extends Object>) list);
            }
            okd okd = (okd) obj;
            if (this.f) {
                obj2 = CollectionsKt.first((List<? extends Object>) list);
            } else {
                obj2 = CollectionsKt.last((List<? extends Object>) list);
            }
            okd okd2 = (okd) obj2;
            if (okd.c >= i8 && okd2.g <= i9) {
                intRef.element = 0;
                intRef3.element = ((okd) CollectionsKt.first((List<? extends Object>) list)).k;
                intRef5.element = ((okd) CollectionsKt.first((List<? extends Object>) list)).h;
                u0(list2, intRef2, intRef4, intRef6);
            }
        }
        int i11 = this.I;
        glb glb = this.d;
        int i12 = (i11 + glb.g) * glb.c;
        if (this.f) {
            i2 = i9;
        } else {
            i2 = i8;
        }
        if (list2 == this.s) {
            i3 = RangesKt.coerceAtLeast(q(i2), 0);
        } else {
            i3 = 0;
        }
        int size = list.size();
        while (true) {
            if (i3 >= size) {
                i4 = i10;
                break;
            }
            okd okd3 = list2.get(i3);
            if (!this.f) {
                i7 = size;
                if (intRef.element != -1 || okd3.g <= i8 || okd3.c > i8) {
                    i6 = i8;
                } else {
                    intRef.element = i3;
                    int intValue = ((Number) tgc.f(Integer.valueOf((i8 - okd3.d) / i12), 0, Integer.valueOf(okd3.m - 1))).intValue();
                    intRef3.element = okd3.k + intValue;
                    int i13 = okd3.h;
                    glb glb2 = this.d;
                    i6 = i8;
                    int i14 = (glb2.b * glb2.c * intValue) + i13;
                    intRef5.element = i14;
                    intRef5.element = RangesKt.coerceAtMost(i14, okd3.i);
                }
            } else {
                i6 = i8;
                i7 = size;
            }
            if (!this.f && intRef2.element == -1 && okd3.g >= i9 && okd3.c < i9) {
                intRef2.element = i3;
                int intValue2 = ((Number) tgc.f(Integer.valueOf((i9 - okd3.d) / i12), 0, Integer.valueOf(okd3.m - 1))).intValue();
                intRef4.element = okd3.k + intValue2;
                int i15 = okd3.h;
                glb glb3 = this.d;
                int i16 = (((glb3.b * glb3.c) * (intValue2 + 1)) + i15) - 1;
                intRef6.element = i16;
                intRef6.element = RangesKt.coerceAtMost(i16, okd3.i);
            }
            if (this.f && intRef.element == -1 && okd3.g >= i9 && okd3.c < i9) {
                intRef.element = i3;
                int intValue3 = ((Number) tgc.f(Integer.valueOf((i9 - okd3.d) / i12), 0, Integer.valueOf(okd3.m - 1))).intValue();
                intRef3.element = okd3.l - intValue3;
                int i17 = okd3.i;
                glb glb4 = this.d;
                int i18 = (i17 - ((glb4.b * glb4.c) * (intValue3 + 1))) + 1;
                intRef5.element = i18;
                intRef5.element = RangesKt.coerceAtLeast(i18, okd3.h);
            }
            if (this.f && intRef2.element == -1) {
                if (okd3.g <= i6 || okd3.c > i6) {
                    i6 = i6;
                } else {
                    intRef2.element = i3;
                    int intValue4 = ((Number) tgc.f(Integer.valueOf((i6 - okd3.d) / i12), 0, Integer.valueOf(okd3.m - 1))).intValue();
                    intRef4.element = okd3.l - intValue4;
                    int i19 = okd3.i;
                    glb glb5 = this.d;
                    i6 = i6;
                    int i20 = i19 - ((glb5.b * glb5.c) * intValue4);
                    intRef6.element = i20;
                    intRef6.element = RangesKt.coerceAtLeast(i20, okd3.h);
                }
            }
            i4 = -1;
            if (intRef2.element != -1) {
                break;
            }
            i3++;
            i10 = -1;
            size = i7;
            i8 = i6;
            list2 = list;
        }
        List<okd> list3 = list;
        if (!(!list3.isEmpty()) || intRef.element != i4 || intRef2.element == i4) {
            z2 = false;
        } else {
            z2 = false;
            intRef.element = 0;
            intRef3.element = ((okd) CollectionsKt.first((List<? extends Object>) list)).k;
            intRef5.element = ((okd) CollectionsKt.first((List<? extends Object>) list)).h;
        }
        if (!list3.isEmpty()) {
            i5 = -1;
            if (intRef.element != -1 && intRef2.element == -1) {
                u0(list, intRef2, intRef4, intRef6);
            }
        } else {
            i5 = -1;
        }
        if (intRef.element == i5 || intRef2.element == i5) {
            IntRange.Companion companion = IntRange.Companion;
            IntRange empty = companion.getEMPTY();
            IntRange empty2 = companion.getEMPTY();
            intRange = companion.getEMPTY();
            intRange3 = empty;
            intRange2 = empty2;
        } else {
            intRange3 = new IntRange(intRef.element, intRef2.element);
            intRange2 = new IntRange(intRef3.element, intRef4.element);
            intRange = new IntRange(intRef5.element, intRef6.element);
        }
        if (!Intrinsics.areEqual(this.n, intRange3)) {
            Intrinsics.checkNotNullParameter(intRange3, "<set-?>");
            this.n = intRange3;
            z3 = true;
        } else {
            z3 = z2;
        }
        if (!Intrinsics.areEqual(this.o, intRange2)) {
            Intrinsics.checkNotNullParameter(intRange2, "<set-?>");
            this.o = intRange2;
            z3 = true;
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

    public final int Z() {
        okd okd = (okd) CollectionsKt.lastOrNull((List<? extends Object>) this.s);
        if (okd != null) {
            return okd.l + 1;
        }
        return 0;
    }

    public final int a0(int i) {
        int i2;
        int i3 = this.J;
        if (i3 == 0 || (i2 = this.H) == 0) {
            return 0;
        }
        return (i2 / 2) + ((i / i3) * i3);
    }

    public final Rect b0(int i) {
        int i2;
        int i3;
        if (this.f || i >= this.l.getFirst()) {
            boolean z = this.f;
            ArrayList arrayList = this.s;
            if (!z && i > this.l.getLast()) {
                Rect rect = new Rect();
                rect.left = 0;
                rect.right = i0();
                okd okd = (okd) CollectionsKt.lastOrNull((List<? extends Object>) arrayList);
                if (okd != null) {
                    i3 = okd.g;
                } else {
                    i3 = this.z;
                }
                int last = ((i - this.l.getLast()) * this.K) + i3;
                rect.bottom = last;
                rect.top = last - this.I;
                rect.offset(0, -this.A);
                return rect;
            } else if (this.f && i > this.l.getLast()) {
                Rect rect2 = new Rect();
                rect2.left = 0;
                rect2.right = i0();
                int last2 = (i - this.l.getLast()) * (-this.K);
                rect2.top = last2;
                rect2.bottom = last2 + this.I;
                rect2.offset(0, -this.A);
                return rect2;
            } else if (!this.f || i >= this.l.getFirst()) {
                return null;
            } else {
                Rect rect3 = new Rect();
                rect3.left = 0;
                rect3.right = i0();
                okd okd2 = (okd) CollectionsKt.firstOrNull((List<? extends Object>) arrayList);
                if (okd2 != null) {
                    i2 = okd2.g;
                } else {
                    i2 = this.z;
                }
                int first = ((this.l.getFirst() - i) * this.K) + i2;
                rect3.bottom = first;
                rect3.top = first - this.I;
                rect3.offset(0, -this.A);
                return rect3;
            }
        } else {
            Rect rect4 = new Rect();
            rect4.left = 0;
            rect4.right = i0();
            int first2 = (this.l.getFirst() - i) * (-this.K);
            rect4.top = first2;
            rect4.bottom = first2 + this.I;
            rect4.offset(0, -this.A);
            return rect4;
        }
    }

    public final int c0(int i, int i2, okd okd, boolean z) {
        int i3;
        if (this.E) {
            int i4 = okd.e;
            int i5 = okd.b;
            i3 = (i4 - i5) - (i - i5);
        } else {
            i3 = i - okd.b;
        }
        int i6 = i2 - okd.d;
        int coerceAtMost = RangesKt.coerceAtMost(i3 / this.J, this.d.b - 1);
        int i7 = i6 / this.K;
        if (this.f) {
            int i8 = okd.i - ((i7 * this.d.b) + coerceAtMost);
            int i9 = okd.h;
            if (i8 >= i9) {
                return i8;
            }
            if (z) {
                return RangesKt.coerceAtLeast(i8, i9);
            }
            return -1;
        }
        int a2 = nl.a(i7, this.d.b, okd.h, coerceAtMost);
        int i10 = okd.i;
        if (a2 <= i10) {
            return a2;
        }
        if (z) {
            return RangesKt.coerceAtMost(a2, i10);
        }
        return -1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0045  */
    @androidx.annotation.VisibleForTesting
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int d0(int r7, int r8, int r9) {
        /*
            r6 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r6.t
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.lock()
            if (r7 > r8) goto L_0x0092
            java.util.ArrayList r1 = r6.s
            r2 = 1
            r3 = 0
            if (r7 < 0) goto L_0x001c
            int r4 = r1.size()     // Catch: all -> 0x0019
            if (r7 >= r4) goto L_0x001c
            r4 = r2
            goto L_0x001d
        L_0x0019:
            r6 = move-exception
            goto L_0x008e
        L_0x001c:
            r4 = r3
        L_0x001d:
            if (r4 == 0) goto L_0x0092
            java.lang.Object r4 = r1.get(r7)     // Catch: all -> 0x0019
            com.oplus.aiunit.vision.okd r4 = (com.oplus.aiunit.vision.okd) r4     // Catch: all -> 0x0019
            int r4 = r4.k     // Catch: all -> 0x0019
            if (r9 < r4) goto L_0x0092
            if (r8 < 0) goto L_0x0032
            int r4 = r1.size()     // Catch: all -> 0x0019
            if (r8 >= r4) goto L_0x0032
            r3 = r2
        L_0x0032:
            if (r3 == 0) goto L_0x0092
            java.lang.Object r3 = r1.get(r8)     // Catch: all -> 0x0019
            com.oplus.aiunit.vision.okd r3 = (com.oplus.aiunit.vision.okd) r3     // Catch: all -> 0x0019
            int r3 = r3.l     // Catch: all -> 0x0019
            if (r9 <= r3) goto L_0x003f
            goto L_0x0092
        L_0x003f:
            if (r7 != r8) goto L_0x0045
            r0.unlock()
            return r7
        L_0x0045:
            int r3 = r8 - r7
            java.lang.Object r4 = r1.get(r7)     // Catch: all -> 0x0019
            com.oplus.aiunit.vision.okd r4 = (com.oplus.aiunit.vision.okd) r4     // Catch: all -> 0x0019
            int r4 = r4.k     // Catch: all -> 0x0019
            int r4 = r9 - r4
            int r3 = r3 * r4
            java.lang.Object r4 = r1.get(r8)     // Catch: all -> 0x0019
            com.oplus.aiunit.vision.okd r4 = (com.oplus.aiunit.vision.okd) r4     // Catch: all -> 0x0019
            int r4 = r4.l     // Catch: all -> 0x0019
            java.lang.Object r5 = r1.get(r7)     // Catch: all -> 0x0019
            com.oplus.aiunit.vision.okd r5 = (com.oplus.aiunit.vision.okd) r5     // Catch: all -> 0x0019
            int r5 = r5.k     // Catch: all -> 0x0019
            int r4 = r4 - r5
            int r2 = kotlin.ranges.RangesKt.coerceAtLeast(r4, r2)     // Catch: all -> 0x0019
            int r3 = r3 / r2
            int r3 = r3 + r7
            java.lang.Object r2 = r1.get(r3)     // Catch: all -> 0x0019
            com.oplus.aiunit.vision.okd r2 = (com.oplus.aiunit.vision.okd) r2     // Catch: all -> 0x0019
            int r2 = r2.l     // Catch: all -> 0x0019
            if (r9 <= r2) goto L_0x007a
            int r3 = r3 + 1
            int r3 = r6.d0(r3, r8, r9)     // Catch: all -> 0x0019
            goto L_0x008a
        L_0x007a:
            java.lang.Object r8 = r1.get(r3)     // Catch: all -> 0x0019
            com.oplus.aiunit.vision.okd r8 = (com.oplus.aiunit.vision.okd) r8     // Catch: all -> 0x0019
            int r8 = r8.k     // Catch: all -> 0x0019
            if (r9 >= r8) goto L_0x008a
            int r3 = r3 + -1
            int r3 = r6.d0(r7, r3, r9)     // Catch: all -> 0x0019
        L_0x008a:
            r0.unlock()
            return r3
        L_0x008e:
            r0.unlock()
            throw r6
        L_0x0092:
            r0.unlock()
            r6 = -1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.e72.d0(int, int, int):int");
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public int e() {
        return ((Number) BaseLayouter.s(this, this.h / 2, this.i / 2, null, false, false, 60).getSecond()).intValue();
    }

    public final int e0(int i) {
        if (this.d.c != 1) {
            return f0(0, this.s.size() - 1, i);
        }
        okd t0 = t0(i);
        if (t0 != null) {
            return t0.f8095a;
        }
        return -1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0045  */
    @androidx.annotation.VisibleForTesting
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int f0(int r7, int r8, int r9) {
        /*
            r6 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r6.t
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.lock()
            if (r7 > r8) goto L_0x0092
            java.util.ArrayList r1 = r6.s
            r2 = 1
            r3 = 0
            if (r7 < 0) goto L_0x001c
            int r4 = r1.size()     // Catch: all -> 0x0019
            if (r7 >= r4) goto L_0x001c
            r4 = r2
            goto L_0x001d
        L_0x0019:
            r6 = move-exception
            goto L_0x008e
        L_0x001c:
            r4 = r3
        L_0x001d:
            if (r4 == 0) goto L_0x0092
            java.lang.Object r4 = r1.get(r7)     // Catch: all -> 0x0019
            com.oplus.aiunit.vision.okd r4 = (com.oplus.aiunit.vision.okd) r4     // Catch: all -> 0x0019
            int r4 = r4.n     // Catch: all -> 0x0019
            if (r9 < r4) goto L_0x0092
            if (r8 < 0) goto L_0x0032
            int r4 = r1.size()     // Catch: all -> 0x0019
            if (r8 >= r4) goto L_0x0032
            r3 = r2
        L_0x0032:
            if (r3 == 0) goto L_0x0092
            java.lang.Object r3 = r1.get(r8)     // Catch: all -> 0x0019
            com.oplus.aiunit.vision.okd r3 = (com.oplus.aiunit.vision.okd) r3     // Catch: all -> 0x0019
            int r3 = r3.o     // Catch: all -> 0x0019
            if (r9 <= r3) goto L_0x003f
            goto L_0x0092
        L_0x003f:
            if (r7 != r8) goto L_0x0045
            r0.unlock()
            return r7
        L_0x0045:
            int r3 = r8 - r7
            java.lang.Object r4 = r1.get(r7)     // Catch: all -> 0x0019
            com.oplus.aiunit.vision.okd r4 = (com.oplus.aiunit.vision.okd) r4     // Catch: all -> 0x0019
            int r4 = r4.n     // Catch: all -> 0x0019
            int r4 = r9 - r4
            int r3 = r3 * r4
            java.lang.Object r4 = r1.get(r8)     // Catch: all -> 0x0019
            com.oplus.aiunit.vision.okd r4 = (com.oplus.aiunit.vision.okd) r4     // Catch: all -> 0x0019
            int r4 = r4.o     // Catch: all -> 0x0019
            java.lang.Object r5 = r1.get(r7)     // Catch: all -> 0x0019
            com.oplus.aiunit.vision.okd r5 = (com.oplus.aiunit.vision.okd) r5     // Catch: all -> 0x0019
            int r5 = r5.n     // Catch: all -> 0x0019
            int r4 = r4 - r5
            int r2 = kotlin.ranges.RangesKt.coerceAtLeast(r4, r2)     // Catch: all -> 0x0019
            int r3 = r3 / r2
            int r3 = r3 + r7
            java.lang.Object r2 = r1.get(r3)     // Catch: all -> 0x0019
            com.oplus.aiunit.vision.okd r2 = (com.oplus.aiunit.vision.okd) r2     // Catch: all -> 0x0019
            int r2 = r2.o     // Catch: all -> 0x0019
            if (r9 <= r2) goto L_0x007a
            int r3 = r3 + 1
            int r3 = r6.f0(r3, r8, r9)     // Catch: all -> 0x0019
            goto L_0x008a
        L_0x007a:
            java.lang.Object r8 = r1.get(r3)     // Catch: all -> 0x0019
            com.oplus.aiunit.vision.okd r8 = (com.oplus.aiunit.vision.okd) r8     // Catch: all -> 0x0019
            int r8 = r8.n     // Catch: all -> 0x0019
            if (r9 >= r8) goto L_0x008a
            int r3 = r3 + -1
            int r3 = r6.f0(r7, r3, r9)     // Catch: all -> 0x0019
        L_0x008a:
            r0.unlock()
            return r3
        L_0x008e:
            r0.unlock()
            throw r6
        L_0x0092:
            r0.unlock()
            r6 = -1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.e72.f0(int, int, int):int");
    }

    @CheckResult
    public int g0(int i) {
        okd t0 = t0(i);
        if (t0 == null) {
            return -1;
        }
        if (this.f) {
            int i2 = t0.l - i;
            int i3 = t0.i;
            glb glb = this.d;
            return RangesKt.coerceAtLeast((i3 - ((glb.b * glb.c) * (i2 + 1))) + 1, t0.h);
        }
        int i4 = i - t0.k;
        int i5 = t0.h;
        glb glb2 = this.d;
        return (glb2.b * glb2.c * i4) + i5;
    }

    @CheckResult
    public int h0(int i) {
        boolean z;
        ArrayList arrayList = this.s;
        if (i < 0 || i >= arrayList.size()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return -1;
        }
        if (this.f) {
            return ((okd) arrayList.get(i)).o;
        }
        return ((okd) arrayList.get(i)).n;
    }

    public final int i0() {
        int i = this.J;
        glb glb = this.d;
        return (i * glb.b) - glb.f;
    }

    /* JADX WARNING: Removed duplicated region for block: B:58:0x00ed A[Catch: all -> 0x012e, TryCatch #0 {all -> 0x012e, blocks: (B:7:0x001e, B:9:0x002a, B:12:0x0037, B:15:0x0043, B:21:0x0051, B:23:0x0057, B:26:0x005d, B:29:0x0072, B:32:0x007c, B:34:0x0082, B:37:0x008c, B:41:0x00bf, B:43:0x00c5, B:45:0x00cb, B:48:0x00d5, B:52:0x00e0, B:58:0x00ed, B:60:0x00f6, B:65:0x0103, B:67:0x0107, B:73:0x0115, B:75:0x011d, B:77:0x0124, B:78:0x0128), top: B:85:0x001e }] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0124 A[Catch: all -> 0x012e, LOOP:0: B:9:0x002a->B:77:0x0124, LOOP_END, TryCatch #0 {all -> 0x012e, blocks: (B:7:0x001e, B:9:0x002a, B:12:0x0037, B:15:0x0043, B:21:0x0051, B:23:0x0057, B:26:0x005d, B:29:0x0072, B:32:0x007c, B:34:0x0082, B:37:0x008c, B:41:0x00bf, B:43:0x00c5, B:45:0x00cb, B:48:0x00d5, B:52:0x00e0, B:58:0x00ed, B:60:0x00f6, B:65:0x0103, B:67:0x0107, B:73:0x0115, B:75:0x011d, B:77:0x0124, B:78:0x0128), top: B:85:0x001e }] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0128 A[EDGE_INSN: B:87:0x0128->B:78:0x0128 ?: BREAK  , SYNTHETIC] */
    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void j(int r17, int r18, boolean r19, int r20, com.oplus.aiunit.vision.y9e r21) {
        /*
        // Method dump skipped, instructions count: 308
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.e72.j(int, int, boolean, int, com.oplus.aiunit.vision.y9e):void");
    }

    public boolean j0() {
        return false;
    }

    @CheckResult
    public int k0(int i) {
        int i2;
        okd t0 = t0(i);
        if (t0 == null) {
            return 0;
        }
        if (this.f) {
            i2 = t0.l - i;
        } else {
            i2 = i - t0.k;
        }
        int i3 = t0.j;
        glb glb = this.d;
        int i4 = glb.b * glb.c;
        return RangesKt.coerceAtMost(i3 - (i2 * i4), i4);
    }

    public int l0(int i) {
        boolean z;
        ArrayList arrayList = this.s;
        if (i < 0 || i >= arrayList.size()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return ((okd) arrayList.get(i)).o;
        }
        return -1;
    }

    public void m0(boolean z, int i, Rect rect) {
        int i2;
        Intrinsics.checkNotNullParameter(rect, "outRect");
        int i3 = this.K;
        int i4 = this.I;
        glb glb = this.d;
        int i5 = glb.c;
        int i6 = glb.g;
        int coerceAtLeast = RangesKt.coerceAtLeast(((i4 + i6) * i5) - i6, 0);
        okd t0 = t0(i);
        if (t0 == null) {
            Intrinsics.checkNotNullParameter(rect, "<this>");
            rect.left = -10000000;
            rect.top = -10000000;
            rect.right = -10000000;
            rect.bottom = -10000000;
            return;
        }
        if (this.f) {
            i2 = t0.l - i;
        } else {
            i2 = i - t0.k;
        }
        int i7 = t0.p;
        int i8 = this.d.c;
        int coerceAtMost = RangesKt.coerceAtMost(i7 - (i8 * i2), i8);
        rect.left = 0;
        rect.top = ((coerceAtLeast + this.d.g) * i2) + t0.d;
        rect.right = i0();
        rect.bottom = ((coerceAtMost * i3) + rect.top) - this.d.g;
        if (z) {
            rect.offset(0, -this.A);
        }
    }

    public final boolean n0(int i, okd okd, Rect rect) {
        boolean z;
        int i2;
        int i3;
        int i4 = okd.h;
        int i5 = okd.i;
        if (i > i5 || i4 > i) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return false;
        }
        if (this.f) {
            i2 = i5 - i;
        } else {
            i2 = i - i4;
        }
        int i6 = this.d.b;
        int i7 = i2 % i6;
        int i8 = i2 / i6;
        if (this.E) {
            i3 = ((okd.e - okd.b) - (i7 * this.J)) - this.H;
        } else {
            i3 = this.J * i7;
        }
        rect.left = i3;
        int i9 = (i8 * this.K) + okd.d;
        rect.top = i9;
        rect.right = i3 + this.H;
        rect.bottom = i9 + this.I;
        return true;
    }

    public final void o0(int i, Rect rect) {
        Unit unit;
        Intrinsics.checkNotNullParameter(rect, "outRect");
        int e0 = e0(i);
        if (e0 == -1 || !r0(i, (okd) this.s.get(e0), rect)) {
            Rect b0 = b0(i);
            if (b0 != null) {
                rect.set(b0);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                throw new IllegalStateException("Must have row place holder.");
            }
            return;
        }
        rect.offset(0, -this.A);
    }

    @CheckResult
    public int p0(int i) {
        boolean z;
        Iterator<Integer> it = this.n.iterator();
        while (it.hasNext()) {
            okd okd = (okd) this.s.get(((IntIterator) it).nextInt());
            int i2 = okd.h;
            int i3 = okd.i;
            if (i > i3 || i2 > i) {
                z = false;
                continue;
            } else {
                z = true;
                continue;
            }
            if (z) {
                if (this.f) {
                    return okd.o - ((i3 - i) / this.d.b);
                }
                return ((i - i2) / this.d.b) + okd.n;
            }
        }
        return -1;
    }

    public IntRange q0(int i) {
        okd t0 = t0(i);
        if (t0 == null) {
            return IntRange.Companion.getEMPTY();
        }
        if (this.f) {
            int i2 = t0.o;
            int i3 = this.d.c;
            int i4 = i2 - ((t0.l - i) * i3);
            return new IntRange(RangesKt.coerceAtLeast((i4 - i3) + 1, t0.n), i4);
        }
        int i5 = t0.n;
        int i6 = this.d.c;
        int i7 = ((i - t0.k) * i6) + i5;
        return new IntRange(i7, RangesKt.coerceAtMost((i6 + i7) - 1, t0.o));
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public Pair r(int i, int i2, Rect rect, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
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
                boolean z6 = true;
                if (first < 0 || first >= arrayList.size()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3) {
                    okd okd = (okd) arrayList.get(first);
                    if (z) {
                        int i4 = okd.c;
                        int i5 = okd.d;
                        if (i3 >= i5 || i4 > i3) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (z4) {
                            i3 = i5;
                        } else {
                            int i6 = okd.f;
                            if (i3 >= okd.g || i6 > i3) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            if (z5) {
                                i3 -= this.d.k;
                            }
                        }
                    }
                    int i7 = okd.d;
                    if (i3 >= okd.f || i7 > i3) {
                        z6 = false;
                    }
                    if (z6) {
                        int c0 = c0(i, i3, okd, z2);
                        if (rect != null) {
                            n0(c0, okd, rect);
                        }
                        return new Pair(Integer.valueOf(first), Integer.valueOf(c0));
                    }
                }
                if (first == last) {
                    break;
                }
                first++;
            }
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

    public final boolean r0(int i, okd okd, Rect rect) {
        boolean z;
        int i2;
        int i3 = okd.n;
        int i4 = okd.o;
        if (i > i4 || i3 > i) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return false;
        }
        rect.left = okd.b;
        if (this.f) {
            i2 = ((i4 - i) * this.K) + okd.d;
        } else {
            i2 = okd.d + ((i - i3) * this.K);
        }
        rect.top = i2;
        rect.right = okd.e;
        rect.bottom = i2 + this.I;
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00a4, code lost:
        r2 = r2 + 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<android.graphics.Rect> s0(kotlin.ranges.IntRange r9) {
        /*
            r8 = this;
            java.lang.String r0 = "rowRange"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.util.ArrayList r0 = r8.S
            r0.clear()
            boolean r1 = r9.isEmpty()
            if (r1 == 0) goto L_0x0012
            return r0
        L_0x0012:
            int r1 = r9.getFirst()
            int r2 = r9.getLast()
            kotlin.ranges.IntRange r3 = r8.l
            int r3 = r3.getFirst()
            r4 = -1
            int r3 = r3 + r4
            int r2 = java.lang.Math.min(r2, r3)
            if (r1 > r2) goto L_0x0036
        L_0x0028:
            android.graphics.Rect r3 = r8.b0(r1)
            if (r3 == 0) goto L_0x0031
            r0.add(r3)
        L_0x0031:
            if (r1 == r2) goto L_0x0036
            int r1 = r1 + 1
            goto L_0x0028
        L_0x0036:
            int r1 = r9.getFirst()
            kotlin.ranges.IntRange r2 = r8.l
            int r2 = r2.getLast()
            if (r1 > r2) goto L_0x005d
            int r1 = r9.getLast()
            kotlin.ranges.IntRange r2 = r8.l
            int r2 = r2.getFirst()
            if (r1 < r2) goto L_0x005d
            int r1 = r9.getFirst()
            kotlin.ranges.IntRange r2 = r8.l
            int r2 = r2.getFirst()
            int r1 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r2)
            goto L_0x005e
        L_0x005d:
            r1 = r4
        L_0x005e:
            int r2 = r8.e0(r1)
            if (r2 == r4) goto L_0x00a7
            if (r1 == r4) goto L_0x00a7
            java.util.ArrayList r3 = r8.s
            int r4 = r3.size()
        L_0x006c:
            if (r2 >= r4) goto L_0x00a7
        L_0x006e:
            java.lang.Object r5 = r3.get(r2)
            com.oplus.aiunit.vision.okd r5 = (com.oplus.aiunit.vision.okd) r5
            android.graphics.Rect r6 = r8.F
            boolean r5 = r8.r0(r1, r5, r6)
            if (r5 == 0) goto L_0x00a4
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>()
            int r7 = r6.left
            r5.left = r7
            int r7 = r6.top
            r5.top = r7
            int r7 = r6.right
            r5.right = r7
            int r6 = r6.bottom
            r5.bottom = r6
            int r6 = r8.A
            int r6 = -r6
            r7 = 0
            r5.offset(r7, r6)
            r0.add(r5)
            int r1 = r1 + 1
            int r5 = r9.getLast()
            if (r1 <= r5) goto L_0x006e
            goto L_0x00a7
        L_0x00a4:
            int r2 = r2 + 1
            goto L_0x006c
        L_0x00a7:
            int r1 = r9.getFirst()
            kotlin.ranges.IntRange r2 = r8.l
            int r2 = r2.getLast()
            int r2 = r2 + 1
            int r1 = java.lang.Math.max(r1, r2)
            int r2 = r9.getLast()
            if (r1 > r2) goto L_0x00cb
        L_0x00bd:
            android.graphics.Rect r3 = r8.b0(r1)
            if (r3 == 0) goto L_0x00c6
            r0.add(r3)
        L_0x00c6:
            if (r1 == r2) goto L_0x00cb
            int r1 = r1 + 1
            goto L_0x00bd
        L_0x00cb:
            int r1 = r0.size()
            int r2 = com.oplus.aiunit.vision.w65.k(r9)
            if (r1 != r2) goto L_0x00de
            boolean r8 = r8.f
            if (r8 == 0) goto L_0x00dd
            java.util.List r0 = kotlin.collections.CollectionsKt.reversed(r0)
        L_0x00dd:
            return r0
        L_0x00de:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "error. list.size="
            r1.<init>(r2)
            int r0 = r0.size()
            r1.append(r0)
            java.lang.String r0 = ", rowRange="
            r1.append(r0)
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.e72.s0(kotlin.ranges.IntRange):java.util.List");
    }

    public final okd t0(int i) {
        boolean z;
        okd okd;
        boolean z2;
        ReentrantReadWriteLock.ReadLock readLock = this.t.readLock();
        readLock.lock();
        ArrayList arrayList = this.s;
        try {
            int size = arrayList.size();
            int i2 = this.v;
            boolean z3 = true;
            if (i2 < 0 || i2 >= size) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                okd okd2 = (okd) arrayList.get(i2);
                int i3 = okd2.k;
                if (i > okd2.l || i3 > i) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    return okd2;
                }
            }
            this.v = d0(0, arrayList.size() - 1, i);
            int size2 = arrayList.size();
            int i4 = this.v;
            if (i4 < 0 || i4 >= size2) {
                z3 = false;
            }
            if (z3) {
                okd = (okd) arrayList.get(i4);
            } else {
                okd = null;
            }
            return okd;
        } finally {
            readLock.unlock();
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public String v() {
        return this.R;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e72(glb glb, bme bme, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        super(glb, bme, coroutineScope, coroutineDispatcher);
        Intrinsics.checkNotNullParameter(glb, "config");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
        this.R = "TIMELINE.BlockLayouter." + glb;
        this.S = new ArrayList();
    }
}
