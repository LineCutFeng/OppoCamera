package com.oplus.aiunit.vision;

import com.allawn.cryptography.teesdk.TAInterfaceException;
import com.allawn.cryptography.teesdk.type.CertType;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import org.json.JSONObject;

/* compiled from: DeviceCertAuth.java */
/* loaded from: classes.dex */
public final class nh5 extends yd1 {

    /* renamed from: a  reason: collision with root package name */
    public oh5 f7598a;

    public static String c(String str) {
        JSONObject jSONObject = new JSONObject(str);
        return eq.a(jSONObject.getString("cipher"), jSONObject.getString("iv"));
    }

    public static String d(long j, String str) {
        StringBuilder sb = new StringBuilder();
        JSONObject jSONObject = new JSONObject(str);
        sb.append(c(jSONObject.getJSONObject("cipherInfo").toString()));
        sb.append(jSONObject.getString("tmpPublicKey"));
        sb.append(j);
        if (!jSONObject.optString("salt").isEmpty()) {
            sb.append(jSONObject.getString("salt"));
        }
        if (!jSONObject.optString("info").isEmpty()) {
            sb.append(jSONObject.getString("info"));
        }
        return sb.toString();
    }

    public static X509Certificate e() {
        try {
            ArrayList b = b05.b(CertType.DEVICE_EE_CERT_LABEL);
            if (b.size() == 1) {
                return (X509Certificate) b.get(0);
            }
            return null;
        } catch (TAInterfaceException unused) {
            throw new TAInterfaceException("The current phone version does not support 'get device certificate' function.");
        }
    }

    public static String f(long j, String str) {
        StringBuilder sb = new StringBuilder();
        JSONObject jSONObject = new JSONObject(str);
        sb.append(c(jSONObject.getJSONObject("cipherInfo").toString()));
        sb.append(jSONObject.getString("protectedKey"));
        sb.append(j);
        return sb.toString();
    }

    @Override // com.oplus.aiunit.vision.yd1
    public final void a(w3a w3a) {
        if (w3a instanceof oh5) {
            this.f7598a = (oh5) w3a;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0097 A[Catch: InvalidArgumentException | TAInterfaceException | IOException | InvalidKeyException | CertificateException | JSONException -> 0x012f, TryCatch #1 {InvalidArgumentException | TAInterfaceException | IOException | InvalidKeyException | CertificateException | JSONException -> 0x012f, blocks: (B:3:0x0004, B:5:0x0009, B:6:0x0010, B:8:0x0016, B:10:0x0024, B:12:0x0028, B:14:0x002e, B:19:0x0043, B:22:0x004c, B:28:0x005b, B:29:0x007a, B:30:0x0096, B:31:0x0097, B:32:0x00b5, B:33:0x00d3, B:34:0x00da, B:35:0x00db, B:36:0x00e2, B:37:0x00e3, B:38:0x00f8, B:38:0x00f8, B:38:0x00f8, B:38:0x00f8, B:38:0x00f8, B:39:0x0100, B:39:0x0100, B:39:0x0100, B:39:0x0100, B:39:0x0100, B:39:0x0100, B:41:0x011f, B:41:0x011f, B:41:0x011f, B:41:0x011f, B:41:0x011f, B:41:0x011f, B:42:0x0126, B:42:0x0126, B:42:0x0126, B:42:0x0126, B:42:0x0126, B:42:0x0126, B:43:0x0127, B:43:0x0127, B:43:0x0127, B:43:0x0127, B:43:0x0127, B:43:0x0127, B:44:0x012e, B:44:0x012e, B:44:0x012e, B:44:0x012e, B:44:0x012e, B:44:0x012e), top: B:50:0x0004 }] */
    @Override // com.oplus.aiunit.vision.yd1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String b(java.lang.String r11) {
        /*
        // Method dump skipped, instructions count: 310
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nh5.b(java.lang.String):java.lang.String");
    }
}
