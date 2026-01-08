package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.graphics.RectF;
import com.oplus.aiunit.vision.ln1;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: BlockSwitchAnimation.kt */
@SourceDebugExtension({"SMAP\nBlockSwitchAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockSwitchAnimation.kt\ncom/oplus/gallery/timelinepage/animation/BlockSwitchAnimation\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,242:1\n215#2,2:243\n215#2,2:245\n215#2,2:247\n215#2,2:249\n1855#3,2:251\n1855#3:253\n1856#3:255\n1#4:254\n*S KotlinDebug\n*F\n+ 1 BlockSwitchAnimation.kt\ncom/oplus/gallery/timelinepage/animation/BlockSwitchAnimation\n*L\n70#1:243,2\n74#1:245,2\n80#1:247,2\n84#1:249,2\n100#1:251,2\n176#1:253\n176#1:255\n*E\n"})
/* loaded from: classes10.dex */
public final class i72 extends ln1 {
    public final Rect k = new Rect();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i72(e72 e72, e72 e722, TimelineView timelineView) {
        super(e72, e722, timelineView);
        Intrinsics.checkNotNullParameter(e72, "selfLayouter");
        Intrinsics.checkNotNullParameter(e722, "targetLayouter");
        Intrinsics.checkNotNullParameter(timelineView, "timelineView");
    }

    @Override // com.oplus.aiunit.vision.ln1, com.oplus.aiunit.vision.ow1
    public final void a(int i, int i2, bhh bhh) {
        int i3;
        int i4;
        Iterator<Integer> it;
        int i5;
        int i6;
        int i7;
        int i8;
        i72 i72 = this;
        Intrinsics.checkNotNullParameter(bhh, "pivot");
        super.a(i, i2, bhh);
        T t = i72.b;
        e72 e72 = (e72) t;
        int p0 = e72.p0(i);
        F f = i72.f8249a;
        e72 e722 = (e72) f;
        int p02 = e722.p0(i);
        int i9 = p0 - p02;
        boolean z = i72.d;
        Rect rect = i72.k;
        int i10 = 0;
        int i11 = bhh.f2372a;
        if (z) {
            f.P(false, i, rect);
            i4 = e722.a0(i11);
            i3 = e72.a0(i11);
        } else {
            t.P(false, i, rect);
            int a0 = e72.a0(i11);
            int a02 = e722.a0(i11);
            i3 = a0;
            i4 = a02;
        }
        int i12 = e722.H;
        glb glb = e722.d;
        int i13 = glb.b;
        int i14 = glb.f;
        int i15 = ((i12 + i14) * i13) - i14;
        if (i15 > 0) {
            if (i72.j(p0, p02)) {
                i9 = g();
            }
            int i16 = e72.H;
            int i17 = e722.d.b;
            int i18 = e72.d.f;
            int i19 = ((i16 + i18) * i17) - i18;
            int i20 = i16 + i18;
            int x = tgc.x(((float) (i3 - ((i4 * i19) / i15))) / ((float) i20)) * i20;
            Iterator<Integer> it2 = e722.o.iterator();
            while (it2.hasNext()) {
                int nextInt = ((IntIterator) it2).nextInt();
                LinkedHashMap<Integer, wii> linkedHashMap = i72.f;
                Integer valueOf = Integer.valueOf(nextInt);
                glb glb2 = e722.d;
                e722.k0(nextInt);
                i62 i62 = new i62(glb2);
                IntRange q0 = e722.q0(nextInt);
                Intrinsics.checkNotNullParameter(q0, "<this>");
                IntRange intRange = new IntRange(q0.getFirst() + i9, q0.getLast() + i9);
                List<Rect> s0 = e72.s0(intRange);
                if (s0.isEmpty()) {
                    kg8.e("BlockSwitchAnimation", "prepareBlockAnimator. from, list is empty, rowRange=" + intRange, null);
                    i5 = x;
                    it = it2;
                    i6 = i10;
                } else {
                    e722.m0(true, nextInt, rect);
                    i62.c.set(rect);
                    rect.left = i10;
                    rect.top = ((Rect) CollectionsKt.first((List<? extends Object>) s0)).top;
                    rect.right = i19;
                    rect.bottom = ((Rect) CollectionsKt.last((List<? extends Object>) s0)).bottom;
                    rect.offset(x, i10);
                    i62.d.set(rect);
                    i62.l = e722.d.f;
                    i62.m = e72.d.f;
                    if (e72.f) {
                        i8 = intRange.getLast() + 1;
                        i7 = intRange.getFirst() - 1;
                    } else {
                        i8 = intRange.getFirst() - 1;
                        i7 = intRange.getLast() + 1;
                    }
                    Rect rect2 = new Rect();
                    e72.o0(i8, rect2);
                    Rect rect3 = new Rect();
                    e72.o0(i7, rect3);
                    int i21 = e722.d.g;
                    int[] iArr = i62.n;
                    i6 = 0;
                    iArr[0] = i21;
                    int i22 = ((Rect) CollectionsKt.first((List<? extends Object>) s0)).top - rect2.bottom;
                    int[] iArr2 = i62.o;
                    iArr2[0] = i22;
                    int k = w65.k(intRange) - 1;
                    int i23 = 0;
                    while (i23 < k) {
                        int i24 = i23 + 1;
                        iArr[i24] = e722.d.g;
                        iArr2[i24] = s0.get(i24).top - s0.get(i23).bottom;
                        it2 = it2;
                        i23 = i24;
                        x = x;
                    }
                    i5 = x;
                    it = it2;
                    iArr[iArr.length - 1] = e722.d.g;
                    iArr2[iArr.length - 1] = rect3.top - ((Rect) CollectionsKt.last((List<? extends Object>) s0)).bottom;
                }
                linkedHashMap.put(valueOf, i62);
                i72 = this;
                x = i5;
                it2 = it;
                i10 = i6;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ow1, com.oplus.aiunit.vision.qna
    public final boolean c() {
        List listOf = CollectionsKt.listOf((Object[]) new String[]{"YEAR", "MONTH", "DAY_MORE_COL", "DAY", "DAY_LESS_COL"});
        if (listOf.indexOf(((e72) this.f8249a).d.f4628a) > listOf.indexOf(((e72) this.b).d.f4628a)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.ow1
    public final void e(int i, int i2, bhh bhh) {
        boolean z;
        int i3;
        Intrinsics.checkNotNullParameter(bhh, "pivot");
        F f = this.f8249a;
        boolean z2 = f instanceof aza;
        if (z2) {
            Intrinsics.checkNotNullParameter(bhh, "pivot");
            boolean z3 = this.d;
            ln1.c cVar = this.h;
            if (z3) {
                cVar.a(1.0f, 0);
            } else {
                cVar.a(0.0f, 0);
            }
        }
        e72 e72 = (e72) this.b;
        e72 e722 = (e72) f;
        int p0 = e72.p0(i) - e722.p0(i);
        Iterator<Integer> it = e722.n.iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            is1 i4 = e722.i(nextInt);
            if (i4 != null) {
                LinkedHashMap<Integer, d95> linkedHashMap = this.e;
                Integer valueOf = Integer.valueOf(nextInt);
                p05 p05 = new p05(i4);
                p05.l = this.d;
                List listOf = CollectionsKt.listOf((Object[]) new String[]{"DAY", "DAY_LESS_COL", "DAY_MORE_COL"});
                boolean z4 = false;
                if (!listOf.contains(e722.d.f4628a) || !listOf.contains(e72.d.f4628a)) {
                    z = false;
                } else {
                    z = true;
                }
                if (z || z2) {
                    z4 = true;
                }
                p05.m = z4;
                Rect rect = this.k;
                e722.O(true, nextInt, rect);
                RectF rectF = p05.c;
                rectF.set(rect);
                e72.o0(e722.h0(nextInt) + p0, rect);
                RectF rectF2 = p05.d;
                rectF2.set(rectF);
                float f2 = ((float) rect.top) - (rectF.top + ((float) i4.b.i));
                if (z2 && (i3 = e722.i) > 0) {
                    float f3 = (float) (i3 / 5);
                    f2 = RangesKt.coerceIn(f2, -f3, f3);
                }
                rectF2.offset(0.0f, f2);
                linkedHashMap.put(valueOf, p05);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ln1
    public final void k(float f) {
        float f2;
        float f3;
        if (this.f8249a instanceof aza) {
            f(f);
            f3 = i();
            f2 = i();
        } else {
            f2 = 1.0f - f;
            f3 = f;
        }
        boolean z = this.d;
        LinkedHashMap<Integer, d95> linkedHashMap = this.e;
        LinkedHashMap<Integer, wii> linkedHashMap2 = this.f;
        if (z) {
            float h = h();
            for (Map.Entry<Integer, wii> entry : linkedHashMap2.entrySet()) {
                wii value = entry.getValue();
                value.d(f);
                value.c(h);
            }
            for (Map.Entry<Integer, d95> entry2 : linkedHashMap.entrySet()) {
                d95 value2 = entry2.getValue();
                value2.d(f);
                value2.c(f2);
            }
            return;
        }
        float h2 = h();
        for (Map.Entry<Integer, wii> entry3 : linkedHashMap2.entrySet()) {
            wii value3 = entry3.getValue();
            value3.d(1.0f - f);
            value3.c(h2);
        }
        for (Map.Entry<Integer, d95> entry4 : linkedHashMap.entrySet()) {
            d95 value4 = entry4.getValue();
            value4.d(1.0f - f);
            value4.c(f3);
        }
    }
}
