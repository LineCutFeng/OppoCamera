package com.oplus.aiunit.vision;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CloudFileUtil.java */
/* loaded from: classes9.dex */
public final class pf3 {
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0203  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x021e  */
    /* JADX WARNING: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean a(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a r19, java.lang.String r20, boolean r21) {
        /*
        // Method dump skipped, instructions count: 551
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pf3.a(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a, java.lang.String, boolean):boolean");
    }

    public static String b(String str, String str2) {
        int i;
        String str3;
        if (!TextUtils.isEmpty(str)) {
            i = str.indexOf("\u0000");
        } else {
            i = -1;
        }
        JSONObject jSONObject = null;
        if (i > -1) {
            str3 = str.substring(i + 1);
            str = str.substring(0, i);
        } else {
            str3 = null;
        }
        try {
            if (!TextUtils.isEmpty(str3)) {
                jSONObject = new JSONObject(str3);
            }
        } catch (JSONException e) {
            kg8.n("CloudFileUtil", "generateUserCommentString, e1=" + e);
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("thumb_globalid", str2);
        } catch (JSONException e2) {
            kg8.n("CloudFileUtil", "generateUserCommentString, e2=" + e2);
        }
        String str4 = str + "\u0000" + jSONObject;
        if (bi8.o()) {
            kg8.B("CloudFileUtil", "generateUserCommentString, result=" + str4);
        }
        return str4;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:40:0x0014 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String c(int r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "thumb_globalid"
            java.lang.String r1 = "CloudFileUtil"
            java.lang.String r2 = "getFileGlobalId, get gid failed. e="
            java.lang.String r3 = "getFileGlobalId, not found. e="
            boolean r4 = android.text.TextUtils.isEmpty(r7)
            r5 = 0
            if (r4 != 0) goto L_0x00cf
            boolean r4 = com.oplus.aiunit.vision.d61.c(r7)
            if (r4 != 0) goto L_0x0018
            goto L_0x00cf
        L_0x0018:
            com.oplus.aiunit.vision.yce$a r4 = new com.oplus.aiunit.vision.yce$a     // Catch: FileNotFoundException -> 0x009b, IOException | JSONException -> 0x0088, Exception -> 0x007f, all -> 0x007d
            r4.<init>()     // Catch: FileNotFoundException -> 0x009b, IOException | JSONException -> 0x0088, Exception -> 0x007f, all -> 0x007d
            r4.a(r7)     // Catch: FileNotFoundException -> 0x009b, IOException | JSONException -> 0x0088, Exception -> 0x007f, all -> 0x007d
            if (r6 <= 0) goto L_0x0027
            java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch: FileNotFoundException -> 0x009b, IOException | JSONException -> 0x0088, Exception -> 0x007f, all -> 0x007d
            goto L_0x0028
        L_0x0027:
            r6 = r5
        L_0x0028:
            r4.e = r6     // Catch: FileNotFoundException -> 0x009b, IOException | JSONException -> 0x0088, Exception -> 0x007f, all -> 0x007d
            java.lang.Boolean r6 = java.lang.Boolean.TRUE     // Catch: FileNotFoundException -> 0x009b, IOException | JSONException -> 0x0088, Exception -> 0x007f, all -> 0x007d
            r4.c = r6     // Catch: FileNotFoundException -> 0x009b, IOException | JSONException -> 0x0088, Exception -> 0x007f, all -> 0x007d
            com.oplus.aiunit.vision.yce r6 = new com.oplus.aiunit.vision.yce     // Catch: FileNotFoundException -> 0x009b, IOException | JSONException -> 0x0088, Exception -> 0x007f, all -> 0x007d
            r6.<init>(r4)     // Catch: FileNotFoundException -> 0x009b, IOException | JSONException -> 0x0088, Exception -> 0x007f, all -> 0x007d
            com.oplus.aiunit.vision.ut7 r7 = com.oplus.aiunit.vision.ut7.j()     // Catch: FileNotFoundException -> 0x009b, IOException | JSONException -> 0x0088, Exception -> 0x007f, all -> 0x007d
            android.content.Context r4 = com.oplus.aiunit.vision.zt4.f13129a     // Catch: FileNotFoundException -> 0x009b, IOException | JSONException -> 0x0088, Exception -> 0x007f, all -> 0x007d
            java.io.InputStream r6 = r7.a(r4, r6)     // Catch: FileNotFoundException -> 0x009b, IOException | JSONException -> 0x0088, Exception -> 0x007f, all -> 0x007d
            com.oplus.aiunit.vision.ahe r7 = new com.oplus.aiunit.vision.ahe     // Catch: FileNotFoundException -> 0x007b, IOException | JSONException -> 0x0079, Exception -> 0x0077, all -> 0x00c8
            r7.<init>()     // Catch: FileNotFoundException -> 0x007b, IOException | JSONException -> 0x0079, Exception -> 0x0077, all -> 0x00c8
            r7.k(r6)     // Catch: FileNotFoundException -> 0x007b, IOException | JSONException -> 0x0079, Exception -> 0x0077, all -> 0x00c8
            int r4 = com.oplus.aiunit.vision.ahe.g0     // Catch: FileNotFoundException -> 0x007b, IOException | JSONException -> 0x0079, Exception -> 0x0077, all -> 0x00c8
            com.oplus.aiunit.vision.ehe r7 = r7.i(r4)     // Catch: FileNotFoundException -> 0x007b, IOException | JSONException -> 0x0079, Exception -> 0x0077, all -> 0x00c8
            if (r7 == 0) goto L_0x00ad
            java.lang.String r7 = r7.f()     // Catch: FileNotFoundException -> 0x007b, IOException | JSONException -> 0x0079, Exception -> 0x0077, all -> 0x00c8
            boolean r4 = android.text.TextUtils.isEmpty(r7)     // Catch: FileNotFoundException -> 0x007b, IOException | JSONException -> 0x0079, Exception -> 0x0077, all -> 0x00c8
            if (r4 != 0) goto L_0x00ad
            boolean r4 = r7.contains(r0)     // Catch: FileNotFoundException -> 0x007b, IOException | JSONException -> 0x0079, Exception -> 0x0077, all -> 0x00c8
            if (r4 == 0) goto L_0x00ad
            java.lang.String r4 = "\u0000"
            int r4 = r7.indexOf(r4)     // Catch: FileNotFoundException -> 0x007b, IOException | JSONException -> 0x0079, Exception -> 0x0077, all -> 0x00c8
            int r4 = r4 + 1
            java.lang.String r7 = r7.substring(r4)     // Catch: FileNotFoundException -> 0x007b, IOException | JSONException -> 0x0079, Exception -> 0x0077, all -> 0x00c8
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: FileNotFoundException -> 0x007b, IOException | JSONException -> 0x0079, Exception -> 0x0077, all -> 0x00c8
            r4.<init>(r7)     // Catch: FileNotFoundException -> 0x007b, IOException | JSONException -> 0x0079, Exception -> 0x0077, all -> 0x00c8
            java.lang.Object r7 = r4.get(r0)     // Catch: FileNotFoundException -> 0x007b, IOException | JSONException -> 0x0079, Exception -> 0x0077, all -> 0x00c8
            java.lang.String r5 = r7.toString()     // Catch: FileNotFoundException -> 0x007b, IOException | JSONException -> 0x0079, Exception -> 0x0077, all -> 0x00c8
            goto L_0x00ad
        L_0x0077:
            r7 = move-exception
            goto L_0x0082
        L_0x0079:
            r7 = move-exception
            goto L_0x008b
        L_0x007b:
            r7 = move-exception
            goto L_0x009e
        L_0x007d:
            r6 = move-exception
            goto L_0x00cb
        L_0x007f:
            r6 = move-exception
            r7 = r6
            r6 = r5
        L_0x0082:
            java.lang.String r0 = "getFileGlobalId, err cannot set exif"
            com.oplus.aiunit.vision.kg8.o(r1, r0, r7)     // Catch: all -> 0x00c8
            goto L_0x00ad
        L_0x0088:
            r6 = move-exception
            r7 = r6
            r6 = r5
        L_0x008b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: all -> 0x00c8
            r0.<init>(r2)     // Catch: all -> 0x00c8
            r0.append(r7)     // Catch: all -> 0x00c8
            java.lang.String r7 = r0.toString()     // Catch: all -> 0x00c8
            com.oplus.aiunit.vision.kg8.o(r1, r7, r5)     // Catch: all -> 0x00c8
            goto L_0x00ad
        L_0x009b:
            r6 = move-exception
            r7 = r6
            r6 = r5
        L_0x009e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: all -> 0x00c8
            r0.<init>(r3)     // Catch: all -> 0x00c8
            r0.append(r7)     // Catch: all -> 0x00c8
            java.lang.String r7 = r0.toString()     // Catch: all -> 0x00c8
            com.oplus.aiunit.vision.kg8.o(r1, r7, r5)     // Catch: all -> 0x00c8
        L_0x00ad:
            com.oplus.aiunit.vision.yfa.a(r6)
            boolean r6 = com.oplus.aiunit.vision.bi8.o()
            if (r6 == 0) goto L_0x00c7
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "getFileGlobalId, globalId="
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            com.oplus.aiunit.vision.kg8.F(r1, r6)
        L_0x00c7:
            return r5
        L_0x00c8:
            r7 = move-exception
            r5 = r6
            r6 = r7
        L_0x00cb:
            com.oplus.aiunit.vision.yfa.a(r5)
            throw r6
        L_0x00cf:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pf3.c(int, java.lang.String):java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0021, code lost:
        if ((r7 & android.support.v4.media.session.PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) == android.support.v4.media.session.PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0051, code lost:
        if (r7.booleanValue() != false) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0053, code lost:
        r3 = true;
     */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean d(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a r13) {
        /*
            r0 = 0
            java.lang.String r1 = "CloudFileUtil"
            r2 = 0
            if (r13 != 0) goto L_0x000c
            java.lang.String r13 = "isEditableAndNotSlimming, imageFile is null"
            com.oplus.aiunit.vision.kg8.K(r1, r13, r0)
            return r2
        L_0x000c:
            boolean r3 = r13.U
            r4 = -1
            r6 = 1
            if (r3 == 0) goto L_0x0024
            long r7 = r13.m()
            int r3 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r3 == 0) goto L_0x0055
            r9 = 65536(0x10000, double:3.2379E-319)
            long r7 = r7 & r9
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 != 0) goto L_0x0055
            goto L_0x0053
        L_0x0024:
            android.content.Context r3 = com.oplus.aiunit.vision.zt4.f13129a
            com.oplus.gallery.framework.app.GalleryApplication r3 = (com.oplus.gallery.framework.app.GalleryApplication) r3
            java.lang.Class<com.oplus.aiunit.vision.xia> r7 = com.oplus.aiunit.vision.xia.class
            java.lang.AutoCloseable r3 = r3.a(r7)
            com.oplus.aiunit.vision.xia r3 = (com.oplus.aiunit.vision.xia) r3
            if (r3 != 0) goto L_0x0038
            java.lang.String r3 = "isPortraitBlurPhoto, configAbility is null, return false"
            com.oplus.aiunit.vision.kg8.K(r1, r3, r0)
            goto L_0x0055
        L_0x0038:
            int r7 = r13.E
            long r8 = (long) r7
            long r10 = r13.m()
            boolean r12 = r13.p()
            r7 = r3
            java.lang.Boolean r7 = r7.A0(r8, r10, r12)
            com.oplus.aiunit.vision.yfa.b(r3)
            if (r7 == 0) goto L_0x0055
            boolean r3 = r7.booleanValue()
            if (r3 == 0) goto L_0x0055
        L_0x0053:
            r3 = r6
            goto L_0x0056
        L_0x0055:
            r3 = r2
        L_0x0056:
            if (r3 != 0) goto L_0x00c3
            boolean r3 = r13.U
            if (r3 == 0) goto L_0x0072
            long r7 = r13.m()
            int r3 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r3 == 0) goto L_0x0072
            r9 = 4096(0x1000, double:2.0237E-320)
            long r7 = r7 & r9
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 != 0) goto L_0x006d
            r3 = r6
            goto L_0x006e
        L_0x006d:
            r3 = r2
        L_0x006e:
            if (r3 == 0) goto L_0x0072
            r3 = r6
            goto L_0x0081
        L_0x0072:
            java.lang.String r3 = r13.F
            int r7 = r13.E
            boolean r8 = r13.U
            r8 = r8 ^ r6
            com.oplus.aiunit.vision.mw1 r3 = com.oplus.aiunit.vision.e65.a(r7, r3, r8)
            boolean r3 = r3.n()
        L_0x0081:
            if (r3 != 0) goto L_0x00c3
            boolean r3 = r13.U
            if (r3 == 0) goto L_0x0099
            long r0 = r13.m()
            int r13 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r13 == 0) goto L_0x00ac
            r3 = 4194304(0x400000, double:2.0722615E-317)
            long r0 = r0 & r3
            int r13 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r13 != 0) goto L_0x00ac
            r13 = r6
            goto L_0x00c1
        L_0x0099:
            android.content.Context r3 = com.oplus.aiunit.vision.zt4.f13129a
            com.oplus.gallery.framework.app.GalleryApplication r3 = (com.oplus.gallery.framework.app.GalleryApplication) r3
            java.lang.Class<com.oplus.aiunit.vision.lba> r4 = com.oplus.aiunit.vision.lba.class
            java.lang.AutoCloseable r3 = r3.a(r4)
            com.oplus.aiunit.vision.lba r3 = (com.oplus.aiunit.vision.lba) r3
            if (r3 != 0) goto L_0x00ae
            java.lang.String r13 = "<isGroupPhoto>, configAbility is null, return false"
            com.oplus.aiunit.vision.kg8.K(r1, r13, r0)
        L_0x00ac:
            r13 = r2
            goto L_0x00c1
        L_0x00ae:
            int r0 = r13.E
            long r8 = (long) r0
            long r10 = r13.m()
            boolean r12 = r13.p()
            r7 = r3
            boolean r13 = r7.w1(r8, r10, r12)
            com.oplus.aiunit.vision.yfa.b(r3)
        L_0x00c1:
            if (r13 == 0) goto L_0x00c4
        L_0x00c3:
            r2 = r6
        L_0x00c4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pf3.d(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a):boolean");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:28:0x0060 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean e(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a r7) {
        /*
            java.lang.String r0 = "isYuvFormat, not found. e="
            boolean r1 = com.oplus.aiunit.vision.ps7.i()
            r2 = 0
            if (r1 == 0) goto L_0x007f
            java.lang.String r1 = r7.u
            boolean r1 = com.oplus.aiunit.vision.t0d.i(r1)
            if (r1 != 0) goto L_0x0013
            goto L_0x007f
        L_0x0013:
            boolean r1 = r7.U
            if (r1 == 0) goto L_0x001a
            boolean r7 = r7.V
            return r7
        L_0x001a:
            r1 = 0
            com.oplus.aiunit.vision.ut7 r3 = com.oplus.aiunit.vision.ut7.j()     // Catch: FileNotFoundException -> 0x0062, all -> 0x0060
            android.content.Context r4 = com.oplus.aiunit.vision.zt4.f13129a     // Catch: FileNotFoundException -> 0x0062, all -> 0x0060
            com.oplus.aiunit.vision.yce$a r5 = new com.oplus.aiunit.vision.yce$a     // Catch: FileNotFoundException -> 0x0062, all -> 0x0060
            r5.<init>()     // Catch: FileNotFoundException -> 0x0062, all -> 0x0060
            int r6 = r7.E     // Catch: FileNotFoundException -> 0x0062, all -> 0x0060
            java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch: FileNotFoundException -> 0x005e, all -> 0x005c
            r5.e = r6     // Catch: FileNotFoundException -> 0x005e, all -> 0x005c
            java.lang.Boolean r6 = java.lang.Boolean.TRUE     // Catch: FileNotFoundException -> 0x0062, all -> 0x0060
            r5.c = r6     // Catch: FileNotFoundException -> 0x0062, all -> 0x0060
            java.lang.String r7 = r7.F     // Catch: FileNotFoundException -> 0x0062, all -> 0x0060
            r5.a(r7)     // Catch: FileNotFoundException -> 0x0062, all -> 0x0060
            com.oplus.aiunit.vision.yce r7 = new com.oplus.aiunit.vision.yce     // Catch: FileNotFoundException -> 0x0062, all -> 0x0060
            r7.<init>(r5)     // Catch: FileNotFoundException -> 0x0062, all -> 0x0060
            android.os.ParcelFileDescriptor r7 = r3.b(r4, r7)     // Catch: FileNotFoundException -> 0x0062, all -> 0x0060
            if (r7 != 0) goto L_0x0046
            com.oplus.aiunit.vision.yfa.a(r7)
            return r2
        L_0x0046:
            java.io.FileDescriptor r3 = r7.getFileDescriptor()     // Catch: FileNotFoundException -> 0x0056, all -> 0x0079
            int r0 = com.oplus.aiunit.vision.dao.d(r3)     // Catch: FileNotFoundException -> 0x0056, all -> 0x0079
            r1 = 1
            if (r0 != r1) goto L_0x0052
            r2 = r1
        L_0x0052:
            com.oplus.aiunit.vision.yfa.a(r7)
            return r2
        L_0x0056:
            r3 = move-exception
            goto L_0x0064
        L_0x0058:
            r0 = r7
            goto L_0x007b
        L_0x005a:
            r3 = r7
            goto L_0x0063
        L_0x005c:
            r7 = move-exception
            goto L_0x0058
        L_0x005e:
            r7 = move-exception
            goto L_0x005a
        L_0x0060:
            r0 = move-exception
            goto L_0x007b
        L_0x0062:
            r3 = move-exception
        L_0x0063:
            r7 = r1
        L_0x0064:
            java.lang.String r4 = "CloudFileUtil"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: all -> 0x0079
            r5.<init>(r0)     // Catch: all -> 0x0079
            r5.append(r3)     // Catch: all -> 0x0079
            java.lang.String r0 = r5.toString()     // Catch: all -> 0x0079
            com.oplus.aiunit.vision.kg8.o(r4, r0, r1)     // Catch: all -> 0x0079
            com.oplus.aiunit.vision.yfa.a(r7)
            return r2
        L_0x0079:
            r0 = move-exception
            r1 = r7
        L_0x007b:
            com.oplus.aiunit.vision.yfa.a(r1)
            throw r0
        L_0x007f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pf3.e(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a):boolean");
    }
}
