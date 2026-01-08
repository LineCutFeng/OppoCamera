package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import javolution.text.TextBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: HkdfUtil.java */
/* loaded from: classes.dex */
public final class jz9 {
    public static Appendable a(double d, int i, boolean z, TextBuilder textBuilder) {
        if (textBuilder instanceof TextBuilder) {
            return textBuilder.append(d, i, z, false);
        }
        TextBuilder newInstance = TextBuilder.newInstance();
        try {
            newInstance.append(d, i, z, false);
            return textBuilder.append((CharSequence) newInstance);
        } finally {
            TextBuilder.recycle(newInstance);
        }
    }

    public static Appendable b(int i, TextBuilder textBuilder) {
        if (textBuilder instanceof TextBuilder) {
            return textBuilder.append(i);
        }
        TextBuilder newInstance = TextBuilder.newInstance();
        try {
            newInstance.append(i);
            return textBuilder.append((CharSequence) newInstance);
        } finally {
            TextBuilder.recycle(newInstance);
        }
    }

    public static final boolean c(int i, int i2) {
        if (i == -1 || (i & i2) != i2) {
            return false;
        }
        return true;
    }

    public static byte[] d(byte[] bArr, byte[] bArr2, byte[] bArr3, int i) {
        try {
            if (bArr3 != null) {
                Mac instance = Mac.getInstance("HmacSHA256");
                if (i > instance.getMacLength() * 255 || i < 0) {
                    throw new InvalidArgumentException("keyLen is too large or negative");
                }
                if (bArr2 == null || bArr2.length == 0) {
                    bArr2 = new byte[instance.getMacLength()];
                }
                instance.init(new SecretKeySpec(bArr2, "HmacSHA256"));
                byte[] bArr4 = new byte[i];
                instance.init(new SecretKeySpec(instance.doFinal(bArr), "HmacSHA256"));
                byte[] bArr5 = new byte[0];
                int i2 = 1;
                int i3 = 0;
                while (true) {
                    instance.update(bArr5);
                    instance.update(bArr3);
                    instance.update((byte) i2);
                    bArr5 = instance.doFinal();
                    if (bArr5.length + i3 < i) {
                        System.arraycopy(bArr5, 0, bArr4, i3, bArr5.length);
                        i3 += bArr5.length;
                        i2++;
                    } else {
                        System.arraycopy(bArr5, 0, bArr4, i3, i - i3);
                        return bArr4;
                    }
                }
            } else {
                throw new InvalidArgumentException("info is null");
            }
        } catch (InvalidArgumentException | InvalidKeyException | NoSuchAlgorithmException e) {
            throw new EncryptException(e);
        }
    }

    public static final RectF e(RectF rectF, RectF rectF2) {
        Intrinsics.checkNotNullParameter(rectF, "<this>");
        Intrinsics.checkNotNullParameter(rectF2, "rect");
        return new RectF(RangesKt.coerceAtLeast(rectF.left, rectF2.left), RangesKt.coerceAtLeast(rectF.top, rectF2.top), RangesKt.coerceAtMost(rectF.right, rectF2.right), RangesKt.coerceAtMost(rectF.bottom, rectF2.bottom));
    }

    public static final byte[] f(int i, ByteOrder byteOrder) {
        Intrinsics.checkNotNullParameter(byteOrder, "byteOrder");
        byte[] array = ByteBuffer.allocate(4).order(byteOrder).putInt(i).array();
        Intrinsics.checkNotNullExpressionValue(array, "allocate(Int.SIZE_BYTES)…der).putInt(this).array()");
        return array;
    }

    public static final String g(int i) {
        String hexString = Integer.toHexString(i);
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(this)");
        String upperCase = hexString.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return upperCase;
    }
}
