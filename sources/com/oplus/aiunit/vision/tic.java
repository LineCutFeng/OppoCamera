package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;

/* compiled from: MediaCompare.java */
/* loaded from: classes9.dex */
public final class tic extends j0b {
    public static final String[] e = {"max(_id)", "max(date_modified)", "max(date_added)", "count(_id)"};

    public final boolean b(int i) {
        Cursor cursor;
        Throwable th;
        boolean z;
        Cursor cursor2;
        Exception e2;
        try {
            z = false;
            cursor2 = null;
            try {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 3;
                aVar.f = e;
                aVar.b = 0;
                aVar.g = oml.b(0, i);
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
            kg8.o("MediaCompare", "query error:", e2);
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
