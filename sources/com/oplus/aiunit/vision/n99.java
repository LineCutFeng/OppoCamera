package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.ArrayList;

/* compiled from: GroupInfo.java */
/* loaded from: classes9.dex */
public final class n99 {

    /* renamed from: a  reason: collision with root package name */
    public String f7496a;
    public long b;
    public int c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public String h;
    public boolean i;

    public static ArrayList<n99> a(Cursor cursor) {
        ArrayList<n99> arrayList = new ArrayList<>();
        int columnIndex = cursor.getColumnIndex("group_id");
        int columnIndex2 = cursor.getColumnIndex("group_name");
        int columnIndex3 = cursor.getColumnIndex("group_visible");
        int columnIndex4 = cursor.getColumnIndex("num_all_faces");
        int columnIndex5 = cursor.getColumnIndex("is_manual");
        int columnIndex6 = cursor.getColumnIndex("manual_date");
        while (cursor.moveToNext()) {
            n99 n99 = new n99();
            n99.b = cursor.getLong(columnIndex);
            n99.f7496a = cursor.getString(columnIndex2);
            n99.c = cursor.getInt(columnIndex3);
            n99.f = cursor.getInt(columnIndex4);
            boolean z = true;
            if (cursor.getInt(columnIndex5) != 1) {
                z = false;
            }
            n99.d = z;
            n99.e = cursor.getLong(columnIndex6);
            arrayList.add(n99);
        }
        return arrayList;
    }

    public static ArrayList<n99> b(Cursor cursor) {
        boolean z;
        ArrayList<n99> arrayList = new ArrayList<>();
        int columnIndex = cursor.getColumnIndex("group_id");
        int columnIndex2 = cursor.getColumnIndex("group_name");
        int columnIndex3 = cursor.getColumnIndex("group_visible");
        int columnIndex4 = cursor.getColumnIndex("is_manual");
        int columnIndex5 = cursor.getColumnIndex("manual_date");
        int columnIndex6 = cursor.getColumnIndex("relation_type");
        int columnIndex7 = cursor.getColumnIndex("custom_relation");
        int columnIndex8 = cursor.getColumnIndex("is_hide");
        while (cursor.moveToNext()) {
            n99 n99 = new n99();
            n99.b = cursor.getLong(columnIndex);
            n99.f7496a = cursor.getString(columnIndex2);
            n99.c = cursor.getInt(columnIndex3);
            boolean z2 = false;
            if (cursor.getInt(columnIndex4) == 1) {
                z = true;
            } else {
                z = false;
            }
            n99.d = z;
            n99.e = cursor.getLong(columnIndex5);
            n99.g = cursor.getInt(columnIndex6);
            n99.h = cursor.getString(columnIndex7);
            if (cursor.getInt(columnIndex8) == 1) {
                z2 = true;
            }
            n99.i = z2;
            arrayList.add(n99);
        }
        return arrayList;
    }
}
