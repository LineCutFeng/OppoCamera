package com.oua.util;

import com.oua.util.ArrayUtil;
import java.nio.ByteBuffer;
import java.util.function.IntToDoubleFunction;
import java.util.stream.IntStream;

/* loaded from: classes4.dex */
public class ArrayUtil {
    public static ByteBuffer byte2ByteBuffer(byte[] bArr) {
        ByteBuffer allocate = ByteBuffer.allocate(bArr.length);
        allocate.put(bArr);
        allocate.flip();
        return allocate;
    }

    public static ByteBuffer double2Bytebufer(double[] dArr) {
        ByteBuffer allocate = ByteBuffer.allocate(dArr.length * 8);
        allocate.asDoubleBuffer().put(dArr);
        return allocate;
    }

    public static ByteBuffer float2ByteBufer(float[] fArr) {
        ByteBuffer allocate = ByteBuffer.allocate(fArr.length * 4);
        allocate.asFloatBuffer().put(fArr);
        return allocate;
    }

    public static ByteBuffer int2ByteBuffer(int[] iArr) {
        ByteBuffer allocate = ByteBuffer.allocate(iArr.length * 4);
        allocate.asIntBuffer().put(iArr);
        return allocate;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ double lambda$toDoubleArray$0(float[] fArr, int i) {
        return (double) fArr[i];
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ double lambda$toDoubleArray$1(byte[] bArr, int i) {
        return (double) bArr[i];
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ double lambda$toDoubleArray$2(short[] sArr, int i) {
        return (double) sArr[i];
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ double lambda$toDoubleArray$3(int[] iArr, int i) {
        return (double) iArr[i];
    }

    public static <T> void save(T t, String str) {
        BufferUtil.saveRawBuffer(toByteBuffer(t), str);
    }

    public static ByteBuffer short2ByteBuffer(short[] sArr) {
        ByteBuffer allocate = ByteBuffer.allocate(sArr.length * 2);
        allocate.asShortBuffer().put(sArr);
        allocate.flip();
        return allocate;
    }

    public static <T> ByteBuffer toByteBuffer(T t) {
        if (t instanceof float[]) {
            return float2ByteBufer((float[]) t);
        }
        if (t instanceof byte[]) {
            return byte2ByteBuffer((byte[]) t);
        }
        if (t instanceof short[]) {
            return short2ByteBuffer((short[]) t);
        }
        if (t instanceof int[]) {
            return int2ByteBuffer((int[]) t);
        }
        if (t instanceof double[]) {
            return double2Bytebufer((double[]) t);
        }
        throw new RuntimeException("unsupported type for " + t.toString());
    }

    public static <T> double[] toDoubleArray(T t) {
        IntStream range;
        IntToDoubleFunction q61;
        if (t instanceof double[]) {
            return (double[]) t;
        }
        if (t instanceof float[]) {
            float[] fArr = (float[]) t;
            range = IntStream.range(0, fArr.length);
            q61 = new IntToDoubleFunction(fArr) { // from class: com.oplus.aiunit.vision.n61

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ float[] f7449a;

                {
                    this.f7449a = r1;
                }

                @Override // java.util.function.IntToDoubleFunction
                public final double applyAsDouble(int i) {
                    return ArrayUtil.a(i, this.f7449a);
                }
            };
        } else if (t instanceof byte[]) {
            byte[] bArr = (byte[]) t;
            range = IntStream.range(0, bArr.length);
            q61 = new IntToDoubleFunction(bArr) { // from class: com.oplus.aiunit.vision.o61

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ byte[] f7899a;

                {
                    this.f7899a = r1;
                }

                @Override // java.util.function.IntToDoubleFunction
                public final double applyAsDouble(int i) {
                    return ArrayUtil.d(i, this.f7899a);
                }
            };
        } else if (t instanceof short[]) {
            short[] sArr = (short[]) t;
            range = IntStream.range(0, sArr.length);
            q61 = new IntToDoubleFunction(sArr) { // from class: com.oplus.aiunit.vision.p61

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ short[] f8352a;

                {
                    this.f8352a = r1;
                }

                @Override // java.util.function.IntToDoubleFunction
                public final double applyAsDouble(int i) {
                    return ArrayUtil.b(this.f8352a, i);
                }
            };
        } else if (!(t instanceof int[])) {
            return null;
        } else {
            int[] iArr = (int[]) t;
            range = IntStream.range(0, iArr.length);
            q61 = new IntToDoubleFunction(iArr) { // from class: com.oplus.aiunit.vision.q61

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int[] f8819a;

                {
                    this.f8819a = r1;
                }

                @Override // java.util.function.IntToDoubleFunction
                public final double applyAsDouble(int i) {
                    return ArrayUtil.c(i, this.f8819a);
                }
            };
        }
        return range.mapToDouble(q61).toArray();
    }
}
