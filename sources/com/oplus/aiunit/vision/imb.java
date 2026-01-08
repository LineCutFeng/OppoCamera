package com.oplus.aiunit.vision;

import android.opengl.Matrix;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.g38;
import com.oplus.aiunit.vision.ht4;
import com.oplus.aiunit.vision.q38;
import java.util.LinkedList;
import java.util.concurrent.locks.Lock;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Lerp.kt */
/* loaded from: classes8.dex */
public final class imb {
    public static final q38 a(q38 q38, q38 q382, float f) {
        Intrinsics.checkNotNullParameter(q38, TypedValues.TransitionType.S_FROM);
        Intrinsics.checkNotNullParameter(q382, TypedValues.TransitionType.S_TO);
        LinkedList linkedList = q38.c;
        q38 a2 = q38.a.a();
        float[] fArr = q38.f8797a;
        float f2 = fArr[0];
        float[] fArr2 = q382.f8797a;
        a2.n0(((fArr2[0] - f2) * f) + f2);
        float f3 = fArr[1];
        a2.t0(((fArr2[1] - f3) * f) + f3);
        float f4 = fArr[2];
        a2.G0(((fArr2[2] - f4) * f) + f4);
        float f5 = fArr[3];
        a2.X(((fArr2[3] - f5) * f) + f5);
        return a2;
    }

    /* JADX INFO: finally extract failed */
    public static final void b(g38 g38, g38 g382, g38 g383, float f) {
        Intrinsics.checkNotNullParameter(g38, "start");
        Intrinsics.checkNotNullParameter(g382, "end");
        Intrinsics.checkNotNullParameter(g383, "out");
        if (f <= 0.0f) {
            g383.s();
            g383.m(g38);
        } else if (f >= 1.0f) {
            g383.s();
            g383.m(g382);
        } else {
            ht4 f2 = it4.f(g38);
            ht4 f3 = it4.f(g382);
            LinkedList linkedList = g38.g;
            q38 a2 = g38.a.a();
            a2.s();
            float b = it4.b(f2);
            float b2 = ((it4.b(f3) - b) * f) + b;
            Lock writeLock = a2.f.writeLock();
            Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
            writeLock.lock();
            try {
                a2.a();
                a2.c();
                a2.d = true;
                g38 a3 = g38.a.a();
                a3.s();
                Lock writeLock2 = a3.f.writeLock();
                Intrinsics.checkNotNullExpressionValue(writeLock2, "writeLock(...)");
                writeLock2.lock();
                a3.a();
                a3.c();
                a3.d = true;
                Matrix.rotateM(a3.f4403a, 0, b2, 0.0f, 0.0f, 1.0f);
                writeLock2.unlock();
                float[] fArr = a2.f4403a;
                Matrix.multiplyMM(fArr, 0, a3.f4403a, 0, fArr, 0);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(a3, null);
                writeLock.unlock();
                a2 = a(it4.e(f2), it4.e(f3), f);
                try {
                    float[] fArr2 = a2.f8797a;
                    a2.a1(fArr2[0], fArr2[1], fArr2[2]);
                    CloseableKt.closeFinally(a2, null);
                    q38 a4 = a(it4.d(f2), it4.d(f3), f);
                    try {
                        float[] fArr3 = a4.f8797a;
                        a2.L1(fArr3[0], fArr3[1], fArr3[2]);
                        CloseableKt.closeFinally(a4, null);
                        try {
                            g383.s();
                            g383.m(a2);
                            CloseableKt.closeFinally(a2, null);
                            LinkedList linkedList2 = ht4.e;
                            ht4.a.a(f2);
                            ht4.a.a(f3);
                        } finally {
                            try {
                                throw th;
                            } catch (Throwable th) {
                            }
                        }
                    } finally {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(a4, th);
                        }
                    }
                } finally {
                    try {
                        throw th;
                    } catch (Throwable th) {
                        CloseableKt.closeFinally(a2, th);
                    }
                }
            } catch (Throwable th3) {
                writeLock.unlock();
                throw th3;
            }
        }
    }
}
