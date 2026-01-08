package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;

/* compiled from: FaceInfo.kt */
/* loaded from: classes8.dex */
public final class xn7 extends cq1 {
    public int o;

    /* compiled from: FaceInfo.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        @JvmStatic
        public static ArrayList a(Cursor cursor) {
            boolean z;
            ArrayList a2 = pf0.a(cursor, "cursor");
            int columnIndex = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
            int columnIndex2 = cursor.getColumnIndex("_id");
            int columnIndex3 = cursor.getColumnIndex("_data");
            int columnIndex4 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_MODIFIED);
            int columnIndex5 = cursor.getColumnIndex("datetaken");
            int columnIndex6 = cursor.getColumnIndex("invalid");
            int columnIndex7 = cursor.getColumnIndex("is_recycled");
            int columnIndex8 = cursor.getColumnIndex("media_type");
            int columnIndex9 = cursor.getColumnIndex("model_version");
            while (cursor.moveToNext()) {
                xn7 xn7 = new xn7();
                xn7.f2950a = (long) cursor.getInt(columnIndex2);
                xn7.b = (long) cursor.getInt(columnIndex);
                xn7.f = cursor.getString(columnIndex3);
                xn7.d = cursor.getLong(columnIndex4);
                xn7.e = cursor.getLong(columnIndex5);
                boolean z2 = false;
                if (cursor.getInt(columnIndex6) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                xn7.g = z;
                if (cursor.getInt(columnIndex7) == 1) {
                    z2 = true;
                }
                xn7.h = z2;
                xn7.o = cursor.getInt(columnIndex9);
                if (cursor.getInt(columnIndex8) == 1) {
                    xn7.c = 1;
                } else if (cursor.getInt(columnIndex8) == 3) {
                    xn7.c = 3;
                }
                a2.add(xn7);
            }
            return a2;
        }
    }
}
