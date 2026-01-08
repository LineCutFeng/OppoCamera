package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.nt7;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.local.set.l;
import com.oplus.gallery.business_lib.model.data.local.set.p;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;

/* compiled from: DBSearchUtils.java */
/* loaded from: classes9.dex */
public final class k25 {

    /* renamed from: a  reason: collision with root package name */
    public static final String f6132a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final String[] e;
    public static Long f;

    static {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(cjj.f2821a);
        sb.append(" AND scene_id != ");
        if (zhb.h) {
            i = zhb.j;
        } else {
            i = zhb.i;
        }
        sb.append(i);
        String sb2 = sb.toString();
        f6132a = sb2;
        b = sb2;
        c = "datetaken DESC, media_id DESC";
        d = "datetaken DESC, media_id DESC";
        e = new String[]{"_id", GalleryOpenProvider.COLUMN_MEDIA_ID, "datetaken", "media_type"};
        f = 0L;
    }

    public static void a(aib aib) {
        StringBuilder i = cjj.i("_id,media_id,datetaken,media_type", "local_media._id,media_id,datetaken,local_media.media_type", "");
        i.append(" ORDER BY ");
        i.append("datetaken");
        i.append(" DESC ");
        i.append(",");
        i.append(GalleryOpenProvider.COLUMN_MEDIA_ID);
        i.append(" DESC ");
        ArrayList arrayList = new ArrayList();
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        aVar.f = i.toString();
        gfi gfi = new gfi(aVar);
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Cursor cursor = (Cursor) j35.b.d(gfi);
            if (bi8.d0()) {
                StringBuilder sb = new StringBuilder("queryScreenShotsFromMediaDBForLabel queryTime:");
                kg8 kg8 = kg8.f6299a;
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                kg8.b("SearchDBHelper", 3, sb.toString());
            }
            if (cursor != null && cursor.getCount() > 0) {
                int columnIndex = cursor.getColumnIndex("_id");
                int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                int columnIndex3 = cursor.getColumnIndex("datetaken");
                int columnIndex4 = cursor.getColumnIndex("media_type");
                long currentTimeMillis2 = System.currentTimeMillis();
                while (cursor.moveToNext()) {
                    jlc jlc = new jlc();
                    jlc.b = cursor.getInt(columnIndex);
                    jlc.f5943a = cursor.getInt(columnIndex2);
                    jlc.d = cursor.getLong(columnIndex3);
                    jlc.c = cursor.getInt(columnIndex4);
                    arrayList.add(jlc);
                }
                if (bi8.d0()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("queryScreenShotsFromMediaDBForLabel whileTime:");
                    kg8 kg82 = kg8.f6299a;
                    sb2.append(System.currentTimeMillis() - currentTimeMillis2);
                    kg8.b("SearchDBHelper", 3, sb2.toString());
                }
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (Exception e2) {
            kg8.l("SearchDBHelper", 3, "queryScreenShotsFromMediaDBForLabel Exception:", e2);
        }
        jlc jlc2 = (jlc) arrayList.get(0);
        tw4 tw4 = new tw4();
        tw4.b = jlc2.b;
        tw4.f5943a = jlc2.f5943a;
        tw4.d = jlc2.d;
        tw4.c = jlc2.c;
        aib.d = tw4;
        aib.e = arrayList.size();
    }

    public static Cursor b(String str, String str2, String str3, String[] strArr) {
        String str4;
        String str5;
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        kg8.c("DBSearchUtils", 3, new Function0(str2, str3, str) { // from class: com.oplus.aiunit.vision.j25

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f5722a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;

            {
                this.f5722a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z;
                StringBuilder sb = new StringBuilder("getSearchInfoViewSql, cursorId = ");
                sb.append(k25.f);
                sb.append(", limit = ");
                sb.append(this.f5722a);
                sb.append(", order = ");
                sb.append(this.b);
                sb.append(", selection is null = ");
                if (this.c == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                return sb.toString();
            }
        });
        StringBuilder sb = new StringBuilder("( SELECT _id,media_id,_data,datetaken,date_modified,bucket_display_name,bucket_id,_display_name,title,_size,media_type,mime_type,duration,longitude,latitude,tagflags,gps_key,day FROM local_media WHERE ");
        sb.append(m65.q("local_media"));
        if (str == null) {
            str4 = " AND _id > " + f + " LIMIT " + str2;
        } else {
            str4 = " AND ".concat(str);
        }
        String a2 = vdo.a(sb, str4, ")");
        if (str == null) {
            str5 = " ORDER BY local_media._id DESC ";
        } else if (TextUtils.isEmpty(str3)) {
            str5 = "";
        } else {
            str5 = lda.b(" ORDER BY ", str3);
        }
        StringBuilder a3 = yxh.a(" SELECT local_media._id AS _id,media_id AS media_id,local_media._data AS _data,datetaken AS datetaken,date_modified AS date_modified,face_name, replace (address,',','|') AS address,tags,english_tags,ocr,bucket_display_name AS bucket_name,bucket_id AS bucket_id,_display_name AS _display_name,title AS title,_size AS _size,local_media.media_type AS media_type,mime_type AS mime_type,duration AS duration,longitude AS longitude,latitude AS latitude, group_concat (festival_name,'|') AS festival_name,memory_name,sex,age,tagflags FROM ", a2, "local_media LEFT OUTER JOIN ( SELECT  group_concat (scene_id,'|') AS tags, group_concat (scene_id,'|') AS english_tags,_data FROM scan_label WHERE scene_id > 0  GROUP BY _data)scan_label ON local_media._data = scan_label._data LEFT OUTER JOIN ( SELECT  group_concat (group_name,'|') AS face_name, group_concat (sex,'|') AS sex, group_concat (age,'|') AS age,_data FROM scan_face GROUP BY _data)scan_face ON local_media._data = scan_face._data LEFT OUTER JOIN ( SELECT address,gps_key FROM geo_route)geo_route ON local_media.gps_key = geo_route.gps_key LEFT OUTER JOIN ( SELECT festival_name,date,region FROM festival WHERE region = 'cn,oc' AND filterType & ");
        a3.append(nt7.b.f(MeicamVideoClipEffect.JSON_TYPE_NAME));
        a3.append(" = ");
        a3.append(nt7.b.f(MeicamVideoClipEffect.JSON_TYPE_NAME));
        a3.append(")festival ON local_media.day = festival.date LEFT OUTER JOIN ( SELECT content AS ocr,_data FROM ocr_pages_v2 GROUP BY _data)ocr_pages_v2 ON local_media._data = ocr_pages_v2._data LEFT OUTER JOIN ( SELECT _data, group_concat (name,'|') AS memory_name FROM memories_setmap INNER JOIN memories_set ON set_id = _id GROUP BY _data)memories_setmap ON local_media._data = memories_setmap._data GROUP BY local_media._data");
        a3.append(str5);
        aVar.f = a3.toString();
        aVar.g = strArr;
        aVar.h = new e93();
        Cursor cursor = (Cursor) aVar.a().a();
        if (str == null && cursor != null && cursor.getCount() > 0) {
            cursor.moveToFirst();
            int columnIndex = cursor.getColumnIndex("_id");
            if (columnIndex >= 0) {
                f = Long.valueOf(cursor.getLong(columnIndex));
            }
            kg8.c("DBSearchUtils", 3, new h25());
            cursor.moveToPosition(-1);
        }
        return cursor;
    }

    public static void c(aib aib) {
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.f = " SELECT scene_id, _id, media_id, datetaken, media_type, count(*) AS count FROM ( SELECT scene_id, local_media._id, media_id, datetaken, local_media.media_type FROM scan_label INNER JOIN local_media ON local_media._data = scan_label._data WHERE scene_id = " + zhb.g() + " AND " + m65.q("local_media") + " AND media_id NOT IN ( SELECT media_id FROM scan_label INNER JOIN local_media ON local_media._data = scan_label._data WHERE scene_id = " + zhb.f() + ") ORDER BY datetaken DESC, media_id DESC) GROUP BY scene_id";
        aVar.g = null;
        aVar.h = new e93();
        gfi gfi = new gfi(aVar);
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Cursor cursor = (Cursor) j35.b.d(gfi);
            if (bi8.d0()) {
                StringBuilder sb = new StringBuilder("[getSlideLabelFromScanLabel] queryTime:");
                kg8 kg8 = kg8.f6299a;
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                kg8.F("DBSearchUtils", sb.toString());
            }
            if (!(cursor == null || cursor.getCount() == 0)) {
                int columnIndex = cursor.getColumnIndex("_id");
                int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                int columnIndex3 = cursor.getColumnIndex("datetaken");
                int columnIndex4 = cursor.getColumnIndex("media_type");
                int columnIndex5 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_COUNT);
                if (cursor.moveToNext()) {
                    tw4 tw4 = new tw4();
                    tw4.f5943a = cursor.getInt(columnIndex2);
                    tw4.b = cursor.getInt(columnIndex);
                    tw4.d = cursor.getLong(columnIndex3);
                    tw4.c = cursor.getInt(columnIndex4);
                    aib.e = cursor.getInt(columnIndex5);
                    aib.d = tw4;
                }
                cursor.close();
                return;
            }
            kg8.e("DBSearchUtils", "[getSlideLabelFromScanLabel], cursor is null!", null);
            if (cursor != null) {
                cursor.close();
            }
        } catch (Exception e2) {
            kg8.o("DBSearchUtils", "[getSlideLabelFromScanLabel] Exception:", e2);
        }
    }

    public static HashMap<Integer, HashSet<Integer>> d() {
        HashMap<Integer, HashSet<Integer>> hashMap = new HashMap<>();
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        aVar.f = " SELECT media_id,scene_id FROM scan_label INNER JOIN local_media ON local_media._data=scan_label._data WHERE " + b;
        aVar.g = null;
        try {
            Cursor cursor = (Cursor) j35.b.d(aVar.a());
            if (cursor != null && cursor.getCount() > 0) {
                int columnIndex = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                int columnIndex2 = cursor.getColumnIndex("scene_id");
                while (cursor.moveToNext()) {
                    int i = cursor.getInt(columnIndex);
                    int i2 = cursor.getInt(columnIndex2);
                    HashSet<Integer> hashSet = hashMap.get(Integer.valueOf(i));
                    if (hashSet == null) {
                        HashSet<Integer> hashSet2 = new HashSet<>();
                        hashSet2.add(Integer.valueOf(i2));
                        hashMap.put(Integer.valueOf(i), hashSet2);
                    } else {
                        hashSet.add(Integer.valueOf(i2));
                    }
                }
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (Exception e2) {
            kg8.o("DBSearchUtils", "[queryAllLabelsMappingMediaId] Exception:", e2);
        }
        return hashMap;
    }

    /* JADX WARNING: Removed duplicated region for block: B:49:0x018d  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0194  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList e(android.content.Context r27) {
        /*
        // Method dump skipped, instructions count: 475
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k25.e(android.content.Context):java.util.ArrayList");
    }

    public static ArrayList f() {
        ArrayMap arrayMap = new ArrayMap();
        String[] strArr = {"_id", GalleryOpenProvider.COLUMN_MEDIA_ID, "datetaken", "media_type"};
        String str = cjj.f2821a;
        Pattern pattern = m65.f7057a;
        kg8.e("DBSearchUtils", "[queryDateTimeEntryForFestivals] whereClause:((cshot_id = 0 ) OR local_media._id IN ( SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data)))", null);
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = strArr;
        aVar.g = "((cshot_id = 0 ) OR local_media._id IN ( SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data)))";
        aVar.h = null;
        aVar.k = "datetaken DESC, _id DESC";
        aVar.m = new e93();
        ebi ebi = new ebi(aVar);
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Cursor cursor = (Cursor) j35.b.c(ebi);
            if (bi8.d0()) {
                kg8.F("DBSearchUtils", "[queryDateTimeEntryForFestivals] queryTime :" + (System.currentTimeMillis() - currentTimeMillis));
            }
            if (cursor != null && cursor.getCount() > 0) {
                int columnIndex = cursor.getColumnIndex("_id");
                int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                int columnIndex3 = cursor.getColumnIndex("datetaken");
                int columnIndex4 = cursor.getColumnIndex("media_type");
                while (cursor.moveToNext()) {
                    int i = cursor.getInt(columnIndex);
                    int i2 = cursor.getInt(columnIndex2);
                    long j = cursor.getLong(columnIndex3);
                    int i3 = cursor.getInt(columnIndex4);
                    jlc jlc = new jlc();
                    jlc.b = i;
                    jlc.f5943a = i2;
                    jlc.d = j;
                    jlc.c = i3;
                    String c2 = uam.c(j, "yyyyMMdd", Locale.ENGLISH);
                    q65 q65 = (q65) arrayMap.get(c2);
                    if (q65 == null) {
                        q65 q652 = new q65();
                        q652.f8821a = j;
                        q652.b = c2;
                        ArrayList arrayList = new ArrayList();
                        q652.c = arrayList;
                        arrayList.add(jlc);
                        arrayMap.put(c2, q652);
                    } else {
                        q65.c.add(jlc);
                    }
                }
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (Throwable th) {
            kg8.o("DBSearchUtils", "[queryMediaIdEntryForFestivals] query Exception:", th);
        }
        return new ArrayList(arrayMap.values());
    }

    public static tw4 g(int i) {
        StringBuilder a2 = be8.a(" SELECT media_id, _id, datetaken, media_type, count(*) AS count FROM ( SELECT media_id, local_media._id, datetaken, media_type FROM local_media WHERE year = ", i, " AND (invalid IN (0,4)) AND ");
        a2.append(m65.q("local_media"));
        a2.append(" AND ((cshot_id = 0 ) OR local_media._id IN ( SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data))) ORDER BY ");
        String str = cjj.f2821a;
        String a3 = vdo.a(a2, c, ")");
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        aVar.f = a3;
        aVar.g = null;
        gfi a4 = aVar.a();
        tw4 tw4 = new tw4();
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Cursor cursor = (Cursor) j35.b.d(a4);
            if (bi8.d0()) {
                StringBuilder sb = new StringBuilder("[queryDateTimeEntryForYears] queryTime :");
                kg8 kg8 = kg8.f6299a;
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                kg8.B("DBSearchUtils", sb.toString());
            }
            if (cursor != null) {
                long currentTimeMillis2 = System.currentTimeMillis();
                int columnIndex = cursor.getColumnIndex("datetaken");
                int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                int columnIndex3 = cursor.getColumnIndex("_id");
                int columnIndex4 = cursor.getColumnIndex("media_type");
                int columnIndex5 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_COUNT);
                if (cursor.moveToNext()) {
                    int i2 = cursor.getInt(columnIndex4);
                    int i3 = cursor.getInt(columnIndex2);
                    int i4 = cursor.getInt(columnIndex3);
                    long j = cursor.getLong(columnIndex);
                    int i5 = cursor.getInt(columnIndex5);
                    tw4.f5943a = i3;
                    tw4.b = i4;
                    tw4.d = j;
                    tw4.c = i2;
                    tw4.h = i5;
                }
                if (bi8.d0()) {
                    StringBuilder sb2 = new StringBuilder("[queryDateTimeEntryForYears] moveToNextTime :");
                    kg8 kg82 = kg8.f6299a;
                    sb2.append(System.currentTimeMillis() - currentTimeMillis2);
                    kg8.B("DBSearchUtils", sb2.toString());
                }
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (Exception e2) {
            kg8.K("DBSearchUtils", "[queryDateTimeEntryForYears] Exception: ", e2);
        }
        return tw4;
    }

    public static ArrayList h() {
        ArrayList arrayList = new ArrayList();
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        StringBuilder sb = new StringBuilder(" SELECT media_id, _id, datetaken, media_type, festival_name, level, count(*) AS count FROM ( SELECT media_id, local_media._id, datetaken, festival_name, level, local_media.media_type FROM festival INNER JOIN local_media ON local_media.day = festival.date WHERE level>=1 AND filterType & ");
        sb.append(nt7.b.f(MeicamVideoClipEffect.JSON_TYPE_NAME));
        sb.append(" = ");
        sb.append(nt7.b.f(MeicamVideoClipEffect.JSON_TYPE_NAME));
        sb.append(" AND region LIKE '");
        sb.append(xij.f.toLowerCase());
        sb.append("%' AND (invalid IN (0,4)) AND ");
        sb.append(m65.q("local_media"));
        sb.append(" AND ((cshot_id = 0 ) OR local_media._id IN ( SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data))) ORDER BY ");
        String str = cjj.f2821a;
        aVar.f = vdo.a(sb, c, ") GROUP BY festival_name ORDER BY level DESC ");
        aVar.g = null;
        aVar.h = new e93();
        gfi gfi = new gfi(aVar);
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Cursor cursor = (Cursor) j35.b.d(gfi);
            if (bi8.d0()) {
                StringBuilder sb2 = new StringBuilder("[queryFestivalsFromLocalMedia] queryTime :");
                kg8 kg8 = kg8.f6299a;
                sb2.append(System.currentTimeMillis() - currentTimeMillis);
                kg8.F("DBSearchUtils", sb2.toString());
            }
            if (cursor != null && cursor.getCount() > 0) {
                int columnIndex = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                int columnIndex2 = cursor.getColumnIndex("_id");
                int columnIndex3 = cursor.getColumnIndex("datetaken");
                int columnIndex4 = cursor.getColumnIndex("media_type");
                int columnIndex5 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_COUNT);
                int columnIndex6 = cursor.getColumnIndex("festival_name");
                long currentTimeMillis2 = System.currentTimeMillis();
                while (cursor.moveToNext()) {
                    int i = cursor.getInt(columnIndex);
                    int i2 = cursor.getInt(columnIndex2);
                    long j = cursor.getLong(columnIndex3);
                    int i3 = cursor.getInt(columnIndex4);
                    int i4 = cursor.getInt(columnIndex5);
                    String string = cursor.getString(columnIndex6);
                    tw4 tw4 = new tw4();
                    tw4.f5943a = i;
                    tw4.b = i2;
                    tw4.d = j;
                    tw4.c = i3;
                    mt7 mt7 = new mt7();
                    mt7.b = i4;
                    mt7.c = string;
                    mt7.f7324a = tw4;
                    arrayList.add(mt7);
                    columnIndex = columnIndex;
                    columnIndex2 = columnIndex2;
                    columnIndex3 = columnIndex3;
                }
                if (bi8.d0()) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("[queryFestivalsFromLocalMedia] moveToNextTime :");
                    kg8 kg82 = kg8.f6299a;
                    sb3.append(System.currentTimeMillis() - currentTimeMillis2);
                    kg8.F("DBSearchUtils", sb3.toString());
                }
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (Throwable th) {
            kg8.o("DBSearchUtils", "[queryFestivalsFromLocalMedia] query Exception:", th);
        }
        return arrayList;
    }

    public static ArrayList i() {
        Cursor cursor;
        ArrayList arrayList = new ArrayList();
        String[] strArr = {"_id", GalleryOpenProvider.COLUMN_MEDIA_ID, GalleryOpenProvider.COLUMN_ITEM_MODIFIED, "media_type"};
        String h = cjj.h();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = strArr;
        aVar.g = h;
        aVar.h = null;
        aVar.k = "date_modified DESC";
        aVar.m = new e93();
        ebi ebi = new ebi(aVar);
        if3.b("[queryMediaIdEntryByRecentlyAdded], whereClause:", h, "DBSearchUtils", null);
        try {
            cursor = (Cursor) j35.b.c(ebi);
        } catch (Exception e2) {
            kg8.o("DBSearchUtils", "[queryMediaIdEntryByRecentlyAdded] Exception:", e2);
        }
        if (!(cursor == null || cursor.getCount() == 0)) {
            int columnIndex = cursor.getColumnIndex("_id");
            int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
            int columnIndex3 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_MODIFIED);
            int columnIndex4 = cursor.getColumnIndex("media_type");
            kg8.e("DBSearchUtils", "[queryMediaIdEntryByRecentlyAdded], cursor.count:" + cursor.getCount(), null);
            while (cursor.moveToNext()) {
                jlc jlc = new jlc();
                jlc.b = cursor.getInt(columnIndex);
                jlc.f5943a = cursor.getInt(columnIndex2);
                jlc.d = cursor.getLong(columnIndex3);
                jlc.c = cursor.getInt(columnIndex4);
                arrayList.add(jlc);
            }
            cursor.close();
            return arrayList;
        }
        kg8.e("DBSearchUtils", "[queryMediaIdEntryByRecentlyAdded], cursor is null!", null);
        if (cursor != null) {
            cursor.close();
        }
        return arrayList;
    }

    public static ArrayList j(of0 of0, boolean z) {
        List<qlc> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        int i = of0.f8018a;
        if (i == 2) {
            MediaObject g = j45.g(t1l.k0);
            if (g == null) {
                return arrayList2;
            }
            r rVar = (r) g;
            arrayList = rVar.M(0, rVar.n0(false));
        } else if (i == 5) {
            MediaObject g2 = j45.g(t1l.L0);
            if (g2 instanceof p) {
                p pVar = (p) g2;
                arrayList = pVar.M(0, pVar.n0(false));
            }
        } else if (i == 4) {
            wmc h = j45.h(z1l.f12809a);
            if (h == null) {
                return arrayList2;
            }
            if (z || h.f13572a == -1) {
                h.a0();
            }
            arrayList = h.M(0, h.q());
        } else if (i == 8) {
            MediaObject g3 = j45.g(t1l.M0);
            if (g3 instanceof l) {
                l lVar = (l) g3;
                arrayList = lVar.M(0, lVar.n0(false));
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                qlc qlc = arrayList.get(i2);
                if (qlc == null) {
                    kg8.e("DBSearchUtils", "[addEntries], mediaItem is null!", null);
                } else if (qlc instanceof co7) {
                    co7 co7 = (co7) qlc;
                    jlc jlc = new jlc();
                    if (co7.l0() == null) {
                        kg8.e("DBSearchUtils", "[addEntries], faceItem.getRefItem() is null", null);
                    } else {
                        jlc.b = co7.l0().z();
                        jlc.f5943a = co7.n0;
                        jlc.d = co7.q();
                        jlc.c = co7.G();
                        arrayList2.add(jlc);
                    }
                } else if (qlc instanceof qwb) {
                    qwb qwb = (qwb) qlc;
                    jlc jlc2 = new jlc();
                    jlc2.b = qwb.z();
                    jlc2.f5943a = qwb.F();
                    jlc2.d = qwb.q();
                    jlc2.c = qwb.G();
                    arrayList2.add(jlc2);
                }
            }
        }
        return arrayList2;
    }
}
