package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.text.TextUtils;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.NearFieldEvent;
import com.oplus.gallery.foundation.util.systemcore.TemperatureThreshold;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Optional;
import java.util.regex.Pattern;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: GeoCacheService.java */
/* loaded from: classes8.dex */
public final class hw8 {
    public static final Object c = new Object();
    public static final String[] d = {"gps_key", "latitude", "longitude"};
    public static final sw8 e = new sw8();

    /* renamed from: a  reason: collision with root package name */
    public final Context f5249a;
    public final nw8 b;

    public hw8(Context context) {
        this.f5249a = null;
        this.b = null;
        this.f5249a = context;
        this.b = new nw8(context);
    }

    public static Cursor b() {
        String str = cjj.f2821a;
        String[] strArr = {"_id", GalleryOpenProvider.COLUMN_MEDIA_ID, "_data", "media_type", "datetaken", "latitude", "longitude", "gps_key"};
        Pattern pattern = m65.f7057a;
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = strArr;
        aVar.g = "((cshot_id = 0 ) OR _id IN ( SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data))) AND gps_key > 0 ";
        aVar.h = null;
        aVar.k = "datetaken DESC, _id DESC";
        aVar.m = new e93();
        try {
            return (Cursor) j35.b.c(new ebi(aVar));
        } catch (Exception e2) {
            r6o.a("queryGpsCursorFromMediaDB, Exception is ", e2, "GeoCacheService", null);
            return null;
        }
    }

    public static void d(Context context) {
        if (!uul.b(TemperatureThreshold.TEMPERATURE_ALLOW_GEO_LEVEL)) {
            kg8.G(3, "GeoCacheService", "The temperature is too high. Block the Geo job schedule.");
            return;
        }
        BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new dw8(context.getApplicationContext(), 0));
    }

    public final ArrayList a() {
        SQLException e2;
        Throwable th;
        int i;
        Pattern pattern;
        nw8 nw8 = this.b;
        synchronized (nw8) {
            nw8.a();
        }
        StringBuilder sb = new StringBuilder(" SELECT country, province, city, _id, media_id, datetaken, media_type, count(*) AS count FROM ( SELECT country, province, city, local_media._id, media_id, datetaken, media_type FROM local_media INNER JOIN geo_route ON local_media.gps_key = geo_route.gps_key WHERE ");
        String str = cjj.f2821a;
        sb.append("local_media.gps_key> 0 AND (invalid IN (0,4)) AND " + m65.q("local_media") + " AND ((cshot_id = 0 ) OR local_media._id IN ( SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data)))");
        sb.append(") GROUP BY city HAVING datetaken =  MAX (datetaken) ORDER BY count DESC");
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.f = sb.toString();
        ArrayList arrayList = null;
        aVar.g = null;
        aVar.h = new e93();
        try {
            Cursor cursor = (Cursor) j35.b.d(new gfi(aVar));
            if (cursor != null) {
                try {
                    if (cursor.getCount() != 0) {
                        Pattern pattern2 = xij.f12138a;
                        int columnIndex = cursor.getColumnIndex("country");
                        int columnIndex2 = cursor.getColumnIndex(NearFieldEvent.BUNDLE_KEY_PROVINCE);
                        int columnIndex3 = cursor.getColumnIndex(NearFieldEvent.BUNDLE_KEY_CITY);
                        int columnIndex4 = cursor.getColumnIndex("_id");
                        int columnIndex5 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                        int columnIndex6 = cursor.getColumnIndex("media_type");
                        int columnIndex7 = cursor.getColumnIndex("datetaken");
                        int columnIndex8 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_COUNT);
                        ArrayList arrayList2 = new ArrayList(cursor.getCount());
                        while (cursor.moveToNext()) {
                            try {
                                String string = cursor.getString(columnIndex3);
                                String str2 = (String) Optional.ofNullable(cursor.getString(columnIndex2)).orElse("");
                                String str3 = (String) Optional.ofNullable(cursor.getString(columnIndex)).orElse("");
                                if (TextUtils.isEmpty(string)) {
                                    kg8.f("GeoCacheService", null, new ew8());
                                    pattern = pattern2;
                                    i = columnIndex;
                                } else {
                                    i = columnIndex;
                                    fyb fyb = new fyb();
                                    fyb.f4340a = pattern2.matcher(string).replaceAll("").trim();
                                    fyb.b = pattern2.matcher(str2).replaceAll("").trim();
                                    pattern2.matcher(str3).replaceAll("").getClass();
                                    fyb.e = cursor.getInt(columnIndex8);
                                    tw4 tw4 = new tw4();
                                    tw4.c = cursor.getInt(columnIndex6);
                                    tw4.b = cursor.getInt(columnIndex4);
                                    tw4.f5943a = cursor.getInt(columnIndex5);
                                    pattern = pattern2;
                                    tw4.d = (long) cursor.getInt(columnIndex7);
                                    fyb.d = tw4;
                                    arrayList2.add(fyb);
                                }
                                pattern2 = pattern;
                                columnIndex = i;
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    cursor.close();
                                    throw th;
                                }
                            }
                        }
                        try {
                            cursor.close();
                            return arrayList2;
                        } catch (SQLException e3) {
                            e2 = e3;
                            arrayList = arrayList2;
                            kg8.q("GeoCacheService", e2, new fw8(0));
                            return arrayList;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            if (cursor == null) {
                return null;
            }
            try {
                cursor.close();
                return null;
            } catch (SQLException e4) {
                e2 = e4;
                arrayList = null;
                kg8.q("GeoCacheService", e2, new fw8(0));
                return arrayList;
            }
        } catch (SQLException e5) {
            e2 = e5;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00a9, code lost:
        r8.close();
     */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00ef  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList c(java.util.List r18, java.util.LinkedList r19) {
        /*
        // Method dump skipped, instructions count: 291
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hw8.c(java.util.List, java.util.LinkedList):java.util.ArrayList");
    }

    public final void e(LinkedList linkedList) {
        Iterator it;
        SQLException e2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (this.f5249a != null) {
            long currentTimeMillis = System.currentTimeMillis();
            synchronized (c) {
                nw8 nw8 = this.b;
                synchronized (nw8) {
                    nw8.a();
                }
                Iterator it2 = linkedList.iterator();
                while (it2.hasNext()) {
                    h89 h89 = (h89) it2.next();
                    double d2 = h89.c;
                    double d3 = h89.d;
                    long j = h89.f4964a;
                    eq4 eq4 = h89.b;
                    try {
                        String c2 = eq4.c();
                        String g = eq4.g();
                        String a2 = eq4.a(false);
                        String d4 = eq4.d(false);
                        String h = eq4.h(false);
                        it = it2;
                        try {
                            String str7 = eq4.b.get(6);
                            Object[] objArr = new Object[6];
                            if (c2 == null) {
                                str = "";
                            } else {
                                str = c2;
                            }
                            objArr[0] = str;
                            if (g == null) {
                                str2 = "";
                            } else {
                                str2 = g;
                            }
                            objArr[1] = str2;
                            if (a2 == null) {
                                str3 = "";
                            } else {
                                str3 = a2;
                            }
                            objArr[2] = str3;
                            if (d4 == null) {
                                str4 = "";
                            } else {
                                str4 = d4;
                            }
                            objArr[3] = str4;
                            if (h == null) {
                                str5 = "";
                            } else {
                                str5 = h;
                            }
                            objArr[4] = str5;
                            if (str7 == null) {
                                str6 = "";
                            } else {
                                str6 = str7;
                            }
                            objArr[5] = str6;
                            String format = String.format("%s, %s, %s, %s, %s, %s", objArr);
                            this.b.getClass();
                            nw8.e(d2, d3, j, c2, g, a2, d4, h, str7, format);
                        } catch (SQLException e3) {
                            e2 = e3;
                            kg8.o("GeoCacheService", "failed to writeGeoBatch, SQLException is  ", e2);
                            it2 = it;
                        }
                    } catch (SQLException e4) {
                        e2 = e4;
                        it = it2;
                    }
                    it2 = it;
                }
            }
            kg8.F("GeoCacheService", String.format(Locale.ENGLISH, "[writeGeoBatch] Batch write %d records to GeoCache, duration: %dms", Integer.valueOf(linkedList.size()), yj3.a(currentTimeMillis)));
        }
    }
}
