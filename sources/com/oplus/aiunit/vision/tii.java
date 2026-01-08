package com.oplus.aiunit.vision;

import java.util.Arrays;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Rect.kt */
/* loaded from: classes8.dex */
public final class tii extends q38 {
    public static final LinkedList d = new LinkedList();
    public static final Lazy<tii> e = LazyKt.lazy(a.INSTANCE);

    /* compiled from: Rect.kt */
    @SourceDebugExtension({"SMAP\nRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Rect.kt\ncom/oplus/gallery/cobox/math3d/geometry/Rect$Companion$Empty$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,241:1\n1#2:242\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<tii> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final tii invoke() {
            LinkedList linkedList = tii.d;
            tii d = b.d(0, 0, 0, 0);
            d.b = false;
            return d;
        }
    }

    /* compiled from: Rect.kt */
    /* loaded from: classes8.dex */
    public static final class b {
        public static tii a() {
            return tii.e.getValue();
        }

        public static tii b() {
            tii tii;
            LinkedList linkedList = tii.d;
            synchronized (linkedList) {
                tii = (tii) linkedList.poll();
                if (tii != null) {
                    Intrinsics.checkNotNull(tii);
                    ArraysKt___ArraysJvmKt.fill$default(tii.f8797a, 0.0f, 0, 0, 6, (Object) null);
                } else {
                    tii = new tii();
                }
            }
            return tii;
        }

        public static tii c(float f, float f2, float f3, float f4) {
            return new tii(new float[]{f, f2, f3, f4}, 0);
        }

        public static tii d(int i, int i2, int i3, int i4) {
            return new tii(new float[]{(float) i, (float) i2, (float) i3, (float) i4}, 0);
        }

        public static void e(tii tii) {
            Intrinsics.checkNotNullParameter(tii, "<this>");
            LinkedList linkedList = tii.d;
            synchronized (linkedList) {
                if (tii.b) {
                    if (linkedList.size() < 100) {
                        linkedList.offer(tii);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    }

    public tii() {
        super(new float[4]);
    }

    public final void F2() {
        O3(0.0f);
        V3(0.0f);
        L4(0.0f);
        M3(0.0f);
    }

    public final float L1() {
        float[] fArr = this.f8797a;
        return fArr[3] - fArr[1];
    }

    public final void L4(float f) {
        this.f8797a[1] = f;
    }

    public final void M3(float f) {
        this.f8797a[3] = f;
    }

    public final void O3(float f) {
        this.f8797a[0] = f;
    }

    public final void V3(float f) {
        this.f8797a[2] = f;
    }

    /* renamed from: Y0 */
    public final tii k() {
        float[] fArr = this.f8797a;
        float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        return new tii(copyOf);
    }

    public final float a1() {
        float[] fArr = this.f8797a;
        return (fArr[0] + fArr[2]) * 0.5f;
    }

    @Override // com.oplus.aiunit.vision.q38, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        b.e(this);
    }

    public final void e3(tii tii) {
        Intrinsics.checkNotNullParameter(tii, "rect");
        s(tii);
    }

    public final float m2() {
        float[] fArr = this.f8797a;
        return fArr[2] - fArr[0];
    }

    @Override // com.oplus.aiunit.vision.q38
    public final q38 n(float f, float f2, float f3, float f4) {
        super.n(f, f2, f3, f4);
        return this;
    }

    public final float q1() {
        float[] fArr = this.f8797a;
        return (fArr[1] + fArr[3]) * 0.5f;
    }

    public final void q3(float f, float f2, float f3, float f4) {
        super.n(f, f2, f3, f4);
    }

    public final void r3(int i, int i2, int i3, int i4) {
        O3((float) i);
        L4((float) i2);
        V3((float) i3);
        M3((float) i4);
    }

    @Override // com.oplus.aiunit.vision.q38, java.lang.Object
    public final String toString() {
        float[] fArr = this.f8797a;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        StringBuilder a2 = d0f.a("Rect(", f, ", ", f2, " - ");
        a2.append(f3);
        a2.append(", ");
        a2.append(f4);
        a2.append(")");
        return a2.toString();
    }

    public final boolean u2() {
        float[] fArr = this.f8797a;
        if (fArr[2] <= fArr[0] || fArr[3] <= fArr[1]) {
            return true;
        }
        return false;
    }

    public tii(float[] fArr, int i) {
        super(fArr);
    }
}
