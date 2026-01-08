package com.oplus.aiunit.vision;

import android.app.job.JobScheduler;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Pair;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.ld5;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.NearFieldEvent;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.scheduler.JobServiceIdPool;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* compiled from: GeoDBHelper.java */
/* loaded from: classes8.dex */
public final class nw8 {
    public static volatile Locale b;

    /* renamed from: a  reason: collision with root package name */
    public final Context f7806a;

    /* compiled from: GeoDBHelper.java */
    /* loaded from: classes8.dex */
    public class a implements s7a<Void, ContentValues> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f7807a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;
        public final /* synthetic */ String g;
        public final /* synthetic */ long h;

        public a(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j) {
            this.f7807a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = str5;
            this.f = str6;
            this.g = str7;
            this.h = j;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.s7a
        public final ContentValues convert(Void r3) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("country", this.f7807a);
            contentValues.put(NearFieldEvent.BUNDLE_KEY_PROVINCE, this.b);
            contentValues.put(NearFieldEvent.BUNDLE_KEY_CITY, this.c);
            contentValues.put("district", this.d);
            contentValues.put("street", this.e);
            contentValues.put("street_no", this.f);
            contentValues.put(GalleryOpenProvider.COLUMN_ADDRESS, this.g);
            contentValues.put("gps_key", Long.valueOf(this.h));
            return contentValues;
        }
    }

    public nw8(Context context) {
        this.f7806a = context;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void e(double r12, double r14, long r16, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24) {
        /*
            boolean r0 = com.oplus.aiunit.vision.ai8.c(r12, r14)
            if (r0 == 0) goto L_0x0007
            return
        L_0x0007:
            com.oplus.aiunit.vision.gfi$a r0 = new com.oplus.aiunit.vision.gfi$a
            r0.<init>()
            r1 = 0
            r0.f6623a = r1
            r2 = 20
            r0.b = r2
            com.oplus.aiunit.vision.e93 r2 = new com.oplus.aiunit.vision.e93
            r2.<init>()
            r0.h = r2
            java.lang.String r2 = " SELECT _id FROM geo_route WHERE gps_key =?"
            r0.f = r2
            java.lang.String r2 = java.lang.String.valueOf(r16)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r0.g = r2
            com.oplus.aiunit.vision.gfi r2 = new com.oplus.aiunit.vision.gfi
            r2.<init>(r0)
            r3 = 0
            com.oplus.aiunit.vision.j35 r0 = com.oplus.aiunit.vision.j35.b     // Catch: all -> 0x0061
            java.lang.Object r0 = r0.d(r2)     // Catch: all -> 0x0061
            r2 = r0
            android.database.Cursor r2 = (android.database.Cursor) r2     // Catch: all -> 0x0061
            if (r2 == 0) goto L_0x0058
            boolean r0 = r2.moveToNext()     // Catch: all -> 0x004c
            if (r0 == 0) goto L_0x0058
            java.lang.String r0 = "_id"
            int r0 = r2.getColumnIndexOrThrow(r0)     // Catch: all -> 0x004c
            int r0 = r2.getInt(r0)     // Catch: all -> 0x004c
            long r5 = (long) r0
            goto L_0x0059
        L_0x004c:
            r0 = move-exception
            r5 = r0
            r2.close()     // Catch: all -> 0x0052
            goto L_0x0057
        L_0x0052:
            r0 = move-exception
            r2 = r0
            r5.addSuppressed(r2)     // Catch: all -> 0x0061
        L_0x0057:
            throw r5     // Catch: all -> 0x0061
        L_0x0058:
            r5 = r3
        L_0x0059:
            if (r2 == 0) goto L_0x006a
            r2.close()     // Catch: all -> 0x005f
            goto L_0x006a
        L_0x005f:
            r0 = move-exception
            goto L_0x0063
        L_0x0061:
            r0 = move-exception
            r5 = r3
        L_0x0063:
            java.lang.String r2 = "GeoDBHelper"
            java.lang.String r7 = "[insertGeoDirectly] Query the same address"
            com.oplus.aiunit.vision.kg8.o(r2, r7, r0)
        L_0x006a:
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 > 0) goto L_0x0094
            com.oplus.aiunit.vision.x2b$a r0 = new com.oplus.aiunit.vision.x2b$a
            r0.<init>()
            r0.f6623a = r1
            r1 = 13
            r0.b = r1
            com.oplus.aiunit.vision.nw8$a r1 = new com.oplus.aiunit.vision.nw8$a
            r2 = r1
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r10 = r16
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            r0.f = r1
            com.oplus.aiunit.vision.q15.c(r0)
        L_0x0094:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nw8.e(double, double, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    public final synchronized boolean a() {
        kg8.I("GeoDBHelper", "[notifyLocaleChanged] Clean geo database because locale is dirty!!");
        if (!f()) {
            return false;
        }
        c();
        b();
        return true;
    }

    public final void b() {
        ((JobScheduler) this.f7806a.getSystemService("jobscheduler")).cancel(JobServiceIdPool.GEO_CACHE_SERVICE.getJobId());
        ld5.a aVar = new ld5.a();
        aVar.f6623a = 0;
        aVar.b = 13;
        j35.b.b(aVar.a());
        synchronized (nw8.class) {
            Locale a2 = xxb.a(zt4.f13129a);
            if (a2 != null) {
                String language = a2.getLanguage();
                String country = a2.getCountry();
                String script = a2.getScript();
                if (language == null) {
                    language = "";
                }
                if (country == null) {
                    country = "";
                }
                if (script == null) {
                    script = "";
                }
                pw8.b(zt4.f13129a, "language", language);
                pw8.b(zt4.f13129a, "region", country);
                pw8.b(zt4.f13129a, "script", script);
                Context context = zt4.f13129a;
                int i = iw8.j.g;
                SharedPreferences.Editor edit = pw8.a(context).edit();
                edit.putInt("geo_areaListConfigVersion", i);
                edit.apply();
            }
            b = a2;
        }
        kg8.d("GeoDBHelper", "cleanDatabaseAndCancelLastJob");
        hw8.d(this.f7806a);
    }

    public final void c() {
        String string;
        String language = xxb.a(zt4.f13129a).getLanguage();
        synchronized (this) {
            string = pw8.a(this.f7806a).getString("language", null);
        }
        boolean z = true;
        if (string != null) {
            z = true ^ string.equals(language);
        }
        if (z) {
            ld5.a aVar = new ld5.a();
            aVar.f6623a = 0;
            aVar.b = 18;
            new ld5(aVar).a();
            kg8.e("GeoDBHelper", "cleanSearchHistoryDb", null);
        }
    }

    public final synchronized HashMap d() {
        long currentTimeMillis;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        currentTimeMillis = System.currentTimeMillis();
        qi8.d("GeoDBHelper.getAllAddress");
        synchronized (this) {
            a();
        }
        StringBuilder sb = new StringBuilder();
        char c = 0;
        sb.append(String.format(Locale.ENGLISH, " SELECT (IFNULL(%s, '') || IFNULL(%s, '') || IFNULL(%s, '') || IFNULL(%s, '') || IFNULL(%s, '')) AS %s, %s, %s, %s, %s, %s, %s FROM %s ", "country", NearFieldEvent.BUNDLE_KEY_PROVINCE, NearFieldEvent.BUNDLE_KEY_CITY, "district", "street", GalleryOpenProvider.COLUMN_ADDRESS, "country", NearFieldEvent.BUNDLE_KEY_PROVINCE, NearFieldEvent.BUNDLE_KEY_CITY, "district", "street", "gps_key", "geo_route"));
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        aVar.f = sb.toString();
        aVar.g = null;
        gfi gfi = new gfi(aVar);
        HashMap hashMap = new HashMap();
        Cursor cursor = (Cursor) j35.b.d(gfi);
        if (cursor != null) {
            try {
                if (cursor.getCount() > 0) {
                    int columnIndex = cursor.getColumnIndex("gps_key");
                    int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_ADDRESS);
                    int columnIndex3 = cursor.getColumnIndex("country");
                    int columnIndex4 = cursor.getColumnIndex(NearFieldEvent.BUNDLE_KEY_PROVINCE);
                    int columnIndex5 = cursor.getColumnIndex(NearFieldEvent.BUNDLE_KEY_CITY);
                    int columnIndex6 = cursor.getColumnIndex("district");
                    int columnIndex7 = cursor.getColumnIndex("street");
                    if (columnIndex2 < 0) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                    int i7 = i + 0;
                    if (columnIndex3 < 0) {
                        i2 = 0;
                    } else {
                        i2 = 1;
                    }
                    int i8 = i7 + i2;
                    if (columnIndex4 < 0) {
                        i3 = 0;
                    } else {
                        i3 = 1;
                    }
                    int i9 = i8 + i3;
                    if (columnIndex5 < 0) {
                        i4 = 0;
                    } else {
                        i4 = 1;
                    }
                    int i10 = i9 + i4;
                    if (columnIndex6 < 0) {
                        i5 = 0;
                    } else {
                        i5 = 1;
                    }
                    int i11 = i10 + i5;
                    if (columnIndex7 < 0) {
                        i6 = 0;
                    } else {
                        i6 = 1;
                    }
                    int i12 = i11 + i6;
                    while (cursor.moveToNext()) {
                        String[] strArr = new String[i12];
                        String string = cursor.getString(columnIndex2);
                        strArr[c] = string;
                        if (string != null) {
                            strArr[c] = string.toLowerCase();
                        }
                        strArr[1] = cursor.getString(columnIndex3);
                        strArr[2] = cursor.getString(columnIndex4);
                        strArr[3] = cursor.getString(columnIndex5);
                        strArr[4] = cursor.getString(columnIndex6);
                        strArr[5] = cursor.getString(columnIndex7);
                        hashMap.put(Long.valueOf(cursor.getLong(columnIndex)), strArr);
                        c = 0;
                    }
                    cursor.close();
                    return hashMap;
                }
            } catch (Throwable th) {
                try {
                    cursor.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (cursor != null) {
            cursor.close();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[getAllAddress] costTime:");
        kg8 kg8 = kg8.f6299a;
        sb2.append(System.currentTimeMillis() - currentTimeMillis);
        kg8.e("GeoDBHelper", sb2.toString(), null);
        qi8.g();
        return hashMap;
    }

    public final boolean f() {
        int i;
        Locale a2 = xxb.a(zt4.f13129a);
        if (b == null) {
            synchronized (nw8.class) {
                Locale.Builder builder = new Locale.Builder();
                String string = pw8.a(zt4.f13129a).getString("language", null);
                String string2 = pw8.a(zt4.f13129a).getString("region", null);
                String string3 = pw8.a(zt4.f13129a).getString("script", null);
                if (string == null) {
                    string = "";
                }
                builder.setLanguage(string);
                if (string2 == null) {
                    string2 = "";
                }
                builder.setRegion(string2);
                if (string3 == null) {
                    string3 = "";
                }
                builder.setScript(string3);
                b = builder.build();
            }
        }
        if (b == null || !b.equals(a2)) {
            return true;
        }
        int i2 = iw8.j.g;
        synchronized (this) {
            i = pw8.a(this.f7806a).getInt("geo_areaListConfigVersion", 0);
        }
        if (i2 > i) {
            return true;
        }
        return false;
    }

    public final synchronized Cursor g(List<Pair<Integer, String>> list) {
        Object obj;
        if (list != null) {
            if (list.size() != 0) {
                String[] strArr = new String[list.size()];
                synchronized (this) {
                    a();
                    StringBuilder sb = new StringBuilder();
                    sb.append("SELECT ");
                    sb.append("geo_route.gps_key, ");
                    sb.append("latitude, ");
                    sb.append("longitude FROM ");
                    sb.append("geo_route INNER JOIN local_media ON ");
                    sb.append("geo_route.gps_key=local_media.gps_key");
                    sb.append(" WHERE ");
                    boolean z = false;
                    int i = 0;
                    for (Pair<Integer, String> pair : list) {
                        if (!(pair == null || (obj = pair.second) == null || TextUtils.isEmpty(((String) obj).trim()))) {
                            if (((Integer) pair.first).intValue() == 1) {
                                sb.append("country =? ");
                                sb.append(" AND ");
                            } else if (((Integer) pair.first).intValue() == 2) {
                                sb.append("province =? ");
                                sb.append(" AND ");
                            } else if (((Integer) pair.first).intValue() == 3) {
                                sb.append("city =? ");
                                sb.append(" AND ");
                            } else if (((Integer) pair.first).intValue() == 4) {
                                sb.append("district =? ");
                                sb.append(" AND ");
                            } else if (((Integer) pair.first).intValue() == 5) {
                                sb.append("street =? ");
                                sb.append(" AND ");
                            }
                            strArr[i] = ((String) pair.second).trim();
                            i++;
                            z = true;
                        }
                    }
                    if (!z) {
                        return null;
                    }
                    sb.delete(sb.lastIndexOf("AND"), sb.length());
                    gfi.a aVar = new gfi.a();
                    aVar.f6623a = 0;
                    aVar.b = 20;
                    aVar.h = new e93();
                    aVar.f = sb.toString();
                    aVar.g = strArr;
                    return (Cursor) j35.b.d(new gfi(aVar));
                }
            }
        }
        return null;
    }

    public final synchronized Cursor h() {
        synchronized (this) {
            a();
        }
        return (Cursor) j35.b.c(new ebi(r0));
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = null;
        aVar.g = null;
        aVar.h = null;
        aVar.k = null;
        aVar.m = new e93();
        return (Cursor) j35.b.c(new ebi(aVar));
    }
}
