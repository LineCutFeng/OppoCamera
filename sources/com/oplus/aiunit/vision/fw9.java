package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;

/* compiled from: HealthImageInfo.kt */
/* loaded from: classes8.dex */
public final class fw9 extends cq1 {
    public boolean o;
    public boolean p;
    public Long q;
    public Long r;
    public String s;

    /* compiled from: HealthImageInfo.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        @JvmStatic
        public static ArrayList a(Cursor cursor) {
            boolean z;
            boolean z2;
            boolean z3;
            ArrayList a2 = pf0.a(cursor, "cursor");
            int columnIndex = cursor.getColumnIndex("_id");
            int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
            int columnIndex3 = cursor.getColumnIndex("_data");
            int columnIndex4 = cursor.getColumnIndex("media_type");
            int columnIndex5 = cursor.getColumnIndex("is_health");
            int columnIndex6 = cursor.getColumnIndex("invalid");
            int columnIndex7 = cursor.getColumnIndex("is_recycled");
            int columnIndex8 = cursor.getColumnIndex("scan_date");
            int columnIndex9 = cursor.getColumnIndex("is_manual");
            int columnIndex10 = cursor.getColumnIndex("manual_date");
            int columnIndex11 = cursor.getColumnIndex("model_version");
            while (cursor.moveToNext()) {
                fw9 fw9 = new fw9();
                fw9.f2950a = (long) cursor.getInt(columnIndex);
                fw9.b = (long) cursor.getInt(columnIndex2);
                fw9.f = cursor.getString(columnIndex3);
                fw9.c = cursor.getInt(columnIndex4);
                boolean z4 = true;
                if (cursor.getInt(columnIndex5) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                fw9.o = z;
                if (cursor.getInt(columnIndex6) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                fw9.g = z2;
                if (cursor.getInt(columnIndex7) == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                fw9.h = z3;
                fw9.r = Long.valueOf(cursor.getLong(columnIndex8));
                if (cursor.getInt(columnIndex9) != 1) {
                    z4 = false;
                }
                fw9.p = z4;
                fw9.q = Long.valueOf(cursor.getLong(columnIndex10));
                fw9.s = cursor.getString(columnIndex11);
                a2.add(fw9);
            }
            return a2;
        }
    }
}
