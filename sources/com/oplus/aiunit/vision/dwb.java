package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import java.util.regex.Pattern;

/* compiled from: LocalMediaCompare.java */
/* loaded from: classes9.dex */
public final class dwb extends j0b {
    public static final String[] e = {"max(media_id)", "max(date_modified)", "max(date_added)", "count(media_id)"};

    public final boolean b(int i) {
        Cursor cursor;
        Throwable th;
        boolean z;
        Cursor cursor2;
        Exception e2;
        try {
            StringBuilder sb = new StringBuilder("(invalid IN (0,4))");
            Pattern pattern = m65.f7057a;
            sb.append(" AND media_id > 0 ");
            z = false;
            cursor2 = null;
            try {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.f = e;
                aVar.g = sb.toString();
                aVar.m = new e93();
                cursor = (Cursor) new ebi(aVar).a();
            } catch (Exception e3) {
                e2 = e3;
            }
        } catch (Throwable th2) {
            th = th2;
            cursor = cursor2;
        }
        try {
            z = a(cursor);
            yfa.a(cursor);
        } catch (Exception e4) {
            e2 = e4;
            cursor2 = cursor;
            kg8.o("LocalMediaCompare", "query error:", e2);
            yfa.a(cursor2);
            return z;
        } catch (Throwable th3) {
            th = th3;
            yfa.a(cursor);
            throw th;
        }
        return z;
    }
}
