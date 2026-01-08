package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import java.util.ArrayList;

/* compiled from: LabelInfo.java */
/* loaded from: classes8.dex */
public final class sib extends bua {
    public int p;
    public int q;
    public float r;

    public static ContentValues d(sib sib) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", sib.f);
        contentValues.put("invalid", Boolean.valueOf(sib.g));
        contentValues.put("is_recycled", Boolean.valueOf(sib.h));
        contentValues.put("scene_id", Integer.valueOf(sib.q));
        contentValues.put("score", Float.valueOf(sib.r));
        contentValues.put("is_sync", (Integer) 0);
        int i = sib.c;
        if (i == 1) {
            contentValues.put("media_type", (Integer) 1);
        } else if (i == 3) {
            contentValues.put("media_type", (Integer) 3);
        }
        return contentValues;
    }

    public static ArrayList<sib> e(Cursor cursor) {
        boolean z;
        ArrayList<sib> arrayList = new ArrayList<>();
        int columnIndex = cursor.getColumnIndex("_id");
        int columnIndex2 = cursor.getColumnIndex("_data");
        int columnIndex3 = cursor.getColumnIndex("invalid");
        int columnIndex4 = cursor.getColumnIndex("scene_id");
        int columnIndex5 = cursor.getColumnIndex("is_recycled");
        while (cursor.moveToNext()) {
            sib sib = new sib();
            sib.p = cursor.getInt(columnIndex);
            sib.q = cursor.getInt(columnIndex4);
            sib.f = cursor.getString(columnIndex2);
            boolean z2 = false;
            if (cursor.getInt(columnIndex3) == 1) {
                z = true;
            } else {
                z = false;
            }
            sib.g = z;
            if (cursor.getInt(columnIndex5) == 1) {
                z2 = true;
            }
            sib.h = z2;
            arrayList.add(sib);
        }
        return arrayList;
    }
}
