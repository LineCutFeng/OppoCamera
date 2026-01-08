package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Base64;

/* compiled from: SignVerifyUtils.java */
/* loaded from: classes6.dex */
public final class ymk {
    public static PublicKey a(byte[] bArr) {
        try {
            return KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(bArr));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            e.printStackTrace();
            qoe.c("convertPublicKey get exception - " + e.getMessage());
            return null;
        }
    }

    public static ArrayList b() {
        ArrayList arrayList = new ArrayList();
        g8i g8i = new g8i();
        g8i.f4468a = "MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEvE0DoqARwzQKOb/b0cx7B0BQ4Ux8mTdND8rX9KHproZAuOP/M049VdcJ53sjVujUF1URD4IGMtkId2QYwXoDHw==";
        g8i.b = IndexProtocol.INDEX_STATE_OK;
        arrayList.add(g8i);
        return arrayList;
    }

    public static boolean c(Context context, String str, byte[] bArr, int i, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        Throwable e;
        PublicKey a2;
        String c = p93.c(context, "SHA1", str);
        if (c.contains(EventType.EventAssociationExtra.JOINT)) {
            c = c.replaceAll(EventType.EventAssociationExtra.JOINT, "");
        }
        byte[] bytes = eq.a(str, c).getBytes(StandardCharsets.UTF_8);
        byte[] bArr6 = new byte[bytes.length + i + 10];
        boolean z = false;
        System.arraycopy(bArr, 0, bArr6, 0, 1);
        System.arraycopy(bArr2, 0, bArr6, 1, 1);
        System.arraycopy(bytes, 0, bArr6, 2, bytes.length);
        System.arraycopy(bArr3, 0, bArr6, bytes.length + 2, 4);
        System.arraycopy(bArr4, 0, bArr6, bytes.length + 6, i);
        System.arraycopy(new byte[]{(byte) (i & 255), (byte) ((i >> 8) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 24) & 255)}, 0, bArr6, bytes.length + i + 6, 4);
        try {
            Signature instance = Signature.getInstance("SHA256withECDSA");
            ArrayList b = b();
            boolean z2 = false;
            for (int i2 = 0; i2 < b.size(); i2++) {
                try {
                    if (IndexProtocol.INDEX_STATE_OK.equals(((g8i) b.get(i2)).b) && (a2 = a(Base64.getDecoder().decode(((g8i) b.get(i2)).f4468a))) != null) {
                        instance.initVerify(a2);
                        instance.update(bArr6);
                        z2 = instance.verify(bArr5);
                        if (z2) {
                            return z2;
                        }
                    }
                } catch (InvalidKeyException | NoSuchAlgorithmException | SignatureException e2) {
                    e = e2;
                    z = z2;
                    e.printStackTrace();
                    qoe.c("Verify signing get an exception is " + e.getMessage());
                    return z;
                }
            }
            return z2;
        } catch (InvalidKeyException | NoSuchAlgorithmException | SignatureException e3) {
            e = e3;
        }
    }
}
