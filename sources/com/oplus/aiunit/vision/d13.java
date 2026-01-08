package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.NearFieldEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* compiled from: CaptionImageInfo.kt */
/* loaded from: classes9.dex */
public final class d13 extends cq1 {
    public long x;
    public String o = "";
    public String p = "";
    public String q = "";
    public String r = "";
    public String s = "";
    public String t = "";
    public String u = "";
    public String v = "";
    public String w = "";
    public String y = "";
    public String z = "";
    public String A = "";

    /* compiled from: CaptionImageInfo.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        @JvmStatic
        public static LinkedHashMap a(Cursor cursor) {
            int i;
            int i2;
            String str;
            int i3;
            int i4;
            String str2;
            int i5;
            int i6;
            String str3;
            String str4;
            int i7;
            String str5;
            Cursor cursor2 = cursor;
            Intrinsics.checkNotNullParameter(cursor2, "cursor");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int columnIndex = cursor2.getColumnIndex("local_media_table_id");
            int columnIndex2 = cursor2.getColumnIndex("festival");
            int columnIndex3 = cursor2.getColumnIndex("gps_key");
            int columnIndex4 = cursor2.getColumnIndex("poi_name");
            int columnIndex5 = cursor2.getColumnIndex("scan_state");
            int columnIndex6 = cursor2.getColumnIndex("caption_content0");
            int columnIndex7 = cursor2.getColumnIndex("caption_content1");
            int columnIndex8 = cursor2.getColumnIndex("caption_content2");
            int columnIndex9 = cursor2.getColumnIndex("caption_content3");
            int columnIndex10 = cursor2.getColumnIndex("embedding_content0");
            int columnIndex11 = cursor2.getColumnIndex("embedding_content1");
            int columnIndex12 = cursor2.getColumnIndex("embedding_content2");
            int columnIndex13 = cursor2.getColumnIndex("embedding_content3");
            int columnIndex14 = cursor2.getColumnIndex("embedding_version");
            int columnIndex15 = cursor2.getColumnIndex("country");
            int columnIndex16 = cursor2.getColumnIndex(NearFieldEvent.BUNDLE_KEY_PROVINCE);
            int columnIndex17 = cursor2.getColumnIndex(NearFieldEvent.BUNDLE_KEY_CITY);
            int columnIndex18 = cursor2.getColumnIndex("district");
            while (cursor.moveToNext()) {
                d13 d13 = new d13();
                d13.f2950a = (long) cursor2.getInt(columnIndex);
                d13.w = v61.b(cursor2, columnIndex2, "getString(...)", "<set-?>");
                d13.x = cursor2.getLong(columnIndex3);
                d13.z = v61.b(cursor2, columnIndex4, "getString(...)", "<set-?>");
                d13.m = cursor2.getInt(columnIndex5);
                d13.o = v61.b(cursor2, columnIndex6, "getString(...)", "<set-?>");
                d13.p = v61.b(cursor2, columnIndex7, "getString(...)", "<set-?>");
                d13.q = v61.b(cursor2, columnIndex8, "getString(...)", "<set-?>");
                d13.r = v61.b(cursor2, columnIndex9, "getString(...)", "<set-?>");
                d13.s = v61.b(cursor2, columnIndex10, "getString(...)", "<set-?>");
                d13.t = v61.b(cursor2, columnIndex11, "getString(...)", "<set-?>");
                d13.u = v61.b(cursor2, columnIndex12, "getString(...)", "<set-?>");
                d13.v = v61.b(cursor2, columnIndex13, "getString(...)", "<set-?>");
                d13.A = v61.b(cursor2, columnIndex14, "getString(...)", "<set-?>");
                String string = cursor2.getString(columnIndex15);
                String str6 = "";
                if (string == null) {
                    i = columnIndex3;
                    i2 = columnIndex16;
                    str = str6;
                } else {
                    str = string;
                    i = columnIndex3;
                    i2 = columnIndex16;
                }
                String string2 = cursor2.getString(i2);
                if (string2 == null) {
                    i3 = columnIndex4;
                    i4 = columnIndex17;
                    str2 = str6;
                } else {
                    str2 = string2;
                    i3 = columnIndex4;
                    i4 = columnIndex17;
                }
                String string3 = cursor2.getString(i4);
                if (string3 == null) {
                    i5 = columnIndex5;
                    i6 = columnIndex18;
                    str3 = str6;
                } else {
                    str3 = string3;
                    i5 = columnIndex5;
                    i6 = columnIndex18;
                }
                String string4 = cursor2.getString(i6);
                if (string4 == null) {
                    str4 = str6;
                } else {
                    str4 = string4;
                }
                if (!Intrinsics.areEqual(str, str6)) {
                    i7 = i6;
                    if (Intrinsics.areEqual(str, "中国")) {
                        str5 = str2 + IOUtils.DIR_SEPARATOR_UNIX + str3 + IOUtils.DIR_SEPARATOR_UNIX + str4;
                    } else {
                        str5 = str + IOUtils.DIR_SEPARATOR_UNIX + str2 + IOUtils.DIR_SEPARATOR_UNIX + str3 + IOUtils.DIR_SEPARATOR_UNIX + str4;
                    }
                    str6 = str5;
                } else {
                    i7 = i6;
                }
                Intrinsics.checkNotNullParameter(str6, "<set-?>");
                d13.y = str6;
                linkedHashMap.put(Long.valueOf(d13.f2950a), d13);
                cursor2 = cursor;
                columnIndex3 = i;
                columnIndex4 = i3;
                columnIndex5 = i5;
                columnIndex18 = i7;
                columnIndex14 = columnIndex14;
                columnIndex = columnIndex;
                columnIndex2 = columnIndex2;
                columnIndex16 = i2;
                columnIndex17 = i4;
                columnIndex15 = columnIndex15;
                columnIndex13 = columnIndex13;
            }
            kg8.c("CaptionImageInfo", 3, new z03(linkedHashMap));
            return linkedHashMap;
        }

        @JvmStatic
        public static LinkedHashMap b(Cursor cursor, HashMap hashMap) {
            int i;
            String str;
            String str2;
            int i2;
            int i3;
            int i4;
            int i5;
            LinkedHashMap linkedHashMap;
            Cursor cursor2 = cursor;
            HashMap hashMap2 = hashMap;
            Intrinsics.checkNotNullParameter(cursor2, "cursor");
            Intrinsics.checkNotNullParameter(hashMap2, "poiMap");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            int columnIndex = cursor2.getColumnIndex("local_media_table_id");
            int columnIndex2 = cursor2.getColumnIndex("festival");
            int columnIndex3 = cursor2.getColumnIndex("gps_key");
            int columnIndex4 = cursor2.getColumnIndex("location");
            int columnIndex5 = cursor2.getColumnIndex("poi_name");
            int columnIndex6 = cursor2.getColumnIndex("scan_state");
            int columnIndex7 = cursor2.getColumnIndex("caption_content0");
            int columnIndex8 = cursor2.getColumnIndex("caption_content1");
            int columnIndex9 = cursor2.getColumnIndex("caption_content2");
            int columnIndex10 = cursor2.getColumnIndex("caption_content3");
            int columnIndex11 = cursor2.getColumnIndex("embedding_content0");
            int columnIndex12 = cursor2.getColumnIndex("embedding_content1");
            int columnIndex13 = cursor2.getColumnIndex("embedding_content2");
            LinkedHashMap linkedHashMap3 = linkedHashMap2;
            int columnIndex14 = cursor2.getColumnIndex("embedding_content3");
            int columnIndex15 = cursor2.getColumnIndex("embedding_version");
            int columnIndex16 = cursor2.getColumnIndex("poi_id");
            while (cursor.moveToNext()) {
                d13 d13 = new d13();
                String string = cursor2.getString(columnIndex5);
                if (string == null) {
                    i = columnIndex12;
                    str = "";
                } else {
                    str = string;
                    i = columnIndex12;
                }
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                d13.z = str;
                int i6 = cursor2.getInt(columnIndex16);
                if (i6 == 0 || (str2 = (String) hashMap2.get(Integer.valueOf(i6))) == null) {
                    str2 = "";
                }
                if (Intrinsics.areEqual(d13.z, str2)) {
                    i3 = columnIndex16;
                    i2 = columnIndex;
                    linkedHashMap = linkedHashMap3;
                    i5 = columnIndex14;
                    i4 = columnIndex15;
                } else {
                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                    d13.z = str2;
                    i3 = columnIndex16;
                    d13.f2950a = (long) cursor2.getInt(columnIndex);
                    d13.w = v61.b(cursor2, columnIndex2, "getString(...)", "<set-?>");
                    i2 = columnIndex;
                    d13.x = cursor2.getLong(columnIndex3);
                    d13.y = v61.b(cursor2, columnIndex4, "getString(...)", "<set-?>");
                    d13.m = cursor2.getInt(columnIndex6);
                    d13.o = v61.b(cursor2, columnIndex7, "getString(...)", "<set-?>");
                    d13.p = v61.b(cursor2, columnIndex8, "getString(...)", "<set-?>");
                    d13.q = v61.b(cursor2, columnIndex9, "getString(...)", "<set-?>");
                    d13.r = v61.b(cursor2, columnIndex10, "getString(...)", "<set-?>");
                    d13.s = v61.b(cursor2, columnIndex11, "getString(...)", "<set-?>");
                    d13.t = v61.b(cursor2, i, "getString(...)", "<set-?>");
                    d13.u = v61.b(cursor2, columnIndex13, "getString(...)", "<set-?>");
                    i5 = columnIndex14;
                    d13.v = v61.b(cursor2, i5, "getString(...)", "<set-?>");
                    i4 = columnIndex15;
                    d13.A = v61.b(cursor2, i4, "getString(...)", "<set-?>");
                    linkedHashMap = linkedHashMap3;
                    linkedHashMap.put(Long.valueOf(d13.f2950a), d13);
                }
                cursor2 = cursor;
                linkedHashMap3 = linkedHashMap;
                columnIndex14 = i5;
                columnIndex15 = i4;
                columnIndex16 = i3;
                columnIndex13 = columnIndex13;
                columnIndex12 = i;
                columnIndex = i2;
                columnIndex5 = columnIndex5;
                hashMap2 = hashMap;
            }
            kg8.c("CaptionImageInfo", 3, new a13(linkedHashMap3));
            return linkedHashMap3;
        }

        @JvmStatic
        public static ArrayList c(Cursor cursor) {
            ArrayList a2 = pf0.a(cursor, "cursor");
            int columnIndex = cursor.getColumnIndex("local_media_table_id");
            int columnIndex2 = cursor.getColumnIndex("festival");
            int columnIndex3 = cursor.getColumnIndex("gps_key");
            int columnIndex4 = cursor.getColumnIndex("location");
            int columnIndex5 = cursor.getColumnIndex("poi_name");
            int columnIndex6 = cursor.getColumnIndex("scan_state");
            int columnIndex7 = cursor.getColumnIndex("caption_content0");
            int columnIndex8 = cursor.getColumnIndex("caption_content1");
            int columnIndex9 = cursor.getColumnIndex("caption_content2");
            int columnIndex10 = cursor.getColumnIndex("caption_content3");
            int columnIndex11 = cursor.getColumnIndex("embedding_content0");
            int columnIndex12 = cursor.getColumnIndex("embedding_content1");
            int columnIndex13 = cursor.getColumnIndex("embedding_content2");
            int columnIndex14 = cursor.getColumnIndex("embedding_content3");
            int columnIndex15 = cursor.getColumnIndex("embedding_version");
            while (cursor.moveToNext()) {
                d13 d13 = new d13();
                d13.f2950a = (long) cursor.getInt(columnIndex);
                d13.w = v61.b(cursor, columnIndex2, "getString(...)", "<set-?>");
                d13.x = cursor.getLong(columnIndex3);
                d13.y = v61.b(cursor, columnIndex4, "getString(...)", "<set-?>");
                d13.z = v61.b(cursor, columnIndex5, "getString(...)", "<set-?>");
                d13.m = cursor.getInt(columnIndex6);
                d13.o = v61.b(cursor, columnIndex7, "getString(...)", "<set-?>");
                d13.p = v61.b(cursor, columnIndex8, "getString(...)", "<set-?>");
                d13.q = v61.b(cursor, columnIndex9, "getString(...)", "<set-?>");
                d13.r = v61.b(cursor, columnIndex10, "getString(...)", "<set-?>");
                d13.s = v61.b(cursor, columnIndex11, "getString(...)", "<set-?>");
                d13.t = v61.b(cursor, columnIndex12, "getString(...)", "<set-?>");
                d13.u = v61.b(cursor, columnIndex13, "getString(...)", "<set-?>");
                d13.v = v61.b(cursor, columnIndex14, "getString(...)", "<set-?>");
                d13.A = v61.b(cursor, columnIndex15, "getString(...)", "<set-?>");
                a2.add(d13);
                columnIndex15 = columnIndex15;
                columnIndex14 = columnIndex14;
                columnIndex13 = columnIndex13;
                columnIndex = columnIndex;
                columnIndex2 = columnIndex2;
            }
            kg8.c("CaptionImageInfo", 3, new b13(a2));
            return a2;
        }

        @JvmStatic
        public static LinkedHashMap d(Cursor cursor) {
            boolean z;
            Intrinsics.checkNotNullParameter(cursor, "cursor");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (cursor.getCount() == 0) {
                return linkedHashMap;
            }
            int columnIndex = cursor.getColumnIndex("_id");
            int columnIndex2 = cursor.getColumnIndex("_data");
            int columnIndex3 = cursor.getColumnIndex("datetaken");
            int columnIndex4 = cursor.getColumnIndex("invalid");
            int columnIndex5 = cursor.getColumnIndex("is_trashed");
            int columnIndex6 = cursor.getColumnIndex("gps_key");
            while (cursor.moveToNext()) {
                d13 d13 = new d13();
                d13.f2950a = (long) cursor.getInt(columnIndex);
                d13.f = cursor.getString(columnIndex2);
                d13.e = cursor.getLong(columnIndex3);
                boolean z2 = false;
                if (cursor.getInt(columnIndex4) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                d13.g = z;
                if (cursor.getInt(columnIndex5) == 1) {
                    z2 = true;
                }
                d13.h = z2;
                d13.x = cursor.getLong(columnIndex6);
                linkedHashMap.put(Long.valueOf(d13.f2950a), d13);
            }
            kg8.c("CaptionImageInfo", 3, new c13(linkedHashMap));
            return linkedHashMap;
        }
    }

    public final String a(int i) {
        if (i == 0) {
            return this.o;
        }
        if (i == 1) {
            return this.p;
        }
        if (i == 2) {
            return this.q;
        }
        if (i != 3) {
            return "";
        }
        return this.r;
    }

    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        int i = 0;
        while (i < 4 && !StringsKt.isBlank(a(i))) {
            if (i == 0) {
                this.s = vdo.a(new StringBuilder(), this.s, str);
            } else if (i == 1) {
                this.t = vdo.a(new StringBuilder(), this.t, str);
            } else if (i == 2) {
                this.u = vdo.a(new StringBuilder(), this.u, str);
            } else if (i == 3) {
                this.v = vdo.a(new StringBuilder(), this.v, str);
            }
            i++;
        }
    }
}
