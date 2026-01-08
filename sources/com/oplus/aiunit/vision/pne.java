package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import com.oplus.gallery.business_lib.R$dimen;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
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

/* compiled from: OverSwitchAnimation.kt */
@SourceDebugExtension({"SMAP\nOverSwitchAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverSwitchAnimation.kt\ncom/oplus/gallery/timelinepage/animation/OverSwitchAnimation\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,155:1\n215#2,2:156\n215#2,2:158\n1855#3,2:160\n1855#3:162\n1856#3:164\n1#4:163\n*S KotlinDebug\n*F\n+ 1 OverSwitchAnimation.kt\ncom/oplus/gallery/timelinepage/animation/OverSwitchAnimation\n*L\n71#1:156,2\n74#1:158,2\n82#1:160,2\n97#1:162\n97#1:164\n*E\n"})
/* loaded from: classes10.dex */
public final class pne extends ow1<e72, BaseLayouter> {
    public final Rect g = new Rect();
    public final float h;
    public final float i;
    public float j;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pne(e72 e72, BaseLayouter baseLayouter, TimelineView timelineView) {
        super(e72, baseLayouter, false, 4);
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(e72, "selfLayouter");
        Intrinsics.checkNotNullParameter(baseLayouter, "targetLayouter");
        Intrinsics.checkNotNullParameter(timelineView, "timelineView");
        boolean z = rfm.i;
        if (z) {
            Context context = timelineView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            f = r8j.c(context, "pref_timeline_animation_debug", "OVER_MIN_SCALE_FACTOR", timelineView.getContext().getResources().getFloat(R$dimen.over_min_scale_factor));
        } else {
            f = timelineView.getContext().getResources().getFloat(R$dimen.over_min_scale_factor);
        }
        this.h = f;
        if (z) {
            Context context2 = timelineView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            f2 = r8j.c(context2, "pref_timeline_animation_debug", "OVER_MAX_SCALE_FACTOR", timelineView.getContext().getResources().getFloat(R$dimen.over_max_scale_factor));
        } else {
            f2 = timelineView.getContext().getResources().getFloat(R$dimen.over_max_scale_factor);
        }
        this.i = f2;
    }

    @Override // com.oplus.aiunit.vision.ow1
    public final void a(int i, int i2, bhh bhh) {
        int i3;
        Iterator<Integer> it;
        float f;
        float f2;
        int[] iArr;
        int[] iArr2;
        int i4;
        int i5;
        float f3;
        float f4;
        bhh bhh2 = bhh;
        Intrinsics.checkNotNullParameter(bhh2, "pivot");
        boolean z = this.d;
        F f5 = this.f8249a;
        if (z) {
            i3 = ((e72) f5).h / 2;
        } else {
            i3 = bhh2.f2372a;
        }
        e72 e72 = (e72) f5;
        Iterator<Integer> it2 = e72.o.iterator();
        while (it2.hasNext()) {
            int nextInt = ((IntIterator) it2).nextInt();
            LinkedHashMap<Integer, wii> linkedHashMap = this.f;
            Integer valueOf = Integer.valueOf(nextInt);
            glb glb = e72.d;
            e72.k0(nextInt);
            i62 i62 = new i62(glb);
            IntRange q0 = e72.q0(nextInt);
            List<Rect> s0 = e72.s0(q0);
            if (s0.isEmpty()) {
                kg8.e("OverSwitchAnimation", "prepareContentAnimators. from, list is empty, rowRange=" + q0, null);
                it = it2;
            } else {
                Rect rect = this.g;
                e72.m0(true, nextInt, rect);
                i62.c.set(rect);
                RectF rectF = i62.d;
                int i6 = bhh2.b;
                boolean z2 = this.d;
                float f6 = this.h;
                float f7 = this.i;
                if (z2) {
                    f = f6;
                } else {
                    f = f7;
                }
                Intrinsics.checkNotNullParameter(rectF, "<this>");
                Intrinsics.checkNotNullParameter(rect, "startRect");
                it = it2;
                float f8 = (float) i3;
                rectF.left = (((float) (rect.left - i3)) * f) + f8;
                rectF.right = (((float) (rect.right - i3)) * f) + f8;
                float f9 = (float) i6;
                rectF.top = (((float) (rect.top - i6)) * f) + f9;
                rectF.bottom = (((float) (rect.bottom - i6)) * f) + f9;
                int i7 = e72.d.f;
                i62.l = i7;
                float f10 = (float) i7;
                if (this.d) {
                    f2 = f6;
                } else {
                    f2 = f7;
                }
                i62.m = (int) (f2 * f10);
                int k = w65.k(q0) - 1;
                int i8 = 0;
                while (true) {
                    iArr = i62.o;
                    iArr2 = i62.n;
                    if (i8 >= k) {
                        break;
                    }
                    int i9 = i8 + 1;
                    iArr2[i9] = e72.d.g;
                    float f11 = (float) (s0.get(i9).top - s0.get(i8).bottom);
                    if (this.d) {
                        f4 = f6;
                    } else {
                        f4 = f7;
                    }
                    iArr[i9] = (int) (f4 * f11);
                    i8 = i9;
                }
                if (!(f5 instanceof aza)) {
                    if (e72.f) {
                        i5 = q0.getLast() + 1;
                        i4 = q0.getFirst() - 1;
                    } else {
                        i5 = q0.getFirst() - 1;
                        i4 = q0.getLast() + 1;
                    }
                    Rect rect2 = new Rect();
                    e72.o0(i5, rect2);
                    Rect rect3 = new Rect();
                    e72.o0(i4, rect3);
                    iArr2[0] = e72.d.g;
                    float f12 = (float) (((Rect) CollectionsKt.first((List<? extends Object>) s0)).top - rect2.bottom);
                    if (this.d) {
                        f3 = f6;
                    } else {
                        f3 = f7;
                    }
                    iArr[0] = (int) (f3 * f12);
                    iArr2[iArr2.length - 1] = e72.d.g;
                    int length = iArr2.length - 1;
                    float f13 = (float) (rect3.top - ((Rect) CollectionsKt.last((List<? extends Object>) s0)).bottom);
                    if (!this.d) {
                        f6 = f7;
                    }
                    iArr[length] = (int) (f6 * f13);
                } else if (iArr2.length > 1) {
                    iArr2[0] = iArr2[1];
                    iArr[0] = iArr[1];
                    iArr2[iArr2.length - 1] = iArr2[iArr2.length - 2];
                    iArr[iArr2.length - 1] = iArr[iArr2.length - 2];
                }
            }
            linkedHashMap.put(valueOf, i62);
            bhh2 = bhh;
            it2 = it;
        }
    }

    @Override // com.oplus.aiunit.vision.ow1
    public final void e(int i, int i2, bhh bhh) {
        int i3;
        Intrinsics.checkNotNullParameter(bhh, "pivot");
        boolean z = this.d;
        F f = this.f8249a;
        if (z) {
            i3 = ((e72) f).h / 2;
        } else {
            i3 = bhh.f2372a;
        }
        Iterator<Integer> it = ((e72) f).n.iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            is1 i4 = ((e72) f).i(nextInt);
            if (i4 != null) {
                LinkedHashMap<Integer, d95> linkedHashMap = this.e;
                Integer valueOf = Integer.valueOf(nextInt);
                d95 d95 = new d95(i4);
                Rect rect = this.g;
                ((e72) f).O(true, nextInt, rect);
                RectF rectF = d95.c;
                rectF.set(rect);
                RectF rectF2 = d95.d;
                int i5 = bhh.b;
                Intrinsics.checkNotNullParameter(rectF2, "<this>");
                Intrinsics.checkNotNullParameter(rectF, "startRect");
                float f2 = (float) i3;
                rectF2.left = kw5.a(rectF.left, f2, 1.0f, f2);
                rectF2.right = kw5.a(rectF.right, f2, 1.0f, f2);
                float f3 = (float) i5;
                rectF2.top = kw5.a(rectF.top, f3, 1.0f, f3);
                rectF2.bottom = kw5.a(rectF.bottom, f3, 1.0f, f3);
                linkedHashMap.put(valueOf, d95);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ow1, com.oplus.aiunit.vision.qna
    public final void setProgress(float f) {
        this.j = f;
        for (Map.Entry<Integer, wii> entry : this.f.entrySet()) {
            entry.getValue().d(this.j);
        }
        for (Map.Entry<Integer, d95> entry2 : this.e.entrySet()) {
            d95 value = entry2.getValue();
            value.d(this.j);
            value.k.f = true;
        }
    }
}
