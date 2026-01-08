package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoSlotSizeCalculator.kt */
@SourceDebugExtension({"SMAP\nPhotoSlotSizeCalculator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSlotSizeCalculator.kt\ncom/oplus/gallery/basebiz/transition/PhotoSlotSizeCalculator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,395:1\n1855#2,2:396\n1#3:398\n*S KotlinDebug\n*F\n+ 1 PhotoSlotSizeCalculator.kt\ncom/oplus/gallery/basebiz/transition/PhotoSlotSizeCalculator\n*L\n85#1:396,2\n*E\n"})
/* loaded from: classes8.dex */
public final class nxg {
    public static final PathInterpolator d = new PathInterpolator(0.17f, 0.17f, 0.1f, 1.0f);
    public static final PathInterpolator e = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f7827a = LazyKt.lazy(a.INSTANCE);
    public final Lazy b = LazyKt.lazy(b.INSTANCE);
    public final Set<dtk> c = SetsKt.mutableSetOf(new vyk());

    /* compiled from: PhotoSlotSizeCalculator.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<ms5> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ms5 invoke() {
            PathInterpolator pathInterpolator = nxg.e;
            return new ms5(new dhj(pathInterpolator), new dhj(pathInterpolator));
        }
    }

    /* compiled from: PhotoSlotSizeCalculator.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<x28> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final x28 invoke() {
            return new x28(nxg.d);
        }
    }

    /* compiled from: PhotoSlotSizeCalculator.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Float> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(35.0f);
        }
    }

    /* compiled from: PhotoSlotSizeCalculator.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<gy0> {
        final /* synthetic */ nxg this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(nxg nxg) {
            super(0);
            this.this$0 = nxg;
        }

        @Override // kotlin.jvm.functions.Function0
        public final gy0 invoke() {
            return new gy0((ms5) this.this$0.f7827a.getValue(), null, (x28) this.this$0.b.getValue());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0030, code lost:
        if (r0 == false) goto L_0x0034;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final float a(com.oplus.aiunit.vision.nxg r3, com.oplus.aiunit.vision.fy0 r4) {
        /*
            r3.getClass()
            com.oplus.aiunit.vision.tx0 r3 = r4.e()
            com.oplus.aiunit.vision.hkh r3 = r3.c()
            float r0 = r3.f5123a
            float r3 = r3.b
            r1 = 1056964608(0x3f000000, float:0.5)
            float r3 = com.oplus.aiunit.vision.kw5.a(r3, r0, r1, r0)
            boolean r0 = java.lang.Float.isInfinite(r3)
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x0025
            boolean r0 = java.lang.Float.isNaN(r3)
            if (r0 != 0) goto L_0x0025
            r0 = r1
            goto L_0x0026
        L_0x0025:
            r0 = r2
        L_0x0026:
            if (r0 == 0) goto L_0x0033
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x002f
            r0 = r1
            goto L_0x0030
        L_0x002f:
            r0 = r2
        L_0x0030:
            if (r0 != 0) goto L_0x0033
            goto L_0x0034
        L_0x0033:
            r1 = r2
        L_0x0034:
            if (r1 == 0) goto L_0x004a
            android.graphics.RectF r0 = r4.g()
            float r0 = r0.right
            android.graphics.RectF r2 = r4.g()
            float r2 = r2.left
            float r0 = r0 - r2
            float r0 = java.lang.Math.abs(r0)
            float r0 = r0 / r3
            int r0 = (int) r0
            goto L_0x0052
        L_0x004a:
            android.util.Size r0 = r4.getContentSize()
            int r0 = r0.getWidth()
        L_0x0052:
            if (r1 == 0) goto L_0x0068
            android.graphics.RectF r1 = r4.g()
            float r1 = r1.bottom
            android.graphics.RectF r2 = r4.g()
            float r2 = r2.top
            float r1 = r1 - r2
            float r1 = java.lang.Math.abs(r1)
            float r1 = r1 / r3
            int r3 = (int) r1
            goto L_0x0070
        L_0x0068:
            android.util.Size r3 = r4.getContentSize()
            int r3 = r3.getHeight()
        L_0x0070:
            float r0 = (float) r0
            float r3 = (float) r3
            android.util.Size r1 = r4.d()
            int r1 = r1.getWidth()
            float r1 = (float) r1
            android.util.Size r4 = r4.d()
            int r4 = r4.getHeight()
            float r4 = (float) r4
            float r3 = com.oplus.aiunit.vision.oya.e(r0, r3, r1, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nxg.a(com.oplus.aiunit.vision.nxg, com.oplus.aiunit.vision.fy0):float");
    }

    public static boolean b(fy0 fy0) {
        if (fy0.d().getWidth() <= 0 || fy0.d().getHeight() <= 0 || fy0.getContentSize().getWidth() <= 0 || fy0.getContentSize().getHeight() <= 0) {
            return false;
        }
        return true;
    }

    public static float c(fy0 fy0, float f) {
        if (!b(fy0)) {
            return 2.5f;
        }
        float width = ((float) fy0.getContentSize().getWidth()) * f;
        float height = ((float) fy0.getContentSize().getHeight()) * f;
        if (width <= 0.0f || height <= 0.0f) {
            return 2.5f;
        }
        return Math.max(Math.max(((float) fy0.d().getWidth()) / width, ((float) fy0.d().getHeight()) / height), 2.5f);
    }

    public final void d(fvm fvm, fy0 fy0) {
        Intrinsics.checkNotNullParameter(fvm, "transitionPreviewData");
        Intrinsics.checkNotNullParameter(fy0, "provider");
        fy0.l(new pxg(this, fy0));
        fy0.k(new oxg(this, fy0));
        fy0.b(null);
        fy0.f();
        fy0.h();
        fy0.i();
        fy0.j();
        fy0.m();
        fy0.a(c.INSTANCE);
        fy0.c(new d(this));
        for (dtk dtk : this.c) {
            if (dtk.a(fvm)) {
                dtk.b(fy0);
            }
        }
    }
}
