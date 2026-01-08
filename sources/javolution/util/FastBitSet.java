package javolution.util;

import com.oplus.aiunit.vision.b5j;
import com.oplus.aiunit.vision.gsd;
import com.oplus.aiunit.vision.sgc;
import java.util.Set;
import javolution.util.FastCollection;

/* loaded from: classes4.dex */
public class FastBitSet extends FastCollection<Index> implements Set<Index>, b5j {
    private static final gsd FACTORY = new a();
    private static final long serialVersionUID = 1;
    private int _length;
    private long[] bits;

    /* loaded from: classes4.dex */
    public static class a extends gsd {
        @Override // com.oplus.aiunit.vision.gsd
        public final Object b() {
            return new FastBitSet();
        }
    }

    public FastBitSet() {
        this(64);
    }

    public static FastBitSet newInstance() {
        FastBitSet fastBitSet = (FastBitSet) FACTORY.d();
        fastBitSet._length = 0;
        return fastBitSet;
    }

    public static void recycle(FastBitSet fastBitSet) {
        FACTORY.e(fastBitSet);
    }

    private final void setLength(int i) {
        if (this.bits.length < i) {
            int length = this.bits.length;
            while (length < i) {
                length <<= 1;
            }
            long[] jArr = new long[length];
            System.arraycopy(this.bits, 0, jArr, 0, this._length);
            this.bits = jArr;
        }
        for (int i2 = this._length; i2 < i; i2++) {
            this.bits[i2] = 0;
        }
        this._length = i;
    }

    public void and(FastBitSet fastBitSet) {
        int i = this._length;
        int i2 = fastBitSet._length;
        byte[] bArr = sgc.f9919a;
        if (i >= i2) {
            i = i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            long[] jArr = this.bits;
            jArr[i3] = jArr[i3] & fastBitSet.bits[i3];
        }
        this._length = i;
    }

    public void andNot(FastBitSet fastBitSet) {
        int min = Math.min(this._length, fastBitSet._length);
        while (true) {
            min--;
            if (min >= 0) {
                long[] jArr = this.bits;
                jArr[min] = jArr[min] & (~fastBitSet.bits[min]);
            } else {
                return;
            }
        }
    }

    public int cardinality() {
        int i = 0;
        for (int i2 = 0; i2 < this._length; i2++) {
            i += sgc.a(this.bits[i2]);
        }
        return i;
    }

    @Override // javolution.util.FastCollection, java.util.Collection, java.util.Set
    public void clear() {
        this._length = 0;
    }

    @Override // javolution.util.FastCollection
    public void delete(FastCollection.b bVar) {
        if (valueOf(bVar) != null) {
            throw new UnsupportedOperationException("Not supported yet.");
        }
    }

    @Override // javolution.util.FastCollection, java.util.Collection, java.lang.Object, java.util.Set
    public boolean equals(Object obj) {
        if (!(obj instanceof FastBitSet)) {
            return super.equals(obj);
        }
        FastBitSet fastBitSet = (FastBitSet) obj;
        int i = this._length;
        int i2 = fastBitSet._length;
        byte[] bArr = sgc.f9919a;
        if (i >= i2) {
            i = i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            if (this.bits[i3] != fastBitSet.bits[i3]) {
                return false;
            }
        }
        for (int i4 = i; i4 < this._length; i4++) {
            if (this.bits[i4] != 0) {
                return false;
            }
        }
        while (i < fastBitSet._length) {
            if (fastBitSet.bits[i] != 0) {
                return false;
            }
            i++;
        }
        return true;
    }

    public void flip(int i) {
        int i2 = i >> 6;
        setLength(i2 + 1);
        long[] jArr = this.bits;
        jArr[i2] = jArr[i2] ^ (1 << i);
    }

    public boolean get(int i) {
        int i2 = i >> 6;
        if (i2 >= this._length) {
            return false;
        }
        return ((1 << i) & this.bits[i2]) != 0;
    }

    @Override // javolution.util.FastCollection, java.util.Collection, java.lang.Object, java.util.Set
    public int hashCode() {
        int i = 0;
        int nextSetBit = nextSetBit(0);
        while (nextSetBit >= 0) {
            i += nextSetBit;
            nextSetBit = nextSetBit(nextSetBit);
        }
        return i;
    }

    @Override // javolution.util.FastCollection
    public FastCollection.b head() {
        return Index.valueOf(-1);
    }

    public boolean intersects(FastBitSet fastBitSet) {
        int i = this._length;
        int i2 = fastBitSet._length;
        byte[] bArr = sgc.f9919a;
        if (i >= i2) {
            i = i2;
        }
        do {
            i--;
            if (i < 0) {
                return false;
            }
        } while ((this.bits[i] & fastBitSet.bits[i]) == 0);
        return true;
    }

    public int length() {
        long j;
        int i;
        int i2;
        int i3;
        int i4 = this._length;
        do {
            i4--;
            if (i4 < 0) {
                return 0;
            }
            j = this.bits[i4];
            i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        } while (i == 0);
        byte[] bArr = sgc.f9919a;
        if (i == 0) {
            i2 = 64;
        } else {
            int i5 = (int) j;
            if (i5 != 0) {
                i3 = 31;
            } else {
                i5 = (int) (j >>> 32);
                i3 = 63;
            }
            int i6 = i5 << 16;
            if (i6 != 0) {
                i3 -= 16;
                i5 = i6;
            }
            int i7 = i5 << 8;
            if (i7 != 0) {
                i3 -= 8;
                i5 = i7;
            }
            int i8 = i5 << 4;
            if (i8 != 0) {
                i3 -= 4;
                i5 = i8;
            }
            int i9 = i5 << 2;
            if (i9 != 0) {
                i3 -= 2;
                i5 = i9;
            }
            i2 = i3 - ((i5 << 1) >>> 31);
        }
        return i4 << (70 - i2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001f, code lost:
        r0 = r0 + 1;
        r3 = 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int nextClearBit(int r12) {
        /*
            r11 = this;
            int r0 = r12 >> 6
            r1 = 1
            long r3 = r1 << r12
        L_0x0006:
            int r5 = r11._length
            if (r0 >= r5) goto L_0x0023
            long[] r5 = r11.bits
            r5 = r5[r0]
        L_0x000e:
            long r7 = r5 & r3
            r9 = 0
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 != 0) goto L_0x0017
            return r12
        L_0x0017:
            r7 = 1
            long r3 = r3 << r7
            int r12 = r12 + 1
            int r7 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r7 != 0) goto L_0x000e
            int r0 = r0 + 1
            r3 = r1
            goto L_0x0006
        L_0x0023:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: javolution.util.FastBitSet.nextClearBit(int):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001f, code lost:
        r0 = r0 + 1;
        r3 = 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int nextSetBit(int r12) {
        /*
            r11 = this;
            int r0 = r12 >> 6
            r1 = 1
            long r3 = r1 << r12
        L_0x0006:
            int r5 = r11._length
            if (r0 >= r5) goto L_0x0023
            long[] r5 = r11.bits
            r5 = r5[r0]
        L_0x000e:
            long r7 = r5 & r3
            r9 = 0
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L_0x0017
            return r12
        L_0x0017:
            r7 = 1
            long r3 = r3 << r7
            int r12 = r12 + 1
            int r7 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r7 != 0) goto L_0x000e
            int r0 = r0 + 1
            r3 = r1
            goto L_0x0006
        L_0x0023:
            r11 = -1
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: javolution.util.FastBitSet.nextSetBit(int):int");
    }

    public void or(FastBitSet fastBitSet) {
        int i = fastBitSet._length;
        if (i > this._length) {
            setLength(i);
        }
        int i2 = fastBitSet._length;
        while (true) {
            i2--;
            if (i2 >= 0) {
                long[] jArr = this.bits;
                jArr[i2] = jArr[i2] | fastBitSet.bits[i2];
            } else {
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.b5j
    public void reset() {
        this._length = 0;
    }

    public void set(int i) {
        int i2 = i >> 6;
        if (i2 >= this._length) {
            setLength(i2 + 1);
        }
        long[] jArr = this.bits;
        jArr[i2] = jArr[i2] | (1 << i);
    }

    @Override // javolution.util.FastCollection, java.util.Collection, java.util.Set
    public int size() {
        return cardinality();
    }

    @Override // javolution.util.FastCollection
    public FastCollection.b tail() {
        return Index.valueOf(cardinality());
    }

    public void xor(FastBitSet fastBitSet) {
        int i = fastBitSet._length;
        if (i > this._length) {
            setLength(i);
        }
        int i2 = fastBitSet._length;
        while (true) {
            i2--;
            if (i2 >= 0) {
                long[] jArr = this.bits;
                jArr[i2] = jArr[i2] ^ fastBitSet.bits[i2];
            } else {
                return;
            }
        }
    }

    public FastBitSet(int i) {
        int i2 = ((i - 1) >> 6) + 1;
        this._length = i2;
        this.bits = new long[i2];
    }

    public boolean add(Index index) {
        int intValue = index.intValue();
        if (get(intValue)) {
            return false;
        }
        set(intValue);
        return true;
    }

    public void clear(int i) {
        int i2 = i >> 6;
        if (i2 < this._length) {
            long[] jArr = this.bits;
            jArr[i2] = jArr[i2] & (~(1 << i));
        }
    }

    public FastBitSet get(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException();
        }
        FastBitSet newInstance = newInstance();
        int i3 = this._length;
        int i4 = (i2 >>> 6) + 1;
        byte[] bArr = sgc.f9919a;
        if (i3 >= i4) {
            i3 = i4;
        }
        newInstance.setLength(i3);
        System.arraycopy(this.bits, 0, newInstance.bits, 0, i3);
        newInstance.clear(0, i);
        newInstance.clear(i2, i3 << 6);
        return newInstance;
    }

    @Override // javolution.util.FastCollection
    public Index valueOf(FastCollection.b bVar) {
        int i;
        int i2;
        int intValue = ((Index) bVar).intValue();
        int i3 = 0;
        int i4 = 0;
        while (i3 < this._length) {
            int i5 = i3 + 1;
            long j = this.bits[i3];
            i4 += sgc.a(j);
            if (i4 > intValue) {
                int i6 = i5 << 6;
                while (i4 != intValue) {
                    if (j == 0) {
                        i = 64;
                    } else {
                        int i7 = (int) (j >>> 32);
                        if (i7 == 0) {
                            i7 = (int) j;
                            i2 = 33;
                        } else {
                            i2 = 1;
                        }
                        if ((i7 >>> 16) == 0) {
                            i2 += 16;
                            i7 <<= 16;
                        }
                        if ((i7 >>> 24) == 0) {
                            i2 += 8;
                            i7 <<= 8;
                        }
                        if ((i7 >>> 28) == 0) {
                            i2 += 4;
                            i7 <<= 4;
                        }
                        if ((i7 >>> 30) == 0) {
                            i2 += 2;
                            i7 <<= 2;
                        }
                        i = i2 - (i7 >>> 31);
                    }
                    int i8 = i + 1;
                    j <<= i8;
                    i6 -= i8;
                    i4--;
                }
                return Index.valueOf(i6);
            }
            i3 = i5;
        }
        return null;
    }

    public void flip(int i, int i2) {
        if (i < 0 || i2 < i) {
            throw new IndexOutOfBoundsException();
        }
        int i3 = i >>> 6;
        int i4 = i2 >>> 6;
        setLength(i4 + 1);
        if (i3 == i4) {
            long[] jArr = this.bits;
            jArr[i3] = (((1 << i2) - 1) & (-1 << i)) ^ jArr[i3];
            return;
        }
        long[] jArr2 = this.bits;
        jArr2[i3] = (-1 << i) ^ jArr2[i3];
        jArr2[i4] = ((1 << i2) - 1) ^ jArr2[i4];
        while (true) {
            i3++;
            if (i3 < i4) {
                long[] jArr3 = this.bits;
                jArr3[i3] = ~jArr3[i3];
            } else {
                return;
            }
        }
    }

    public void clear(int i, int i2) {
        if (i < 0 || i2 < i) {
            throw new IndexOutOfBoundsException();
        }
        int i3 = i >>> 6;
        int i4 = this._length;
        if (i3 < i4) {
            int i5 = i2 >>> 6;
            if (i3 == i5) {
                long[] jArr = this.bits;
                jArr[i3] = ((-1 << i2) | ((1 << i) - 1)) & jArr[i3];
                return;
            }
            long[] jArr2 = this.bits;
            jArr2[i3] = jArr2[i3] & ((1 << i) - 1);
            if (i5 < i4) {
                jArr2[i5] = (-1 << i2) & jArr2[i5];
            }
            while (true) {
                i3++;
                if (i3 < i5 && i3 < this._length) {
                    this.bits[i3] = 0;
                } else {
                    return;
                }
            }
        }
    }

    public void set(int i, boolean z) {
        if (z) {
            set(i);
        } else {
            clear(i);
        }
    }

    public void set(int i, int i2) {
        if (i < 0 || i2 < i) {
            throw new IndexOutOfBoundsException();
        }
        int i3 = i >>> 6;
        int i4 = i2 >>> 6;
        setLength(i4 + 1);
        if (i3 == i4) {
            long[] jArr = this.bits;
            jArr[i3] = (((1 << i2) - 1) & (-1 << i)) | jArr[i3];
            return;
        }
        long[] jArr2 = this.bits;
        jArr2[i3] = jArr2[i3] | (-1 << i);
        jArr2[i4] = ((1 << i2) - 1) | jArr2[i4];
        while (true) {
            i3++;
            if (i3 < i4) {
                this.bits[i3] = -1;
            } else {
                return;
            }
        }
    }

    public void set(int i, int i2, boolean z) {
        if (z) {
            set(i, i2);
        } else {
            clear(i, i2);
        }
    }
}
