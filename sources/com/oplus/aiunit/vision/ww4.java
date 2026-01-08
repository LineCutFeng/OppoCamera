package com.oplus.aiunit.vision;

import android.util.Pair;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

/* compiled from: CpuIDUtil.java */
/* loaded from: classes11.dex */
public final class ww4 {
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:37:0x0012 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:38:0x0012 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object, java.lang.String] */
    public static HashMap a(FileInputStream fileInputStream, qle qle) {
        Throwable th;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        HashMap hashMap;
        Exception e;
        try {
            try {
                hashMap = new HashMap();
                BufferedReader bufferedReader3 = 0;
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, StandardCharsets.UTF_8));
                    while (true) {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            }
                            Pair a2 = qle.a(readLine);
                            if (a2 != null) {
                                bufferedReader3 = (String) a2.first;
                                hashMap.put(bufferedReader3, (String) a2.second);
                            }
                        } catch (Exception e2) {
                            e = e2;
                            bufferedReader3 = bufferedReader;
                            pu8.c(e.toString());
                            bufferedReader2 = bufferedReader3;
                            if (bufferedReader3 != null) {
                                bufferedReader3.close();
                                bufferedReader2 = bufferedReader3;
                            }
                            return hashMap;
                        } catch (Throwable th2) {
                            th = th2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception e3) {
                                    pu8.c(e3.toString());
                                }
                            }
                            throw th;
                        }
                    }
                    bufferedReader.close();
                    bufferedReader2 = bufferedReader3;
                } catch (Exception e4) {
                    e = e4;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = bufferedReader2;
            }
        } catch (Exception e5) {
            pu8.c(e5.toString());
            bufferedReader2 = bufferedReader2;
        }
        return hashMap;
    }
}
