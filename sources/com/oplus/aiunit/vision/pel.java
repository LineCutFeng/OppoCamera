package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.wmi;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import javolution.text.TextBuilder;

/* compiled from: Struct.java */
/* loaded from: classes4.dex */
public class pel {
    private int _bitsUsed;
    private ByteBuffer _byteBuffer;
    private byte[] _bytes;
    private int _index;
    private int _length;
    private pel _outer;
    private int _outerOffset;
    private int _wordSize;
    public static final br4<Integer> MAXIMUM_ALIGNMENT = new a(new Integer(4));
    private static final wmi.d ADDRESS_METHOD = wmi.f11764a.h("sun.nio.ch.DirectBuffer.address()");
    private static final char[] HEXA = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final Class BOOL = b[].class;
    private static final Class SIGNED_8 = i[].class;
    private static final Class UNSIGNED_8 = m[].class;
    private static final Class SIGNED_16 = f[].class;
    private static final Class UNSIGNED_16 = k[].class;
    private static final Class SIGNED_32 = g[].class;
    private static final Class UNSIGNED_32 = l[].class;
    private static final Class SIGNED_64 = h[].class;
    private static final Class FLOAT_32 = c[].class;
    private static final Class FLOAT_64 = d[].class;
    private int _alignment = 1;
    private boolean _resetIndex = isUnion();

    /* compiled from: Struct.java */
    /* loaded from: classes4.dex */
    public static class a extends br4 {
        public a(Integer num) {
            super(num);
        }
    }

    /* compiled from: Struct.java */
    /* loaded from: classes4.dex */
    public class b extends e {
        public b() {
            super(8, 1);
        }

        public final boolean c() {
            pel pel = pel.this;
            int i = pel.getByteBuffer().get(pel.getByteBufferPosition() + this.f8475a);
            if (this.c != 8) {
                i = a(1, i);
            }
            if (i != 0) {
                return true;
            }
            return false;
        }

        public final void d(boolean z) {
            pel pel = pel.this;
            int byteBufferPosition = pel.getByteBufferPosition() + this.f8475a;
            int i = -1;
            if (this.c == 8) {
                ByteBuffer byteBuffer = pel.getByteBuffer();
                if (!z) {
                    i = 0;
                }
                byteBuffer.put(byteBufferPosition, (byte) i);
                return;
            }
            ByteBuffer byteBuffer2 = pel.getByteBuffer();
            if (!z) {
                i = 0;
            }
            byteBuffer2.put(byteBufferPosition, (byte) b(i, 1, pel.getByteBuffer().get(byteBufferPosition)));
        }

        public final String toString() {
            return String.valueOf(c());
        }
    }

    /* compiled from: Struct.java */
    /* loaded from: classes4.dex */
    public class c extends e {
        public c() {
            super(32, 4);
        }

        public final float c() {
            pel pel = pel.this;
            return pel.getByteBuffer().getFloat(pel.getByteBufferPosition() + this.f8475a);
        }

        public final void d(float f) {
            pel pel = pel.this;
            pel.getByteBuffer().putFloat(pel.getByteBufferPosition() + this.f8475a, f);
        }

        public final String toString() {
            return String.valueOf(c());
        }
    }

    /* compiled from: Struct.java */
    /* loaded from: classes4.dex */
    public class d extends e {
        public d() {
            super(64, 8);
        }

        public final double c() {
            pel pel = pel.this;
            return pel.getByteBuffer().getDouble(pel.getByteBufferPosition() + this.f8475a);
        }

        public final String toString() {
            return String.valueOf(c());
        }
    }

    /* compiled from: Struct.java */
    /* loaded from: classes4.dex */
    public class e {

        /* renamed from: a  reason: collision with root package name */
        public final int f8475a;
        public final int b;
        public final int c;

        public e(int i, int i2) {
            this.c = i;
            if (pel.this._resetIndex) {
                pel.this._index = 0;
            }
            if (i2 == 0 || (i != 0 && i2 == pel.this._wordSize && pel.this._bitsUsed + i <= (i2 << 3))) {
                this.f8475a = pel.this._index - pel.this._wordSize;
                this.b = pel.this._bitsUsed;
                pel.access$312(pel.this, i);
                while (pel.this._bitsUsed > (pel.this._wordSize << 3)) {
                    pel.access$108(pel.this);
                    pel.access$208(pel.this);
                    int i3 = pel.this._length;
                    int i4 = pel.this._index;
                    byte[] bArr = sgc.f9919a;
                    if (i3 < i4) {
                        i3 = i4;
                    }
                    pel.this._length = i3;
                }
                return;
            }
            if (!pel.this.isPacked()) {
                if (pel.this._alignment < i2) {
                    pel.this._alignment = i2;
                }
                int i5 = pel.this._index % i2;
                if (i5 != 0) {
                    pel.access$112(pel.this, i2 - i5);
                }
            }
            this.f8475a = pel.this._index;
            this.b = 0;
            int i6 = (i + 7) >> 3;
            byte[] bArr2 = sgc.f9919a;
            pel.access$112(pel.this, i2 >= i6 ? i2 : i6);
            pel.this._wordSize = i2;
            pel.this._bitsUsed = i;
            int i7 = pel.this._length;
            int i8 = pel.this._index;
            pel.this._length = i7 < i8 ? i8 : i7;
        }

        public final int a(int i, int i2) {
            ByteOrder byteOrder = pel.this.byteOrder();
            ByteOrder byteOrder2 = ByteOrder.BIG_ENDIAN;
            int i3 = this.c;
            int i4 = this.b;
            if (byteOrder == byteOrder2) {
                i4 = ((i << 3) - i4) - i3;
            }
            return (i2 >> i4) & (-1 >>> (32 - i3));
        }

        public final int b(int i, int i2, int i3) {
            ByteOrder byteOrder = pel.this.byteOrder();
            ByteOrder byteOrder2 = ByteOrder.BIG_ENDIAN;
            int i4 = this.c;
            int i5 = this.b;
            if (byteOrder == byteOrder2) {
                i5 = ((i2 << 3) - i5) - i4;
            }
            int i6 = (-1 >>> (32 - i4)) << i5;
            return ((i << i5) & i6) | ((~i6) & i3);
        }
    }

    /* compiled from: Struct.java */
    /* loaded from: classes4.dex */
    public class f extends e {
        public f() {
            super(16, 2);
        }

        public final String toString() {
            pel pel = pel.this;
            int i = pel.getByteBuffer().getShort(pel.getByteBufferPosition() + this.f8475a);
            if (this.c != 16) {
                i = a(2, i);
            }
            return String.valueOf((int) ((short) i));
        }
    }

    /* compiled from: Struct.java */
    /* loaded from: classes4.dex */
    public class g extends e {
        public g() {
            super(32, 4);
        }

        public final int c() {
            pel pel = pel.this;
            int i = pel.getByteBuffer().getInt(pel.getByteBufferPosition() + this.f8475a);
            if (this.c == 32) {
                return i;
            }
            return a(4, i);
        }

        public final void d(int i) {
            pel pel = pel.this;
            int byteBufferPosition = pel.getByteBufferPosition() + this.f8475a;
            if (this.c == 32) {
                pel.getByteBuffer().putInt(byteBufferPosition, i);
            } else {
                pel.getByteBuffer().putInt(byteBufferPosition, b(i, 4, pel.getByteBuffer().getInt(byteBufferPosition)));
            }
        }

        public final String toString() {
            return String.valueOf(c());
        }
    }

    /* compiled from: Struct.java */
    /* loaded from: classes4.dex */
    public class h extends e {
        public h() {
            super(64, 8);
        }

        public final String toString() {
            pel pel = pel.this;
            long j = pel.getByteBuffer().getLong(pel.getByteBufferPosition() + this.f8475a);
            int i = this.c;
            if (i != 64) {
                ByteOrder byteOrder = pel.this.byteOrder();
                ByteOrder byteOrder2 = ByteOrder.BIG_ENDIAN;
                int i2 = this.b;
                if (byteOrder == byteOrder2) {
                    i2 = (64 - i2) - i;
                }
                j = (j >> i2) & (-1 >>> (64 - i));
            }
            return String.valueOf(j);
        }
    }

    /* compiled from: Struct.java */
    /* loaded from: classes4.dex */
    public class i extends e {
        public i() {
            super(8, 1);
        }

        public final byte c() {
            pel pel = pel.this;
            int i = pel.getByteBuffer().get(pel.getByteBufferPosition() + this.f8475a);
            if (this.c != 8) {
                i = a(1, i);
            }
            return (byte) i;
        }

        public final String toString() {
            return String.valueOf((int) c());
        }
    }

    /* compiled from: Struct.java */
    /* loaded from: classes4.dex */
    public class j extends e {
        public final b3n e = new b3n();
        public final a3n f = new a3n();
        public final int g;

        public j(int i) {
            super(i << 3, 1);
            this.g = i;
        }

        public final String c() {
            ByteBuffer byteBuffer = pel.this.getByteBuffer();
            synchronized (byteBuffer) {
                TextBuilder newInstance = TextBuilder.newInstance();
                try {
                    byteBuffer.position(pel.this.getByteBufferPosition() + this.f8475a);
                    a3n a3n = this.f;
                    if (a3n.f1776a == null) {
                        a3n.f1776a = byteBuffer;
                        for (int i = 0; i < this.g; i++) {
                            char read = (char) this.f.read();
                            if (read == 0) {
                                String textBuilder = newInstance.toString();
                                this.f.reset();
                                TextBuilder.recycle(newInstance);
                                return textBuilder;
                            }
                            newInstance.append(read);
                        }
                        String textBuilder2 = newInstance.toString();
                        this.f.reset();
                        TextBuilder.recycle(newInstance);
                        return textBuilder2;
                    }
                    throw new IllegalStateException("Reader not closed or reset");
                } catch (IOException e) {
                    throw new Error(e.getMessage());
                }
            }
        }

        public final void d(String str) {
            ByteBuffer byteBuffer = pel.this.getByteBuffer();
            synchronized (byteBuffer) {
                try {
                    byteBuffer.position(pel.this.getByteBufferPosition() + this.f8475a);
                    b3n b3n = this.e;
                    if (b3n.f2210a == null) {
                        b3n.f2210a = byteBuffer;
                        if (str.length() < this.g) {
                            this.e.write(str);
                            this.e.write(0);
                        } else {
                            int length = str.length();
                            int i = this.g;
                            if (length > i) {
                                this.e.write(str.substring(0, i));
                            } else {
                                this.e.write(str);
                            }
                        }
                        b3n b3n2 = this.e;
                        b3n2.f2210a = null;
                        b3n2.b = 0;
                    } else {
                        throw new IllegalStateException("Writer not closed or reset");
                    }
                } catch (IOException e) {
                    throw new Error(e.getMessage());
                }
            }
        }

        public final String toString() {
            return c();
        }
    }

    /* compiled from: Struct.java */
    /* loaded from: classes4.dex */
    public class k extends e {
        public k() {
            super(16, 2);
        }

        public final String toString() {
            pel pel = pel.this;
            int i = pel.getByteBuffer().getShort(pel.getByteBufferPosition() + this.f8475a);
            if (this.c != 16) {
                i = a(2, i);
            }
            return String.valueOf(65535 & i);
        }
    }

    /* compiled from: Struct.java */
    /* loaded from: classes4.dex */
    public class l extends e {
        public l() {
            super(32, 4);
        }

        public final String toString() {
            pel pel = pel.this;
            int i = pel.getByteBuffer().getInt(pel.getByteBufferPosition() + this.f8475a);
            if (this.c != 32) {
                i = a(4, i);
            }
            return String.valueOf(((long) i) & 4294967295L);
        }
    }

    /* compiled from: Struct.java */
    /* loaded from: classes4.dex */
    public class m extends e {
        public m() {
            super(8, 1);
        }

        public final String toString() {
            pel pel = pel.this;
            int i = pel.getByteBuffer().get(pel.getByteBufferPosition() + this.f8475a);
            if (this.c != 8) {
                i = a(1, i);
            }
            return String.valueOf((int) ((short) (i & 255)));
        }
    }

    public static /* synthetic */ int access$108(pel pel) {
        int i2 = pel._index;
        pel._index = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int access$112(pel pel, int i2) {
        int i3 = pel._index + i2;
        pel._index = i3;
        return i3;
    }

    public static /* synthetic */ int access$208(pel pel) {
        int i2 = pel._wordSize;
        pel._wordSize = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int access$312(pel pel, int i2) {
        int i3 = pel._bitsUsed + i2;
        pel._bitsUsed = i3;
        return i3;
    }

    private synchronized ByteBuffer newBuffer() {
        ByteBuffer byteBuffer = this._byteBuffer;
        if (byteBuffer != null) {
            return byteBuffer;
        }
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(size());
        allocateDirect.order(byteOrder());
        setByteBuffer(allocateDirect, 0);
        return this._byteBuffer;
    }

    private static byte readByte(int i2, ByteBuffer byteBuffer) {
        if (i2 < byteBuffer.limit()) {
            return byteBuffer.get(i2);
        }
        return 0;
    }

    private long readByteBufferLong(int i2) {
        long readByte;
        long readByte2;
        ByteBuffer byteBuffer = getByteBuffer();
        if (i2 + 8 < byteBuffer.limit()) {
            return byteBuffer.getLong(i2);
        }
        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
            int i3 = i2 + 1;
            int i4 = i3 + 1;
            int i5 = i4 + 1;
            int i6 = i5 + 1;
            int i7 = i6 + 1;
            int i8 = i7 + 1;
            readByte = ((long) ((readByte(i2, byteBuffer) & 255) + ((readByte(i3, byteBuffer) & 255) << 8) + ((readByte(i4, byteBuffer) & 255) << 16))) + ((((long) readByte(i5, byteBuffer)) & 255) << 24) + ((((long) readByte(i6, byteBuffer)) & 255) << 32) + ((((long) readByte(i7, byteBuffer)) & 255) << 40) + ((((long) readByte(i8, byteBuffer)) & 255) << 48);
            readByte2 = (((long) readByte(i8 + 1, byteBuffer)) & 255) << 56;
        } else {
            int i9 = i2 + 1;
            int i10 = i9 + 1;
            int i11 = i10 + 1;
            int i12 = i11 + 1;
            int i13 = i12 + 1;
            int i14 = i13 + 1;
            readByte = (((long) readByte(i2, byteBuffer)) << 56) + ((((long) readByte(i9, byteBuffer)) & 255) << 48) + ((((long) readByte(i10, byteBuffer)) & 255) << 40) + ((((long) readByte(i11, byteBuffer)) & 255) << 32) + ((((long) readByte(i12, byteBuffer)) & 255) << 24) + ((long) ((readByte(i13, byteBuffer) & 255) << 16)) + ((long) ((readByte(i14, byteBuffer) & 255) << 8));
            readByte2 = ((long) readByte(i14 + 1, byteBuffer)) & 255;
        }
        return readByte + readByte2;
    }

    private static void writeByte(int i2, ByteBuffer byteBuffer, byte b2) {
        if (i2 < byteBuffer.limit()) {
            byteBuffer.put(i2, b2);
        }
    }

    private void writeByteBufferLong(int i2, long j2) {
        ByteBuffer byteBuffer = getByteBuffer();
        if (i2 + 8 < byteBuffer.limit()) {
            byteBuffer.putLong(i2, j2);
        } else if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
            writeByte(i2, byteBuffer, (byte) ((int) j2));
            int i3 = i2 + 1;
            writeByte(i3, byteBuffer, (byte) ((int) (j2 >> 8)));
            int i4 = i3 + 1;
            writeByte(i4, byteBuffer, (byte) ((int) (j2 >> 16)));
            int i5 = i4 + 1;
            writeByte(i5, byteBuffer, (byte) ((int) (j2 >> 24)));
            int i6 = i5 + 1;
            writeByte(i6, byteBuffer, (byte) ((int) (j2 >> 32)));
            int i7 = i6 + 1;
            writeByte(i7, byteBuffer, (byte) ((int) (j2 >> 40)));
            int i8 = i7 + 1;
            writeByte(i8, byteBuffer, (byte) ((int) (j2 >> 48)));
            writeByte(i8 + 1, byteBuffer, (byte) ((int) (j2 >> 56)));
        } else {
            writeByte(i2, byteBuffer, (byte) ((int) (j2 >> 56)));
            int i9 = i2 + 1;
            writeByte(i9, byteBuffer, (byte) ((int) (j2 >> 48)));
            int i10 = i9 + 1;
            writeByte(i10, byteBuffer, (byte) ((int) (j2 >> 40)));
            int i11 = i10 + 1;
            writeByte(i11, byteBuffer, (byte) ((int) (j2 >> 32)));
            int i12 = i11 + 1;
            writeByte(i12, byteBuffer, (byte) ((int) (j2 >> 24)));
            int i13 = i12 + 1;
            writeByte(i13, byteBuffer, (byte) ((int) (j2 >> 16)));
            int i14 = i13 + 1;
            writeByte(i14, byteBuffer, (byte) ((int) (j2 >> 8)));
            writeByte(i14 + 1, byteBuffer, (byte) ((int) j2));
        }
    }

    public final long address() {
        ByteBuffer byteBuffer = getByteBuffer();
        wmi.d dVar = ADDRESS_METHOD;
        if (dVar != null) {
            return ((Long) ((wmi.c.b) dVar).b(byteBuffer)).longValue() + ((long) getByteBufferPosition());
        }
        throw new UnsupportedOperationException("Operation not supported for " + byteBuffer.getClass());
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:27:0x005e */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.oplus.aiunit.vision.pel] */
    /* JADX WARN: Type inference failed for: r6v0, types: [S extends com.oplus.aiunit.vision.pel[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.oplus.aiunit.vision.pel] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <S extends com.oplus.aiunit.vision.pel> S[] array(S[] r6) {
        /*
            r5 = this;
            boolean r0 = r5._resetIndex
            r1 = 0
            if (r0 == 0) goto L_0x0009
            r5._index = r1
            r5._resetIndex = r1
        L_0x0009:
            r2 = 0
        L_0x000a:
            int r3 = r6.length
            if (r1 >= r3) goto L_0x0068
            r3 = r6[r1]
            if (r3 != 0) goto L_0x005e
            if (r2 != 0) goto L_0x004c
            java.lang.Class r2 = r6.getClass()     // Catch: Exception -> 0x0053
            java.lang.String r2 = r2.getName()     // Catch: Exception -> 0x0053
            int r3 = r2.length()     // Catch: Exception -> 0x0053
            int r3 = r3 + -1
            r4 = 2
            java.lang.String r2 = r2.substring(r4, r3)     // Catch: Exception -> 0x0053
            com.oplus.aiunit.vision.wmi$c r3 = com.oplus.aiunit.vision.wmi.f11764a     // Catch: Exception -> 0x0053
            java.lang.Class r3 = r3.b(r2)     // Catch: Exception -> 0x0053
            if (r3 == 0) goto L_0x0030
            r2 = r3
            goto L_0x004c
        L_0x0030:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException     // Catch: Exception -> 0x0053
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: Exception -> 0x0053
            r6.<init>()     // Catch: Exception -> 0x0053
            java.lang.String r0 = "Struct class: "
            r6.append(r0)     // Catch: Exception -> 0x0053
            r6.append(r2)     // Catch: Exception -> 0x0053
            java.lang.String r0 = " not found"
            r6.append(r0)     // Catch: Exception -> 0x0053
            java.lang.String r6 = r6.toString()     // Catch: Exception -> 0x0053
            r5.<init>(r6)     // Catch: Exception -> 0x0053
            throw r5     // Catch: Exception -> 0x0053
        L_0x004c:
            java.lang.Object r3 = r2.newInstance()     // Catch: Exception -> 0x0053
            com.oplus.aiunit.vision.pel r3 = (com.oplus.aiunit.vision.pel) r3     // Catch: Exception -> 0x0053
            goto L_0x005e
        L_0x0053:
            r5 = move-exception
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.String r5 = r5.getMessage()
            r6.<init>(r5)
            throw r6
        L_0x005e:
            int r4 = r1 + 1
            com.oplus.aiunit.vision.pel r3 = r5.inner(r3)
            r6[r1] = r3
            r1 = r4
            goto L_0x000a
        L_0x0068:
            r5._resetIndex = r0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pel.array(com.oplus.aiunit.vision.pel[]):com.oplus.aiunit.vision.pel[]");
    }

    public ByteOrder byteOrder() {
        pel pel = this._outer;
        if (pel != null) {
            return pel.byteOrder();
        }
        return ByteOrder.BIG_ENDIAN;
    }

    public final ByteBuffer getByteBuffer() {
        pel pel = this._outer;
        if (pel != null) {
            return pel.getByteBuffer();
        }
        ByteBuffer byteBuffer = this._byteBuffer;
        if (byteBuffer != null) {
            return byteBuffer;
        }
        return newBuffer();
    }

    public final int getByteBufferPosition() {
        pel pel = this._outer;
        if (pel != null) {
            return pel.getByteBufferPosition() + this._outerOffset;
        }
        return this._outerOffset;
    }

    public <S extends pel> S inner(S s) {
        int i2;
        if (s._outer == null) {
            int size = s.size() << 3;
            int i3 = s._alignment;
            if (this._resetIndex) {
                this._index = 0;
            }
            if (i3 == 0 || (size != 0 && i3 == this._wordSize && this._bitsUsed + size <= (i3 << 3))) {
                i2 = this._index - this._wordSize;
                int unused = this._bitsUsed;
                access$312(this, size);
                while (this._bitsUsed > (this._wordSize << 3)) {
                    access$108(this);
                    access$208(this);
                    int i4 = this._length;
                    int i5 = this._index;
                    byte[] bArr = sgc.f9919a;
                    if (i4 < i5) {
                        i4 = i5;
                    }
                    this._length = i4;
                }
            } else {
                if (!isPacked()) {
                    if (this._alignment < i3) {
                        this._alignment = i3;
                    }
                    int i6 = this._index % i3;
                    if (i6 != 0) {
                        access$112(this, i3 - i6);
                    }
                }
                i2 = this._index;
                int i7 = (size + 7) >> 3;
                byte[] bArr2 = sgc.f9919a;
                if (i3 >= i7) {
                    i7 = i3;
                }
                access$112(this, i7);
                this._wordSize = i3;
                this._bitsUsed = size;
                int i8 = this._length;
                int i9 = this._index;
                if (i8 < i9) {
                    i8 = i9;
                }
                this._length = i8;
            }
            s._outer = this;
            s._outerOffset = i2;
            return s;
        }
        throw new IllegalArgumentException("struct: Already an inner struct");
    }

    public boolean isPacked() {
        return false;
    }

    public boolean isUnion() {
        return false;
    }

    public pel outer() {
        return this._outer;
    }

    public int read(InputStream inputStream) {
        int read;
        ByteBuffer byteBuffer = getByteBuffer();
        if (byteBuffer.hasArray()) {
            int arrayOffset = byteBuffer.arrayOffset();
            return inputStream.read(byteBuffer.array(), getByteBufferPosition() + arrayOffset, size());
        }
        synchronized (byteBuffer) {
            if (this._bytes == null) {
                this._bytes = new byte[size()];
            }
            read = inputStream.read(this._bytes);
            byteBuffer.position(getByteBufferPosition());
            byteBuffer.put(this._bytes);
        }
        return read;
    }

    public long readBits(int i2, int i3) {
        if ((((i2 + i3) - 1) >> 3) < size()) {
            int i4 = i2 >> 3;
            int i5 = i2 - (i4 << 3);
            if (byteOrder() != ByteOrder.BIG_ENDIAN) {
                i5 = (64 - i3) - i5;
            }
            return (readByteBufferLong(getByteBufferPosition() + i4) << i5) >> (64 - i3);
        }
        throw new IllegalArgumentException("Attempt to read outside the Struct");
    }

    public final pel setByteBuffer(ByteBuffer byteBuffer, int i2) {
        if (byteBuffer.order() != byteOrder()) {
            throw new IllegalArgumentException("The byte order of the specified byte buffer is different from this struct byte order");
        } else if (this._outer == null) {
            this._byteBuffer = byteBuffer;
            this._outerOffset = i2;
            return this;
        } else {
            throw new UnsupportedOperationException("Inner struct byte buffer is inherited from outer");
        }
    }

    public final pel setByteBufferPosition(int i2) {
        return setByteBuffer(getByteBuffer(), i2);
    }

    public final int size() {
        int i2 = this._alignment;
        int i3 = this._length;
        if (i2 <= 1) {
            return i3;
        }
        return (((i3 + i2) - 1) / i2) * i2;
    }

    public String toString() {
        char c2;
        TextBuilder newInstance = TextBuilder.newInstance();
        try {
            int size = size();
            ByteBuffer byteBuffer = getByteBuffer();
            int byteBufferPosition = getByteBufferPosition();
            for (int i2 = 0; i2 < size; i2++) {
                int i3 = byteBuffer.get(byteBufferPosition + i2) & 255;
                char[] cArr = HEXA;
                newInstance.append(cArr[i3 >> 4]);
                newInstance.append(cArr[i3 & 15]);
                if ((i2 & 15) == 15) {
                    c2 = '\n';
                } else {
                    c2 = ' ';
                }
                newInstance.append(c2);
            }
            return newInstance.toString();
        } finally {
            TextBuilder.recycle(newInstance);
        }
    }

    public void write(OutputStream outputStream) {
        ByteBuffer byteBuffer = getByteBuffer();
        if (byteBuffer.hasArray()) {
            int arrayOffset = byteBuffer.arrayOffset();
            outputStream.write(byteBuffer.array(), getByteBufferPosition() + arrayOffset, size());
            return;
        }
        synchronized (byteBuffer) {
            if (this._bytes == null) {
                this._bytes = new byte[size()];
            }
            byteBuffer.position(getByteBufferPosition());
            byteBuffer.get(this._bytes);
            outputStream.write(this._bytes);
        }
    }

    public void writeBits(long j2, int i2, int i3) {
        int i4;
        if ((((i2 + i3) - 1) >> 3) < size()) {
            int i5 = i2 >> 3;
            if (byteOrder() == ByteOrder.BIG_ENDIAN) {
                i4 = i2 - (i5 << 3);
            } else {
                i4 = (64 - i3) - (i2 - (i5 << 3));
            }
            int i6 = 64 - i3;
            long j3 = (-1 << i4) >>> i6;
            int i7 = i6 - i4;
            int byteBufferPosition = getByteBufferPosition() + i5;
            long j4 = j2 << i7;
            writeByteBufferLong(byteBufferPosition, j4 | ((~(j3 << i7)) & readByteBufferLong(byteBufferPosition)));
            return;
        }
        throw new IllegalArgumentException("Attempt to write outside the Struct");
    }

    public <S extends pel> S[][] array(S[][] sArr) {
        boolean z = this._resetIndex;
        if (z) {
            this._index = 0;
            this._resetIndex = false;
        }
        for (S[] sArr2 : sArr) {
            array(sArr2);
        }
        this._resetIndex = z;
        return sArr;
    }

    public <S extends pel> S[][][] array(S[][][] sArr) {
        boolean z = this._resetIndex;
        if (z) {
            this._index = 0;
            this._resetIndex = false;
        }
        for (S[][] sArr2 : sArr) {
            array(sArr2);
        }
        this._resetIndex = z;
        return sArr;
    }

    public <M extends e> M[] array(M[] mArr) {
        boolean z = this._resetIndex;
        int i2 = 0;
        if (z) {
            this._index = 0;
            this._resetIndex = false;
        }
        if (BOOL.isInstance(mArr)) {
            while (i2 < mArr.length) {
                mArr[i2] = new b();
                i2++;
            }
        } else if (SIGNED_8.isInstance(mArr)) {
            while (i2 < mArr.length) {
                mArr[i2] = new i();
                i2++;
            }
        } else if (UNSIGNED_8.isInstance(mArr)) {
            while (i2 < mArr.length) {
                mArr[i2] = new m();
                i2++;
            }
        } else if (SIGNED_16.isInstance(mArr)) {
            while (i2 < mArr.length) {
                mArr[i2] = new f();
                i2++;
            }
        } else if (UNSIGNED_16.isInstance(mArr)) {
            while (i2 < mArr.length) {
                mArr[i2] = new k();
                i2++;
            }
        } else if (SIGNED_32.isInstance(mArr)) {
            while (i2 < mArr.length) {
                mArr[i2] = new g();
                i2++;
            }
        } else if (UNSIGNED_32.isInstance(mArr)) {
            while (i2 < mArr.length) {
                mArr[i2] = new l();
                i2++;
            }
        } else if (SIGNED_64.isInstance(mArr)) {
            while (i2 < mArr.length) {
                mArr[i2] = new h();
                i2++;
            }
        } else if (FLOAT_32.isInstance(mArr)) {
            while (i2 < mArr.length) {
                mArr[i2] = new c();
                i2++;
            }
        } else if (FLOAT_64.isInstance(mArr)) {
            while (i2 < mArr.length) {
                mArr[i2] = new d();
                i2++;
            }
        } else {
            throw new UnsupportedOperationException("Cannot create member elements, the arrayMember should contain the member instances instead of null");
        }
        this._resetIndex = z;
        return mArr;
    }

    public <M extends e> M[][] array(M[][] mArr) {
        boolean z = this._resetIndex;
        if (z) {
            this._index = 0;
            this._resetIndex = false;
        }
        for (M[] mArr2 : mArr) {
            array(mArr2);
        }
        this._resetIndex = z;
        return mArr;
    }

    public <M extends e> M[][][] array(M[][][] mArr) {
        boolean z = this._resetIndex;
        if (z) {
            this._index = 0;
            this._resetIndex = false;
        }
        for (M[][] mArr2 : mArr) {
            array(mArr2);
        }
        this._resetIndex = z;
        return mArr;
    }

    public j[] array(j[] jVarArr, int i2) {
        boolean z = this._resetIndex;
        if (z) {
            this._index = 0;
            this._resetIndex = false;
        }
        for (int i3 = 0; i3 < jVarArr.length; i3++) {
            jVarArr[i3] = new j(i2);
        }
        this._resetIndex = z;
        return jVarArr;
    }
}
