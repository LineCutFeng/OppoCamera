package com.oplus.aiunit.vision;

import android.content.Context;
import com.allawn.cryptography.entity.CertParameters;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.nio.charset.StandardCharsets;
import java.security.cert.X509Certificate;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* compiled from: CertUpgradeManager.java */
/* loaded from: classes.dex */
public final class l93 {

    /* renamed from: a  reason: collision with root package name */
    public final m6n f6665a;
    public String b;
    public final Context c;

    public l93(Context context) {
        m6n m6n = new m6n();
        this.c = context;
        this.f6665a = m6n;
    }

    public final int a(Response response, n6n n6n) {
        int code = response.code();
        a0c.a("CertUpgradeManager", "parseResponse postServer server response code " + code);
        if (code == 200) {
            ResponseBody body = response.body();
            if (body == null) {
                a0c.b("CertUpgradeManager", "parseResponse returns null on responses");
                return -1;
            }
            JSONObject jSONObject = new JSONObject(body.string());
            int i = jSONObject.getInt("code");
            if (i == 200) {
                a0c.a("CertUpgradeManager", "parseResponse ok.");
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                String optString = jSONObject2.optString("cert4Sign");
                String optString2 = jSONObject2.optString("cert4Encrypt");
                long optLong = jSONObject2.optLong("version");
                if (optString.isEmpty() || optString2.isEmpty()) {
                    return -1;
                }
                X509Certificate d = m93.d(optString.getBytes(StandardCharsets.UTF_8));
                X509Certificate d2 = m93.d(optString2.getBytes(StandardCharsets.UTF_8));
                CertParameters.a aVar = new CertParameters.a();
                Context context = this.c;
                aVar.f474a = context;
                aVar.b(d);
                CertParameters a2 = aVar.a();
                CertParameters.a aVar2 = new CertParameters.a();
                aVar2.f474a = context;
                aVar2.b(d2);
                CertParameters a3 = aVar2.a();
                boolean a4 = m93.a(a2);
                m6n m6n = this.f6665a;
                if (!a4 || !m93.a(a3)) {
                    a0c.a("CertUpgradeManager", "extractCertificate request " + m6n.f7065a + " certificate online succeed and certificate verification failed.");
                    return -1;
                }
                a0c.a("CertUpgradeManager", "extractCertificate request " + m6n.f7065a + " certificate online succeed and certificate verification passed.");
                String str = m6n.f7065a;
                synchronized (n6n.f7466a) {
                    n6n.b = str;
                    n6n.c = d;
                    n6n.d = d2;
                    n6n.e = optLong;
                }
                return 200;
            } else if (i == 304 || i == 3001403) {
                a0c.a("CertUpgradeManager", "parseResponse not modified.");
                return i;
            } else {
                StringBuilder a5 = be8.a("parseResponse error, code = ", i, ", message = ");
                a5.append(jSONObject.optString("message"));
                a5.append(", traceId = ");
                a5.append(jSONObject.optString("traceId"));
                a0c.b("CertUpgradeManager", a5.toString());
            }
        } else {
            StringBuilder a6 = be8.a("parseResponse request error, status: ", code, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            a6.append(response.message());
            a0c.b("CertUpgradeManager", a6.toString());
        }
        return -1;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:33:0x005d */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:34:0x005e */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.oplus.aiunit.vision.l93] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [okhttp3.Response] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [okhttp3.Response] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x008f, code lost:
        if (r5 == null) goto L_0x0094;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int b(com.oplus.aiunit.vision.n6n r8) {
        /*
            r7 = this;
            java.lang.String r0 = r7.b
            if (r0 == 0) goto L_0x00ac
            com.oplus.aiunit.vision.m6n r1 = r7.f6665a
            java.lang.String r2 = r1.f7065a
            if (r2 == 0) goto L_0x00a4
            java.lang.String r2 = "/crypto/cert/upgrade"
            java.lang.String r0 = com.oplus.aiunit.vision.p1a.b(r0, r2)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r3 = r1.f7065a
            java.lang.String r4 = "biz"
            r2.put(r4, r3)
            long r3 = r1.b
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            long r3 = r3.longValue()
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x0038
            long r3 = r1.b
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.String r4 = "version"
            r2.put(r4, r3)
        L_0x0038:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "upgradeCert start to request "
            r3.<init>(r4)
            java.lang.String r1 = r1.f7065a
            r3.append(r1)
            java.lang.String r1 = " certificate online."
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            java.lang.String r3 = "CertUpgradeManager"
            com.oplus.aiunit.vision.a0c.a(r3, r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "post execute fail: "
            java.lang.String r4 = "post parseResponse error. "
            if (r0 == 0) goto L_0x009c
            r5 = 0
            okhttp3.Response r5 = com.oplus.aiunit.vision.p1a.a(r0, r1)     // Catch: InvalidArgumentException | JSONException | CertificateException | EncryptException -> 0x007f, IOException -> 0x006c, all -> 0x006a
            int r7 = r7.a(r5, r8)     // Catch: InvalidArgumentException | JSONException | CertificateException | EncryptException -> 0x007f, IOException -> 0x006c, all -> 0x006a
            r5.close()
            goto L_0x0095
        L_0x006a:
            r7 = move-exception
            goto L_0x0096
        L_0x006c:
            r7 = move-exception
            java.lang.Class r7 = r7.getClass()     // Catch: all -> 0x006a
            java.lang.String r7 = r7.getName()     // Catch: all -> 0x006a
            java.lang.String r7 = r2.concat(r7)     // Catch: all -> 0x006a
            com.oplus.aiunit.vision.a0c.b(r3, r7)     // Catch: all -> 0x006a
            if (r5 == 0) goto L_0x0094
            goto L_0x0091
        L_0x007f:
            r7 = move-exception
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: all -> 0x006a
            r8.<init>(r4)     // Catch: all -> 0x006a
            r8.append(r7)     // Catch: all -> 0x006a
            java.lang.String r7 = r8.toString()     // Catch: all -> 0x006a
            com.oplus.aiunit.vision.a0c.b(r3, r7)     // Catch: all -> 0x006a
            if (r5 == 0) goto L_0x0094
        L_0x0091:
            r5.close()
        L_0x0094:
            r7 = -1
        L_0x0095:
            return r7
        L_0x0096:
            if (r5 == 0) goto L_0x009b
            r5.close()
        L_0x009b:
            throw r7
        L_0x009c:
            com.allawn.cryptography.exception.InvalidArgumentException r7 = new com.allawn.cryptography.exception.InvalidArgumentException
            java.lang.String r8 = "Missing available url"
            r7.<init>(r8)
            throw r7
        L_0x00a4:
            com.allawn.cryptography.exception.InvalidArgumentException r7 = new com.allawn.cryptography.exception.InvalidArgumentException
            java.lang.String r8 = "Biz name cannot be empty"
            r7.<init>(r8)
            throw r7
        L_0x00ac:
            com.allawn.cryptography.exception.InvalidArgumentException r7 = new com.allawn.cryptography.exception.InvalidArgumentException
            java.lang.String r8 = "Hostname cannot be empty"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.l93.b(com.oplus.aiunit.vision.n6n):int");
    }
}
