package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TravelImageInfo.kt */
/* loaded from: classes8.dex */
public final class zzm extends cq1 {
    public long p;
    public long q;
    public int s;
    public float t;
    public int u;
    public int v;
    public long x;
    public String o = "";
    public String r = "";
    public String w = "";

    /* compiled from: TravelImageInfo.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static ArrayList a(Cursor cursor) {
            boolean z;
            ArrayList a2 = pf0.a(cursor, "cursor");
            int columnIndex = cursor.getColumnIndex("datetaken");
            int columnIndex2 = cursor.getColumnIndex("_data");
            int columnIndex3 = cursor.getColumnIndex("relative_path");
            int columnIndex4 = cursor.getColumnIndex("media_type");
            int columnIndex5 = cursor.getColumnIndex("invalid");
            int columnIndex6 = cursor.getColumnIndex("is_trashed");
            while (cursor.moveToNext()) {
                if (!com.oplus.gallery.standard_lib.file.utils.a.G(cursor.getString(columnIndex3))) {
                    zzm zzm = new zzm();
                    zzm.x = cursor.getLong(columnIndex);
                    zzm.f = cursor.getString(columnIndex2);
                    zzm.c = cursor.getInt(columnIndex4);
                    boolean z2 = false;
                    if (cursor.getInt(columnIndex5) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zzm.g = z;
                    if (cursor.getInt(columnIndex6) == 1) {
                        z2 = true;
                    }
                    zzm.h = z2;
                    a2.add(zzm);
                }
            }
            return a2;
        }

        public static ArrayList b(String str, String str2, long j, long j2, Cursor cursor) {
            boolean z;
            Intrinsics.checkNotNullParameter(str, "travelId");
            Intrinsics.checkNotNullParameter(str2, "travelDestination");
            Intrinsics.checkNotNullParameter(cursor, "cursor");
            ArrayList arrayList = new ArrayList();
            int columnIndex = cursor.getColumnIndex("_data");
            int columnIndex2 = cursor.getColumnIndex("relative_path");
            int columnIndex3 = cursor.getColumnIndex("media_type");
            int columnIndex4 = cursor.getColumnIndex("invalid");
            int columnIndex5 = cursor.getColumnIndex("is_trashed");
            while (cursor.moveToNext()) {
                if (!com.oplus.gallery.standard_lib.file.utils.a.G(cursor.getString(columnIndex2))) {
                    zzm zzm = new zzm();
                    zzm.f = cursor.getString(columnIndex);
                    zzm.c = cursor.getInt(columnIndex3);
                    boolean z2 = false;
                    if (cursor.getInt(columnIndex4) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zzm.g = z;
                    if (cursor.getInt(columnIndex5) == 1) {
                        z2 = true;
                    }
                    zzm.h = z2;
                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                    zzm.o = str2;
                    zzm.p = j;
                    zzm.q = j2;
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    zzm.r = str;
                    arrayList.add(zzm);
                }
            }
            return arrayList;
        }

        public static ArrayList c(Cursor cursor) {
            boolean z;
            ArrayList a2 = pf0.a(cursor, "cursor");
            int columnIndex = cursor.getColumnIndex("_id");
            int columnIndex2 = cursor.getColumnIndex("_data");
            int columnIndex3 = cursor.getColumnIndex("media_type");
            int columnIndex4 = cursor.getColumnIndex("invalid");
            int columnIndex5 = cursor.getColumnIndex("is_trashed");
            int columnIndex6 = cursor.getColumnIndex("order_type");
            int columnIndex7 = cursor.getColumnIndex("travel_destination");
            int columnIndex8 = cursor.getColumnIndex("travel_start_time");
            int columnIndex9 = cursor.getColumnIndex("travel_end_time");
            int columnIndex10 = cursor.getColumnIndex("travel_id");
            int columnIndex11 = cursor.getColumnIndex("score");
            int columnIndex12 = cursor.getColumnIndex("is_default_cover");
            int columnIndex13 = cursor.getColumnIndex("is_current_cover");
            int columnIndex14 = cursor.getColumnIndex("model_version");
            while (cursor.moveToNext()) {
                zzm zzm = new zzm();
                zzm.f2950a = cursor.getLong(columnIndex);
                zzm.f = cursor.getString(columnIndex2);
                zzm.c = cursor.getInt(columnIndex3);
                boolean z2 = true;
                if (cursor.getInt(columnIndex4) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                zzm.g = z;
                if (cursor.getInt(columnIndex5) != 1) {
                    z2 = false;
                }
                zzm.h = z2;
                zzm.s = cursor.getInt(columnIndex6);
                zzm.o = v61.b(cursor, columnIndex7, "getString(...)", "<set-?>");
                zzm.p = cursor.getLong(columnIndex8);
                zzm.q = cursor.getLong(columnIndex9);
                zzm.r = v61.b(cursor, columnIndex10, "getString(...)", "<set-?>");
                zzm.t = cursor.getFloat(columnIndex11);
                zzm.u = cursor.getInt(columnIndex12);
                zzm.v = cursor.getInt(columnIndex13);
                zzm.w = v61.b(cursor, columnIndex14, "getString(...)", "<set-?>");
                a2.add(zzm);
                columnIndex14 = columnIndex14;
                a2 = a2;
                columnIndex2 = columnIndex2;
                columnIndex13 = columnIndex13;
                columnIndex = columnIndex;
            }
            return a2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzm.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.areEqual(this.f, ((zzm) obj).f);
    }

    public final int hashCode() {
        return this.f.hashCode();
    }
}
