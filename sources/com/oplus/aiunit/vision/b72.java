package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.graphics.Rect;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.aiunit.vision.peb;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: BlockFadeAnimation.kt */
@SourceDebugExtension({"SMAP\nBlockFadeAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockFadeAnimation.kt\ncom/oplus/gallery/timelinepage/animation/BlockFadeAnimation\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,120:1\n215#2,2:121\n215#2,2:123\n1855#3,2:125\n1855#3,2:127\n*S KotlinDebug\n*F\n+ 1 BlockFadeAnimation.kt\ncom/oplus/gallery/timelinepage/animation/BlockFadeAnimation\n*L\n47#1:121,2\n57#1:123,2\n69#1:125,2\n87#1:127,2\n*E\n"})
/* loaded from: classes10.dex */
public final class b72 extends ow1<e72, BaseLayouter> {
    public static final COUIEaseInterpolator h = new COUIEaseInterpolator();
    public static final peb i = peb.a.a(new PointF(0.4f, 1.0f));
    public static final peb j = peb.a.a(new PointF(0.6f, 0.0f));
    public final boolean g;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b72(e72 e72, BaseLayouter baseLayouter, boolean z) {
        super(e72, baseLayouter, false, 12);
        Intrinsics.checkNotNullParameter(e72, "selfLayouter");
        Intrinsics.checkNotNullParameter(baseLayouter, "targetLayouter");
        this.g = z;
    }

    @Override // com.oplus.aiunit.vision.ow1
    public final void a(int i2, int i3, bhh bhh) {
        int[] iArr;
        int[] iArr2;
        Intrinsics.checkNotNullParameter(bhh, "pivot");
        Rect rect = new Rect();
        e72 e72 = (e72) this.f8249a;
        Iterator<Integer> it = e72.o.iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            LinkedHashMap<Integer, wii> linkedHashMap = this.f;
            Integer valueOf = Integer.valueOf(nextInt);
            glb glb = e72.d;
            e72.k0(nextInt);
            i62 i62 = new i62(glb);
            IntRange q0 = e72.q0(nextInt);
            e72.m0(true, nextInt, rect);
            i62.c.set(rect);
            i62.d.set(rect);
            int i4 = e72.d.f;
            i62.l = i4;
            i62.m = i4;
            int k = w65.k(q0) - 1;
            int i5 = 0;
            while (true) {
                iArr = i62.o;
                iArr2 = i62.n;
                if (i5 >= k) {
                    break;
                }
                i5++;
                int i6 = e72.d.g;
                iArr2[i5] = i6;
                iArr[i5] = i6;
            }
            if (iArr2.length > 1) {
                iArr2[0] = iArr2[1];
                iArr[0] = iArr[1];
                iArr2[iArr2.length - 1] = iArr2[iArr2.length - 2];
                iArr[iArr2.length - 1] = iArr[iArr2.length - 2];
            }
            linkedHashMap.put(valueOf, i62);
        }
    }

    @Override // com.oplus.aiunit.vision.ow1
    public final void e(int i2, int i3, bhh bhh) {
        Intrinsics.checkNotNullParameter(bhh, "pivot");
        Rect rect = new Rect();
        F f = this.f8249a;
        Iterator<Integer> it = ((e72) f).n.iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            is1 i4 = ((e72) f).i(nextInt);
            if (i4 != null) {
                LinkedHashMap<Integer, d95> linkedHashMap = this.e;
                Integer valueOf = Integer.valueOf(nextInt);
                d95 d95 = new d95(i4);
                ((e72) f).O(true, nextInt, rect);
                d95.c.set(rect);
                d95.d.set(rect);
                linkedHashMap.put(valueOf, d95);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ow1, com.oplus.aiunit.vision.qna
    public final void setProgress(float f) {
        float f2;
        float f3;
        boolean z = this.d;
        if (!z) {
            f = 1.0f - f;
        }
        COUIEaseInterpolator cOUIEaseInterpolator = h;
        peb peb = i;
        boolean z2 = this.g;
        if (!z2) {
            f2 = cOUIEaseInterpolator.getInterpolation(f);
        } else if (z) {
            f2 = cOUIEaseInterpolator.getInterpolation(peb.getInterpolation(f));
        } else {
            f2 = cOUIEaseInterpolator.getInterpolation(j.getInterpolation(f));
        }
        float f4 = 1.0f - f2;
        for (Map.Entry<Integer, wii> entry : this.f.entrySet()) {
            wii value = entry.getValue();
            value.d(f);
            value.c(f4);
        }
        if (z2) {
            f3 = cOUIEaseInterpolator.getInterpolation(peb.getInterpolation(f));
        } else {
            f3 = cOUIEaseInterpolator.getInterpolation(f);
        }
        float f5 = 1.0f - f3;
        for (Map.Entry<Integer, d95> entry2 : this.e.entrySet()) {
            d95 value2 = entry2.getValue();
            value2.d(f);
            value2.c(f5);
        }
    }
}
