package org.tensorflow;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Tensor<T> implements AutoCloseable {
    private static HashMap<Class<?>, a> d;

    /* renamed from: a  reason: collision with root package name */
    private long f16391a;
    private a b;
    private long[] c = null;

    /* loaded from: classes3.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f16392a;

        static {
            int[] iArr = new int[a.values().length];
            f16392a = iArr;
            try {
                iArr[a.f16393a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16392a[a.INT32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16392a[a.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16392a[a.INT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f16392a[a.g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f16392a[a.UINT8.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f16392a[a.e.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    static {
        HashMap<Class<?>, a> hashMap = new HashMap<>();
        d = hashMap;
        Class<?> cls = Integer.TYPE;
        a aVar = a.INT32;
        hashMap.put(cls, aVar);
        d.put(Integer.class, aVar);
        HashMap<Class<?>, a> hashMap2 = d;
        Class<?> cls2 = Long.TYPE;
        a aVar2 = a.INT64;
        hashMap2.put(cls2, aVar2);
        d.put(Long.class, aVar2);
        HashMap<Class<?>, a> hashMap3 = d;
        Class<?> cls3 = Float.TYPE;
        a aVar3 = a.f16393a;
        hashMap3.put(cls3, aVar3);
        d.put(Float.class, aVar3);
        HashMap<Class<?>, a> hashMap4 = d;
        Class<?> cls4 = Double.TYPE;
        a aVar4 = a.DOUBLE;
        hashMap4.put(cls4, aVar4);
        d.put(Double.class, aVar4);
        HashMap<Class<?>, a> hashMap5 = d;
        Class<?> cls5 = Byte.TYPE;
        a aVar5 = a.e;
        hashMap5.put(cls5, aVar5);
        d.put(Byte.class, aVar5);
        HashMap<Class<?>, a> hashMap6 = d;
        Class<?> cls6 = Boolean.TYPE;
        a aVar6 = a.g;
        hashMap6.put(cls6, aVar6);
        d.put(Boolean.class, aVar6);
        TensorFlow.a();
    }

    private Tensor(a aVar) {
        this.b = aVar;
    }

    private static int a(a aVar) {
        switch (a.f16392a[aVar.ordinal()]) {
            case 1:
            case 2:
                return 4;
            case 3:
            case 4:
                return 8;
            case 5:
            case 6:
                return 1;
            case 7:
                throw new IllegalArgumentException("STRING tensors do not have a fixed element size");
            default:
                throw new IllegalArgumentException("DataType " + aVar + " is not supported yet");
        }
    }

    private static native long allocate(int i, long[] jArr, long j);

    private static native ByteBuffer buffer(long j);

    private ByteBuffer c() {
        return buffer(this.f16391a).order(ByteOrder.nativeOrder());
    }

    private static native void delete(long j);

    private static native int dtype(long j);

    private static native long[] shape(long j);

    public long b() {
        return this.f16391a;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        long j = this.f16391a;
        if (j != 0) {
            delete(j);
            this.f16391a = 0;
        }
    }

    @Override // java.lang.Object
    public String toString() {
        return String.format("%s tensor with shape %s", this.b.toString(), Arrays.toString(a()));
    }

    private static int a(long[] jArr) {
        int i = 1;
        for (long j : jArr) {
            i *= (int) j;
        }
        return i;
    }

    private static IllegalArgumentException a(int i, long[] jArr) {
        return new IllegalArgumentException(String.format("buffer with %d elements is not compatible with a Tensor with shape %s", Integer.valueOf(i), Arrays.toString(jArr)));
    }

    private static IllegalArgumentException a(Buffer buffer, a aVar) {
        return new IllegalArgumentException(String.format("cannot use %s with Tensor of type %s", buffer.getClass().getName(), aVar));
    }

    public static Tensor<?> a(long j) {
        Tensor<?> tensor = new Tensor<>(a.a(dtype(j)));
        ((Tensor) tensor).c = shape(j);
        ((Tensor) tensor).f16391a = j;
        return tensor;
    }

    private static <T> Tensor<T> a(a aVar, long[] jArr, int i) {
        int a2 = a(jArr);
        if (aVar != a.e) {
            if (i == a2) {
                i = a(aVar) * a2;
            } else {
                throw a(i, jArr);
            }
        }
        Tensor<T> tensor = new Tensor<>(aVar);
        ((Tensor) tensor).c = Arrays.copyOf(jArr, jArr.length);
        ((Tensor) tensor).f16391a = allocate(((Tensor) tensor).b.a(), ((Tensor) tensor).c, (long) i);
        return tensor;
    }

    public static Tensor<Float> a(long[] jArr, FloatBuffer floatBuffer) {
        Tensor<Float> a2 = a(a.f16393a, jArr, floatBuffer.remaining());
        a2.c().asFloatBuffer().put(floatBuffer);
        return a2;
    }

    public void a(FloatBuffer floatBuffer) {
        a aVar = this.b;
        if (aVar == a.f16393a) {
            floatBuffer.put(c().asFloatBuffer());
            return;
        }
        throw a(floatBuffer, aVar);
    }

    public long[] a() {
        return this.c;
    }
}
