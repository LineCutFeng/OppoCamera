package com.oplus.aiunit.vision;

import java.io.BufferedInputStream;

/* compiled from: CommandUtil.java */
/* loaded from: classes11.dex */
public final class vl4 {
    /* JADX WARNING: Removed duplicated region for block: B:32:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0085 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(java.lang.String r5) {
        /*
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: Exception -> 0x0080, all -> 0x005b
            java.lang.String r2 = "sh"
            java.lang.Process r1 = r1.exec(r2)     // Catch: Exception -> 0x0080, all -> 0x005b
            java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream     // Catch: Exception -> 0x0081, all -> 0x0059
            java.io.OutputStream r3 = r1.getOutputStream()     // Catch: Exception -> 0x0081, all -> 0x0059
            r2.<init>(r3)     // Catch: Exception -> 0x0081, all -> 0x0059
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: Exception -> 0x0057, all -> 0x0055
            java.io.InputStream r4 = r1.getInputStream()     // Catch: Exception -> 0x0057, all -> 0x0055
            r3.<init>(r4)     // Catch: Exception -> 0x0057, all -> 0x0055
            byte[] r5 = r5.getBytes()     // Catch: Exception -> 0x0083, all -> 0x0052
            r2.write(r5)     // Catch: Exception -> 0x0083, all -> 0x0052
            r5 = 10
            r2.write(r5)     // Catch: Exception -> 0x0083, all -> 0x0052
            r2.flush()     // Catch: Exception -> 0x0083, all -> 0x0052
            r2.close()     // Catch: Exception -> 0x0083, all -> 0x0052
            r1.waitFor()     // Catch: Exception -> 0x0083, all -> 0x0052
            java.lang.String r5 = b(r3)     // Catch: Exception -> 0x0083, all -> 0x0052
            r2.close()     // Catch: IOException -> 0x003a
            goto L_0x0042
        L_0x003a:
            r0 = move-exception
            java.lang.String r0 = r0.toString()
            com.oplus.aiunit.vision.pu8.c(r0)
        L_0x0042:
            r3.close()     // Catch: IOException -> 0x0046
            goto L_0x004e
        L_0x0046:
            r0 = move-exception
            java.lang.String r0 = r0.toString()
            com.oplus.aiunit.vision.pu8.c(r0)
        L_0x004e:
            r1.destroy()
            return r5
        L_0x0052:
            r5 = move-exception
            r0 = r3
            goto L_0x005e
        L_0x0055:
            r5 = move-exception
            goto L_0x005e
        L_0x0057:
            r3 = r0
            goto L_0x0083
        L_0x0059:
            r5 = move-exception
            goto L_0x005d
        L_0x005b:
            r5 = move-exception
            r1 = r0
        L_0x005d:
            r2 = r0
        L_0x005e:
            if (r2 == 0) goto L_0x006c
            r2.close()     // Catch: IOException -> 0x0064
            goto L_0x006c
        L_0x0064:
            r2 = move-exception
            java.lang.String r2 = r2.toString()
            com.oplus.aiunit.vision.pu8.c(r2)
        L_0x006c:
            if (r0 == 0) goto L_0x007a
            r0.close()     // Catch: IOException -> 0x0072
            goto L_0x007a
        L_0x0072:
            r0 = move-exception
            java.lang.String r0 = r0.toString()
            com.oplus.aiunit.vision.pu8.c(r0)
        L_0x007a:
            if (r1 == 0) goto L_0x007f
            r1.destroy()
        L_0x007f:
            throw r5
        L_0x0080:
            r1 = r0
        L_0x0081:
            r2 = r0
            r3 = r2
        L_0x0083:
            if (r2 == 0) goto L_0x0091
            r2.close()     // Catch: IOException -> 0x0089
            goto L_0x0091
        L_0x0089:
            r5 = move-exception
            java.lang.String r5 = r5.toString()
            com.oplus.aiunit.vision.pu8.c(r5)
        L_0x0091:
            if (r3 == 0) goto L_0x009f
            r3.close()     // Catch: IOException -> 0x0097
            goto L_0x009f
        L_0x0097:
            r5 = move-exception
            java.lang.String r5 = r5.toString()
            com.oplus.aiunit.vision.pu8.c(r5)
        L_0x009f:
            if (r1 == 0) goto L_0x00a4
            r1.destroy()
        L_0x00a4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vl4.a(java.lang.String):java.lang.String");
    }

    public static String b(BufferedInputStream bufferedInputStream) {
        int read;
        byte[] bArr = new byte[512];
        StringBuilder sb = new StringBuilder();
        do {
            try {
                read = bufferedInputStream.read(bArr);
                if (read > 0) {
                    sb.append(new String(bArr, 0, read));
                    continue;
                }
            } catch (Exception e) {
                pu8.c(e.toString());
            }
        } while (read >= 512);
        return sb.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0058 A[Catch: Exception -> 0x0071, TRY_LEAVE, TryCatch #0 {Exception -> 0x0071, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x0010, B:12:0x0021, B:13:0x0025, B:15:0x0037, B:19:0x003f, B:21:0x0045, B:24:0x0050, B:28:0x0058), top: B:33:0x0001 }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String c() {
        /*
            r0 = 0
            java.lang.String r1 = "cat /proc/self/cgroup"
            java.lang.String r1 = a(r1)     // Catch: Exception -> 0x0071
            if (r1 == 0) goto L_0x0070
            int r2 = r1.length()     // Catch: Exception -> 0x0071
            if (r2 != 0) goto L_0x0010
            goto L_0x0070
        L_0x0010:
            java.lang.String r2 = "uid"
            int r2 = r1.lastIndexOf(r2)     // Catch: Exception -> 0x0071
            java.lang.String r3 = "/pid"
            int r3 = r1.lastIndexOf(r3)     // Catch: Exception -> 0x0071
            if (r2 >= 0) goto L_0x001f
            return r0
        L_0x001f:
            if (r3 > 0) goto L_0x0025
            int r3 = r1.length()     // Catch: Exception -> 0x0071
        L_0x0025:
            int r2 = r2 + 4
            java.lang.String r1 = r1.substring(r2, r3)     // Catch: Exception -> 0x0071
            java.lang.String r2 = "\n"
            java.lang.String r3 = ""
            java.lang.String r1 = r1.replaceAll(r2, r3)     // Catch: Exception -> 0x0071
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x0055
            int r4 = r1.length()     // Catch: Exception -> 0x0071
            if (r4 != 0) goto L_0x003e
            goto L_0x0055
        L_0x003e:
            r4 = r3
        L_0x003f:
            int r5 = r1.length()     // Catch: Exception -> 0x0071
            if (r4 >= r5) goto L_0x0053
            char r5 = r1.charAt(r4)     // Catch: Exception -> 0x0071
            boolean r5 = java.lang.Character.isDigit(r5)     // Catch: Exception -> 0x0071
            if (r5 != 0) goto L_0x0050
            goto L_0x0055
        L_0x0050:
            int r4 = r4 + 1
            goto L_0x003f
        L_0x0053:
            r4 = r2
            goto L_0x0056
        L_0x0055:
            r4 = r3
        L_0x0056:
            if (r4 == 0) goto L_0x0070
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: Exception -> 0x0071
            int r1 = r1.intValue()     // Catch: Exception -> 0x0071
            java.lang.String r4 = "u0_a%d"
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: Exception -> 0x0071
            int r1 = r1 + -10000
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: Exception -> 0x0071
            r2[r3] = r1     // Catch: Exception -> 0x0071
            java.lang.String r0 = java.lang.String.format(r4, r2)     // Catch: Exception -> 0x0071
        L_0x0070:
            return r0
        L_0x0071:
            r1 = move-exception
            java.lang.String r1 = r1.toString()
            com.oplus.aiunit.vision.pu8.c(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vl4.c():java.lang.String");
    }
}
