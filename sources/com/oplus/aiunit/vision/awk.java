package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SlotFadeAnimation.kt */
@SourceDebugExtension({"SMAP\nSlotFadeAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotFadeAnimation.kt\ncom/oplus/gallery/timelinepage/animation/SlotFadeAnimation\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,92:1\n215#2,2:93\n215#2,2:95\n1855#3,2:97\n1855#3,2:99\n*S KotlinDebug\n*F\n+ 1 SlotFadeAnimation.kt\ncom/oplus/gallery/timelinepage/animation/SlotFadeAnimation\n*L\n43#1:93,2\n47#1:95,2\n59#1:97,2\n77#1:99,2\n*E\n"})
/* loaded from: classes10.dex */
public final class awk extends ow1<BaseLayouter, BaseLayouter> {
    public static final COUIEaseInterpolator h = new COUIEaseInterpolator();
    public float g;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public awk(BaseLayouter baseLayouter, BaseLayouter baseLayouter2) {
        super(baseLayouter, baseLayouter2, false, 12);
        Intrinsics.checkNotNullParameter(baseLayouter, "selfLayouter");
        Intrinsics.checkNotNullParameter(baseLayouter2, "targetLayouter");
    }

    @Override // com.oplus.aiunit.vision.ow1
    public final void a(int i, int i2, bhh bhh) {
        Intrinsics.checkNotNullParameter(bhh, "pivot");
        Rect rect = new Rect();
        F f = this.f8249a;
        Iterator<Integer> it = f.p.iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            LinkedHashMap<Integer, wii> linkedHashMap = this.f;
            Integer valueOf = Integer.valueOf(nextInt);
            wii wii = new wii();
            f.N(true, nextInt, rect);
            wii.c.set(rect);
            wii.d.set(rect);
            float f2 = f.d.h;
            wii.h = f2;
            wii.i = f2;
            linkedHashMap.put(valueOf, wii);
        }
    }

    @Override // com.oplus.aiunit.vision.ow1
    public final void e(int i, int i2, bhh bhh) {
        Intrinsics.checkNotNullParameter(bhh, "pivot");
        Rect rect = new Rect();
        F f = this.f8249a;
        Iterator<Integer> it = f.n.iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            is1 i3 = f.i(nextInt);
            if (i3 != null) {
                LinkedHashMap<Integer, d95> linkedHashMap = this.e;
                Integer valueOf = Integer.valueOf(nextInt);
                d95 d95 = new d95(i3);
                f.O(true, nextInt, rect);
                d95.c.set(rect);
                d95.d.set(rect);
                linkedHashMap.put(valueOf, d95);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ow1, com.oplus.aiunit.vision.qna
    public final void setProgress(float f) {
        float f2;
        this.g = f;
        boolean z = this.d;
        COUIEaseInterpolator cOUIEaseInterpolator = h;
        if (z) {
            f2 = 1.0f - ((Number) tgc.f(Float.valueOf(cOUIEaseInterpolator.getInterpolation(f)), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
        } else {
            f2 = ((Number) tgc.f(Float.valueOf(cOUIEaseInterpolator.getInterpolation(f)), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
        }
        for (Map.Entry<Integer, wii> entry : this.f.entrySet()) {
            wii value = entry.getValue();
            value.d(this.g);
            value.c(f2);
        }
        for (Map.Entry<Integer, d95> entry2 : this.e.entrySet()) {
            d95 value2 = entry2.getValue();
            value2.d(this.g);
            value2.c(f2);
        }
    }
}
