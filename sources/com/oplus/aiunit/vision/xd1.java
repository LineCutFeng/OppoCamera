package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.SignatureException;
import java.util.ArrayList;
import java.util.Base64;

/* compiled from: Authentication.java */
/* loaded from: classes11.dex */
public final class xd1 {
    public static byte[][] a(Context context, String str, String str2) {
        byte[][] bArr = {new byte[]{0}};
        try {
            if (!b(context, str, str2)) {
                if (soe.f10022a) {
                    Log.i("AppPlatform.Shield", "Signature verify failed.");
                }
                return bArr;
            }
            byte[] decode = Base64.getDecoder().decode(str2);
            byte[] bArr2 = new byte[4];
            System.arraycopy(decode, decode.length - 4, bArr2, 0, 4);
            int a2 = c95.a(bArr2);
            byte[] bArr3 = new byte[a2];
            System.arraycopy(decode, (decode.length - a2) - 4, bArr3, 0, a2);
            byte[] decode2 = Base64.getDecoder().decode(str2);
            byte[] bArr4 = new byte[4];
            System.arraycopy(decode2, decode2.length - 4, bArr4, 0, 4);
            byte[] bArr5 = new byte[4];
            System.arraycopy(decode2, (decode2.length - c95.a(bArr4)) - 8, bArr5, 0, 4);
            return new byte[][]{new byte[]{1}, bArr3, bArr5};
        } catch (Exception e) {
            soe.c("Check key get exception " + e.getMessage());
            return bArr;
        }
    }

    public static boolean b(Context context, String str, String str2) {
        Throwable e;
        boolean z;
        byte[] decode = Base64.getDecoder().decode(str2);
        byte[] bArr = {decode[0]};
        byte[] bArr2 = {8};
        byte[] bArr3 = new byte[4];
        System.arraycopy(decode, decode.length - 4, bArr3, 0, 4);
        int a2 = c95.a(bArr3);
        byte[] bArr4 = new byte[a2];
        System.arraycopy(decode, (decode.length - a2) - 4, bArr4, 0, a2);
        byte[] bArr5 = new byte[4];
        System.arraycopy(decode, (decode.length - a2) - 8, bArr5, 0, 4);
        byte[] bArr6 = new byte[(decode.length - a2) - 9];
        System.arraycopy(decode, 1, bArr6, 0, (decode.length - a2) - 9);
        String b = o93.b(context, "SHA1", str);
        if (b.contains(EventType.EventAssociationExtra.JOINT)) {
            b = b.replaceAll(EventType.EventAssociationExtra.JOINT, "");
        }
        byte[] bytes = eq.a(str, b).getBytes(StandardCharsets.UTF_8);
        byte[] bArr7 = new byte[bytes.length + a2 + 2 + 4 + 4];
        System.arraycopy(bArr, 0, bArr7, 0, 1);
        System.arraycopy(bArr2, 0, bArr7, 1, 1);
        System.arraycopy(bytes, 0, bArr7, 2, bytes.length);
        System.arraycopy(bArr5, 0, bArr7, bytes.length + 2, 4);
        System.arraycopy(bArr4, 0, bArr7, bytes.length + 6, a2);
        System.arraycopy(new byte[]{(byte) (a2 & 255), (byte) ((a2 >> 8) & 255), (byte) ((a2 >> 16) & 255), (byte) ((a2 >> 24) & 255)}, 0, bArr7, bytes.length + a2 + 6, 4);
        try {
            Signature instance = Signature.getInstance("SHA256withECDSA");
            ArrayList f = x7i.f();
            boolean z2 = false;
            for (int i = 0; i < f.size(); i++) {
                try {
                    if (IndexProtocol.INDEX_STATE_OK.equals(((f8i) f.get(i)).b) && (z2 = x7i.g(((f8i) f.get(i)).f4038a, instance, bArr7, bArr6))) {
                        return true;
                    }
                } catch (InvalidKeyException | NoSuchAlgorithmException | SignatureException e2) {
                    e = e2;
                    z = z2;
                    e.printStackTrace();
                    soe.c("Verify signing get an exception is " + e.getMessage());
                    return z;
                }
            }
            return z2;
        } catch (InvalidKeyException | NoSuchAlgorithmException | SignatureException e3) {
            e = e3;
            z = false;
        }
    }
}
