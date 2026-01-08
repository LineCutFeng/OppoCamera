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

/* compiled from: BlockImmersiveSwitchAnimation.kt */
@SourceDebugExtension({"SMAP\nBlockImmersiveSwitchAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockImmersiveSwitchAnimation.kt\ncom/oplus/gallery/timelinepage/animation/BlockImmersiveSwitchAnimation\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,196:1\n215#2,2:197\n215#2,2:199\n215#2,2:201\n215#2,2:203\n1855#3,2:205\n1855#3,2:207\n*S KotlinDebug\n*F\n+ 1 BlockImmersiveSwitchAnimation.kt\ncom/oplus/gallery/timelinepage/animation/BlockImmersiveSwitchAnimation\n*L\n59#1:197,2\n63#1:199,2\n68#1:201,2\n72#1:203,2\n86#1:205,2\n148#1:207,2\n*E\n"})
/* loaded from: classes10.dex */
public final class d72 extends ln1 {
    public final Rect k = new Rect();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d72(aza aza, aza aza2, TimelineView timelineView) {
        super(aza, aza2, timelineView);
        Intrinsics.checkNotNullParameter(aza, "selfLayouter");
        Intrinsics.checkNotNullParameter(aza2, "targetLayouter");
        Intrinsics.checkNotNullParameter(timelineView, "timelineView");
    }

    @Override // com.oplus.aiunit.vision.ln1, com.oplus.aiunit.vision.ow1
    public final void a(int i, int i2, bhh bhh) {
        int i3;
        int i4;
        int[] iArr;
        int[] iArr2;
        d72 d72 = this;
        Intrinsics.checkNotNullParameter(bhh, "pivot");
        super.a(i, i2, bhh);
        e72 e72 = (e72) d72.b;
        int p0 = e72.p0(i);
        e72 e722 = (e72) d72.f8249a;
        int p02 = e722.p0(i);
        int i5 = p0 - p02;
        int i6 = e722.H;
        glb glb = e722.d;
        int i7 = glb.b;
        int i8 = glb.f;
        int i9 = ((i6 + i8) * i7) - i8;
        if (i9 > 0) {
            int i10 = e72.H;
            int i11 = e72.d.f;
            int i12 = ((i10 + i11) * i7) - i11;
            if (d72.j(p0, p02)) {
                i5 = g();
            }
            boolean z = d72.d;
            int i13 = bhh.f2372a;
            if (z) {
                i4 = e722.a0(i13);
                i3 = e72.a0(i13);
            } else {
                int a0 = e72.a0(i13);
                int a02 = e722.a0(i13);
                i3 = a0;
                i4 = a02;
            }
            int i14 = i3 - ((i4 * i12) / i9);
            int i15 = e72.H + e72.d.f;
            int x = tgc.x(((float) i14) / ((float) i15)) * i15;
            Iterator<Integer> it = e722.o.iterator();
            while (it.hasNext()) {
                int nextInt = ((IntIterator) it).nextInt();
                LinkedHashMap<Integer, wii> linkedHashMap = d72.f;
                Integer valueOf = Integer.valueOf(nextInt);
                glb glb2 = e722.d;
                e722.k0(nextInt);
                i62 i62 = new i62(glb2);
                IntRange q0 = e722.q0(nextInt);
                Intrinsics.checkNotNullParameter(q0, "<this>");
                IntRange intRange = new IntRange(q0.getFirst() + i5, q0.getLast() + i5);
                List<Rect> s0 = e72.s0(intRange);
                if (s0.isEmpty()) {
                    kg8.e("BlockImmersiveSwitchAnimation", "prepareBlockAnimator. from, list is empty, rowRange=" + intRange, null);
                } else {
                    Rect rect = d72.k;
                    e722.m0(true, nextInt, rect);
                    i62.c.set(rect);
                    rect.left = 0;
                    rect.top = ((Rect) CollectionsKt.first((List<? extends Object>) s0)).top;
                    rect.right = i12;
                    rect.bottom = ((Rect) CollectionsKt.last((List<? extends Object>) s0)).bottom;
                    rect.offset(x, 0);
                    i62.d.set(rect);
                    i62.l = e722.d.f;
                    i62.m = e72.d.f;
                    int k = w65.k(intRange) - 1;
                    int i16 = 0;
                    while (true) {
                        iArr = i62.o;
                        iArr2 = i62.n;
                        if (i16 >= k) {
                            break;
                        }
                        int i17 = i16 + 1;
                        iArr2[i17] = e722.d.g;
                        iArr[i17] = s0.get(i17).top - s0.get(i16).bottom;
                        i16 = i17;
                    }
                    if (iArr2.length > 1) {
                        iArr2[0] = iArr2[1];
                        iArr[0] = iArr[1];
                        iArr2[iArr2.length - 1] = iArr2[iArr2.length - 2];
                        iArr[iArr2.length - 1] = iArr[iArr2.length - 2];
                    }
                    Intrinsics.checkNotNullParameter(e722.o, "<set-?>");
                }
                linkedHashMap.put(valueOf, i62);
                d72 = this;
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
        float f;
        Intrinsics.checkNotNullParameter(bhh, "pivot");
        Intrinsics.checkNotNullParameter(bhh, "pivot");
        boolean z = this.d;
        ln1.c cVar = this.h;
        if (z) {
            cVar.a(1.0f, 0);
        } else {
            cVar.a(0.0f, 0);
        }
        e72 e72 = (e72) this.b;
        int p0 = e72.p0(i);
        e72 e722 = (e72) this.f8249a;
        int p02 = p0 - e722.p0(i);
        Iterator<Integer> it = e722.n.iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            is1 i3 = e722.i(nextInt);
            if (i3 != null) {
                LinkedHashMap<Integer, d95> linkedHashMap = this.e;
                Integer valueOf = Integer.valueOf(nextInt);
                d95 d95 = new d95(i3);
                Rect rect = this.k;
                e722.O(true, nextInt, rect);
                RectF rectF = d95.c;
                rectF.set(rect);
                e72.o0(e722.l0(nextInt) + p02, rect);
                RectF rectF2 = d95.d;
                rectF2.set(rectF);
                int i4 = e722.i;
                if (i4 > 0) {
                    float f2 = (float) (i4 / 5);
                    f = RangesKt.coerceIn(((float) rect.top) - rectF.top, -f2, f2);
                } else {
                    f = ((float) rect.top) - rectF.top;
                }
                rectF2.offset(0.0f, f);
                linkedHashMap.put(valueOf, d95);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ln1
    public final void k(float f) {
        f(f);
        float h = h();
        float i = i();
        boolean z = this.d;
        LinkedHashMap<Integer, d95> linkedHashMap = this.e;
        LinkedHashMap<Integer, wii> linkedHashMap2 = this.f;
        if (z) {
            for (Map.Entry<Integer, wii> entry : linkedHashMap2.entrySet()) {
                wii value = entry.getValue();
                value.d(f);
                value.c(h);
            }
            for (Map.Entry<Integer, d95> entry2 : linkedHashMap.entrySet()) {
                d95 value2 = entry2.getValue();
                value2.d(f);
                value2.c(i);
            }
            return;
        }
        for (Map.Entry<Integer, wii> entry3 : linkedHashMap2.entrySet()) {
            wii value3 = entry3.getValue();
            value3.d(1.0f - f);
            value3.c(h);
        }
        for (Map.Entry<Integer, d95> entry4 : linkedHashMap.entrySet()) {
            d95 value4 = entry4.getValue();
            value4.d(1.0f - f);
            value4.c(i);
        }
    }
}
