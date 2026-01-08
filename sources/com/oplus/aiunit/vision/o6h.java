package com.oplus.aiunit.vision;

import android.animation.TimeInterpolator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.aiunit.vision.peb;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* compiled from: PickedYMSwitchAnimation.kt */
@SourceDebugExtension({"SMAP\nPickedYMSwitchAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedYMSwitchAnimation.kt\ncom/oplus/gallery/timelinepage/animation/PickedYMSwitchAnimation\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,185:1\n215#2,2:186\n215#2,2:188\n1855#3:190\n1855#3,2:191\n1856#3:193\n1855#3,2:194\n1855#3:196\n1855#3,2:197\n1856#3:199\n*S KotlinDebug\n*F\n+ 1 PickedYMSwitchAnimation.kt\ncom/oplus/gallery/timelinepage/animation/PickedYMSwitchAnimation\n*L\n60#1:186,2\n63#1:188,2\n68#1:190\n71#1:191,2\n68#1:193\n86#1:194,2\n107#1:196\n112#1:197,2\n107#1:199\n*E\n"})
/* loaded from: classes10.dex */
public final class o6h extends ow1<BaseLayouter, BaseLayouter> {
    public static final COUIMoveEaseInterpolator k;
    public static final v8b l;
    public static final COUIEaseInterpolator m = new COUIEaseInterpolator();
    public static final peb n = peb.a.a(new PointF(0.6f, 0.0f));
    public static final peb o = peb.a.a(new PointF(0.4f, 1.0f));
    public final jt1<?> g;
    public final jt1<? extends BaseLayouter> h;
    public final jt1<? extends BaseLayouter> i;
    public float j;

    /* compiled from: PickedYMSwitchAnimation.kt */
    /* loaded from: classes10.dex */
    public final class a extends d95 {
        public final /* synthetic */ o6h l;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(o6h o6h, is1 is1) {
            super(is1);
            Intrinsics.checkNotNullParameter(is1, "nodeDecoration");
            this.l = o6h;
        }

        @Override // com.oplus.aiunit.vision.wii
        public final void b(float f) {
            float f2;
            super.b(f);
            if (Intrinsics.areEqual(this.l.g.i.f4628a, "PICKED_MONTH")) {
                f2 = o6h.m.getInterpolation(o6h.n.getInterpolation(f));
            } else {
                f2 = 1.0f - o6h.m.getInterpolation(o6h.o.getInterpolation(f));
            }
            c(f2);
        }
    }

    /* compiled from: PickedYMSwitchAnimation.kt */
    /* loaded from: classes10.dex */
    public final class b extends wii {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        @Override // com.oplus.aiunit.vision.wii
        public final void b(float f) {
            TimeInterpolator timeInterpolator;
            peb peb;
            o6h o6h = o6h.this;
            if (Intrinsics.areEqual(o6h.g.i.f4628a, "PICKED_YEAR")) {
                if (o6h.f()) {
                    peb = o6h.o;
                } else {
                    peb = o6h.n;
                }
                c(1.0f - o6h.m.getInterpolation(peb.getInterpolation(f)));
            }
            if (o6h.f()) {
                timeInterpolator = o6h.k;
            } else {
                timeInterpolator = o6h.l;
            }
            RectF rectF = this.c;
            RectF rectF2 = this.d;
            float interpolation = timeInterpolator.getInterpolation(f);
            RectF rectF3 = this.e;
            wii.a(rectF, rectF2, interpolation, rectF3);
            this.f = rectF3.width() / RangesKt.coerceAtLeast(rectF.width(), 1.0f);
            this.g = rectF3.height() / RangesKt.coerceAtLeast(rectF.height(), 1.0f);
            float f2 = this.h;
            this.j = kw5.a(this.i, f2, f, f2);
        }
    }

    static {
        COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = new COUIMoveEaseInterpolator();
        k = cOUIMoveEaseInterpolator;
        l = new v8b(cOUIMoveEaseInterpolator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r6v4. Raw type applied. Possible types: com.oplus.aiunit.vision.jt1<? extends com.oplus.gallery.business_lib.timeline.layout.BaseLayouter> */
    /* JADX DEBUG: Type inference failed for r4v1. Raw type applied. Possible types: com.oplus.aiunit.vision.jt1<? extends com.oplus.gallery.business_lib.timeline.layout.BaseLayouter> */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o6h(jt1<?> jt1, jt1<?> jt12, boolean z) {
        super(jt1.i(), jt12.i(), z, 8);
        jt1 jt13;
        Intrinsics.checkNotNullParameter(jt1, "self");
        Intrinsics.checkNotNullParameter(jt12, TypedValues.AttributesType.S_TARGET);
        this.g = jt1;
        if (Intrinsics.areEqual(jt1.i.f4628a, "PICKED_YEAR")) {
            jt13 = jt1;
        } else {
            jt13 = jt12;
        }
        this.h = jt13;
        this.i = !Intrinsics.areEqual(jt1.i.f4628a, "PICKED_MONTH") ? jt12 : jt1;
    }

    @Override // com.oplus.aiunit.vision.ow1
    public final void a(int i, int i2, bhh bhh) {
        LinkedHashMap<Integer, wii> linkedHashMap;
        boolean z;
        Intrinsics.checkNotNullParameter(bhh, "pivot");
        Rect rect = new Rect();
        jt1<? extends BaseLayouter> jt1 = this.h;
        BaseLayouter i3 = jt1.i();
        BaseLayouter i4 = this.i.i();
        Iterator<Integer> it = i3.n.iterator();
        while (it.hasNext()) {
            gam g = jt1.n().g(((IntIterator) it).nextInt());
            if (g != null) {
                Rect rect2 = new Rect();
                boolean z2 = true;
                i3.N(true, g.l, rect2);
                Iterator<Integer> it2 = g.e.iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    linkedHashMap = this.f;
                    if (!hasNext) {
                        break;
                    }
                    int nextInt = ((IntIterator) it2).nextInt();
                    if (nextInt != g.l && i4.A(nextInt)) {
                        b bVar = new b();
                        i4.N(z2, nextInt, rect);
                        RectF rectF = bVar.d;
                        rectF.set(rect);
                        rect.offset(rect2.left - rect.left, rect2.top - rect.top);
                        RectF rectF2 = bVar.c;
                        rectF2.set(rect);
                        bVar.h = i3.d.h;
                        bVar.i = i4.d.h;
                        ClosedFloatingPointRange<Float> rangeTo = RangesKt.rangeTo(0.0f, (float) this.f8249a.i);
                        if (rangeTo.contains(Float.valueOf(rectF2.top)) || rangeTo.contains(Float.valueOf(rectF2.bottom)) || rangeTo.contains(Float.valueOf(rectF.top)) || rangeTo.contains(Float.valueOf(rectF.bottom))) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            linkedHashMap.put(Integer.valueOf(nextInt), bVar);
                        }
                    }
                    z2 = true;
                }
                if (i3.A(g.l) || i4.A(g.l)) {
                    Integer valueOf = Integer.valueOf(g.l);
                    b bVar2 = new b();
                    bVar2.c.set(rect2);
                    i4.N(true, g.l, rect);
                    bVar2.d.set(rect);
                    bVar2.h = i3.d.h;
                    bVar2.i = i4.d.h;
                    linkedHashMap.put(valueOf, bVar2);
                }
            }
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
                a aVar = new a(this, i3);
                f.O(true, nextInt, rect);
                aVar.c.set(rect);
                aVar.d.set(rect);
                linkedHashMap.put(valueOf, aVar);
            }
        }
    }

    public final boolean f() {
        boolean z = this.d;
        jt1<?> jt1 = this.g;
        if ((!z || !Intrinsics.areEqual(jt1.i.f4628a, "PICKED_YEAR")) && (this.d || !Intrinsics.areEqual(jt1.i.f4628a, "PICKED_MONTH"))) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.ow1, com.oplus.aiunit.vision.qna
    public final void setProgress(float f) {
        float f2;
        wii wii;
        RectF rectF;
        wii wii2;
        this.j = f;
        if (f()) {
            f2 = this.j;
        } else {
            f2 = 1.0f - this.j;
        }
        LinkedHashMap<Integer, wii> linkedHashMap = this.f;
        for (Map.Entry<Integer, wii> entry : linkedHashMap.entrySet()) {
            entry.getValue().d(f2);
        }
        for (Map.Entry<Integer, d95> entry2 : this.e.entrySet()) {
            entry2.getValue().d(f2);
        }
        jt1<? extends BaseLayouter> jt1 = this.h;
        Iterator<Integer> it = jt1.i().n.iterator();
        while (it.hasNext()) {
            gam g = jt1.n().g(((IntIterator) it).nextInt());
            if (!(g == null || (wii = linkedHashMap.get(Integer.valueOf(g.l))) == null || (rectF = wii.e) == null)) {
                Iterator<Integer> it2 = g.e.iterator();
                while (it2.hasNext()) {
                    int nextInt = ((IntIterator) it2).nextInt();
                    if (!(nextInt == g.l || (wii2 = linkedHashMap.get(Integer.valueOf(nextInt))) == null)) {
                        RectF rectF2 = wii2.c;
                        rectF2.offset(rectF.left - rectF2.left, rectF.top - rectF2.top);
                    }
                }
            }
        }
    }
}
