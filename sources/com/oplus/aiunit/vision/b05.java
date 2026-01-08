package com.oplus.aiunit.vision;

import android.util.Base64;
import com.allawn.cryptography.teesdk.TAInterfaceException;
import com.allawn.cryptography.teesdk.type.CeMemType;
import com.allawn.cryptography.teesdk.type.CertType;
import com.allawn.cryptography.teesdk.type.CryptoEngCmdType;
import com.allawn.cryptography.teesdk.type.HmacAlg;
import com.allawn.cryptography.teesdk.type.PrivKeyLabelType;
import com.allawn.cryptography.teesdk.type.SignAlgType;
import com.oplus.aiunit.vision.e4j;
import com.oplus.os.OplusBuild;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: CryptoEngCmd.java */
/* loaded from: classes.dex */
public final class b05 {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f2167a = true;

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00ac  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean a(java.security.cert.X509Certificate r8) {
        /*
            com.allawn.cryptography.teesdk.type.CryptoEngCmdType r0 = com.allawn.cryptography.teesdk.type.CryptoEngCmdType.CE_CMD_RUN_PKI_CERT_VERIFY
            com.allawn.cryptography.teesdk.type.CeMemType r1 = com.allawn.cryptography.teesdk.type.CeMemType.PKI_CAL_TYPE_T
            byte[] r8 = r8.getEncoded()
            byte[] r8 = com.oplus.aiunit.vision.e0d.d(r1, r8)
            boolean r1 = com.oplus.aiunit.vision.j9n.c(r8)
            r2 = 0
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L_0x0017
            r1 = r3
            goto L_0x0020
        L_0x0017:
            java.lang.String r8 = "MethodBuffer"
            java.lang.String r1 = "appendBytes bytes is empty"
            com.oplus.aiunit.vision.a0c.d(r8, r1)
            r8 = r2
            r1 = r4
        L_0x0020:
            if (r0 == 0) goto L_0x0040
            int r2 = r0.getCode()
            byte[] r2 = com.oplus.aiunit.vision.j9n.b(r2)
            r5 = 10000(0x2710, float:1.4013E-41)
            byte[] r5 = com.oplus.aiunit.vision.j9n.b(r5)
            byte[] r2 = com.oplus.aiunit.vision.e0d.c(r2, r5)
            byte[] r1 = com.oplus.aiunit.vision.j9n.b(r1)
            byte[] r1 = com.oplus.aiunit.vision.e0d.c(r2, r1)
            byte[] r2 = com.oplus.aiunit.vision.e0d.c(r1, r8)
        L_0x0040:
            byte[] r8 = e(r2)
            boolean r1 = com.oplus.aiunit.vision.j9n.c(r8)
            java.lang.String r5 = "Util"
            if (r1 == 0) goto L_0x0052
            java.lang.String r1 = "parse buffer is empty"
            com.oplus.aiunit.vision.a0c.a(r5, r1)
            goto L_0x005e
        L_0x0052:
            boolean r1 = java.util.Arrays.equals(r2, r8)
            if (r1 == 0) goto L_0x0060
            java.lang.String r1 = "ta unsupported"
            com.oplus.aiunit.vision.a0c.a(r5, r1)
        L_0x005e:
            r1 = r3
            goto L_0x0061
        L_0x0060:
            r1 = r4
        L_0x0061:
            java.lang.String r2 = "pkiCertVerify"
            if (r1 != 0) goto L_0x00ac
            com.oplus.aiunit.vision.e4j$b r8 = com.oplus.aiunit.vision.e4j.a(r8)
            if (r8 != 0) goto L_0x006c
            goto L_0x009c
        L_0x006c:
            if (r0 != 0) goto L_0x006f
            goto L_0x009c
        L_0x006f:
            com.allawn.cryptography.teesdk.type.CryptoEngCmdType r1 = r8.f3540a
            if (r1 != 0) goto L_0x0079
            java.lang.String r0 = "isMethodExecuteSuccess resultMethodType is null"
            com.oplus.aiunit.vision.a0c.d(r5, r0)
            goto L_0x009c
        L_0x0079:
            int r6 = r1.getCode()
            int r7 = r0.getCode()
            if (r6 == r7) goto L_0x009d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "isMethodExecuteSuccess resultMethodType = "
            r3.<init>(r6)
            r3.append(r1)
            java.lang.String r1 = ", methodType = "
            r3.append(r1)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            com.oplus.aiunit.vision.a0c.d(r5, r0)
        L_0x009c:
            r3 = r4
        L_0x009d:
            if (r3 == 0) goto L_0x00a2
            boolean r8 = r8.b
            return r8
        L_0x00a2:
            com.allawn.cryptography.teesdk.TAInterfaceException r8 = new com.allawn.cryptography.teesdk.TAInterfaceException
            java.lang.String r0 = f(r2)
            r8.<init>(r0)
            throw r8
        L_0x00ac:
            com.allawn.cryptography.teesdk.TAInterfaceException r8 = new com.allawn.cryptography.teesdk.TAInterfaceException
            java.lang.String r0 = f(r2)
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.b05.a(java.security.cert.X509Certificate):boolean");
    }

    public static ArrayList b(CertType certType) {
        int i;
        byte[] bArr;
        e4j.a aVar;
        CryptoEngCmdType cryptoEngCmdType = CryptoEngCmdType.CE_CMD_RUN_PKI_EXPORT_CERT;
        byte[] d = e0d.d(CeMemType.PKI_CERT_TYPE_T, j9n.b(certType.getCode()));
        if (!j9n.c(d)) {
            i = 1;
        } else {
            a0c.d("MethodBuffer", "appendBytes bytes is empty");
            d = null;
            i = 0;
        }
        if (cryptoEngCmdType != null) {
            bArr = e0d.c(e0d.c(e0d.c(j9n.b(cryptoEngCmdType.getCode()), j9n.b(10000)), j9n.b(i)), d);
        } else {
            bArr = null;
        }
        e4j.b a2 = e4j.a(e(bArr));
        if (j9n.d(a2, cryptoEngCmdType)) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (certType == CertType.ROOT_CA_CERT_LABEL) {
                arrayList2.add(CeMemType.PKI_ROOT_CA_CERT_TYPE_T);
            } else if (certType == CertType.SERVICE_CA_CERT_LABEL) {
                arrayList2.add(CeMemType.PKI_SERVICE_CA_CERT_TYPE_T);
            } else if (certType == CertType.DEVICE_CA_CERT_LABEL) {
                arrayList2.add(CeMemType.PKI_DEVICE_CA_CERT_TYPE_T);
            } else if (certType == CertType.DEVICE_EE_CERT_LABEL) {
                arrayList2.add(CeMemType.PKI_DEVICE_EE_CERT_TYPE_T);
            } else if (certType == CertType.ALL_CA_CERT_LABEL) {
                arrayList2.add(0, CeMemType.PKI_ROOT_CA_CERT_TYPE_T);
                arrayList2.add(1, CeMemType.PKI_DEVICE_CA_CERT_TYPE_T);
                arrayList2.add(2, CeMemType.PKI_SERVICE_CA_CERT_TYPE_T);
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                CeMemType ceMemType = (CeMemType) it.next();
                if (ceMemType != null) {
                    aVar = a2.c.get(ceMemType);
                } else {
                    a2.getClass();
                    aVar = null;
                }
                if (aVar != null) {
                    byte[] bArr2 = aVar.b;
                    if (!j9n.c(bArr2)) {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr2);
                        byteArrayInputStream.close();
                        arrayList.add((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(byteArrayInputStream));
                    }
                }
            }
            return arrayList;
        }
        throw new TAInterfaceException(f("pkiExportCert"));
    }

    public static String c(String str, byte[] bArr, byte[] bArr2, int i, HmacAlg hmacAlg) {
        e4j.a aVar;
        int code = hmacAlg.getCode();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("only_key_label", "0");
        jSONObject.put("key_label", str);
        jSONObject.put("info", Base64.encodeToString(bArr2, 2));
        jSONObject.put("salt", Base64.encodeToString(bArr, 2));
        jSONObject.put("okm_len", String.valueOf(i));
        jSONObject.put("hash", String.valueOf(code));
        String jSONObject2 = jSONObject.toString();
        CryptoEngCmdType cryptoEngCmdType = CryptoEngCmdType.CE_CMD_RUN_PKI_HKDF;
        e0d e0d = new e0d(cryptoEngCmdType);
        e0d.a(CeMemType.PKI_CAL_TYPE_T, jSONObject2);
        e4j.b a2 = e4j.a(e(e0d.b()));
        if (j9n.d(a2, cryptoEngCmdType)) {
            CeMemType ceMemType = CeMemType.PKI_RSP_TYPE_T;
            if (ceMemType != null) {
                aVar = a2.c.get(ceMemType);
            } else {
                a2.getClass();
                aVar = null;
            }
            if (aVar != null) {
                byte[] bArr3 = aVar.b;
                if (!j9n.c(bArr3)) {
                    return new String(bArr3, StandardCharsets.UTF_8);
                }
            }
        }
        throw new TAInterfaceException(f("pkiHkdf"));
    }

    public static String d(String str, PrivKeyLabelType privKeyLabelType, SignAlgType signAlgType) {
        e4j.a aVar;
        int code = privKeyLabelType.getCode();
        int code2 = signAlgType.getCode();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", str);
        jSONObject.put("key_label", String.valueOf(code));
        jSONObject.put("sign_alg", String.valueOf(code2));
        String jSONObject2 = jSONObject.toString();
        CryptoEngCmdType cryptoEngCmdType = CryptoEngCmdType.CE_CMD_RUN_PKI_SIGN;
        e0d e0d = new e0d(cryptoEngCmdType);
        e0d.a(CeMemType.PKI_CAL_TYPE_T, jSONObject2);
        e4j.b a2 = e4j.a(e(e0d.b()));
        if (j9n.d(a2, cryptoEngCmdType)) {
            CeMemType ceMemType = CeMemType.PKI_RSP_TYPE_T;
            if (ceMemType != null) {
                aVar = a2.c.get(ceMemType);
            } else {
                a2.getClass();
                aVar = null;
            }
            if (aVar != null) {
                byte[] bArr = aVar.b;
                if (!j9n.c(bArr)) {
                    return new String(bArr, StandardCharsets.UTF_8);
                }
            }
        }
        throw new TAInterfaceException(f("pkiSign"));
    }

    public static byte[] e(byte[] bArr) {
        byte[] a2;
        if (bArr == null) {
            return null;
        }
        sol.b().getClass();
        byte[] d = sol.d(bArr);
        if (d != null || !f2167a) {
            return d;
        }
        try {
            if (OplusBuild.getOplusOSVERSION() >= 22) {
                a2 = jxc.h(bArr);
            } else if (OplusBuild.getOplusOSVERSION() >= 19) {
                a2 = h05.a(bArr);
            } else {
                a0c.a("CryptoEngCmd", "The api only supports os version 11.0 and above");
                return d;
            }
            return a2;
        } catch (Exception e) {
            a0c.b("CryptoEngCmd", "processCmdV2 error. " + e);
            f2167a = false;
            return d;
        } catch (NoClassDefFoundError unused) {
            a0c.a("CryptoEngCmd", "processCmdV2 error, NoClassDefFound.");
            f2167a = false;
            return d;
        }
    }

    public static String f(String str) {
        return if3.a("Failed to call the ", str, " function of the ta program and returned an abnormal result.");
    }
}
