package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Pattern;

/* compiled from: FullSyncTask.java */
/* loaded from: classes9.dex */
public final class mc8 extends tnl {
    public static final String n = m65.E("invalid", Arrays.asList(0, 4, 5));
    public final int j;
    public final ArrayList k = new ArrayList();
    public final HashSet l = new HashSet();
    public final ArrayList m = new ArrayList();

    public mc8(int i) {
        this.j = i;
    }

    public static String v(int i, int i2) {
        boolean z;
        StringBuilder sb = new StringBuilder("(invalid IN (0,4))");
        Pattern pattern = m65.f7057a;
        StringBuilder sb2 = new StringBuilder();
        if (i2 == i) {
            sb2.append("(media_id=");
            sb2.append(i2);
            sb2.append(")");
        } else {
            if (i2 != Integer.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                sb2.append("(media_id<=");
                sb2.append(i2);
                sb2.append(")");
            }
            String str = " AND (";
            if (i > 0) {
                if (!z) {
                    str = "(";
                }
                q2o.a(sb2, str, "media_id>=", i, ")");
            } else {
                if (!z) {
                    str = "(";
                }
                sb2.append(str);
                sb2.append("media_id > 0 )");
            }
        }
        String sb3 = sb2.toString();
        if (!TextUtils.isEmpty(sb3)) {
            sb.append(" AND ");
            sb.append(sb3);
        }
        sb.append(" AND ");
        sb.append(n);
        return sb.toString();
    }

    @Override // com.oplus.aiunit.vision.tw1
    public final int a() {
        if (this.j == 2) {
            return 4;
        }
        return 1;
    }

    @Override // com.oplus.aiunit.vision.tw1
    public final int b() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.tw1
    public final void d() {
        super.d();
        kg8.d("FullSyncTask", "onEnd");
    }

    /* JADX WARNING: Removed duplicated region for block: B:97:0x0201 A[SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.tw1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e() {
        /*
        // Method dump skipped, instructions count: 569
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mc8.e():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0048, code lost:
        if (r9.b > r8.b) goto L_0x004f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0131 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x016d A[ADDED_TO_REGION, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u(android.database.Cursor r18, android.database.Cursor r19) {
        /*
        // Method dump skipped, instructions count: 369
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mc8.u(android.database.Cursor, android.database.Cursor):void");
    }

    public final void w(Cursor cursor) {
        int i;
        ArrayList arrayList = new ArrayList();
        loop0: while (true) {
            i = 0;
            while (cursor.moveToNext()) {
                arrayList.add(zjc.d(cursor, false));
                i++;
                if (i == 900) {
                    break;
                }
            }
            p(arrayList, null);
            arrayList.clear();
        }
        if (i > 0) {
            p(arrayList, null);
        }
    }
}
