package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.io.Closeable;
import java.util.Arrays;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FloatMat3.kt */
@SourceDebugExtension({"SMAP\nFloatMat3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatMat3.kt\ncom/oplus/gallery/cobox/math3d/arithmetic/FloatMat3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,411:1\n1#2:412\n*E\n"})
/* loaded from: classes8.dex */
public final class f38 implements Closeable {
    public static final LinkedList f = new LinkedList();

    /* renamed from: a  reason: collision with root package name */
    public final float[] f3945a;
    public volatile boolean c;
    public final Matrix d;
    public volatile boolean b = true;
    public final float[] e = new float[9];

    /* compiled from: FloatMat3.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static f38 a() {
            f38 f38;
            LinkedList linkedList = f38.f;
            synchronized (linkedList) {
                f38 = (f38) linkedList.poll();
                if (f38 == null) {
                    f38 = new f38();
                } else {
                    Intrinsics.checkNotNull(f38);
                }
                f38.c = false;
                f38.k();
            }
            return f38;
        }
    }

    /* compiled from: FloatMat3.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ f38 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(f38 f38) {
            super(0);
            this.this$0 = f38;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            f38 f38 = this.this$0;
            return "[checkRecycled] Recycled " + f38 + ", can't use again, check code!";
        }
    }

    static {
        a.a().b = false;
    }

    public f38() {
        float[] fArr = new float[9];
        Intrinsics.checkNotNullParameter(fArr, "data");
        this.f3945a = fArr;
        Matrix matrix = new Matrix();
        this.d = matrix;
        matrix.reset();
        matrix.getValues(fArr);
    }

    public static void m(float[] fArr, float[] fArr2) {
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[3];
        fArr[2] = fArr2[6];
        fArr[3] = fArr2[1];
        fArr[4] = fArr2[4];
        fArr[5] = fArr2[7];
        fArr[6] = fArr2[2];
        fArr[7] = fArr2[5];
        fArr[8] = fArr2[8];
    }

    public final void a() {
        if (!this.b) {
            throw new IllegalStateException("[checkMutable] Immutable " + this + ", can't modify it!");
        }
    }

    public final void c() {
        if (this.c) {
            cj.g("FloatMat3", null, new b(this));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Intrinsics.checkNotNullParameter(this, "<this>");
        LinkedList linkedList = f;
        synchronized (linkedList) {
            if (!this.c) {
                if (this.b) {
                    this.c = true;
                    if (linkedList.size() < 64) {
                        linkedList.offer(this);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    }

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f38)) {
            return false;
        }
        if (!Arrays.equals(this.f3945a, ((f38) obj).f3945a)) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Object
    public final int hashCode() {
        return Arrays.hashCode(this.f3945a);
    }

    public final void k() {
        a();
        c();
        Matrix matrix = this.d;
        matrix.reset();
        matrix.getValues(this.f3945a);
    }

    @Override // java.lang.Object
    public final String toString() {
        float[] fArr = this.f3945a;
        float f2 = fArr[0];
        float f3 = fArr[3];
        float f4 = fArr[6];
        float f5 = fArr[1];
        float f6 = fArr[4];
        float f7 = fArr[7];
        float f8 = fArr[2];
        float f9 = fArr[5];
        float f10 = fArr[8];
        StringBuilder a2 = d0f.a("\n            FloatMat3[\n                ", f2, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, f3, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        zl2.a(a2, f4, "\n                ", f5, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        zl2.a(a2, f6, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, f7, "\n                ");
        zl2.a(a2, f8, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, f9, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        return j61.a(a2, f10, "\n            ]\n        ");
    }
}
