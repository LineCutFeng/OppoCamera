package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import com.google.common.net.HttpHeaders;
import com.oplus.aiunit.vision.h6n;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.HashMap;
import java.util.List;

/* compiled from: BackupEntry.java */
/* loaded from: classes8.dex */
public final class zj1 {
    public static final String[] y = {"_id", GalleryOpenProvider.COLUMN_MEDIA_ID, "title", GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, "_data", GalleryOpenProvider.COLUMN_DATE_ADD, GalleryOpenProvider.COLUMN_ITEM_MODIFIED, "datetaken", "width", "height", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, "mime_type", "orientation", "media_type", "tagflags", "cshot_id", "duration", "ext_tag_flags"};

    /* renamed from: a  reason: collision with root package name */
    public int f13019a;
    public int b;
    public String c;
    public String d;
    public long e;
    public long f;
    public int g;
    public int h;
    public long i;
    public int j;
    public int k;
    public long l;
    public int m;
    public String n;
    public long o = -1;
    public int p;
    public int q;
    public Long r;
    public long s;
    public String t;
    public long u;
    public String v;
    public String w;
    public String x;

    public static ContentValues a(zj1 zj1) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, zj1.t);
        contentValues.put("title", zj1.c);
        contentValues.put("relative_path", a.t(zj1.n, true));
        contentValues.put("_data", zj1.n);
        long j = zj1.o;
        if (j != -1) {
            contentValues.put("cshot_id", Long.valueOf(j));
        }
        contentValues.put(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, Long.valueOf(zj1.e));
        contentValues.put("bucket_id", Integer.valueOf(zj1.j));
        contentValues.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, zj1.w);
        contentValues.put("mime_type", zj1.v);
        contentValues.put("card_case_type", Integer.valueOf(zj1.p));
        contentValues.put("operation_time", Long.valueOf(System.currentTimeMillis()));
        return contentValues;
    }

    public static ContentValues b(zj1 zj1) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", zj1.c);
        contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, zj1.t);
        contentValues.put("_data", zj1.n);
        contentValues.put("relative_path", a.t(zj1.n, true));
        contentValues.put(GalleryOpenProvider.COLUMN_DATE_ADD, Long.valueOf(zj1.u));
        contentValues.put(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, Long.valueOf(zj1.e));
        contentValues.put("datetaken", Long.valueOf(zj1.f));
        contentValues.put("width", Integer.valueOf(zj1.g));
        contentValues.put("height", Integer.valueOf(zj1.h));
        contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Long.valueOf(zj1.i));
        contentValues.put("mime_type", zj1.v);
        contentValues.put("bucket_id", Integer.valueOf(zj1.j));
        contentValues.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, zj1.w);
        contentValues.put("orientation", Integer.valueOf(zj1.q));
        contentValues.put("latitude", Double.valueOf(0.0d));
        contentValues.put("longitude", Double.valueOf(0.0d));
        contentValues.put("media_type", Integer.valueOf(zj1.k));
        contentValues.put("duration", Integer.valueOf(zj1.m));
        contentValues.put("resolution", zj1.x);
        contentValues.put("mime_type", zj1.v);
        contentValues.remove("_data");
        return contentValues;
    }

    @SuppressLint({HttpHeaders.RANGE})
    public static zj1 c(Cursor cursor, s8d s8d) {
        zj1 zj1 = new zj1();
        zj1.f13019a = cursor.getInt(cursor.getColumnIndex("_id"));
        zj1.b = cursor.getInt(cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID));
        zj1.c = cursor.getString(cursor.getColumnIndex("title"));
        zj1.t = cursor.getString(cursor.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME));
        zj1.d = cursor.getString(cursor.getColumnIndex("_data"));
        zj1.u = cursor.getLong(cursor.getColumnIndex(GalleryOpenProvider.COLUMN_DATE_ADD));
        zj1.e = cursor.getLong(cursor.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_MODIFIED));
        zj1.f = cursor.getLong(cursor.getColumnIndex("datetaken"));
        zj1.g = cursor.getInt(cursor.getColumnIndex("width"));
        zj1.h = cursor.getInt(cursor.getColumnIndex("height"));
        zj1.i = cursor.getLong(cursor.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE));
        zj1.v = cursor.getString(cursor.getColumnIndex("mime_type"));
        zj1.q = cursor.getInt(cursor.getColumnIndex("orientation"));
        zj1.k = cursor.getInt(cursor.getColumnIndex("media_type"));
        zj1.r = Long.valueOf(cursor.getLong(cursor.getColumnIndex("tagflags")));
        zj1.s = cursor.getLong(cursor.getColumnIndex("ext_tag_flags"));
        zj1.l = cursor.getLong(cursor.getColumnIndex("cshot_id"));
        zj1.m = cursor.getInt(cursor.getColumnIndex("duration"));
        zj1.n = f(zj1, s8d);
        return zj1;
    }

    public static String d(fue fue) {
        wmc h = j45.h(fue);
        if (h == null) {
            return "";
        }
        List<qlc> s = h.s();
        String str = null;
        if (s != null && !s.isEmpty()) {
            String w = s.get(0).w();
            if (w != null) {
                str = dg2.k(w);
            }
            if (bi8.f2380a) {
                StringBuilder a2 = yxh.a("getMediaSetPath mediaPath: ", str, " mediaName: ");
                a2.append(h.E());
                kg8.d("BackupEntry", a2.toString());
            }
        }
        if (g(str) || OplusEnvironment.r(fue.toString())) {
            return dg2.i(fue.b);
        }
        return OplusEnvironment.g() + str;
    }

    public static String e(String str) {
        if (g(str)) {
            return "";
        }
        String[] a2 = OplusEnvironment.a();
        for (String str2 : a2) {
            if (str.startsWith(str2)) {
                return str.substring(str2.length(), str.length());
            }
        }
        return "";
    }

    public static String f(zj1 zj1, s8d s8d) {
        String str;
        String str2;
        String substring;
        int lastIndexOf;
        String str3 = zj1.d;
        String str4 = s8d.f;
        boolean g = g(str4);
        String str5 = s8d.c;
        String str6 = "";
        String str7 = s8d.d;
        if (!g && !g(str7)) {
            str = OplusEnvironment.j(str7);
        } else if (!g(str5)) {
            str = OplusEnvironment.g();
        } else {
            str = str6;
        }
        if (g(str)) {
            str = OplusEnvironment.j(str3);
        }
        if (m65.I(zj1.l)) {
            boolean g2 = g(str5);
            boolean z = s8d.e;
            if (g2 && !z) {
                kg8.e("BackupEntry", "getTargetPath, release cshot", null);
                if (!g(str7)) {
                    zj1.w = str7.substring(str7.lastIndexOf(tt7.c) + 1);
                    str2 = eq.a(str, e(str7));
                    zj1.j = a.e(str2);
                    zj1.o = 0;
                } else {
                    kg8.K("BackupEntry", "getTargetPath, albumPath is empty!", null);
                    return null;
                }
            } else if (zj1.l == ((long) m65.r(zj1.d))) {
                kg8.e("BackupEntry", "getCShotPath, keep flat cshot", null);
                if (z) {
                    str2 = oj5.i.b(str);
                    zj1.w = str7.substring(str7.lastIndexOf(tt7.c) + 1);
                } else {
                    str2 = avj.e(str4, str, str5);
                    zj1.w = str5;
                }
                zj1.j = a.e(str2);
                StringBuilder a2 = wdo.a(str2);
                a2.append(tt7.c);
                a2.append(a.o(zj1.d));
                zj1.o = (long) m65.r(a2.toString());
            } else {
                kg8.e("BackupEntry", "getCShotPath, keep cshot", null);
                HashMap<Long, Long> hashMap = s8d.g;
                if (hashMap == null || hashMap.isEmpty() || !hashMap.containsKey(Long.valueOf(zj1.l))) {
                    String str8 = zj1.d;
                    String str9 = tt7.c;
                    int lastIndexOf2 = str8.lastIndexOf(str9);
                    if (lastIndexOf2 > 0 && (lastIndexOf = (substring = zj1.d.substring(0, lastIndexOf2)).lastIndexOf(str9)) > 0) {
                        str6 = substring.substring(lastIndexOf + 1);
                    }
                    zj1.w = str6;
                } else {
                    long longValue = hashMap.get(Long.valueOf(zj1.l)).longValue();
                    kg8.e("BackupEntry", "getCShotPath, update cshot time " + longValue, null);
                    zj1.w = String.valueOf(longValue);
                }
                if (z) {
                    str2 = oj5.j.h(str, zj1.w);
                } else {
                    StringBuilder a3 = wdo.a(str5);
                    String str10 = tt7.c;
                    mu4.c(a3, str10, "Cshot", str10);
                    a3.append(zj1.w);
                    str2 = avj.e(str4, str, a3.toString());
                }
                int e = a.e(str2);
                zj1.j = e;
                zj1.o = (long) e;
            }
        } else if (!g(str5)) {
            zj1.w = str5;
            str2 = avj.e(str4, str, str5);
            zj1.j = a.e(str2);
        } else if (!g(str7)) {
            zj1.w = str7.substring(str7.lastIndexOf(tt7.c) + 1, str7.length());
            str2 = eq.a(str, e(str7));
            zj1.j = a.e(str2);
        } else {
            kg8.K("BackupEntry", "getTargetPath, albumPath is empty!", null);
            return null;
        }
        StringBuilder a4 = wdo.a(str2);
        a4.append(tt7.c);
        a4.append(a.o(zj1.d));
        return a4.toString();
    }

    public static boolean g(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }
        return false;
    }

    public static zj1 h(qlc qlc, s8d s8d) {
        zj1 zj1 = new zj1();
        zj1.b = qlc.F();
        zj1.d = qlc.w();
        zj1.u = qlc.l;
        zj1.e = qlc.p();
        zj1.f = qlc.q();
        zj1.g = qlc.R();
        zj1.h = qlc.y();
        zj1.i = qlc.x();
        zj1.v = qlc.H();
        zj1.q = qlc.K();
        zj1.k = qlc.G();
        zj1.r = Long.valueOf(qlc.Q());
        zj1.s = qlc.u();
        zj1.l = qlc.n();
        zj1.m = qlc.s();
        zj1.j = qlc.r;
        zj1.w = qlc.s;
        zj1.x = qlc.v;
        zj1.c = qlc.J();
        String f = f(zj1, s8d);
        zj1.n = f;
        zj1.t = a.m(f);
        return zj1;
    }

    public final void i(String str) {
        try {
            String o = a.o(str);
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = 14;
            aVar.g = "_data == \"" + this.d + "\"";
            aVar.f = new yj1(str);
            if (new h6n(aVar).a().intValue() > 0) {
                this.n = str;
                this.t = o;
            }
        } catch (Exception e) {
            r6o.a("updateTargetPath, error: ", e, "BackupEntry", null);
        }
    }
}
