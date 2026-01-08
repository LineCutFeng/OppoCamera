package com.oplus.aiunit.vision;

import android.animation.TimeInterpolator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.animation.PathInterpolator;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.aiunit.vision.peb;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: PickedYMAndPickedDaySwitchAnimation.kt */
@SourceDebugExtension({"SMAP\nPickedYMAndPickedDaySwitchAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedYMAndPickedDaySwitchAnimation.kt\ncom/oplus/gallery/timelinepage/animation/PickedYMAndPickedDaySwitchAnimation\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,205:1\n215#2,2:206\n215#2,2:208\n1855#3,2:210\n1855#3,2:212\n1855#3,2:214\n*S KotlinDebug\n*F\n+ 1 PickedYMAndPickedDaySwitchAnimation.kt\ncom/oplus/gallery/timelinepage/animation/PickedYMAndPickedDaySwitchAnimation\n*L\n65#1:206,2\n68#1:208,2\n79#1:210,2\n105#1:212,2\n124#1:214,2\n*E\n"})
/* loaded from: classes10.dex */
public final class n6h extends ow1<BaseLayouter, BaseLayouter> {
    public static final PathInterpolator k;
    public static final v8b l;
    public static final COUIMoveEaseInterpolator m;
    public static final v8b n;
    public static final COUIEaseInterpolator o = new COUIEaseInterpolator();
    public static final peb p = peb.a.a(new PointF(0.6f, 0.0f));
    public static final peb q = peb.a.a(new PointF(0.4f, 1.0f));
    public final jt1<?> g;
    public final jt1<? extends BaseLayouter> h;
    public final jt1<? extends BaseLayouter> i;
    public float j;

    /* compiled from: PickedYMAndPickedDaySwitchAnimation.kt */
    /* loaded from: classes10.dex */
    public final class a extends wii {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.oplus.aiunit.vision.wii
        public final void b(float f) {
            TimeInterpolator timeInterpolator;
            peb peb;
            n6h n6h = n6h.this;
            if (Intrinsics.areEqual(n6h.g.i.f4628a, "PICKED_DAY")) {
                if (n6h.f()) {
                    peb = n6h.q;
                } else {
                    peb = n6h.p;
                }
                c(n6h.o.getInterpolation(peb.getInterpolation(f)));
            }
            if (n6h.f()) {
                timeInterpolator = n6h.k;
            } else {
                timeInterpolator = n6h.l;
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

    /* compiled from: PickedYMAndPickedDaySwitchAnimation.kt */
    /* loaded from: classes10.dex */
    public final class b extends wii {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        @Override // com.oplus.aiunit.vision.wii
        public final void b(float f) {
            TimeInterpolator timeInterpolator;
            n6h n6h = n6h.this;
            if (!Intrinsics.areEqual(n6h.g.i.f4628a, "PICKED_DAY")) {
                c(1.0f - n6h.o.getInterpolation(f));
            }
            if (n6h.f()) {
                timeInterpolator = n6h.m;
            } else {
                timeInterpolator = n6h.n;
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

    /* compiled from: PickedYMAndPickedDaySwitchAnimation.kt */
    /* loaded from: classes10.dex */
    public final class c extends d95 {
        public final /* synthetic */ n6h l;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(n6h n6h, is1 is1) {
            super(is1);
            Intrinsics.checkNotNullParameter(is1, "nodeDecoration");
            this.l = n6h;
        }

        @Override // com.oplus.aiunit.vision.wii
        public final void b(float f) {
            float f2;
            super.b(f);
            if (Intrinsics.areEqual(this.l.g.i.f4628a, "PICKED_DAY")) {
                f2 = n6h.o.getInterpolation(n6h.p.getInterpolation(f));
            } else {
                f2 = 1.0f - n6h.o.getInterpolation(n6h.q.getInterpolation(f));
            }
            c(f2);
        }
    }

    static {
        PathInterpolator pathInterpolator = new PathInterpolator(0.17f, 0.17f, 0.1f, 1.0f);
        k = pathInterpolator;
        l = new v8b(pathInterpolator);
        COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = new COUIMoveEaseInterpolator();
        m = cOUIMoveEaseInterpolator;
        n = new v8b(cOUIMoveEaseInterpolator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r6v4. Raw type applied. Possible types: com.oplus.aiunit.vision.jt1<? extends com.oplus.gallery.business_lib.timeline.layout.BaseLayouter> */
    /* JADX DEBUG: Type inference failed for r4v1. Raw type applied. Possible types: com.oplus.aiunit.vision.jt1<? extends com.oplus.gallery.business_lib.timeline.layout.BaseLayouter> */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n6h(jt1<?> jt1, jt1<?> jt12, boolean z) {
        super(jt1.i(), jt12.i(), z, 8);
        jt1 jt13;
        Intrinsics.checkNotNullParameter(jt1, "self");
        Intrinsics.checkNotNullParameter(jt12, TypedValues.AttributesType.S_TARGET);
        this.g = jt1;
        if (Intrinsics.areEqual(jt1.i.f4628a, "PICKED_YEAR") || Intrinsics.areEqual(jt1.i.f4628a, "PICKED_MONTH")) {
            jt13 = jt1;
        } else {
            jt13 = jt12;
        }
        this.h = jt13;
        this.i = !Intrinsics.areEqual(jt1.i.f4628a, "PICKED_DAY") ? jt12 : jt1;
    }

    @Override // com.oplus.aiunit.vision.ow1
    public final void a(int i, int i2, bhh bhh) {
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(bhh, "pivot");
        Rect rect = new Rect();
        BaseLayouter i5 = this.h.i();
        BaseLayouter i6 = this.i.i();
        if (this.d) {
            i3 = i;
        } else {
            i3 = i2;
        }
        boolean areEqual = Intrinsics.areEqual(this.g.i.f4628a, "PICKED_DAY");
        LinkedHashMap<Integer, wii> linkedHashMap = this.f;
        if (areEqual) {
            Rect rect2 = new Rect();
            i6.N(true, i3, rect2);
            Iterator<Integer> it = i6.p.iterator();
            while (it.hasNext()) {
                int nextInt = ((IntIterator) it).nextInt();
                if (nextInt != i3) {
                    Integer valueOf = Integer.valueOf(nextInt);
                    b bVar = new b();
                    i6.N(true, nextInt, rect);
                    bVar.d.set(rect);
                    int i7 = rect.bottom;
                    int i8 = rect2.top;
                    if (i7 <= i8) {
                        rect.offset(0, -i8);
                    } else {
                        int i9 = rect.top;
                        int i10 = rect2.bottom;
                        if (i9 >= i10) {
                            rect.offset(0, i6.i - i10);
                        } else {
                            int i11 = rect.right;
                            int i12 = rect2.left;
                            if (i11 <= i12) {
                                rect.offset(-i12, 0);
                            } else {
                                int i13 = rect.left;
                                int i14 = rect2.right;
                                if (i13 >= i14) {
                                    rect.offset(i6.h - i14, 0);
                                }
                            }
                        }
                    }
                    bVar.c.set(rect);
                    linkedHashMap.put(valueOf, bVar);
                }
            }
        } else {
            Iterator<Integer> it2 = i5.p.iterator();
            while (it2.hasNext()) {
                int nextInt2 = ((IntIterator) it2).nextInt();
                if (nextInt2 != i3) {
                    Integer valueOf2 = Integer.valueOf(nextInt2);
                    b bVar2 = new b();
                    i5.N(true, nextInt2, rect);
                    bVar2.c.set(rect);
                    bVar2.d.set(rect);
                    float f = i5.d.h;
                    bVar2.h = f;
                    bVar2.i = f;
                    linkedHashMap.put(valueOf2, bVar2);
                }
            }
        }
        if (i3 != -1) {
            Integer valueOf3 = Integer.valueOf(i3);
            a aVar = new a();
            if (f()) {
                i4 = i;
            } else {
                i4 = i2;
            }
            i5.N(true, i4, rect);
            aVar.c.set(rect);
            if (f()) {
                i = i2;
            }
            i6.N(true, i, rect);
            aVar.d.set(rect);
            aVar.h = i5.d.h;
            aVar.i = i6.d.h;
            linkedHashMap.put(valueOf3, aVar);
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
                c cVar = new c(this, i3);
                f.O(true, nextInt, rect);
                cVar.c.set(rect);
                cVar.d.set(rect);
                linkedHashMap.put(valueOf, cVar);
            }
        }
    }

    public final boolean f() {
        List listOf = CollectionsKt.listOf((Object[]) new String[]{"PICKED_YEAR", "PICKED_MONTH"});
        boolean z = this.d;
        jt1<?> jt1 = this.g;
        if ((!z || !listOf.contains(jt1.i.f4628a)) && (this.d || !Intrinsics.areEqual(jt1.i.f4628a, "PICKED_DAY"))) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.ow1, com.oplus.aiunit.vision.qna
    public final void setProgress(float f) {
        float f2;
        this.j = f;
        if (f()) {
            f2 = this.j;
        } else {
            f2 = ((float) 1) - this.j;
        }
        for (Map.Entry<Integer, wii> entry : this.f.entrySet()) {
            entry.getValue().d(f2);
        }
        for (Map.Entry<Integer, d95> entry2 : this.e.entrySet()) {
            entry2.getValue().d(f2);
        }
    }
}
