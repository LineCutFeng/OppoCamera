package com.oplus.aiunit.vision;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public final class weo {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicInteger f11670a = new AtomicInteger(0);

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.io.File a(java.lang.String r4, boolean r5) {
        /*
            java.lang.String r0 = "\\\\"
            java.lang.String r1 = "/"
            java.lang.String r4 = r4.replaceAll(r0, r1)
            int r0 = r4.lastIndexOf(r1)
            r1 = -1
            r2 = 0
            r3 = 1
            if (r0 <= r1) goto L_0x0045
            r1 = 0
            java.lang.String r0 = r4.substring(r1, r0)
            java.io.File r1 = new java.io.File
            r1.<init>(r0)
            boolean r0 = r1.exists()
            if (r0 != 0) goto L_0x0025
            boolean r3 = r1.mkdirs()
        L_0x0025:
            if (r3 == 0) goto L_0x0045
            java.io.File r0 = new java.io.File
            r0.<init>(r4)
            boolean r4 = r0.exists()
            if (r4 != 0) goto L_0x0038
            boolean r4 = r0.createNewFile()     // Catch: IOException -> 0x0046
        L_0x0036:
            r3 = r4
            goto L_0x0046
        L_0x0038:
            if (r5 == 0) goto L_0x0046
            boolean r3 = r0.delete()
            if (r3 == 0) goto L_0x0046
            boolean r4 = r0.createNewFile()     // Catch: IOException -> 0x0046
            goto L_0x0036
        L_0x0045:
            r0 = r2
        L_0x0046:
            if (r3 == 0) goto L_0x0049
            r2 = r0
        L_0x0049:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.weo.a(java.lang.String, boolean):java.io.File");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(13:166|31|(2:33|(10:35|37|(1:(4:39|(3:160|40|(2:42|(1:44)(2:173|47))(2:172|48))|180|46))(1:51)|(3:55|(1:57)|(1:(2:59|(3:63|(3:175|65|179)(1:178)|177)(2:174|176)))(0))(0)|66|(2:144|68)|(2:152|70)|150|71|72))|36|37|(0)(0)|(4:53|55|(0)|(0)(0))(0)|66|(0)|(0)|150|71|72) */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x01ee, code lost:
        if (r8 != null) goto L_0x01f0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x01f0, code lost:
        r8.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x01d5, code lost:
        if (r8 != null) goto L_0x01f0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x01b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x01af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x01a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x01eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x01c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x0185 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x01bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x01d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x018c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x01cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x01e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x01dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00eb A[LOOP:1: B:39:0x00eb->B:46:0x011b, LOOP_LABEL: LOOP:1: B:39:0x00eb->B:46:0x011b, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0141 A[Catch: FileNotFoundException -> 0x01db, IOException -> 0x01c2, all -> 0x0123, TryCatch #23 {FileNotFoundException -> 0x01db, IOException -> 0x01c2, all -> 0x0123, blocks: (B:40:0x00ec, B:42:0x00f2, B:44:0x00fa, B:46:0x011b, B:53:0x012a, B:55:0x0130, B:57:0x0141, B:59:0x014d, B:61:0x0153, B:63:0x015b, B:65:0x017b, B:66:0x0180), top: B:160:0x00ec }] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x014d A[Catch: FileNotFoundException -> 0x01db, IOException -> 0x01c2, all -> 0x0123, LOOP:2: B:59:0x014d->B:177:0x014d, LOOP_START, PHI: r13 
      PHI: (r13v1 int) = (r13v0 int), (r13v3 int) binds: [B:58:0x014b, B:177:0x014d] A[DONT_GENERATE, DONT_INLINE], TryCatch #23 {FileNotFoundException -> 0x01db, IOException -> 0x01c2, all -> 0x0123, blocks: (B:40:0x00ec, B:42:0x00f2, B:44:0x00fa, B:46:0x011b, B:53:0x012a, B:55:0x0130, B:57:0x0141, B:59:0x014d, B:61:0x0153, B:63:0x015b, B:65:0x017b, B:66:0x0180), top: B:160:0x00ec }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String b(long r17, java.lang.String r19) {
        /*
        // Method dump skipped, instructions count: 528
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.weo.b(long, java.lang.String):java.lang.String");
    }

    public static void c(String str, String str2, String str3) {
        Throwable th;
        File a2 = a(str2 + "fblog" + str3 + ".txt", false);
        if (a2 != null) {
            try {
                FileWriter fileWriter = null;
                try {
                    FileWriter fileWriter2 = new FileWriter(a2, true);
                    try {
                        fileWriter2.write(str);
                        fileWriter2.flush();
                        fileWriter2.close();
                    } catch (IOException unused) {
                        fileWriter = fileWriter2;
                        if (fileWriter != null) {
                            fileWriter.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileWriter = fileWriter2;
                        if (fileWriter != null) {
                            try {
                                fileWriter.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused3) {
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (IOException unused4) {
            }
        }
    }
}
