package com.oplus.aiunit.vision;

import com.allawn.cryptography.teesdk.type.CryptoEngCmdType;
import com.oplus.aiunit.vision.e4j;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;

/* compiled from: Util.java */
/* loaded from: classes.dex */
public final class j9n {
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:33:0x0090 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:12:0x0041 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:27:0x0078 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:45:0x0000 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.io.DataInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0094 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int a(byte[] r8) {
        /*
            java.lang.String r0 = "byteArrayToInt dataInput close e = "
            java.lang.String r1 = "byteArrayToInt byteInput close e = "
            java.lang.String r2 = "Util"
            java.lang.String r3 = "byteArrayToInt: e = "
            r4 = 0
            java.io.ByteArrayInputStream r5 = new java.io.ByteArrayInputStream     // Catch: Exception -> 0x004f, all -> 0x004c
            r5.<init>(r8)     // Catch: Exception -> 0x004f, all -> 0x004c
            java.io.DataInputStream r8 = new java.io.DataInputStream     // Catch: Exception -> 0x0047, all -> 0x0043
            r8.<init>(r5)     // Catch: Exception -> 0x0047, all -> 0x0043
            int r3 = r8.readInt()     // Catch: Exception -> 0x0041, all -> 0x0090
            r5.close()     // Catch: Exception -> 0x001b
            goto L_0x002b
        L_0x001b:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r1)
            r5.append(r4)
            java.lang.String r1 = r5.toString()
            com.oplus.aiunit.vision.a0c.b(r2, r1)
        L_0x002b:
            r8.close()     // Catch: Exception -> 0x0030
            goto L_0x008f
        L_0x0030:
            r8 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            com.oplus.aiunit.vision.a0c.b(r2, r8)
            goto L_0x008f
        L_0x0041:
            r4 = move-exception
            goto L_0x0053
        L_0x0043:
            r3 = move-exception
            r8 = r4
        L_0x0045:
            r4 = r5
            goto L_0x0092
        L_0x0047:
            r8 = move-exception
            r7 = r4
            r4 = r8
            r8 = r7
            goto L_0x0053
        L_0x004c:
            r3 = move-exception
            r8 = r4
            goto L_0x0092
        L_0x004f:
            r8 = move-exception
            r5 = r4
            r4 = r8
            r8 = r5
        L_0x0053:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: all -> 0x0090
            r6.<init>(r3)     // Catch: all -> 0x0090
            r6.append(r4)     // Catch: all -> 0x0090
            java.lang.String r3 = r6.toString()     // Catch: all -> 0x0090
            com.oplus.aiunit.vision.a0c.b(r2, r3)     // Catch: all -> 0x0090
            if (r5 == 0) goto L_0x0078
            r5.close()     // Catch: Exception -> 0x0068
            goto L_0x0078
        L_0x0068:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r1)
            r4.append(r3)
            java.lang.String r1 = r4.toString()
            com.oplus.aiunit.vision.a0c.b(r2, r1)
        L_0x0078:
            if (r8 == 0) goto L_0x008e
            r8.close()     // Catch: Exception -> 0x007e
            goto L_0x008e
        L_0x007e:
            r8 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            com.oplus.aiunit.vision.a0c.b(r2, r8)
        L_0x008e:
            r3 = -1
        L_0x008f:
            return r3
        L_0x0090:
            r3 = move-exception
            goto L_0x0045
        L_0x0092:
            if (r4 == 0) goto L_0x00a8
            r4.close()     // Catch: Exception -> 0x0098
            goto L_0x00a8
        L_0x0098:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r1)
            r5.append(r4)
            java.lang.String r1 = r5.toString()
            com.oplus.aiunit.vision.a0c.b(r2, r1)
        L_0x00a8:
            if (r8 == 0) goto L_0x00be
            r8.close()     // Catch: Exception -> 0x00ae
            goto L_0x00be
        L_0x00ae:
            r8 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            com.oplus.aiunit.vision.a0c.b(r2, r8)
        L_0x00be:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.j9n.a(byte[]):int");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:26:0x0075 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0045 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.String */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r1v10 */
    public static byte[] b(int i) {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        DataOutputStream dataOutputStream;
        String str;
        DataOutputStream dataOutputStream2;
        byte[] bArr;
        Exception e;
        try {
            str = "intToByteArray dataOut close e = ";
            dataOutputStream = null;
            bArr = null;
            bArr = null;
            bArr = null;
            dataOutputStream = null;
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Exception e2) {
                e = e2;
                byteArrayOutputStream = null;
                dataOutputStream2 = null;
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            dataOutputStream = dataOutputStream2;
        }
        try {
            dataOutputStream2 = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream2.writeInt(i);
                bArr = byteArrayOutputStream.toByteArray();
                try {
                    dataOutputStream2.close();
                } catch (Exception e3) {
                    a0c.b("Util", ((String) str) + e3);
                }
            } catch (Exception e4) {
                e = e4;
                a0c.b("Util", "intToByteArray e = " + e);
                if (dataOutputStream2 != null) {
                    try {
                        dataOutputStream2.close();
                    } catch (Exception e5) {
                        a0c.b("Util", ((String) str) + e5);
                    }
                }
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception e6) {
                        e = e6;
                        str = new StringBuilder("intToByteArray byteOut close e = ");
                        str.append(e);
                        a0c.b("Util", str.toString());
                        return bArr;
                    }
                }
                return bArr;
            }
            try {
                byteArrayOutputStream.close();
            } catch (Exception e7) {
                e = e7;
                str = new StringBuilder("intToByteArray byteOut close e = ");
                str.append(e);
                a0c.b("Util", str.toString());
                return bArr;
            }
        } catch (Exception e8) {
            e = e8;
            dataOutputStream2 = null;
        } catch (Throwable th4) {
            th = th4;
            if (dataOutputStream != null) {
                try {
                    dataOutputStream.close();
                } catch (Exception e9) {
                    a0c.b("Util", str + e9);
                }
            }
            if (byteArrayOutputStream != null) {
                try {
                    byteArrayOutputStream.close();
                } catch (Exception e10) {
                    a0c.b("Util", "intToByteArray byteOut close e = " + e10);
                }
            }
            throw th;
        }
        return bArr;
    }

    public static boolean c(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return true;
        }
        return false;
    }

    public static boolean d(e4j.b bVar, CryptoEngCmdType cryptoEngCmdType) {
        if (bVar == null || cryptoEngCmdType == null) {
            return false;
        }
        CryptoEngCmdType cryptoEngCmdType2 = bVar.f3540a;
        if (cryptoEngCmdType2 == null) {
            a0c.d("Util", "isMethodExecuteSuccess resultMethodType is null");
            return false;
        } else if (cryptoEngCmdType2.getCode() != cryptoEngCmdType.getCode()) {
            a0c.d("Util", "isMethodExecuteSuccess resultMethodType = " + cryptoEngCmdType2 + ", methodType = " + cryptoEngCmdType);
            return false;
        } else if (bVar.b) {
            return true;
        } else {
            a0c.d("Util", "isMethodExecuteSuccess isExeSuccess = false");
            return false;
        }
    }
}
