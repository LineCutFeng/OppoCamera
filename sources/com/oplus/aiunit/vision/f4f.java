package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;

/* compiled from: PetImageInfo.kt */
/* loaded from: classes8.dex */
public final class f4f extends cq1 {
    public String o;

    /* compiled from: PetImageInfo.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        @JvmStatic
        public static ArrayList a(Cursor cursor) {
            boolean z;
            ArrayList a2 = pf0.a(cursor, "cursor");
            int columnIndex = cursor.getColumnIndex("_id");
            int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
            int columnIndex3 = cursor.getColumnIndex("_data");
            int columnIndex4 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_MODIFIED);
            int columnIndex5 = cursor.getColumnIndex("datetaken");
            int columnIndex6 = cursor.getColumnIndex("invalid");
            int columnIndex7 = cursor.getColumnIndex("media_type");
            int columnIndex8 = cursor.getColumnIndex("is_recycled");
            int columnIndex9 = cursor.getColumnIndex("model_version");
            while (cursor.moveToNext()) {
                f4f f4f = new f4f();
                f4f.f2950a = (long) cursor.getInt(columnIndex);
                f4f.b = (long) cursor.getInt(columnIndex2);
                f4f.f = cursor.getString(columnIndex3);
                f4f.d = cursor.getLong(columnIndex4);
                f4f.e = cursor.getLong(columnIndex5);
                boolean z2 = false;
                if (cursor.getInt(columnIndex6) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                f4f.g = z;
                if (cursor.getInt(columnIndex8) == 1) {
                    z2 = true;
                }
                f4f.h = z2;
                f4f.o = cursor.getString(columnIndex9);
                int i = cursor.getInt(columnIndex7);
                if (i == 1) {
                    f4f.c = 1;
                } else if (i == 3) {
                    f4f.c = 3;
                }
                a2.add(f4f);
            }
            return a2;
        }
    }
}
