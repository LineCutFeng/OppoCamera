package com.oplus.aiunit.vision;

import android.opengl.Matrix;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.io.Closeable;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FloatMat4.kt */
@SourceDebugExtension({"SMAP\nFloatMat4.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatMat4.kt\ncom/oplus/gallery/cobox/math3d/arithmetic/FloatMat4\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,616:1\n519#1,7:617\n519#1,7:624\n519#1,7:631\n519#1,7:638\n519#1,7:645\n519#1,7:652\n519#1,7:659\n519#1,7:666\n519#1,7:673\n519#1,7:680\n519#1,7:687\n519#1,7:694\n519#1,7:701\n519#1,7:708\n519#1,7:715\n519#1,7:722\n510#1,7:729\n510#1,7:736\n519#1,7:743\n510#1,7:750\n519#1,7:757\n510#1,7:764\n519#1,7:771\n510#1,7:778\n519#1,7:785\n519#1,7:792\n510#1,7:799\n510#1,3:806\n516#1:811\n12524#2,2:809\n1#3:812\n*S KotlinDebug\n*F\n+ 1 FloatMat4.kt\ncom/oplus/gallery/cobox/math3d/arithmetic/FloatMat4\n*L\n48#1:617,7\n77#1:624,7\n89#1:631,7\n101#1:638,7\n170#1:645,7\n187#1:652,7\n204#1:659,7\n221#1:666,7\n238#1:673,7\n255#1:680,7\n267#1:687,7\n279#1:694,7\n293#1:701,7\n305#1:708,7\n317#1:715,7\n331#1:722,7\n344#1:729,7\n365#1:736,7\n368#1:743,7\n374#1:750,7\n379#1:757,7\n387#1:764,7\n392#1:771,7\n403#1:778,7\n411#1:785,7\n424#1:792,7\n435#1:799,7\n445#1:806,3\n445#1:811\n446#1:809,2\n*E\n"})
/* loaded from: classes8.dex */
public final class g38 implements Closeable {
    public static final LinkedList g = new LinkedList();

    /* renamed from: a  reason: collision with root package name */
    public final float[] f4403a;
    public volatile boolean b;
    public volatile boolean c;
    public volatile boolean d;
    public volatile boolean e;
    public final ReentrantReadWriteLock f;

    /* compiled from: FloatMat4.kt */
    @SourceDebugExtension({"SMAP\nFloatMat4.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatMat4.kt\ncom/oplus/gallery/cobox/math3d/arithmetic/FloatMat4$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,616:1\n1#2:617\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a {
        public static g38 a() {
            g38 g38;
            LinkedList linkedList = g38.g;
            synchronized (linkedList) {
                g38 = (g38) linkedList.poll();
                if (g38 == null) {
                    g38 = new g38();
                } else {
                    Intrinsics.checkNotNull(g38);
                }
                g38.e = false;
                g38.s();
            }
            return g38;
        }

        public static void b(g38 g38) {
            Intrinsics.checkNotNullParameter(g38, "<this>");
            LinkedList linkedList = g38.g;
            synchronized (linkedList) {
                if (!g38.e) {
                    if (g38.b) {
                        g38.e = true;
                        if (linkedList.size() < 64) {
                            linkedList.offer(g38);
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
        }
    }

    /* compiled from: FloatMat4.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ g38 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(g38 g38) {
            super(0);
            this.this$0 = g38;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            g38 g38 = this.this$0;
            return "[checkRecycled] Recycled " + g38 + ", can't use again, check code!";
        }
    }

    /* compiled from: FloatMat4.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<g38, g38> {
        final /* synthetic */ g38 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(g38 g38) {
            super(1);
            this.this$0 = g38;
        }

        public final g38 invoke(g38 g38) {
            Intrinsics.checkNotNullParameter(g38, "result");
            LinkedList linkedList = g38.g;
            g38.a();
            g38.c();
            Matrix.invertM(g38.f4403a, 0, this.this$0.f4403a, 0);
            return g38;
        }
    }

    static {
        a.a().b = false;
    }

    public g38(float[] fArr, boolean z) {
        Intrinsics.checkNotNullParameter(fArr, "data");
        this.f4403a = fArr;
        this.b = true;
        this.c = true;
        this.f = new ReentrantReadWriteLock();
        if (fArr.length >= 16) {
            if (z) {
                Matrix.setIdentityM(fArr, 0);
            }
            this.d = !z;
            return;
        }
        throw new IllegalArgumentException(fArr + " size must be >= 16");
    }

    public static void e3(g38 g38, float[] fArr) {
        g38.getClass();
        Intrinsics.checkNotNullParameter(fArr, "dst");
        Lock readLock = g38.f.readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
        readLock.lock();
        try {
            g38.c();
            float[] fArr2 = g38.f4403a;
            ArraysKt.copyInto(fArr2, fArr, 0, 0, Math.min(fArr.length, fArr2.length));
        } finally {
            readLock.unlock();
        }
    }

    public static void t0(g38 g38, q38 q38) {
        g38.getClass();
        Intrinsics.checkNotNullParameter(q38, MapBundleKey.MapObjKey.OBJ_SRC);
        Lock readLock = g38.f.readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
        readLock.lock();
        try {
            g38.c();
            float[] fArr = q38.f8797a;
            Matrix.multiplyMV(fArr, 0, g38.f4403a, 0, fArr, 0);
        } finally {
            readLock.unlock();
        }
    }

    public final void F2(float f, float f2, float f3) {
        Lock writeLock = this.f.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            a();
            c();
            this.d = true;
            Matrix.translateM(this.f4403a, 0, f, f2, f3);
        } finally {
            writeLock.unlock();
        }
    }

    public final void G0(float f, float f2) {
        Lock writeLock = this.f.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            a();
            c();
            this.d = true;
            Matrix.orthoM(this.f4403a, 0, 0.0f, f, 0.0f, f2, -1.0f, 1.0f);
        } finally {
            writeLock.unlock();
        }
    }

    public final void L1(float f, float f2, float f3) {
        Lock writeLock = this.f.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            a();
            c();
            this.d = true;
            g38 a2 = a.a();
            a2.s();
            a2.F2(f, f2, f3);
            float[] fArr = this.f4403a;
            Matrix.multiplyMM(fArr, 0, a2.f4403a, 0, fArr, 0);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(a2, null);
        } finally {
            writeLock.unlock();
        }
    }

    public final g38 Q(g38 g38) {
        Lock writeLock;
        c();
        c cVar = new c(this);
        if (g38 != null) {
            writeLock = this.f.readLock();
            Intrinsics.checkNotNullExpressionValue(writeLock, "readLock(...)");
            writeLock.lock();
            try {
                g38 invoke = cVar.invoke((c) g38);
                if (invoke != null) {
                    return invoke;
                }
            } finally {
            }
        }
        writeLock = this.f.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            this.d = true;
            return cVar.invoke((c) this);
        } finally {
        }
    }

    public final void U0(g38 g38) {
        Intrinsics.checkNotNullParameter(g38, "other");
        Lock writeLock = this.f.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            a();
            c();
            this.d = true;
            float[] fArr = this.f4403a;
            Matrix.multiplyMM(fArr, 0, g38.f4403a, 0, fArr, 0);
        } finally {
            writeLock.unlock();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x003d A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:5:0x0014, B:8:0x0023, B:15:0x0034, B:20:0x003d, B:22:0x0041, B:28:0x004f, B:33:0x0058), top: B:40:0x0014 }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0052 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean X() {
        /*
            r8 = this;
            boolean r0 = r8.d
            if (r0 == 0) goto L_0x0065
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r8.f
            java.util.concurrent.locks.Lock r0 = r0.writeLock()
            java.lang.String r1 = "writeLock(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r0.lock()
            r1 = 0
            r8.d = r1     // Catch: all -> 0x0060
            r2 = 15
            r3 = 5
            int r2 = kotlin.internal.ProgressionUtilKt.getProgressionLastElement(r1, r2, r3)     // Catch: all -> 0x0060
            float[] r3 = r8.f4403a     // Catch: all -> 0x0060
            r4 = 1
            if (r2 < 0) goto L_0x0037
            r5 = r1
        L_0x0023:
            r6 = r3[r5]     // Catch: all -> 0x0060
            r7 = 1065353216(0x3f800000, float:1.0)
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 != 0) goto L_0x002d
            r6 = r4
            goto L_0x002e
        L_0x002d:
            r6 = r1
        L_0x002e:
            if (r6 != 0) goto L_0x0032
            r2 = r1
            goto L_0x0038
        L_0x0032:
            if (r5 == r2) goto L_0x0037
            int r5 = r5 + 5
            goto L_0x0023
        L_0x0037:
            r2 = r4
        L_0x0038:
            r5 = r1
        L_0x0039:
            r6 = 16
            if (r5 >= r6) goto L_0x0052
            int r6 = r5 % 5
            if (r6 == 0) goto L_0x004f
            r6 = r3[r5]     // Catch: all -> 0x0060
            r7 = 0
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 != 0) goto L_0x004a
            r6 = r4
            goto L_0x004b
        L_0x004a:
            r6 = r1
        L_0x004b:
            if (r6 != 0) goto L_0x004f
            r3 = r1
            goto L_0x0053
        L_0x004f:
            int r5 = r5 + 1
            goto L_0x0039
        L_0x0052:
            r3 = r4
        L_0x0053:
            if (r2 == 0) goto L_0x0058
            if (r3 == 0) goto L_0x0058
            r1 = r4
        L_0x0058:
            r8.c = r1     // Catch: all -> 0x0060
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0060
            r0.unlock()
            goto L_0x0065
        L_0x0060:
            r8 = move-exception
            r0.unlock()
            throw r8
        L_0x0065:
            boolean r8 = r8.c
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.g38.X():boolean");
    }

    public final void Y0(float f, float f2, float f3) {
        Lock writeLock = this.f.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            a();
            c();
            this.d = true;
            g38 a2 = a.a();
            a2.s();
            a2.m2(f, f2, f3);
            float[] fArr = this.f4403a;
            Matrix.multiplyMM(fArr, 0, a2.f4403a, 0, fArr, 0);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(a2, null);
        } finally {
            writeLock.unlock();
        }
    }

    public final void a() {
        if (!this.b) {
            throw new IllegalStateException("[checkMutable] Immutable " + this + ", can't modify it!");
        }
    }

    public final void a1(float f, float f2, float f3) {
        Lock writeLock = this.f.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            a();
            c();
            this.d = true;
            g38 a2 = a.a();
            a2.s();
            Lock writeLock2 = a2.f.writeLock();
            Intrinsics.checkNotNullExpressionValue(writeLock2, "writeLock(...)");
            writeLock2.lock();
            a2.a();
            a2.c();
            a2.d = true;
            Matrix.scaleM(a2.f4403a, 0, f, f2, f3);
            writeLock2.unlock();
            float[] fArr = this.f4403a;
            Matrix.multiplyMM(fArr, 0, a2.f4403a, 0, fArr, 0);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(a2, null);
        } finally {
            writeLock.unlock();
        }
    }

    public final void c() {
        if (this.e) {
            cj.g("FloatMat4", null, new b(this));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a.b(this);
    }

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g38)) {
            return false;
        }
        if (!Arrays.equals(this.f4403a, ((g38) obj).f4403a)) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Object
    public final int hashCode() {
        return Arrays.hashCode(this.f4403a);
    }

    public final int k(int i, float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, MapBundleKey.MapObjKey.OBJ_SRC);
        Lock writeLock = this.f.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            a();
            c();
            this.d = true;
            int min = Math.min(16, fArr.length - i);
            ArraysKt.copyInto(fArr, this.f4403a, 0, i, min);
            return min;
        } finally {
            writeLock.unlock();
        }
    }

    public final void m(g38 g38) {
        Intrinsics.checkNotNullParameter(g38, MapBundleKey.MapObjKey.OBJ_SRC);
        Lock writeLock = this.f.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            a();
            c();
            this.d = true;
            ArraysKt.copyInto(g38.f4403a, this.f4403a, 0, 0, 16);
        } finally {
            writeLock.unlock();
        }
    }

    public final void m2(float f, float f2, float f3) {
        Lock writeLock = this.f.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            a();
            c();
            this.d = true;
            Matrix.translateM(this.f4403a, 0, f2, f3, 0.0f);
            Matrix.rotateM(this.f4403a, 0, f, 0.0f, 0.0f, 1.0f);
            Matrix.translateM(this.f4403a, 0, -f2, -f3, -0.0f);
        } finally {
            writeLock.unlock();
        }
    }

    public final float n(int i) {
        Lock readLock = this.f.readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
        readLock.lock();
        try {
            c();
            return this.f4403a[i];
        } finally {
            readLock.unlock();
        }
    }

    public final void n0(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        Lock writeLock = this.f.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            a();
            c();
            this.d = true;
            Matrix.setLookAtM(this.f4403a, 0, f, f2, f3, f4, f5, f6, f7, f8, f9);
            Unit unit = Unit.INSTANCE;
        } finally {
            writeLock.unlock();
        }
    }

    public final void q1(float f, float f2, float f3, float f4) {
        Lock writeLock = this.f.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            a();
            c();
            this.d = true;
            g38 a2 = a.a();
            a2.s();
            a2.u2(f, f2, f3, f4);
            float[] fArr = this.f4403a;
            Matrix.multiplyMM(fArr, 0, a2.f4403a, 0, fArr, 0);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(a2, null);
        } finally {
            writeLock.unlock();
        }
    }

    public final void s() {
        Lock writeLock = this.f.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            a();
            c();
            this.d = true;
            Matrix.setIdentityM(this.f4403a, 0);
        } finally {
            writeLock.unlock();
        }
    }

    @Override // java.lang.Object
    public final String toString() {
        float[] fArr = this.f4403a;
        float f = fArr[0];
        float f2 = fArr[4];
        float f3 = fArr[8];
        float f4 = fArr[12];
        float f5 = fArr[1];
        float f6 = fArr[5];
        float f7 = fArr[9];
        float f8 = fArr[13];
        float f9 = fArr[2];
        float f10 = fArr[6];
        float f11 = fArr[10];
        float f12 = fArr[14];
        float f13 = fArr[3];
        float f14 = fArr[7];
        float f15 = fArr[11];
        float f16 = fArr[15];
        StringBuilder a2 = d0f.a("\n            FloatMat4[\n                ", f, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, f2, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        zl2.a(a2, f3, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, f4, "\n                ");
        zl2.a(a2, f5, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, f6, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        zl2.a(a2, f7, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, f8, "\n                ");
        zl2.a(a2, f9, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, f10, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        zl2.a(a2, f11, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, f12, "\n                ");
        zl2.a(a2, f13, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, f14, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        a2.append(f15);
        a2.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        a2.append(f16);
        a2.append("\n            ]\n        ");
        return a2.toString();
    }

    public final void u2(float f, float f2, float f3, float f4) {
        Lock writeLock = this.f.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            a();
            c();
            this.d = true;
            Matrix.translateM(this.f4403a, 0, f3, f4, 0.0f);
            Matrix.scaleM(this.f4403a, 0, f, f2, 1.0f);
            Matrix.translateM(this.f4403a, 0, -f3, -f4, -0.0f);
        } finally {
            writeLock.unlock();
        }
    }

    public g38() {
        this(new float[16], true);
    }
}
