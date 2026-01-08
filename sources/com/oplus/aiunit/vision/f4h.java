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
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: PickedAndMyPhotoSwitchAnimation.kt */
@SourceDebugExtension({"SMAP\nPickedAndMyPhotoSwitchAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedAndMyPhotoSwitchAnimation.kt\ncom/oplus/gallery/timelinepage/animation/PickedAndMyPhotoSwitchAnimation\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,243:1\n215#2,2:244\n215#2,2:246\n1855#3,2:248\n1855#3,2:250\n1855#3,2:252\n*S KotlinDebug\n*F\n+ 1 PickedAndMyPhotoSwitchAnimation.kt\ncom/oplus/gallery/timelinepage/animation/PickedAndMyPhotoSwitchAnimation\n*L\n72#1:244,2\n75#1:246,2\n86#1:248,2\n109#1:250,2\n124#1:252,2\n*E\n"})
/* loaded from: classes10.dex */
public final class f4h extends ow1<BaseLayouter, BaseLayouter> {
    public static final PathInterpolator m;
    public static final v8b n;
    public static final COUIMoveEaseInterpolator o;
    public static final v8b p;
    public static final COUIEaseInterpolator q = new COUIEaseInterpolator();
    public static final peb r = peb.a.a(new PointF(0.6f, 0.0f));
    public static final peb s = peb.a.a(new PointF(0.4f, 1.0f));
    public final jt1<?> g;
    public final jt1<?> h;
    public final int i;
    public final jt1<? extends BaseLayouter> j;
    public final jt1<? extends BaseLayouter> k;
    public float l;

    /* compiled from: PickedAndMyPhotoSwitchAnimation.kt */
    /* loaded from: classes10.dex */
    public final class a extends wii {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        /* JADX WARNING: Removed duplicated region for block: B:18:0x0068  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x006b  */
        @Override // com.oplus.aiunit.vision.wii
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void b(float r6) {
            /*
                r5 = this;
                com.oplus.aiunit.vision.f4h r0 = com.oplus.aiunit.vision.f4h.this
                com.oplus.aiunit.vision.jt1<?> r1 = r0.g
                com.oplus.aiunit.vision.glb r1 = r1.i
                java.lang.String r1 = r1.f4628a
                boolean r1 = com.oplus.aiunit.vision.f4h.i(r1)
                r2 = 1065353216(0x3f800000, float:1.0)
                if (r1 == 0) goto L_0x003c
                com.oplus.aiunit.vision.jt1<?> r1 = r0.h
                com.oplus.aiunit.vision.glb r3 = r1.i
                java.lang.String r3 = r3.f4628a
                java.lang.String r4 = "YEAR"
                boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
                if (r3 != 0) goto L_0x002a
                com.oplus.aiunit.vision.glb r1 = r1.i
                java.lang.String r1 = r1.f4628a
                java.lang.String r3 = "MONTH"
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 == 0) goto L_0x003c
            L_0x002a:
                com.coui.appcompat.animation.COUIEaseInterpolator r1 = com.oplus.aiunit.vision.f4h.q
                com.oplus.aiunit.vision.peb r3 = com.oplus.aiunit.vision.f4h.r
                float r3 = r3.getInterpolation(r6)
                float r1 = r1.getInterpolation(r3)
                float r1 = r2 - r1
                r5.c(r1)
                goto L_0x0062
            L_0x003c:
                com.oplus.aiunit.vision.jt1<?> r1 = r0.g
                com.oplus.aiunit.vision.glb r1 = r1.i
                java.lang.String r1 = r1.f4628a
                boolean r1 = com.oplus.aiunit.vision.f4h.i(r1)
                if (r1 == 0) goto L_0x0062
                boolean r1 = r0.g()
                if (r1 == 0) goto L_0x0051
                com.oplus.aiunit.vision.peb r1 = com.oplus.aiunit.vision.f4h.s
                goto L_0x0053
            L_0x0051:
                com.oplus.aiunit.vision.peb r1 = com.oplus.aiunit.vision.f4h.r
            L_0x0053:
                com.coui.appcompat.animation.COUIEaseInterpolator r3 = com.oplus.aiunit.vision.f4h.q
                float r1 = r1.getInterpolation(r6)
                float r1 = r3.getInterpolation(r1)
                float r1 = r2 - r1
                r5.c(r1)
            L_0x0062:
                boolean r0 = r0.g()
                if (r0 == 0) goto L_0x006b
                android.view.animation.PathInterpolator r0 = com.oplus.aiunit.vision.f4h.m
                goto L_0x006d
            L_0x006b:
                com.oplus.aiunit.vision.v8b r0 = com.oplus.aiunit.vision.f4h.n
            L_0x006d:
                android.graphics.RectF r1 = r5.c
                android.graphics.RectF r3 = r5.d
                float r0 = r0.getInterpolation(r6)
                android.graphics.RectF r4 = r5.e
                com.oplus.aiunit.vision.wii.a(r1, r3, r0, r4)
                float r0 = r4.width()
                float r3 = r1.width()
                float r3 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r2)
                float r0 = r0 / r3
                r5.f = r0
                float r0 = r4.height()
                float r1 = r1.height()
                float r1 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r2)
                float r0 = r0 / r1
                r5.g = r0
                float r0 = r5.h
                float r1 = r5.i
                float r6 = com.oplus.aiunit.vision.kw5.a(r1, r0, r6, r0)
                r5.j = r6
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f4h.a.b(float):void");
        }
    }

    /* compiled from: PickedAndMyPhotoSwitchAnimation.kt */
    /* loaded from: classes10.dex */
    public final class b extends wii {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        @Override // com.oplus.aiunit.vision.wii
        public final void b(float f) {
            TimeInterpolator timeInterpolator;
            peb peb;
            float f2;
            f4h f4h = f4h.this;
            if (f4h.g()) {
                timeInterpolator = f4h.o;
            } else {
                timeInterpolator = f4h.p;
            }
            RectF rectF = this.c;
            RectF rectF2 = this.d;
            float interpolation = timeInterpolator.getInterpolation(f);
            RectF rectF3 = this.e;
            wii.a(rectF, rectF2, interpolation, rectF3);
            this.f = rectF3.width() / RangesKt.coerceAtLeast(rectF.width(), 1.0f);
            this.g = rectF3.height() / RangesKt.coerceAtLeast(rectF.height(), 1.0f);
            float f3 = this.h;
            this.j = kw5.a(this.i, f3, f, f3);
            if (f4h.g()) {
                peb = f4h.s;
            } else {
                peb = f4h.r;
            }
            if (f4h.h(f4h.g.i.f4628a)) {
                f2 = f4h.q.getInterpolation(peb.getInterpolation(f));
            } else {
                f2 = 1.0f - f4h.q.getInterpolation(peb.getInterpolation(f));
            }
            c(f2);
        }
    }

    /* compiled from: PickedAndMyPhotoSwitchAnimation.kt */
    /* loaded from: classes10.dex */
    public final class c extends d95 {
        public final /* synthetic */ f4h l;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(f4h f4h, is1 is1) {
            super(is1);
            Intrinsics.checkNotNullParameter(is1, "nodeDecoration");
            this.l = f4h;
        }

        @Override // com.oplus.aiunit.vision.wii
        public final void b(float f) {
            float f2;
            super.b(f);
            if (f4h.h(this.l.g.i.f4628a)) {
                f2 = f4h.q.getInterpolation(f4h.r.getInterpolation(f));
            } else {
                f2 = 1.0f - f4h.q.getInterpolation(f4h.s.getInterpolation(f));
            }
            c(f2);
        }
    }

    static {
        PathInterpolator pathInterpolator = new PathInterpolator(0.17f, 0.17f, 0.1f, 1.0f);
        m = pathInterpolator;
        n = new v8b(pathInterpolator);
        COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = new COUIMoveEaseInterpolator();
        o = cOUIMoveEaseInterpolator;
        p = new v8b(cOUIMoveEaseInterpolator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r6v4. Raw type applied. Possible types: com.oplus.aiunit.vision.jt1<? extends com.oplus.gallery.business_lib.timeline.layout.BaseLayouter> */
    /* JADX DEBUG: Type inference failed for r4v1. Raw type applied. Possible types: com.oplus.aiunit.vision.jt1<? extends com.oplus.gallery.business_lib.timeline.layout.BaseLayouter> */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f4h(jt1<?> jt1, jt1<?> jt12, int i, boolean z) {
        super(jt1.i(), jt12.i(), z, 8);
        jt1 jt13;
        Intrinsics.checkNotNullParameter(jt1, "self");
        Intrinsics.checkNotNullParameter(jt12, TypedValues.AttributesType.S_TARGET);
        this.g = jt1;
        this.h = jt12;
        this.i = i;
        if (i(jt1.i.f4628a)) {
            jt13 = jt1;
        } else {
            jt13 = jt12;
        }
        this.j = jt13;
        this.k = !h(jt1.i.f4628a) ? jt12 : jt1;
    }

    public static boolean h(String str) {
        return CollectionsKt.listOf((Object[]) new String[]{"YEAR", "MONTH", "DAY_MORE_COL", "DAY", "DAY_LESS_COL"}).contains(str);
    }

    public static boolean i(String str) {
        return CollectionsKt.listOf((Object[]) new String[]{"PICKED_YEAR", "PICKED_MONTH", "PICKED_DAY"}).contains(str);
    }

    @Override // com.oplus.aiunit.vision.ow1
    public final void a(int i, int i2, bhh bhh) {
        int i3;
        int i4;
        int i5;
        boolean z;
        Intrinsics.checkNotNullParameter(bhh, "pivot");
        Rect rect = new Rect();
        BaseLayouter i6 = this.j.i();
        BaseLayouter i7 = this.k.i();
        if (this.d) {
            i3 = i;
        } else {
            i3 = i2;
        }
        jt1<?> jt1 = this.g;
        boolean h = h(jt1.i.f4628a);
        LinkedHashMap<Integer, wii> linkedHashMap = this.f;
        boolean z2 = true;
        if (h) {
            Iterator<Integer> it = i7.p.iterator();
            while (it.hasNext()) {
                int nextInt = ((IntIterator) it).nextInt();
                if (nextInt != i3) {
                    Integer valueOf = Integer.valueOf(nextInt);
                    b bVar = new b();
                    i7.N(true, nextInt, rect);
                    bVar.d.set(rect);
                    bVar.c.set(rect);
                    float f = i7.d.h;
                    bVar.h = f;
                    bVar.i = f;
                    linkedHashMap.put(valueOf, bVar);
                }
            }
        } else {
            Rect rect2 = new Rect();
            i6.N(true, i3, rect2);
            Iterator<Integer> it2 = i6.p.iterator();
            while (it2.hasNext()) {
                int nextInt2 = ((IntIterator) it2).nextInt();
                if (nextInt2 != i3) {
                    Integer valueOf2 = Integer.valueOf(nextInt2);
                    b bVar2 = new b();
                    i6.N(z2, nextInt2, rect);
                    bVar2.c.set(rect);
                    RectF rectF = bVar2.d;
                    rectF.set(rect);
                    float f2 = i6.d.h;
                    bVar2.h = f2;
                    bVar2.i = f2;
                    if (!g()) {
                        if (!Intrinsics.areEqual(jt1.i.f4628a, "PICKED_YEAR") || jt1.i.b != z2) {
                            z = false;
                        } else {
                            z = z2;
                        }
                        if (z) {
                            int i8 = (rectF.bottom > ((float) rect2.top) ? 1 : (rectF.bottom == ((float) rect2.top) ? 0 : -1));
                            int i9 = this.i;
                            if (i8 <= 0) {
                                rectF.offset(0.0f, -((float) i9));
                            } else if (rectF.top >= ((float) rect2.bottom)) {
                                rectF.offset(0.0f, (float) i9);
                            }
                        }
                    }
                    linkedHashMap.put(valueOf2, bVar2);
                }
                z2 = true;
            }
        }
        if (i3 != -1) {
            Integer valueOf3 = Integer.valueOf(i3);
            a aVar = new a();
            if (g()) {
                i4 = i;
            } else {
                i4 = i2;
            }
            i6.N(true, i4, rect);
            RectF rectF2 = aVar.c;
            rectF2.set(rect);
            if (g()) {
                i5 = i2;
            } else {
                i5 = i;
            }
            i7.N(true, i5, rect);
            RectF rectF3 = aVar.d;
            rectF3.set(rect);
            f(rectF2);
            f(rectF3);
            aVar.h = i6.d.h;
            aVar.i = i7.d.h;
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

    public final void f(RectF rectF) {
        float height = rectF.height();
        float f = (float) this.f8249a.i;
        if (rectF.top > f) {
            rectF.top = f;
            rectF.bottom = f + height;
        } else if (rectF.bottom < 0.0f) {
            rectF.bottom = 0.0f;
            rectF.top = 0.0f - height;
        }
    }

    public final boolean g() {
        boolean z = this.d;
        jt1<?> jt1 = this.g;
        if ((!z || !i(jt1.i.f4628a)) && (this.d || !h(jt1.i.f4628a))) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.ow1, com.oplus.aiunit.vision.qna
    public final void setProgress(float f) {
        float f2;
        this.l = f;
        if (g()) {
            f2 = this.l;
        } else {
            f2 = ((float) 1) - this.l;
        }
        for (Map.Entry<Integer, wii> entry : this.f.entrySet()) {
            entry.getValue().d(f2);
        }
        for (Map.Entry<Integer, d95> entry2 : this.e.entrySet()) {
            entry2.getValue().d(f2);
        }
    }
}
