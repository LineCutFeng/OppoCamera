package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.gallery.business_lib.model.data.config.IniEditor;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* compiled from: AssetHelper.java */
/* loaded from: classes8.dex */
public final class k71 {
    public static k71 b;

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f6182a = new byte[1024];

    public static void a(tt7 tt7) {
        if (tt7.e()) {
            if (!tt7.q()) {
                tt7[] u = tt7.u();
                if (u != null) {
                    for (tt7 tt72 : u) {
                        if (!tt72.p()) {
                            if (!tt72.d()) {
                                kg8.e("AssetHelper", "clearFiles, delfile delete failed.", null);
                            }
                        } else if (tt72.p()) {
                            a(new tt7(tt72.o()));
                        }
                    }
                }
            } else if (!tt7.d()) {
                kg8.e("AssetHelper", "clearFiles, file delete failed.", null);
            }
        }
    }

    public static HashSet<String> c(Context context, String str) {
        HashSet<String> hashSet = new HashSet<>();
        try {
            InputStream open = context.getAssets().open(str);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(open));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                hashSet.add(readLine);
            }
            bufferedReader.close();
            if (open != null) {
                open.close();
            }
        } catch (IOException e) {
            kg8.m("AssetHelper", 3, null, new dxe(e, 1));
        }
        return hashSet;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:12:0x0027 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String d(android.content.Context r3, java.lang.String r4) {
        /*
            r0 = 0
            android.content.res.AssetManager r3 = r3.getAssets()     // Catch: IOException -> 0x0029, all -> 0x0027
            java.io.InputStream r3 = r3.open(r4)     // Catch: IOException -> 0x0029, all -> 0x0027
            int r4 = r3.available()     // Catch: IOException -> 0x0025, all -> 0x0022
            byte[] r4 = new byte[r4]     // Catch: IOException -> 0x0025, all -> 0x0022
            int r1 = r3.read(r4)     // Catch: IOException -> 0x0025, all -> 0x0022
            r2 = -1
            if (r1 == r2) goto L_0x0033
            java.lang.String r1 = new java.lang.String     // Catch: IOException -> 0x0025, all -> 0x0022
            java.lang.String r2 = "utf-8"
            r1.<init>(r4, r2)     // Catch: IOException -> 0x0025, all -> 0x0022
            com.oplus.aiunit.vision.yfa.a(r3)
            return r1
        L_0x0022:
            r4 = move-exception
            r0 = r3
            goto L_0x0037
        L_0x0025:
            r4 = move-exception
            goto L_0x002c
        L_0x0027:
            r3 = move-exception
            goto L_0x0038
        L_0x0029:
            r3 = move-exception
            r4 = r3
            r3 = r0
        L_0x002c:
            java.lang.String r1 = "AssetHelper"
            java.lang.String r2 = "getAssetData"
            com.oplus.aiunit.vision.kg8.o(r1, r2, r4)     // Catch: all -> 0x0022
        L_0x0033:
            com.oplus.aiunit.vision.yfa.a(r3)
            return r0
        L_0x0037:
            r3 = r4
        L_0x0038:
            com.oplus.aiunit.vision.yfa.a(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k71.d(android.content.Context, java.lang.String):java.lang.String");
    }

    public static int e(Context context, String str) {
        IniEditor g = g(context.getAssets());
        if (g == null) {
            return 0;
        }
        String a2 = g.a("Version", str);
        try {
            if (!TextUtils.isEmpty(a2)) {
                return Integer.parseInt(a2);
            }
            return 0;
        } catch (NumberFormatException e) {
            kg8.e("AssetHelper", "getComponentDefaultVersion, parseInt error: " + e, null);
            return 0;
        }
    }

    public static k71 f() {
        if (b == null) {
            b = new k71();
        }
        return b;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0036 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.gallery.business_lib.model.data.config.IniEditor g(android.content.res.AssetManager r3) {
        /*
            java.lang.String r0 = "manifest.ini"
            java.lang.String r1 = "AssetHelper"
            r2 = 0
            java.io.InputStream r3 = r3.open(r0)     // Catch: IOException -> 0x0023, all -> 0x0021
            com.oplus.gallery.business_lib.model.data.config.IniEditor r0 = new com.oplus.gallery.business_lib.model.data.config.IniEditor     // Catch: IOException -> 0x001f, all -> 0x001c
            r0.<init>()     // Catch: IOException -> 0x001f, all -> 0x001c
            r0.b(r3)     // Catch: IOException -> 0x001f, all -> 0x001c
            if (r3 == 0) goto L_0x001b
            r3.close()     // Catch: IOException -> 0x0017
            goto L_0x001b
        L_0x0017:
            r3 = move-exception
            com.oplus.aiunit.vision.kg8.M(r1, r3)
        L_0x001b:
            return r0
        L_0x001c:
            r0 = move-exception
            r2 = r3
            goto L_0x0033
        L_0x001f:
            r0 = move-exception
            goto L_0x0025
        L_0x0021:
            r3 = move-exception
            goto L_0x0034
        L_0x0023:
            r0 = move-exception
            r3 = r2
        L_0x0025:
            com.oplus.aiunit.vision.kg8.M(r1, r0)     // Catch: all -> 0x001c
            if (r3 == 0) goto L_0x0032
            r3.close()     // Catch: IOException -> 0x002e
            goto L_0x0032
        L_0x002e:
            r3 = move-exception
            com.oplus.aiunit.vision.kg8.M(r1, r3)
        L_0x0032:
            return r2
        L_0x0033:
            r3 = r0
        L_0x0034:
            if (r2 == 0) goto L_0x003e
            r2.close()     // Catch: IOException -> 0x003a
            goto L_0x003e
        L_0x003a:
            r0 = move-exception
            com.oplus.aiunit.vision.kg8.M(r1, r0)
        L_0x003e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k71.g(android.content.res.AssetManager):com.oplus.gallery.business_lib.model.data.config.IniEditor");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:12:0x0036 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static <T> T h(android.content.Context r9, java.lang.String r10, java.lang.reflect.Type r11) {
        /*
            java.lang.String r0 = " jsonFileName="
            java.lang.String r1 = " type="
            java.lang.String r2 = "[parseJsonConfig] json = "
            java.lang.String r3 = "AssetHelper"
            r4 = 3
            r5 = 0
            java.io.InputStreamReader r6 = new java.io.InputStreamReader     // Catch: IllegalArgumentException -> 0x004f, IOException -> 0x0045, all -> 0x0041
            android.content.res.AssetManager r9 = r9.getAssets()     // Catch: IllegalArgumentException -> 0x004f, IOException -> 0x0045, all -> 0x0041
            java.io.InputStream r9 = r9.open(r10)     // Catch: IllegalArgumentException -> 0x004f, IOException -> 0x0045, all -> 0x0041
            java.lang.String r7 = "UTF-8"
            r6.<init>(r9, r7)     // Catch: IllegalArgumentException -> 0x004f, IOException -> 0x0045, all -> 0x0041
            java.io.BufferedReader r9 = new java.io.BufferedReader     // Catch: IllegalArgumentException -> 0x003d, IOException -> 0x0039, all -> 0x0036
            r9.<init>(r6)     // Catch: IllegalArgumentException -> 0x003d, IOException -> 0x0039, all -> 0x0036
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: IllegalArgumentException -> 0x0034, IOException -> 0x0032, all -> 0x00ae
            r7.<init>()     // Catch: IllegalArgumentException -> 0x0034, IOException -> 0x0032, all -> 0x00ae
        L_0x0023:
            java.lang.String r8 = r9.readLine()     // Catch: IllegalArgumentException -> 0x0034, IOException -> 0x0032, all -> 0x00ae
            if (r8 == 0) goto L_0x002d
            r7.append(r8)     // Catch: IllegalArgumentException -> 0x0034, IOException -> 0x0032, all -> 0x00ae
            goto L_0x0023
        L_0x002d:
            java.lang.String r7 = r7.toString()     // Catch: IllegalArgumentException -> 0x0034, IOException -> 0x0032, all -> 0x00ae
            goto L_0x0059
        L_0x0032:
            r7 = move-exception
            goto L_0x0049
        L_0x0034:
            r7 = move-exception
            goto L_0x0053
        L_0x0036:
            r9 = move-exception
            goto L_0x00b1
        L_0x0039:
            r9 = move-exception
            r7 = r9
            r9 = r5
            goto L_0x0049
        L_0x003d:
            r9 = move-exception
            r7 = r9
            r9 = r5
            goto L_0x0053
        L_0x0041:
            r9 = move-exception
            r6 = r5
            goto L_0x00b1
        L_0x0045:
            r9 = move-exception
            r7 = r9
            r9 = r5
            r6 = r9
        L_0x0049:
            java.lang.String r8 = "[parseJsonFromAssets] IOException"
            com.oplus.aiunit.vision.kg8.l(r3, r4, r8, r7)     // Catch: all -> 0x00ae
            goto L_0x0058
        L_0x004f:
            r9 = move-exception
            r7 = r9
            r9 = r5
            r6 = r9
        L_0x0053:
            java.lang.String r8 = "[parseJsonFromAssets] IllegalArgumentException"
            com.oplus.aiunit.vision.kg8.l(r3, r4, r8, r7)     // Catch: all -> 0x00ae
        L_0x0058:
            r7 = r5
        L_0x0059:
            com.oplus.aiunit.vision.yfa.a(r9)
            com.oplus.aiunit.vision.yfa.a(r6)
            java.lang.Object r5 = com.oplus.aiunit.vision.ydb.d(r7, r11)     // Catch: JsonSyntaxException -> 0x0089, JsonIOException -> 0x0064
            goto L_0x00ad
        L_0x0064:
            r9 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r2)
            r6.append(r7)
            r6.append(r1)
            r6.append(r11)
            r6.append(r0)
            r6.append(r10)
            java.lang.String r10 = " e2 = "
            r6.append(r10)
            r6.append(r9)
            java.lang.String r9 = r6.toString()
            com.oplus.aiunit.vision.kg8.j(r4, r3, r9)
            goto L_0x00ad
        L_0x0089:
            r9 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r2)
            r6.append(r7)
            r6.append(r1)
            r6.append(r11)
            r6.append(r0)
            r6.append(r10)
            java.lang.String r10 = " e = "
            r6.append(r10)
            r6.append(r9)
            java.lang.String r9 = r6.toString()
            com.oplus.aiunit.vision.kg8.j(r4, r3, r9)
        L_0x00ad:
            return r5
        L_0x00ae:
            r10 = move-exception
            r5 = r9
            r9 = r10
        L_0x00b1:
            com.oplus.aiunit.vision.yfa.a(r5)
            com.oplus.aiunit.vision.yfa.a(r6)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k71.h(android.content.Context, java.lang.String, java.lang.reflect.Type):java.lang.Object");
    }

    public static boolean i(tt7 tt7, IniEditor iniEditor) {
        if (iniEditor == null) {
            return true;
        }
        String a2 = iniEditor.a(MessageDigestAlgorithms.MD5, tt7.j());
        kg8.e("AssetHelper", "verifyMD5 ini file = " + tt7.j() + " md5 = " + a2, null);
        if (a2 != null) {
            a2 = a2.toLowerCase();
        }
        String a3 = mhc.a(tt7);
        kg8.e("AssetHelper", "verifyMD5 real md5 = " + a3, null);
        if (TextUtils.equals(a2, a3)) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00c6, code lost:
        if (r8 == null) goto L_0x00d0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(android.content.Context r13, java.lang.String r14, java.lang.String r15) {
        /*
        // Method dump skipped, instructions count: 292
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k71.b(android.content.Context, java.lang.String, java.lang.String):boolean");
    }
}
