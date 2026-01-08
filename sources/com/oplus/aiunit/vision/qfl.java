package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;

/* compiled from: StudyImageInfo.kt */
/* loaded from: classes8.dex */
public final class qfl extends cq1 {
    public boolean o;
    public boolean p;
    public long q;
    public String r = "";

    /* compiled from: StudyImageInfo.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static ArrayList a(Cursor cursor) {
            boolean z;
            boolean z2;
            boolean z3;
            ArrayList a2 = pf0.a(cursor, "cursor");
            int columnIndex = cursor.getColumnIndex("_id");
            int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
            int columnIndex3 = cursor.getColumnIndex("_data");
            int columnIndex4 = cursor.getColumnIndex("media_type");
            int columnIndex5 = cursor.getColumnIndex("is_study");
            int columnIndex6 = cursor.getColumnIndex("invalid");
            int columnIndex7 = cursor.getColumnIndex("is_recycled");
            int columnIndex8 = cursor.getColumnIndex("is_manual");
            int columnIndex9 = cursor.getColumnIndex("scan_date");
            int columnIndex10 = cursor.getColumnIndex("model_version");
            while (cursor.moveToNext()) {
                qfl qfl = new qfl();
                qfl.f2950a = (long) cursor.getInt(columnIndex);
                qfl.b = (long) cursor.getInt(columnIndex2);
                qfl.f = cursor.getString(columnIndex3);
                qfl.c = cursor.getInt(columnIndex4);
                boolean z4 = false;
                if (cursor.getInt(columnIndex5) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                qfl.o = z;
                if (cursor.getInt(columnIndex6) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                qfl.g = z2;
                if (cursor.getInt(columnIndex7) == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                qfl.h = z3;
                if (cursor.getInt(columnIndex8) == 1) {
                    z4 = true;
                }
                qfl.p = z4;
                qfl.q = cursor.getLong(columnIndex9);
                qfl.r = v61.b(cursor, columnIndex10, "getString(...)", "<set-?>");
                a2.add(qfl);
            }
            return a2;
        }
    }
}
