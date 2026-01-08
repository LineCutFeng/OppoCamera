package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import java.util.Base64;

/* compiled from: Authentication.java */
/* loaded from: classes6.dex */
public final class wd1 {
    public static byte[][] a(Context context, String str, String str2) {
        byte[][] bArr = {new byte[]{0}};
        try {
            byte[] decode = Base64.getDecoder().decode(str2);
            byte[] bArr2 = {decode[0]};
            byte[] bArr3 = {8};
            byte[] bArr4 = new byte[4];
            System.arraycopy(decode, decode.length - 4, bArr4, 0, 4);
            int i = ((bArr4[3] & 255) << 24) | ((bArr4[1] & 255) << 8) | (bArr4[0] & 255) | ((bArr4[2] & 255) << 16);
            byte[] bArr5 = new byte[i];
            System.arraycopy(decode, (decode.length - i) - 4, bArr5, 0, i);
            byte[] bArr6 = new byte[4];
            System.arraycopy(decode, (decode.length - i) - 8, bArr6, 0, 4);
            byte[] bArr7 = new byte[(decode.length - i) - 9];
            System.arraycopy(decode, 1, bArr7, 0, (decode.length - i) - 9);
            if (ymk.c(context, str, bArr2, i, bArr3, bArr6, bArr5, bArr7)) {
                return new byte[][]{new byte[]{1}, bArr5, bArr6};
            }
            if (qoe.f9086a) {
                Log.i("AppPlatform.Shield", "Signature verify failed.");
            }
            return bArr;
        } catch (Exception e) {
            qoe.c("Check key get exception " + e.getMessage());
            return bArr;
        }
    }
}
