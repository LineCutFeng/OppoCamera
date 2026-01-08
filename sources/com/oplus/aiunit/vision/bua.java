package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;

/* compiled from: ImageInfo.java */
/* loaded from: classes8.dex */
public class bua extends cq1 {
    public static final String[] o = {"_id", GalleryOpenProvider.COLUMN_MEDIA_ID, "_data", GalleryOpenProvider.COLUMN_ITEM_MODIFIED, "datetaken", "invalid", "media_type", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, "orientation"};

    public static ArrayList<bua> a(Cursor cursor) {
        boolean z;
        ArrayList<bua> arrayList = new ArrayList<>();
        int columnIndex = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
        int columnIndex2 = cursor.getColumnIndex("_id");
        int columnIndex3 = cursor.getColumnIndex("_data");
        int columnIndex4 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_MODIFIED);
        int columnIndex5 = cursor.getColumnIndex("datetaken");
        int columnIndex6 = cursor.getColumnIndex("invalid");
        int columnIndex7 = cursor.getColumnIndex("is_recycled");
        int columnIndex8 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE);
        int columnIndex9 = cursor.getColumnIndex("orientation");
        while (cursor.moveToNext()) {
            bua bua = new bua();
            bua.f2950a = (long) cursor.getInt(columnIndex2);
            bua.b = (long) cursor.getInt(columnIndex);
            bua.f = cursor.getString(columnIndex3);
            bua.d = cursor.getLong(columnIndex4);
            bua.e = cursor.getLong(columnIndex5);
            boolean z2 = false;
            if (cursor.getInt(columnIndex6) == 1) {
                z = true;
            } else {
                z = false;
            }
            bua.g = z;
            if (cursor.getInt(columnIndex7) == 1) {
                z2 = true;
            }
            bua.h = z2;
            bua.k = (long) cursor.getInt(columnIndex8);
            bua.j = cursor.getInt(columnIndex9);
            arrayList.add(bua);
        }
        return arrayList;
    }

    public static ArrayList<bua> b(Cursor cursor) {
        boolean z;
        ArrayList<bua> arrayList = new ArrayList<>();
        int columnIndex = cursor.getColumnIndex("_id");
        int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
        int columnIndex3 = cursor.getColumnIndex("_data");
        int columnIndex4 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_MODIFIED);
        int columnIndex5 = cursor.getColumnIndex("datetaken");
        int columnIndex6 = cursor.getColumnIndex("invalid");
        int columnIndex7 = cursor.getColumnIndex("media_type");
        int columnIndex8 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE);
        int columnIndex9 = cursor.getColumnIndex("orientation");
        while (cursor.moveToNext()) {
            bua bua = new bua();
            bua.f2950a = (long) cursor.getInt(columnIndex);
            bua.b = (long) cursor.getInt(columnIndex2);
            bua.f = cursor.getString(columnIndex3);
            bua.d = cursor.getLong(columnIndex4);
            bua.e = cursor.getLong(columnIndex5);
            if (cursor.getInt(columnIndex6) == 1) {
                z = true;
            } else {
                z = false;
            }
            bua.g = z;
            bua.k = (long) cursor.getInt(columnIndex8);
            bua.j = cursor.getInt(columnIndex9);
            if (cursor.getInt(columnIndex7) == 1) {
                bua.c = 1;
            } else if (cursor.getInt(columnIndex7) == 3) {
                bua.c = 3;
            }
            arrayList.add(bua);
        }
        return arrayList;
    }

    public static String[] c() {
        return (String[]) o.clone();
    }
}
