package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.Closeable;
import java.util.Arrays;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FloatVec4.kt */
/* loaded from: classes8.dex */
public class q38 implements Closeable {
    public static final LinkedList c = new LinkedList();

    /* renamed from: a  reason: collision with root package name */
    public final float[] f8797a;
    public volatile boolean b;

    /* compiled from: FloatVec4.kt */
    @SourceDebugExtension({"SMAP\nFloatVec4.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatVec4.kt\ncom/oplus/gallery/cobox/math3d/arithmetic/FloatVec4$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n1#2:367\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a {
        public static q38 a() {
            q38 q38;
            LinkedList linkedList = q38.c;
            synchronized (linkedList) {
                q38 = (q38) linkedList.poll();
                if (q38 != null) {
                    Intrinsics.checkNotNull(q38);
                    ArraysKt___ArraysJvmKt.fill$default(q38.f8797a, 0.0f, 0, 0, 6, (Object) null);
                } else {
                    q38 = new q38();
                }
            }
            return q38;
        }

        public static q38 b(float f, float f2, float f3, float f4) {
            q38 a2 = a();
            a2.n0(f);
            a2.t0(f2);
            a2.G0(f3);
            a2.X(f4);
            return a2;
        }

        public static q38 c(float f, float f2, float f3) {
            return b(f, f2, f3, 1.0f);
        }

        public static /* synthetic */ q38 d(float f, float f2, int i) {
            if ((i & 1) != 0) {
                f = 0.0f;
            }
            if ((i & 2) != 0) {
                f2 = 0.0f;
            }
            return c(f, f2, 0.0f);
        }

        public static void e(q38 q38) {
            Intrinsics.checkNotNullParameter(q38, "<this>");
            if (Intrinsics.areEqual(q38.getClass(), q38.class)) {
                LinkedList linkedList = q38.c;
                synchronized (linkedList) {
                    if (q38.b) {
                        if (linkedList.size() < 100) {
                            linkedList.offer(q38);
                        }
                        Unit unit = Unit.INSTANCE;
                        return;
                    }
                    return;
                }
            }
            Class<?> cls = q38.getClass();
            throw new IllegalArgumentException("Only can recycle " + q38.class + ", but this is " + cls);
        }
    }

    static {
        new a();
    }

    public q38(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "data");
        this.f8797a = fArr;
        this.b = true;
        if (fArr.length < 4) {
            throw new IllegalArgumentException(fArr + " size must be >= 4");
        }
    }

    public static void Q(o38 o38, float f, float f2) {
        float[] fArr = o38.f8797a;
        o38.n(f, f2, fArr[2], fArr[3]);
    }

    public static void m(q38 q38, float[] fArr) {
        q38.getClass();
        Intrinsics.checkNotNullParameter(fArr, MapBundleKey.MapObjKey.OBJ_SRC);
        q38.c();
        ArraysKt.copyInto(fArr, q38.f8797a, 0, 0, Math.min(4, fArr.length - 0));
    }

    public final void G0(float f) {
        this.f8797a[2] = f;
    }

    public final void U0(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "dst");
        int length = fArr.length;
        float[] fArr2 = this.f8797a;
        ArraysKt.copyInto(fArr2, fArr, 0, 0, Math.min(length, fArr2.length));
    }

    public final void X(float f) {
        this.f8797a[3] = f;
    }

    public final void a(g38 g38) {
        Intrinsics.checkNotNullParameter(g38, "matrix");
        c();
        g38.t0(g38, this);
    }

    public final void c() {
        if (!this.b) {
            throw new IllegalStateException("[checkMutable] Immutable " + this + ", can't modify it!");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a.e(this);
    }

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q38)) {
            return false;
        }
        float[] fArr = this.f8797a;
        float f = fArr[0];
        float[] fArr2 = ((q38) obj).f8797a;
        if (f == fArr2[0]) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        if (fArr[1] == fArr2[1]) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return false;
        }
        if (fArr[2] == fArr2[2]) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            return false;
        }
        if (fArr[3] == fArr2[3]) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (!z4) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Object
    public final int hashCode() {
        float[] fArr = this.f8797a;
        return Float.hashCode(fArr[3]) + ym4.a(fArr[2], ym4.a(fArr[1], Float.hashCode(fArr[0]) * 31, 31), 31);
    }

    public q38 k() {
        float[] fArr = this.f8797a;
        float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        return new q38(copyOf);
    }

    public q38 n(float f, float f2, float f3, float f4) {
        c();
        c();
        float[] fArr = this.f8797a;
        fArr[0] = f;
        c();
        fArr[1] = f2;
        c();
        fArr[2] = f3;
        c();
        fArr[3] = f4;
        return this;
    }

    public final void n0(float f) {
        this.f8797a[0] = f;
    }

    public final void s(q38 q38) {
        Intrinsics.checkNotNullParameter(q38, MapBundleKey.MapObjKey.OBJ_SRC);
        m(this, q38.f8797a);
    }

    public final void t0(float f) {
        this.f8797a[1] = f;
    }

    @Override // java.lang.Object
    public String toString() {
        float[] fArr = this.f8797a;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        StringBuilder a2 = d0f.a("FloatVec4(x=", f, ", y=", f2, ", z=");
        a2.append(f3);
        a2.append(", w=");
        a2.append(f4);
        a2.append(")");
        return a2.toString();
    }

    public q38() {
        this(new float[4]);
    }
}
