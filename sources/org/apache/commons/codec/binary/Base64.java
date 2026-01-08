package org.apache.commons.codec.binary;

import com.google.common.base.Ascii;
import com.oplus.aiunit.vision.if3;
import java.math.BigInteger;
import java.util.Objects;
import okio.Utf8;
import org.apache.commons.codec.CodecPolicy;
import org.apache.commons.codec.binary.BaseNCodec;

/* loaded from: classes3.dex */
public class Base64 extends BaseNCodec {
    private static final int BITS_PER_ENCODED_BYTE = 6;
    private static final int BYTES_PER_ENCODED_BLOCK = 4;
    private static final int BYTES_PER_UNENCODED_BLOCK = 3;
    private static final int MASK_2BITS = 3;
    private static final int MASK_4BITS = 15;
    private static final int MASK_6BITS = 63;
    private final int decodeSize;
    private final byte[] decodeTable;
    private final int encodeSize;
    private final byte[] encodeTable;
    private final byte[] lineSeparator;
    private static final byte[] STANDARD_ENCODE_TABLE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    private static final byte[] URL_SAFE_ENCODE_TABLE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
    private static final byte[] DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, Utf8.REPLACEMENT_BYTE, 52, 53, 54, 55, 56, 57, 58, 59, 60, kotlin.io.encoding.Base64.padSymbol, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, -1, -1, -1, -1, Utf8.REPLACEMENT_BYTE, -1, Ascii.SUB, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51};

    public Base64() {
        this(0);
    }

    public static byte[] decodeBase64(byte[] bArr) {
        return new Base64().decode(bArr);
    }

    public static BigInteger decodeInteger(byte[] bArr) {
        return new BigInteger(1, decodeBase64(bArr));
    }

    public static byte[] encodeBase64(byte[] bArr) {
        return encodeBase64(bArr, false);
    }

    public static byte[] encodeBase64Chunked(byte[] bArr) {
        return encodeBase64(bArr, true);
    }

    public static String encodeBase64String(byte[] bArr) {
        return StringUtils.newStringUsAscii(encodeBase64(bArr, false));
    }

    public static byte[] encodeBase64URLSafe(byte[] bArr) {
        return encodeBase64(bArr, false, true);
    }

    public static String encodeBase64URLSafeString(byte[] bArr) {
        return StringUtils.newStringUsAscii(encodeBase64(bArr, false, true));
    }

    public static byte[] encodeInteger(BigInteger bigInteger) {
        Objects.requireNonNull(bigInteger, "bigInteger");
        return encodeBase64(toIntegerBytes(bigInteger), false);
    }

    @Deprecated
    public static boolean isArrayByteBase64(byte[] bArr) {
        return isBase64(bArr);
    }

    public static boolean isBase64(byte b) {
        if (b != 61) {
            if (b >= 0) {
                byte[] bArr = DECODE_TABLE;
                if (b >= bArr.length || bArr[b] == -1) {
                }
            }
            return false;
        }
        return true;
    }

    public static byte[] toIntegerBytes(BigInteger bigInteger) {
        int bitLength = ((bigInteger.bitLength() + 7) >> 3) << 3;
        byte[] byteArray = bigInteger.toByteArray();
        int i = 1;
        if (bigInteger.bitLength() % 8 != 0 && (bigInteger.bitLength() / 8) + 1 == bitLength / 8) {
            return byteArray;
        }
        int length = byteArray.length;
        if (bigInteger.bitLength() % 8 == 0) {
            length--;
        } else {
            i = 0;
        }
        int i2 = bitLength / 8;
        int i3 = i2 - length;
        byte[] bArr = new byte[i2];
        System.arraycopy(byteArray, i, bArr, i3, length);
        return bArr;
    }

    private void validateCharacter(int i, BaseNCodec.Context context) {
        if (isStrictDecoding() && (context.ibitWorkArea & i) != 0) {
            throw new IllegalArgumentException("Strict decoding: Last encoded character (before the paddings if any) is a valid base 64 alphabet but not a possible encoding. Expected the discarded bits from the character to be zero.");
        }
    }

    private void validateTrailingCharacter() {
        if (isStrictDecoding()) {
            throw new IllegalArgumentException("Strict decoding: Last encoded character (before the paddings if any) is a valid base 64 alphabet but not a possible encoding. Decoding requires at least two trailing 6-bit characters to create bytes.");
        }
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public void decode(byte[] bArr, int i, int i2, BaseNCodec.Context context) {
        byte b;
        if (!context.eof) {
            if (i2 < 0) {
                context.eof = true;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                byte[] ensureBufferSize = ensureBufferSize(this.decodeSize, context);
                int i4 = i + 1;
                byte b2 = bArr[i];
                if (b2 == this.pad) {
                    context.eof = true;
                    break;
                }
                if (b2 >= 0) {
                    byte[] bArr2 = DECODE_TABLE;
                    if (b2 < bArr2.length && (b = bArr2[b2]) >= 0) {
                        int i5 = (context.modulus + 1) % 4;
                        context.modulus = i5;
                        int i6 = (context.ibitWorkArea << 6) + b;
                        context.ibitWorkArea = i6;
                        if (i5 == 0) {
                            int i7 = context.pos;
                            int i8 = i7 + 1;
                            ensureBufferSize[i7] = (byte) ((i6 >> 16) & 255);
                            int i9 = i8 + 1;
                            ensureBufferSize[i8] = (byte) ((i6 >> 8) & 255);
                            context.pos = i9 + 1;
                            ensureBufferSize[i9] = (byte) (i6 & 255);
                        }
                    }
                }
                i3++;
                i = i4;
            }
            if (context.eof && context.modulus != 0) {
                byte[] ensureBufferSize2 = ensureBufferSize(this.decodeSize, context);
                int i10 = context.modulus;
                if (i10 == 1) {
                    validateTrailingCharacter();
                } else if (i10 == 2) {
                    validateCharacter(15, context);
                    int i11 = context.ibitWorkArea >> 4;
                    context.ibitWorkArea = i11;
                    int i12 = context.pos;
                    context.pos = i12 + 1;
                    ensureBufferSize2[i12] = (byte) (i11 & 255);
                } else if (i10 == 3) {
                    validateCharacter(3, context);
                    int i13 = context.ibitWorkArea >> 2;
                    context.ibitWorkArea = i13;
                    int i14 = context.pos;
                    int i15 = i14 + 1;
                    ensureBufferSize2[i14] = (byte) ((i13 >> 8) & 255);
                    context.pos = i15 + 1;
                    ensureBufferSize2[i15] = (byte) (i13 & 255);
                } else {
                    throw new IllegalStateException("Impossible modulus " + context.modulus);
                }
            }
        }
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public void encode(byte[] bArr, int i, int i2, BaseNCodec.Context context) {
        if (!context.eof) {
            if (i2 < 0) {
                context.eof = true;
                if (context.modulus != 0 || this.lineLength != 0) {
                    byte[] ensureBufferSize = ensureBufferSize(this.encodeSize, context);
                    int i3 = context.pos;
                    int i4 = context.modulus;
                    if (i4 != 0) {
                        if (i4 == 1) {
                            int i5 = i3 + 1;
                            byte[] bArr2 = this.encodeTable;
                            int i6 = context.ibitWorkArea;
                            ensureBufferSize[i3] = bArr2[(i6 >> 2) & 63];
                            int i7 = i5 + 1;
                            context.pos = i7;
                            ensureBufferSize[i5] = bArr2[(i6 << 4) & 63];
                            if (bArr2 == STANDARD_ENCODE_TABLE) {
                                int i8 = i7 + 1;
                                byte b = this.pad;
                                ensureBufferSize[i7] = b;
                                context.pos = i8 + 1;
                                ensureBufferSize[i8] = b;
                            }
                        } else if (i4 == 2) {
                            int i9 = i3 + 1;
                            byte[] bArr3 = this.encodeTable;
                            int i10 = context.ibitWorkArea;
                            ensureBufferSize[i3] = bArr3[(i10 >> 10) & 63];
                            int i11 = i9 + 1;
                            ensureBufferSize[i9] = bArr3[(i10 >> 4) & 63];
                            int i12 = i11 + 1;
                            context.pos = i12;
                            ensureBufferSize[i11] = bArr3[(i10 << 2) & 63];
                            if (bArr3 == STANDARD_ENCODE_TABLE) {
                                context.pos = i12 + 1;
                                ensureBufferSize[i12] = this.pad;
                            }
                        } else {
                            throw new IllegalStateException("Impossible modulus " + context.modulus);
                        }
                    }
                    int i13 = context.currentLinePos;
                    int i14 = context.pos;
                    int i15 = (i14 - i3) + i13;
                    context.currentLinePos = i15;
                    if (this.lineLength > 0 && i15 > 0) {
                        byte[] bArr4 = this.lineSeparator;
                        System.arraycopy(bArr4, 0, ensureBufferSize, i14, bArr4.length);
                        context.pos += this.lineSeparator.length;
                        return;
                    }
                    return;
                }
                return;
            }
            int i16 = 0;
            while (i16 < i2) {
                byte[] ensureBufferSize2 = ensureBufferSize(this.encodeSize, context);
                int i17 = (context.modulus + 1) % 3;
                context.modulus = i17;
                int i18 = i + 1;
                byte b2 = bArr[i];
                int i19 = b2;
                if (b2 < 0) {
                    i19 = b2 + 256;
                }
                int i20 = (context.ibitWorkArea << 8) + (i19 == 1 ? 1 : 0);
                context.ibitWorkArea = i20;
                if (i17 == 0) {
                    int i21 = context.pos;
                    int i22 = i21 + 1;
                    byte[] bArr5 = this.encodeTable;
                    ensureBufferSize2[i21] = bArr5[(i20 >> 18) & 63];
                    int i23 = i22 + 1;
                    ensureBufferSize2[i22] = bArr5[(i20 >> 12) & 63];
                    int i24 = i23 + 1;
                    ensureBufferSize2[i23] = bArr5[(i20 >> 6) & 63];
                    int i25 = i24 + 1;
                    context.pos = i25;
                    ensureBufferSize2[i24] = bArr5[i20 & 63];
                    int i26 = context.currentLinePos + 4;
                    context.currentLinePos = i26;
                    int i27 = this.lineLength;
                    if (i27 > 0 && i27 <= i26) {
                        byte[] bArr6 = this.lineSeparator;
                        System.arraycopy(bArr6, 0, ensureBufferSize2, i25, bArr6.length);
                        context.pos += this.lineSeparator.length;
                        context.currentLinePos = 0;
                    }
                }
                i16++;
                i = i18;
            }
        }
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public boolean isInAlphabet(byte b) {
        if (b >= 0) {
            byte[] bArr = this.decodeTable;
            if (b < bArr.length && bArr[b] != -1) {
                return true;
            }
        }
        return false;
    }

    public boolean isUrlSafe() {
        if (this.encodeTable == URL_SAFE_ENCODE_TABLE) {
            return true;
        }
        return false;
    }

    public Base64(boolean z) {
        this(76, BaseNCodec.CHUNK_SEPARATOR, z);
    }

    public static byte[] decodeBase64(String str) {
        return new Base64().decode(str);
    }

    public static byte[] encodeBase64(byte[] bArr, boolean z) {
        return encodeBase64(bArr, z, false);
    }

    public static boolean isBase64(byte[] bArr) {
        for (byte b : bArr) {
            if (!(isBase64(b) || Character.isWhitespace(b))) {
                return false;
            }
        }
        return true;
    }

    public Base64(int i) {
        this(i, BaseNCodec.CHUNK_SEPARATOR);
    }

    public static byte[] encodeBase64(byte[] bArr, boolean z, boolean z2) {
        return encodeBase64(bArr, z, z2, Integer.MAX_VALUE);
    }

    public Base64(int i, byte[] bArr) {
        this(i, bArr, false);
    }

    public static byte[] encodeBase64(byte[] bArr, boolean z, boolean z2, int i) {
        if (BinaryCodec.isEmpty(bArr)) {
            return bArr;
        }
        Base64 base64 = z ? new Base64(z2) : new Base64(0, BaseNCodec.CHUNK_SEPARATOR, z2);
        long encodedLength = base64.getEncodedLength(bArr);
        if (encodedLength <= ((long) i)) {
            return base64.encode(bArr);
        }
        throw new IllegalArgumentException("Input array too big, the output array would be bigger (" + encodedLength + ") than the specified maximum size of " + i);
    }

    public static boolean isBase64(String str) {
        return isBase64(StringUtils.getBytesUtf8(str));
    }

    public Base64(int i, byte[] bArr, boolean z) {
        this(i, bArr, z, BaseNCodec.DECODING_POLICY_DEFAULT);
    }

    public Base64(int i, byte[] bArr, boolean z, CodecPolicy codecPolicy) {
        super(3, 4, i, bArr == null ? 0 : bArr.length, kotlin.io.encoding.Base64.padSymbol, codecPolicy);
        this.decodeTable = DECODE_TABLE;
        if (bArr == null) {
            this.encodeSize = 4;
            this.lineSeparator = null;
        } else if (containsAlphabetOrPad(bArr)) {
            throw new IllegalArgumentException(if3.a("lineSeparator must not contain base64 characters: [", StringUtils.newStringUtf8(bArr), "]"));
        } else if (i > 0) {
            this.encodeSize = bArr.length + 4;
            this.lineSeparator = (byte[]) bArr.clone();
        } else {
            this.encodeSize = 4;
            this.lineSeparator = null;
        }
        this.decodeSize = this.encodeSize - 1;
        this.encodeTable = z ? URL_SAFE_ENCODE_TABLE : STANDARD_ENCODE_TABLE;
    }
}
