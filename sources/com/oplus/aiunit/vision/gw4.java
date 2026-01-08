package com.oplus.aiunit.vision;

import android.util.Base64;
import com.customer.feedback.sdk.util.LogUtil;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: CountAllConvert.kt */
/* loaded from: classes9.dex */
public final class gw4 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public static final gw4 f4812a = new gw4();
    public static SecretKeySpec b;

    public static String b(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        try {
            Cipher instance = Cipher.getInstance("AES/CTR/NoPadding");
            instance.init(1, b, new IvParameterSpec(Base64.decode(str2, 0)));
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            return Base64.encodeToString(instance.doFinal(bytes), 2);
        } catch (Exception e) {
            LogUtil.e("AESCounter", "AES-CTR encrypt error", e);
            return null;
        }
    }

    public synchronized String a() {
        byte[] bArr;
        String encodeToString;
        if (b == null) {
            KeyGenerator instance = KeyGenerator.getInstance("AES");
            instance.init(128);
            b = new SecretKeySpec(instance.generateKey().getEncoded(), "AES");
        }
        SecretKeySpec secretKeySpec = b;
        if (secretKeySpec != null) {
            bArr = secretKeySpec.getEncoded();
        } else {
            bArr = null;
        }
        encodeToString = Base64.encodeToString(bArr, 2);
        Intrinsics.checkNotNullExpressionValue(encodeToString, "encodeToString(mSecretKe….encoded, Base64.NO_WRAP)");
        return encodeToString;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000a, code lost:
        if (r3.moveToFirst() == true) goto L_0x000e;
     */
    @Override // com.oplus.aiunit.vision.s7a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object convert(java.lang.Object r3) {
        /*
            r2 = this;
            android.database.Cursor r3 = (android.database.Cursor) r3
            r2 = 0
            if (r3 == 0) goto L_0x000d
            boolean r0 = r3.moveToFirst()
            r1 = 1
            if (r0 != r1) goto L_0x000d
            goto L_0x000e
        L_0x000d:
            r1 = r2
        L_0x000e:
            if (r1 == 0) goto L_0x0015
            int r2 = r3.getInt(r2)
            goto L_0x001d
        L_0x0015:
            java.lang.String r3 = "CountAllConvert"
            java.lang.String r0 = "convert fail"
            r1 = 0
            com.oplus.aiunit.vision.kg8.o(r3, r0, r1)
        L_0x001d:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gw4.convert(java.lang.Object):java.lang.Object");
    }
}
