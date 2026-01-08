package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;

/* compiled from: MultiModalImageInfo.kt */
/* loaded from: classes9.dex */
public final class xbd extends cq1 {
    public String o = "";

    /* compiled from: MultiModalImageInfo.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        @JvmStatic
        public static ArrayList a(Cursor cursor) {
            boolean z;
            ArrayList a2 = pf0.a(cursor, "cursor");
            int columnIndex = cursor.getColumnIndex("local_media_table_id");
            int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
            int columnIndex3 = cursor.getColumnIndex("_data");
            int columnIndex4 = cursor.getColumnIndex("media_type");
            int columnIndex5 = cursor.getColumnIndex("invalid");
            int columnIndex6 = cursor.getColumnIndex("is_recycled");
            int columnIndex7 = cursor.getColumnIndex("version");
            int columnIndex8 = cursor.getColumnIndex("scan_state");
            int columnIndex9 = cursor.getColumnIndex("datetaken");
            while (cursor.moveToNext()) {
                xbd xbd = new xbd();
                xbd.f2950a = (long) cursor.getInt(columnIndex);
                xbd.b = (long) cursor.getInt(columnIndex2);
                xbd.f = cursor.getString(columnIndex3);
                xbd.c = cursor.getInt(columnIndex4);
                boolean z2 = false;
                if (cursor.getInt(columnIndex5) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                xbd.g = z;
                if (cursor.getInt(columnIndex6) == 1) {
                    z2 = true;
                }
                xbd.h = z2;
                xbd.o = v61.b(cursor, columnIndex7, "getString(...)", "<set-?>");
                xbd.m = cursor.getInt(columnIndex8);
                xbd.e = cursor.getLong(columnIndex9);
                a2.add(xbd);
            }
            return a2;
        }
    }
}
