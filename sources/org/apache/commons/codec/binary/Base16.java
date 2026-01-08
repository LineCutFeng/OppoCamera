package org.apache.commons.codec.binary;

import com.google.common.base.Ascii;
import com.oplus.aiunit.vision.bic;
import kotlin.io.encoding.Base64;
import org.apache.commons.codec.CodecPolicy;
import org.apache.commons.codec.binary.BaseNCodec;

/* loaded from: classes3.dex */
public class Base16 extends BaseNCodec {
    private static final int BITS_PER_ENCODED_BYTE = 4;
    private static final int BYTES_PER_ENCODED_BLOCK = 2;
    private static final int BYTES_PER_UNENCODED_BLOCK = 1;
    private static final int MASK_4BITS = 15;
    private final byte[] decodeTable;
    private final byte[] encodeTable;
    private static final byte[] UPPER_CASE_DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI};
    private static final byte[] UPPER_CASE_ENCODE_TABLE = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};
    private static final byte[] LOWER_CASE_DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI};
    private static final byte[] LOWER_CASE_ENCODE_TABLE = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    public Base16() {
        this(false);
    }

    private int decodeOctet(byte b) {
        byte b2;
        int i = b & 255;
        byte[] bArr = this.decodeTable;
        if (i < bArr.length) {
            b2 = bArr[b];
        } else {
            b2 = -1;
        }
        if (b2 != -1) {
            return b2;
        }
        throw new IllegalArgumentException(bic.a("Invalid octet in encoded value: ", b));
    }

    private void validateTrailingCharacter() {
        if (isStrictDecoding()) {
            throw new IllegalArgumentException("Strict decoding: Last encoded character is a valid base 16 alphabetcharacter but not a possible encoding. Decoding requires at least two characters to create one byte.");
        }
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public void decode(byte[] bArr, int i, int i2, BaseNCodec.Context context) {
        int i3;
        int i4;
        if (context.eof || i2 < 0) {
            context.eof = true;
            if (context.ibitWorkArea != 0) {
                validateTrailingCharacter();
                return;
            }
            return;
        }
        int min = Math.min(bArr.length - i, i2);
        if (context.ibitWorkArea != 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        int i5 = i3 + min;
        if (i5 == 1 && i5 == min) {
            context.ibitWorkArea = decodeOctet(bArr[i]) + 1;
            return;
        }
        if (i5 % 2 == 0) {
            i4 = i5;
        } else {
            i4 = i5 - 1;
        }
        int i6 = i + min;
        byte[] ensureBufferSize = ensureBufferSize(i4 / 2, context);
        if (min < i5) {
            int i7 = i + 1;
            int decodeOctet = decodeOctet(bArr[i]) | ((context.ibitWorkArea - 1) << 4);
            int i8 = context.pos;
            context.pos = i8 + 1;
            ensureBufferSize[i8] = (byte) decodeOctet;
            context.ibitWorkArea = 0;
            i = i7;
        }
        int i9 = i6 - 1;
        while (i < i9) {
            int i10 = i + 1;
            int i11 = i10 + 1;
            int decodeOctet2 = (decodeOctet(bArr[i]) << 4) | decodeOctet(bArr[i10]);
            int i12 = context.pos;
            context.pos = i12 + 1;
            ensureBufferSize[i12] = (byte) decodeOctet2;
            i = i11;
        }
        if (i < i6) {
            context.ibitWorkArea = decodeOctet(bArr[i]) + 1;
        }
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public void encode(byte[] bArr, int i, int i2, BaseNCodec.Context context) {
        if (!context.eof) {
            if (i2 < 0) {
                context.eof = true;
                return;
            }
            int i3 = i2 * 2;
            if (i3 >= 0) {
                byte[] ensureBufferSize = ensureBufferSize(i3, context);
                int i4 = i2 + i;
                while (i < i4) {
                    byte b = bArr[i];
                    int i5 = b & Ascii.SI;
                    int i6 = context.pos;
                    int i7 = i6 + 1;
                    byte[] bArr2 = this.encodeTable;
                    ensureBufferSize[i6] = bArr2[(b >> 4) & 15];
                    context.pos = i7 + 1;
                    ensureBufferSize[i7] = bArr2[i5];
                    i++;
                }
                return;
            }
            throw new IllegalArgumentException(bic.a("Input length exceeds maximum size for encoded data: ", i2));
        }
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public boolean isInAlphabet(byte b) {
        int i = b & 255;
        byte[] bArr = this.decodeTable;
        if (i >= bArr.length || bArr[b] == -1) {
            return false;
        }
        return true;
    }

    public Base16(boolean z) {
        this(z, BaseNCodec.DECODING_POLICY_DEFAULT);
    }

    public Base16(boolean z, CodecPolicy codecPolicy) {
        super(1, 2, 0, 0, Base64.padSymbol, codecPolicy);
        if (z) {
            this.encodeTable = LOWER_CASE_ENCODE_TABLE;
            this.decodeTable = LOWER_CASE_DECODE_TABLE;
            return;
        }
        this.encodeTable = UPPER_CASE_ENCODE_TABLE;
        this.decodeTable = UPPER_CASE_DECODE_TABLE;
    }
}
