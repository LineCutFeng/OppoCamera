package com.oplus.aiunit.vision;

import org.apache.commons.codec.BinaryDecoder;
import org.apache.commons.codec.BinaryEncoder;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.binary.StringUtils;

/* loaded from: classes6.dex */
public abstract class lco implements BinaryDecoder, BinaryEncoder {

    /* renamed from: a  reason: collision with root package name */
    public final int f6712a = 0;
    public byte[] b;
    public int c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public lco(int i) {
    }

    public final void a(int i) {
        byte[] bArr = this.b;
        if (bArr != null && bArr.length >= this.c + i) {
            return;
        }
        if (bArr == null) {
            this.b = new byte[8192];
            this.c = 0;
            this.d = 0;
            return;
        }
        byte[] bArr2 = new byte[bArr.length * 2];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        this.b = bArr2;
    }

    public abstract void b(byte[] bArr, int i, int i2);

    public abstract void c(byte[] bArr, int i, int i2);

    public final int d(byte[] bArr, int i, int i2) {
        if (this.b != null) {
            int min = Math.min(this.c - this.d, i2);
            System.arraycopy(this.b, this.d, bArr, 0, min);
            int i3 = this.d + min;
            this.d = i3;
            if (i3 >= this.c) {
                this.b = null;
            }
            return min;
        } else if (this.e) {
            return -1;
        } else {
            return 0;
        }
    }

    @Override // org.apache.commons.codec.Decoder
    public final Object decode(Object obj) {
        if (obj instanceof byte[]) {
            return decode((byte[]) obj);
        }
        if (obj instanceof String) {
            return decode(StringUtils.getBytesUtf8((String) obj));
        }
        throw new DecoderException("Parameter supplied to Base-N decode is not a byte[] or a String");
    }

    @Override // org.apache.commons.codec.Encoder
    public final Object encode(Object obj) {
        if (obj instanceof byte[]) {
            return encode((byte[]) obj);
        }
        throw new EncoderException("Parameter supplied to Base-N encode is not a byte[]");
    }

    @Override // org.apache.commons.codec.BinaryEncoder
    public final byte[] encode(byte[] bArr) {
        this.b = null;
        this.c = 0;
        this.d = 0;
        this.f = 0;
        this.g = 0;
        this.e = false;
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        b(bArr, 0, bArr.length);
        b(bArr, 0, -1);
        int i = this.c - this.d;
        byte[] bArr2 = new byte[i];
        d(bArr2, 0, i);
        return bArr2;
    }

    @Override // org.apache.commons.codec.BinaryDecoder
    public final byte[] decode(byte[] bArr) {
        this.b = null;
        this.c = 0;
        this.d = 0;
        this.f = 0;
        this.g = 0;
        this.e = false;
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        c(bArr, 0, bArr.length);
        c(bArr, 0, -1);
        int i = this.c;
        byte[] bArr2 = new byte[i];
        d(bArr2, 0, i);
        return bArr2;
    }
}
