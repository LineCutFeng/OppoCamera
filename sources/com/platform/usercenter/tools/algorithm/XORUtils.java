package com.platform.usercenter.tools.algorithm;

import android.text.TextUtils;
import com.google.common.base.Ascii;

/* loaded from: classes4.dex */
public class XORUtils {
    public static String encrypt(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        for (int i2 = 0; i2 < length; i2++) {
            bytes[i2] = (byte) (bytes[i2] ^ i);
        }
        return new String(bytes);
    }

    public byte[] decrypt(byte[] bArr) {
        for (int length = bArr.length - 1; length > 0; length--) {
            bArr[length] = (byte) (bArr[length] ^ bArr[length - 1]);
        }
        bArr[0] = (byte) (bArr[0] ^ Ascii.DC2);
        return bArr;
    }

    public byte[] encrypt(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte b = Ascii.DC2;
        for (int i = 0; i < length; i++) {
            b = (byte) (b ^ bArr[i]);
            bArr[i] = b;
        }
        return bArr;
    }
}
