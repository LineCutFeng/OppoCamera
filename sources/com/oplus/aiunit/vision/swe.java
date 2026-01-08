package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import org.json.JSONObject;

/* compiled from: PersistentDataOperation.java */
/* loaded from: classes11.dex */
public final class swe extends bn1 {
    public final g75 c;

    public swe(Context context) {
        super(context);
        String packageName = context.getPackageName();
        if (g75.d == null) {
            g75.d = new g75(packageName);
        }
        this.c = g75.d;
    }

    public final int c(Uri uri, ContentValues contentValues) {
        Uri insert = ((ContentResolver) this.b).insert(uri, contentValues);
        if (TextUtils.equals(this.c.b.toString(), uri.toString()) && insert != null) {
            String queryParameter = insert.getQueryParameter("recordCount");
            if (!TextUtils.isEmpty(queryParameter)) {
                try {
                    return Integer.parseInt(queryParameter);
                } catch (Exception unused) {
                    tmm.f10424a.a("PersistentDataOperation", lda.b("PersistentDataOperation insertData parseInt Exception, count = ", queryParameter), null, new Object[0]);
                }
            }
        }
        return 0;
    }

    public final int d(Uri uri, JSONObject jSONObject) {
        boolean z;
        if (uri == null) {
            return -1;
        }
        try {
            ContentValues contentValues = new ContentValues();
            String path = uri.getPath();
            if (!TextUtils.isEmpty(path)) {
                String substring = path.substring(1);
                if (substring.hashCode() == -1437430111 && substring.equals("activity_started_count")) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return -1;
                }
                contentValues.put("activity_started_count", Integer.valueOf(jSONObject.optInt("value")));
                ((ContentResolver) this.b).insert(uri, contentValues);
            }
        } catch (Exception e) {
            tmm.f10424a.c("PersistentDataOperation", e.toString(), null, new Object[0]);
        }
        return 0;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:24:0x005e */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0048 A[Catch: Exception -> 0x0059, all -> 0x0076, TRY_LEAVE, TryCatch #1 {all -> 0x0076, blocks: (B:9:0x0027, B:11:0x002d, B:14:0x003a, B:20:0x0048, B:27:0x0063), top: B:36:0x0011 }] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String[] e(android.net.Uri r11) {
        /*
            r10 = this;
            r0 = 0
            if (r11 != 0) goto L_0x0005
            goto L_0x0075
        L_0x0005:
            java.lang.String r1 = r11.getPath()
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L_0x0011
            goto L_0x0075
        L_0x0011:
            r2 = 1
            r3 = 0
            java.lang.String r1 = r1.substring(r2)     // Catch: Exception -> 0x0060, all -> 0x005e
            java.lang.Object r10 = r10.b     // Catch: Exception -> 0x0060, all -> 0x005e
            r4 = r10
            android.content.ContentResolver r4 = (android.content.ContentResolver) r4     // Catch: Exception -> 0x0060, all -> 0x005e
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r5 = r11
            android.database.Cursor r10 = r4.query(r5, r6, r7, r8, r9)     // Catch: Exception -> 0x0060, all -> 0x005e
            if (r10 == 0) goto L_0x005b
            int r11 = r10.getCount()     // Catch: Exception -> 0x0059, all -> 0x0076
            if (r11 <= 0) goto L_0x005b
            r10.moveToNext()     // Catch: Exception -> 0x0059, all -> 0x0076
            int r11 = r1.hashCode()     // Catch: Exception -> 0x0059, all -> 0x0076
            r4 = -1437430111(0xffffffffaa528ea1, float:-1.8701231E-13)
            if (r11 == r4) goto L_0x003a
            goto L_0x0044
        L_0x003a:
            java.lang.String r11 = "activity_started_count"
            boolean r11 = r1.equals(r11)     // Catch: Exception -> 0x0059, all -> 0x0076
            if (r11 == 0) goto L_0x0044
            r11 = r3
            goto L_0x0045
        L_0x0044:
            r11 = -1
        L_0x0045:
            if (r11 == 0) goto L_0x0048
            goto L_0x0072
        L_0x0048:
            java.lang.String[] r11 = new java.lang.String[r2]     // Catch: Exception -> 0x0059, all -> 0x0076
            int r1 = r10.getInt(r3)     // Catch: Exception -> 0x0059, all -> 0x0076
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: Exception -> 0x0059, all -> 0x0076
            r11[r3] = r1     // Catch: Exception -> 0x0059, all -> 0x0076
            r10.close()
            r0 = r11
            goto L_0x0075
        L_0x0059:
            r11 = move-exception
            goto L_0x0063
        L_0x005b:
            if (r10 == 0) goto L_0x0075
            goto L_0x0072
        L_0x005e:
            r10 = move-exception
            goto L_0x0079
        L_0x0060:
            r10 = move-exception
            r11 = r10
            r10 = r0
        L_0x0063:
            com.oplus.aiunit.vision.i0c r1 = com.oplus.aiunit.vision.tmm.f10424a     // Catch: all -> 0x0076
            java.lang.String r2 = "PersistentDataOperation"
            java.lang.String r11 = r11.toString()     // Catch: all -> 0x0076
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: all -> 0x0076
            r1.c(r2, r11, r0, r3)     // Catch: all -> 0x0076
            if (r10 == 0) goto L_0x0075
        L_0x0072:
            r10.close()
        L_0x0075:
            return r0
        L_0x0076:
            r11 = move-exception
            r0 = r10
            r10 = r11
        L_0x0079:
            if (r0 == 0) goto L_0x007e
            r0.close()
        L_0x007e:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.swe.e(android.net.Uri):java.lang.String[]");
    }
}
