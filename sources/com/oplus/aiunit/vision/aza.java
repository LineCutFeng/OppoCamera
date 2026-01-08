package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.os.Bundle;
import androidx.annotation.CheckResult;
import androidx.annotation.VisibleForTesting;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.business_lib.timeline.draw.TimelineImmersiveDrawer;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: ImmersiveBlockLayouter.kt */
@SourceDebugExtension({"SMAP\nImmersiveBlockLayouter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImmersiveBlockLayouter.kt\ncom/oplus/gallery/business_lib/timeline/layout/ImmersiveBlockLayouter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,665:1\n1855#2,2:666\n*S KotlinDebug\n*F\n+ 1 ImmersiveBlockLayouter.kt\ncom/oplus/gallery/business_lib/timeline/layout/ImmersiveBlockLayouter\n*L\n484#1:666,2\n*E\n"})
/* loaded from: classes8.dex */
public class aza extends e72 {
    public final String T;
    public final ArrayList U = new ArrayList();
    public final ReentrantReadWriteLock V = new ReentrantReadWriteLock();
    public int W;
    public volatile int X;
    public int Y;
    public int Z;
    public int a0;

    /* compiled from: ImmersiveBlockLayouter.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $itemIndex;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$itemIndex = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("itemIndex="), this.$itemIndex, ", NodeIndex is invalid");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aza(glb glb, bme bme, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        super(glb, bme, coroutineScope, coroutineDispatcher);
        Intrinsics.checkNotNullParameter(glb, "config");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
        this.T = "TIMELINE.ImmersiveBlockLayouter." + glb;
    }

    private final boolean n0(int i, okd okd, Rect rect) {
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5 = okd.h;
        if (i > okd.i || i5 > i) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return false;
        }
        if (this.f) {
            i2 = (this.d.b - 1) - ((i - this.X) % this.d.b);
        } else {
            int i6 = this.d.b;
            i2 = ((this.X + i) + i6) % i6;
        }
        if (this.f) {
            i3 = ((okd.p - 1) - (i / this.d.b)) - (D0(i) + this.Z);
        } else {
            i3 = (i / this.d.b) + D0(i) + this.Z;
        }
        if (this.E) {
            i4 = ((okd.e - okd.b) - (i2 * this.J)) - this.H;
        } else {
            i4 = this.J * i2;
        }
        rect.left = i4;
        int i7 = (i3 * this.K) + okd.d + this.Y;
        rect.top = i7;
        rect.right = i4 + this.H;
        rect.bottom = i7 + this.I;
        return true;
    }

    public final int A0(int i) {
        if (this.f) {
            return (this.d.b - 1) - ((i - this.X) % this.d.b);
        }
        int i2 = this.d.b;
        return ((i + this.X) + i2) % i2;
    }

    public int B0() {
        return 0;
    }

    public final int C0(int i) {
        return (i / RangesKt.coerceAtLeast(this.I + this.d.g, 1)) * this.d.b;
    }

    public final int D0(int i) {
        if (this.X >= 0) {
            return 0;
        }
        if (this.f) {
            int i2 = this.d.b;
            if (((i2 - 1) - (i % i2)) + this.X < 0) {
                return 1;
            }
            return 0;
        } else if ((i % this.d.b) + this.X < 0) {
            return -1;
        } else {
            return 0;
        }
    }

    public final void E0(ArrayList arrayList, int i, CoroutineScope coroutineScope) {
        boolean z;
        int d = d(i, this.d);
        this.H = d;
        this.J = this.d.f + d;
        W(d);
        this.L.clear();
        this.W = 0;
        int coerceAtLeast = RangesKt.coerceAtLeast(this.d.b, 1);
        Iterator it = this.q.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            gam gam = (gam) it.next();
            if (coroutineScope == null || CoroutineScopeKt.isActive(coroutineScope)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                kg8.e(this.T, "layoutInternal. layout cancelled.", null);
                return;
            }
            this.W = w65.k(gam.e) + this.W;
            okd okd = new okd();
            int i3 = gam.b;
            ocm ocm = new ocm(i3);
            glb glb = this.d;
            Intrinsics.checkNotNullParameter(glb, "<set-?>");
            ocm.b = glb;
            okd.q = ocm;
            okd.a(i3);
            IntRange intRange = gam.e;
            int first = intRange.getFirst();
            okd.h = first;
            okd.i = first;
            okd.b(w65.k(intRange));
            okd.n = i2;
            okd.o = i2;
            int ceil = (int) ((float) Math.ceil((double) (((float) okd.j) / ((float) coerceAtLeast))));
            okd.p = ceil;
            okd.o = (okd.n + ceil) - 1;
            i2 += ceil;
            arrayList.add(okd);
        }
    }

    public final boolean F0() {
        TimeNodeType timeNodeType = this.d.e;
        if (timeNodeType == TimeNodeType.YEAR || timeNodeType == TimeNodeType.MONTH) {
            return true;
        }
        return false;
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.e72, com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final void G(int i, CoroutineScope coroutineScope) {
        int i2;
        ArrayList arrayList = new ArrayList();
        ReentrantReadWriteLock.ReadLock readLock = this.r.readLock();
        readLock.lock();
        try {
            E0(arrayList, i, coroutineScope);
            w0(i, arrayList);
            Unit unit = Unit.INSTANCE;
            readLock.unlock();
            ReentrantReadWriteLock reentrantReadWriteLock = this.V;
            ReentrantReadWriteLock.ReadLock readLock2 = reentrantReadWriteLock.readLock();
            int i3 = 0;
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                i2 = reentrantReadWriteLock.getReadHoldCount();
            } else {
                i2 = 0;
            }
            for (int i4 = 0; i4 < i2; i4++) {
                readLock2.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            ArrayList arrayList2 = this.U;
            try {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            } finally {
                while (i3 < i2) {
                    readLock2.lock();
                    i3++;
                }
                writeLock.unlock();
            }
        } catch (Throwable th) {
            readLock.unlock();
            throw th;
        }
    }

    public final boolean G0(int i) {
        if (A0(i) == this.d.b - 1 || !F0() || this.W <= this.d.b * 4) {
            return false;
        }
        return true;
    }

    public final void H0(int i) {
        int i2 = this.d.b;
        this.X = ((i % i2) - i2) % i2;
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final void L() {
        super.L();
        if (this.X == 0) {
            H0(B0());
            v0();
        }
    }

    @Override // com.oplus.aiunit.vision.e72, com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final void N(boolean z, int i, Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
        okd okd = (okd) CollectionsKt.firstOrNull((List<? extends Object>) this.s);
        if (okd == null || !n0(i, okd, rect)) {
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
    public final void O(boolean z, int i, Rect rect) {
        Unit unit;
        Intrinsics.checkNotNullParameter(rect, "outRect");
        ReentrantReadWriteLock.ReadLock readLock = this.V.readLock();
        readLock.lock();
        try {
            okd okd = (okd) CollectionsKt.getOrNull(this.U, i);
            if (okd != null) {
                int i2 = okd.b;
                int i3 = okd.c;
                int i4 = this.Y;
                rect.set(i2, i3 + i4, okd.e, okd.g + i4);
                int i5 = rect.top;
                if (i5 < 0) {
                    rect.offset(0, -i5);
                } else {
                    int i6 = this.z;
                    if (i5 >= i6) {
                        rect.offset(0, -RangesKt.coerceAtLeast(this.K, i5 - i6));
                    }
                }
                if (z) {
                    rect.offset(0, -this.A);
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                Intrinsics.checkNotNullParameter(rect, "<this>");
                rect.left = -10000000;
                rect.top = -10000000;
                rect.right = -10000000;
                rect.bottom = -10000000;
            }
            Unit unit2 = Unit.INSTANCE;
        } finally {
            readLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.e72, com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final void P(boolean z, int i, Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
        N(z, i, rect);
    }

    @Override // com.oplus.aiunit.vision.e72, com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    @VisibleForTesting
    public final boolean X(int i, List<okd> list, boolean z) {
        int i2;
        int i3;
        int i4;
        IntRange intRange;
        IntRange intRange2;
        IntRange intRange3;
        boolean z2;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(list, "nodeParams");
        if (list.isEmpty()) {
            return false;
        }
        int roundToInt = MathKt.roundToInt(x() * ((float) this.I));
        if (F0()) {
            i2 = roundToInt;
        } else {
            i2 = 10;
        }
        if (!z && Math.abs(this.D - i) < i2) {
            return false;
        }
        this.D = i;
        int i7 = i - roundToInt;
        int i8 = (roundToInt * 2) + this.i;
        int i9 = i7 + i8;
        boolean z3 = this.f;
        if (z3) {
            i7 = i9;
        }
        if (z3) {
            okd okd = (okd) CollectionsKt.firstOrNull((List<? extends Object>) list);
            if (okd != null) {
                i6 = okd.o;
            } else {
                i6 = i7 / RangesKt.coerceAtLeast(this.I + this.d.g, 1);
            }
            i3 = (i6 * this.d.b) - C0(i7);
        } else {
            i3 = C0(i7);
        }
        int C0 = ((C0(i8) + i3) + this.d.b) - 1;
        if (this.f) {
            i4 = -this.X;
        } else {
            i4 = this.X + this.d.b;
        }
        int i10 = this.W + i4;
        if (C0 < 0 || i3 + 1 > i10) {
            IntRange.Companion companion = IntRange.Companion;
            intRange = companion.getEMPTY();
            intRange3 = companion.getEMPTY();
            intRange2 = companion.getEMPTY();
        } else {
            int coerceAtLeast = RangesKt.coerceAtLeast(i3, 0);
            intRange2 = new IntRange(coerceAtLeast, RangesKt.coerceAtMost(C0, this.W - 1));
            intRange = new IntRange(y0(intRange2.getFirst()), y0(intRange2.getLast()));
            okd okd2 = (okd) CollectionsKt.firstOrNull((List<? extends Object>) list);
            if (okd2 != null) {
                i5 = okd2.m;
            } else {
                i5 = 1;
            }
            glb glb = this.d;
            int coerceAtLeast2 = RangesKt.coerceAtLeast(glb.b * glb.c, 1);
            IntRange intRange4 = new IntRange(coerceAtLeast, RangesKt.coerceAtMost(C0, i10 - 1));
            intRange3 = new IntRange(RangesKt.coerceAtLeast(intRange4.getFirst() / coerceAtLeast2, 0), RangesKt.coerceAtMost(intRange4.getLast() / coerceAtLeast2, i5 - 1));
        }
        if (!Intrinsics.areEqual(this.n, intRange)) {
            Intrinsics.checkNotNullParameter(intRange, "<set-?>");
            this.n = intRange;
            z2 = true;
        } else {
            z2 = false;
        }
        if (!Intrinsics.areEqual(this.o, intRange3)) {
            Intrinsics.checkNotNullParameter(intRange3, "<set-?>");
            this.o = intRange3;
            z2 = true;
        }
        if (!Intrinsics.areEqual(this.p, intRange2)) {
            Intrinsics.checkNotNullParameter(intRange2, "<set-?>");
            this.p = intRange2;
            z2 = true;
        }
        if (z2 || z) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final int c() {
        ReentrantReadWriteLock.ReadLock readLock = this.V.readLock();
        readLock.lock();
        try {
            return this.U.size();
        } finally {
            readLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.e72, com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final int e() {
        return ((Number) BaseLayouter.s(this, this.h / 2, this.i / 2, null, false, false, 60).getSecond()).intValue();
    }

    @Override // com.oplus.aiunit.vision.e72
    @CheckResult
    public final int g0(int i) {
        glb glb = this.d;
        int i2 = glb.b * glb.c;
        return new IntRange(i2 * i, RangesKt.coerceAtMost(((i + 1) * i2) - 1, this.W - 1)).getFirst();
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x001a A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #0 {all -> 0x0015, blocks: (B:4:0x000d, B:11:0x001a), top: B:17:0x000d }] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x002b  */
    @Override // com.oplus.aiunit.vision.e72
    @androidx.annotation.CheckResult
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int h0(int r4) {
        /*
            r3 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r3.V
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.lock()
            java.util.ArrayList r1 = r3.U
            if (r4 < 0) goto L_0x0017
            int r2 = r1.size()     // Catch: all -> 0x0015
            if (r4 >= r2) goto L_0x0017
            r2 = 1
            goto L_0x0018
        L_0x0015:
            r3 = move-exception
            goto L_0x0027
        L_0x0017:
            r2 = 0
        L_0x0018:
            if (r2 == 0) goto L_0x002b
            java.lang.Object r4 = r1.get(r4)     // Catch: all -> 0x0015
            com.oplus.aiunit.vision.okd r4 = (com.oplus.aiunit.vision.okd) r4     // Catch: all -> 0x0015
            int r4 = r4.h     // Catch: all -> 0x0015
            int r3 = r3.p0(r4)     // Catch: all -> 0x0015
            goto L_0x002c
        L_0x0027:
            r0.unlock()
            throw r3
        L_0x002b:
            r3 = -1
        L_0x002c:
            r0.unlock()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.aza.h0(int):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0024, code lost:
        if ((r2 instanceof com.oplus.aiunit.vision.is1) != false) goto L_0x002c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x001a A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #0 {all -> 0x0015, blocks: (B:4:0x000d, B:11:0x001a), top: B:18:0x000d }] */
    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <T extends com.oplus.aiunit.vision.is1> T i(int r3) {
        /*
            r2 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r2.V
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.lock()
            java.util.ArrayList r2 = r2.U
            if (r3 < 0) goto L_0x0017
            int r1 = r2.size()     // Catch: all -> 0x0015
            if (r3 >= r1) goto L_0x0017
            r1 = 1
            goto L_0x0018
        L_0x0015:
            r2 = move-exception
            goto L_0x0027
        L_0x0017:
            r1 = 0
        L_0x0018:
            if (r1 == 0) goto L_0x002b
            java.lang.Object r2 = r2.get(r3)     // Catch: all -> 0x0015
            com.oplus.aiunit.vision.okd r2 = (com.oplus.aiunit.vision.okd) r2     // Catch: all -> 0x0015
            com.oplus.aiunit.vision.is1 r2 = r2.q     // Catch: all -> 0x0015
            boolean r3 = r2 instanceof com.oplus.aiunit.vision.is1     // Catch: all -> 0x0015
            if (r3 == 0) goto L_0x002b
            goto L_0x002c
        L_0x0027:
            r0.unlock()
            throw r2
        L_0x002b:
            r2 = 0
        L_0x002c:
            r0.unlock()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.aza.i(int):com.oplus.aiunit.vision.is1");
    }

    @Override // com.oplus.aiunit.vision.e72, com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final void j(int i, int i2, boolean z, int i3, y9e y9e) {
        gam w;
        ocm ocm;
        boolean z2;
        Rect rect = this.F;
        if (i >= 0 && i <= this.h) {
            int i4 = i2 + this.A;
            int i5 = (this.Z * this.K) + this.Y;
            ReentrantReadWriteLock.ReadLock readLock = this.V.readLock();
            readLock.lock();
            try {
                IntRange intRange = this.n;
                int first = intRange.getFirst();
                int last = intRange.getLast();
                if (first <= last) {
                    while (true) {
                        okd okd = (okd) CollectionsKt.getOrNull(this.U, first);
                        if (!(okd == null || (w = w(first)) == null)) {
                            int i6 = okd.d + i5;
                            int i7 = okd.f + i5;
                            is1 is1 = okd.q;
                            if (is1 instanceof ocm) {
                                ocm = (ocm) is1;
                            } else {
                                ocm = null;
                            }
                            boolean z3 = true;
                            if (i6 > i4 || i4 >= i7) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                int i8 = TimelineImmersiveDrawer.w;
                                glb glb = this.d;
                                if (ocm == null || !ocm.m) {
                                    z3 = false;
                                }
                                if (TimelineImmersiveDrawer.a.a(w, glb, z3) && ocm != null) {
                                    O(false, first, rect);
                                    if (ocm.d.contains(i - rect.left, (i4 - rect.top) - i5)) {
                                        int last2 = w.e.getLast();
                                        if (y9e != null) {
                                            y9e.G1(first, last2, "elementTitle", new Bundle());
                                        }
                                        return;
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
                Unit unit = Unit.INSTANCE;
                readLock.unlock();
                int x0 = x0(i, i4);
                int y0 = y0(x0);
                if (x0 != -1 && y9e != null) {
                    y9e.G1(y0, x0, "elementSlotItem", new Bundle());
                }
            } finally {
                readLock.unlock();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.e72
    public final boolean j0() {
        if (this.a0 != 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.e72
    @CheckResult
    public final int k0(int i) {
        int b = b();
        glb glb = this.d;
        int i2 = glb.b * glb.c;
        return RangesKt.coerceAtMost(b - (i * i2), i2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x001a A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #0 {all -> 0x0015, blocks: (B:4:0x000d, B:11:0x001a), top: B:17:0x000d }] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x002b  */
    @Override // com.oplus.aiunit.vision.e72
    @androidx.annotation.CheckResult
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int l0(int r4) {
        /*
            r3 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r3.V
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.lock()
            java.util.ArrayList r1 = r3.U
            if (r4 < 0) goto L_0x0017
            int r2 = r1.size()     // Catch: all -> 0x0015
            if (r4 >= r2) goto L_0x0017
            r2 = 1
            goto L_0x0018
        L_0x0015:
            r3 = move-exception
            goto L_0x0027
        L_0x0017:
            r2 = 0
        L_0x0018:
            if (r2 == 0) goto L_0x002b
            java.lang.Object r4 = r1.get(r4)     // Catch: all -> 0x0015
            com.oplus.aiunit.vision.okd r4 = (com.oplus.aiunit.vision.okd) r4     // Catch: all -> 0x0015
            int r4 = r4.i     // Catch: all -> 0x0015
            int r3 = r3.p0(r4)     // Catch: all -> 0x0015
            goto L_0x002c
        L_0x0027:
            r0.unlock()
            throw r3
        L_0x002b:
            r3 = -1
        L_0x002c:
            r0.unlock()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.aza.l0(int):int");
    }

    @Override // com.oplus.aiunit.vision.e72
    public final void m0(boolean z, int i, Rect rect) {
        int i2;
        Intrinsics.checkNotNullParameter(rect, "outRect");
        int i3 = this.K;
        okd okd = (okd) CollectionsKt.firstOrNull((List<? extends Object>) this.s);
        if (okd == null) {
            Intrinsics.checkNotNullParameter(rect, "<this>");
            rect.left = -10000000;
            rect.top = -10000000;
            rect.right = -10000000;
            rect.bottom = -10000000;
            return;
        }
        if (i == okd.m - 1) {
            int i4 = okd.p;
            int i5 = this.d.c;
            i2 = RangesKt.coerceAtMost(i4 - (i5 * i), i5);
        } else {
            i2 = this.d.c;
        }
        int i6 = this.I;
        glb glb = this.d;
        int i7 = glb.c;
        int i8 = glb.g;
        int coerceAtLeast = RangesKt.coerceAtLeast(((i6 + i8) * i7) - i8, 0);
        rect.left = 0;
        int i9 = (this.Z * this.K) + this.Y;
        if (this.f) {
            int i10 = okd.g - okd.c;
            glb glb2 = this.d;
            int i11 = glb2.g;
            int i12 = (((i10 - glb2.k) - i11) - ((coerceAtLeast + i11) * i)) + i9;
            rect.bottom = i12;
            rect.top = (i12 - (i2 * i3)) + i11;
        } else {
            int i13 = this.d.g;
            int i14 = ((coerceAtLeast + i13) * i) + i9;
            rect.top = i14;
            rect.bottom = ((i2 * i3) + i14) - i13;
        }
        rect.right = i0();
        if (z) {
            rect.offset(0, -this.A);
        }
    }

    @Override // com.oplus.aiunit.vision.e72
    @CheckResult
    public final int p0(int i) {
        return D0(i) + this.Z + (i / this.d.b);
    }

    @Override // com.oplus.aiunit.vision.e72
    public final IntRange q0(int i) {
        okd okd = (okd) CollectionsKt.firstOrNull((List<? extends Object>) this.s);
        if (okd == null) {
            return IntRange.Companion.getEMPTY();
        }
        int i2 = okd.n;
        int i3 = i - okd.k;
        int i4 = this.d.c;
        int i5 = (i3 * i4) + i2;
        int coerceAtMost = RangesKt.coerceAtMost((i4 + i5) - 1, okd.o);
        int i6 = this.Z;
        return new IntRange(i5 + i6, coerceAtMost + i6);
    }

    @Override // com.oplus.aiunit.vision.e72, com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final Pair r(int i, int i2, Rect rect, boolean z, boolean z2) {
        okd okd = (okd) CollectionsKt.firstOrNull((List<? extends Object>) this.s);
        if (i < 0 || i > this.h || okd == null) {
            if (rect != null) {
                Intrinsics.checkNotNullParameter(rect, "<this>");
                rect.left = -10000000;
                rect.top = -10000000;
                rect.right = -10000000;
                rect.bottom = -10000000;
            }
            return new Pair(-1, -1);
        }
        int x0 = x0(i, i2 + this.A);
        if (!this.p.contains(x0)) {
            if (rect != null) {
                Intrinsics.checkNotNullParameter(rect, "<this>");
                rect.left = -10000000;
                rect.top = -10000000;
                rect.right = -10000000;
                rect.bottom = -10000000;
            }
            return new Pair(-1, -1);
        }
        int y0 = y0(x0);
        if (y0 == -1) {
            if (rect != null) {
                Intrinsics.checkNotNullParameter(rect, "<this>");
                rect.left = -10000000;
                rect.top = -10000000;
                rect.right = -10000000;
                rect.bottom = -10000000;
            }
            return new Pair(-1, -1);
        }
        if (rect != null) {
            n0(x0, okd, rect);
        }
        return new Pair(Integer.valueOf(y0), Integer.valueOf(x0));
    }

    @Override // com.oplus.aiunit.vision.e72
    public final List<Rect> s0(IntRange intRange) {
        Intrinsics.checkNotNullParameter(intRange, "rowRange");
        List<Rect> s0 = super.s0(intRange);
        for (Rect rect : s0) {
            rect.offset(0, this.Y);
        }
        return s0;
    }

    @Override // com.oplus.aiunit.vision.e72, com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final String v() {
        return this.T;
    }

    public final void v0() {
        Pair pair;
        boolean z;
        int i;
        int i2;
        int i3 = 0;
        int D0 = D0(0);
        int i4 = 1;
        int D02 = D0(this.W - 1);
        if (this.f) {
            pair = TuplesKt.to(Integer.valueOf(this.W - 1), 0);
        } else {
            pair = TuplesKt.to(0, Integer.valueOf(this.W - 1));
        }
        int intValue = ((Number) pair.component1()).intValue();
        int intValue2 = ((Number) pair.component2()).intValue();
        if (A0(intValue) == 0 || !F0() || this.W <= this.d.b * 4) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            i = -1;
        } else {
            i = 0;
        }
        this.Y = (Math.abs(D0 - D02) + i) * this.K;
        if (!(Math.abs(D0) == 1 && Math.abs(D02) == 1)) {
            i4 = 0;
        }
        this.Z = i4;
        if (G0(intValue2)) {
            i2 = -this.K;
        } else {
            i2 = 0;
        }
        this.a0 = i2;
        okd okd = (okd) CollectionsKt.firstOrNull((List<? extends Object>) this.s);
        if (okd != null) {
            i3 = okd.f;
        }
        this.z = i3 + this.Y + this.d.k + this.a0;
    }

    public final void w0(int i, ArrayList arrayList) {
        int i2;
        Rect rect;
        int coerceAtLeast = RangesKt.coerceAtLeast(this.d.b, 1);
        ArrayList arrayList2 = this.L;
        okd okd = new okd();
        okd.b(this.W);
        okd.k = 0;
        okd.l = 0;
        glb glb = this.d;
        int ceil = (int) ((float) Math.ceil((double) (((float) okd.j) / ((float) RangesKt.coerceAtLeast(glb.b * glb.c, 1)))));
        okd.m = ceil;
        okd.l = (okd.k + ceil) - 1;
        int ceil2 = (int) ((float) Math.ceil((double) (((float) okd.j) / ((float) coerceAtLeast))));
        okd.p = ceil2;
        okd.o = (okd.n + ceil2) - 1;
        okd.b = 0;
        okd.c = 0;
        okd.e = i;
        int i3 = this.I;
        int i4 = this.d.g;
        int coerceAtLeast2 = RangesKt.coerceAtLeast(((i3 + i4) * ceil2) - i4, 0);
        glb glb2 = this.d;
        int i5 = coerceAtLeast2 + glb2.g;
        okd.f = i5;
        okd.g = i5 + glb2.k;
        arrayList2.add(okd);
        int i6 = this.I + this.d.g;
        int i7 = ((okd) CollectionsKt.first((List<? extends Object>) arrayList2)).o;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            okd okd2 = (okd) arrayList.get(i8);
            okd2.a(i8);
            okd2.b = 0;
            if (this.f) {
                i2 = i7 - (okd2.i / coerceAtLeast);
            } else {
                i2 = okd2.i / coerceAtLeast;
            }
            int i9 = i2 * i6;
            okd2.c = i9;
            okd2.e = i;
            okd2.d = i9;
            int i10 = this.d.j + i9;
            okd2.f = i10;
            okd2.g = i10;
            is1 is1 = okd2.q;
            if (!(is1 == null || (rect = is1.c) == null)) {
                rect.set(0, i9, i, i10);
            }
        }
        M(arrayList2);
    }

    public final int x0(int i, int i2) {
        int i3;
        okd okd = (okd) CollectionsKt.firstOrNull((List<? extends Object>) this.s);
        if (okd == null) {
            return -1;
        }
        if (this.E) {
            int i4 = okd.e;
            int i5 = okd.b;
            i3 = (i4 - i5) - (i - i5);
        } else {
            i3 = i - okd.b;
        }
        int i6 = ((i2 - okd.d) - this.Y) - (this.Z * this.K);
        boolean z = true;
        int coerceAtMost = RangesKt.coerceAtMost(i3 / this.J, this.d.b - 1);
        int i7 = this.K;
        int i8 = ((i6 + i7) / i7) - 1;
        if (this.f) {
            int i9 = okd.p;
            int i10 = this.d.b;
            int i11 = (((i9 * i10) - 1) - ((i8 * i10) + coerceAtMost)) + this.X;
            int i12 = okd.h;
            if (i11 > okd.i || i12 > i11) {
                z = false;
            }
            if (z) {
                return i11;
            }
            return -1;
        }
        int a2 = nl.a(i8, this.d.b, okd.h, coerceAtMost) - this.X;
        if (a2 <= okd.i) {
            return a2;
        }
        return -1;
    }

    public final int y0(int i) {
        ReentrantReadWriteLock.ReadLock readLock = this.r.readLock();
        readLock.lock();
        try {
            int z0 = z0(0, this.q.size() - 1, i);
            if (z0 == -1) {
                kg8.H("TIMELINE.ImmersiveBlockLayouter", 3, new a(i));
            }
            return z0;
        } finally {
            readLock.unlock();
        }
    }

    public final int z0(int i, int i2, int i3) {
        boolean z;
        if (i <= i2 && i >= 0) {
            ArrayList arrayList = this.q;
            if (i2 < arrayList.size() && i3 >= ((gam) arrayList.get(i)).e.getFirst() && i3 <= ((gam) arrayList.get(i2)).e.getLast()) {
                if (i == i2) {
                    return i;
                }
                int first = (((i3 - ((gam) arrayList.get(i)).e.getFirst()) * (i2 - i)) / (((gam) arrayList.get(i2)).e.getLast() - ((gam) arrayList.get(i)).e.getFirst())) + i;
                if (first < 0 || first >= arrayList.size()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    return -1;
                }
                if (i3 > ((gam) arrayList.get(first)).e.getLast()) {
                    return z0(first + 1, i2, i3);
                }
                if (i3 < ((gam) arrayList.get(first)).e.getFirst()) {
                    return z0(i, first - 1, i3);
                }
                return first;
            }
        }
        return -1;
    }
}
