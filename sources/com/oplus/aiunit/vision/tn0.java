package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.nz1;
import com.oplus.aiunit.vision.x2b;
import com.oplus.backup.sdk.component.plugin.AbstractPlugin;
import com.oplus.gallery.business_lib.model.data.config.PhotoOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AlbumsBRComponent.java */
/* loaded from: classes9.dex */
public final class tn0 implements i4a {

    /* compiled from: AlbumsBRComponent.java */
    /* loaded from: classes9.dex */
    public static class a {
        public static JSONArray a() {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 2;
            aVar.b = 5;
            aVar.f = wh0.e;
            aVar.g = "custom_name != '' AND custom_name IS NOT NULL";
            aVar.m = new sn0();
            List<wh0> list = (List) aVar.b().a();
            JSONArray jSONArray = new JSONArray();
            try {
                for (wh0 wh0 : list) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("bucket_id", wh0.f11691a);
                    jSONObject.put("custom_name", wh0.b);
                    jSONObject.put("rename_time", wh0.c);
                    jSONObject.put("folder_path", wh0.d);
                    jSONArray.put(jSONObject);
                }
            } catch (JSONException e) {
                kg8.j(3, "AlbumsBRComponent", "covertListToJSONArray, e: " + e);
            }
            return jSONArray;
        }

        public static void b(JSONArray jSONArray, Context context) {
            long currentTimeMillis;
            StringBuilder sb;
            if (jSONArray != null && jSONArray.length() > 0) {
                try {
                    kg8.b("AlbumsBRComponent", 3, "restoreAlbumRenameData, jsonArray.length: " + jSONArray.length());
                    currentTimeMillis = System.currentTimeMillis();
                    try {
                        HashMap hashMap = new HashMap();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            wh0 wh0 = (wh0) ydb.c(jSONArray.getJSONObject(i).toString(), wh0.class);
                            if (wh0 != null) {
                                hashMap.put(String.valueOf(wh0.f11691a), wh0);
                            } else {
                                kg8.l("AlbumsBRComponent", 3, "album rename item is null", null);
                            }
                        }
                        e(context, c(hashMap));
                        d(context, hashMap);
                        sb = new StringBuilder("restoreAlbumRenameData, cost time: ");
                    } catch (JSONException e) {
                        kg8.l("AlbumsBRComponent", 3, "restoreAlbumRenameData e: ", e);
                        sb = new StringBuilder("restoreAlbumRenameData, cost time: ");
                    }
                    d61.b(currentTimeMillis, sb, "AlbumsBRComponent", 3);
                } catch (Throwable th) {
                    d61.b(currentTimeMillis, new StringBuilder("restoreAlbumRenameData, cost time: "), "AlbumsBRComponent", 3);
                    throw th;
                }
            }
        }

        public static ArrayList c(HashMap hashMap) {
            ArrayList arrayList = new ArrayList();
            String[] strArr = (String[]) hashMap.keySet().toArray(new String[0]);
            try {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 2;
                aVar.b = 5;
                aVar.f = new String[]{"bucket_id"};
                aVar.g = m65.G(strArr.length, "bucket_id");
                aVar.h = strArr;
                aVar.m = new e93();
                Cursor cursor = (Cursor) new ebi(aVar).a();
                if (cursor != null && cursor.getCount() > 0) {
                    while (cursor.moveToNext()) {
                        arrayList.add((wh0) hashMap.remove(String.valueOf(cursor.getInt(0))));
                    }
                }
                if (cursor != null) {
                    cursor.close();
                }
            } catch (Exception e) {
                kg8.l("AlbumsBRComponent", 3, "updateAlbumRenameData", e);
            }
            return arrayList;
        }

        @SuppressLint({"WrongConstant"})
        public static void d(Context context, HashMap<String, wh0> hashMap) {
            nz1.a aVar = new nz1.a();
            aVar.f6623a = 2;
            aVar.b = 5;
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, wh0> entry : hashMap.entrySet()) {
                x2b.a aVar2 = new x2b.a();
                aVar2.f6623a = 2;
                aVar2.b = 5;
                aVar2.f = new cn8(entry, 1);
                aVar.a(new x2b(aVar2));
                arrayList.add(entry.getValue());
            }
            oz1[] a2 = j35.b.a(new nz1(aVar));
            boolean z = false;
            for (int i = 0; i < a2.length; i++) {
                if (a2[i].f8278a != null && i < arrayList.size()) {
                    wh0 wh0 = (wh0) arrayList.get(i);
                    g48.p().t((long) wh0.f11691a, wh0.c, wh0.b, wh0.d);
                    z = true;
                }
            }
            if (z) {
                context.getContentResolver().notifyChange(wq4.a(), (ContentObserver) null, 32768);
            }
        }

        @SuppressLint({"WrongConstant"})
        public static void e(Context context, ArrayList arrayList) {
            int i;
            try {
                nz1.a aVar = new nz1.a();
                aVar.f6623a = 2;
                aVar.b = 5;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    wh0 wh0 = (wh0) it.next();
                    if (wh0 != null) {
                        h6n.a aVar2 = new h6n.a();
                        aVar2.g = "bucket_id = ?  AND rename_time<= ?";
                        aVar2.h = new String[]{String.valueOf(wh0.f11691a), String.valueOf(wh0.c)};
                        aVar2.f6623a = 2;
                        aVar2.b = 5;
                        aVar2.f = new ap7(wh0, 2);
                        aVar.a(new h6n(aVar2));
                    }
                }
                oz1[] a2 = j35.b.a(new nz1(aVar));
                boolean z = false;
                for (i = 0; i < a2.length; i++) {
                    if (a2[i].b.intValue() > 0) {
                        wh0 wh02 = (wh0) arrayList.get(i);
                        g48.p().t((long) wh02.f11691a, wh02.c, wh02.b, wh02.d);
                        z = true;
                    }
                }
                if (z) {
                    context.getContentResolver().notifyChange(wq4.a(), (ContentObserver) null, 32768);
                }
            } catch (Exception e) {
                kg8.l("AlbumsBRComponent", 3, "updateAlbumRenameData", e);
            }
        }
    }

    /* compiled from: AlbumsBRComponent.java */
    /* loaded from: classes9.dex */
    public static class b {
        public static final String[] d = {"_id", "_data", "is_recycled", "invalid", "date_taken", "media_type"};
        public static final int e = 1;
        public static final int f;
        public static final int g;
        public static final int h;
        public static final int i;

        /* renamed from: a  reason: collision with root package name */
        public String f10425a;
        public int b;
        public int c;

        static {
            Pattern pattern = m65.f7057a;
            int i2 = 1 + 1;
            f = i2;
            int i3 = i2 + 1;
            g = i3;
            int i4 = i3 + 1;
            h = i4;
            i = i4 + 1;
        }

        public static JSONArray a() {
            JSONArray jSONArray = new JSONArray();
            try {
                Cursor e2 = e();
                if (e2 != null && e2.getCount() > 0) {
                    kg8.b("AlbumsBRComponent", 3, "buildJsonArray, count: " + e2.getCount());
                    int i2 = 0;
                    while (e2.moveToNext()) {
                        JSONObject c = c(e2, i2);
                        if (c != null) {
                            int i3 = i2 + 1;
                            jSONArray.put(i2, c);
                            i2 = i3;
                        }
                    }
                }
                if (e2 != null) {
                    e2.close();
                }
            } catch (Exception e3) {
                kg8.G(3, "AlbumsBRComponent", "buildJsonArray, e: " + e3);
            }
            return jSONArray;
        }

        public static void b(JSONArray jSONArray) {
            if (jSONArray != null) {
                try {
                    if (jSONArray.length() > 0) {
                        kg8.b("AlbumsBRComponent", 3, "updateData, jsonArray.length: " + jSONArray.length());
                        long currentTimeMillis = System.currentTimeMillis();
                        ArrayList arrayList = new ArrayList();
                        d(jSONArray, arrayList);
                        kg8.b("AlbumsBRComponent", 3, "updateData, build time: " + (System.currentTimeMillis() - currentTimeMillis));
                        if (!arrayList.isEmpty()) {
                            int size = arrayList.size();
                            String[] strArr = new String[size];
                            arrayList.toArray(strArr);
                            List<String> p = e01.f().p(strArr);
                            if (p != null && !p.isEmpty()) {
                                ContentValues contentValues = new ContentValues();
                                contentValues.put("is_favorite", (Integer) 1);
                                new un0(p, contentValues).a();
                                return;
                            }
                            kg8.G(3, "AlbumsBRComponent", "updateData, scan not files count=" + size);
                        }
                    }
                } catch (Exception e2) {
                    while (true) {
                        kg8.l("AlbumsBRComponent", 3, "updateData, error: ", e2);
                        return;
                    }
                }
            }
        }

        public static JSONObject c(Cursor cursor, int i2) {
            try {
                JSONObject jSONObject = new JSONObject();
                String[] strArr = d;
                jSONObject.put(strArr[0], i2);
                jSONObject.put(strArr[e], cursor.getString(cursor.getColumnIndexOrThrow("_data")));
                jSONObject.put(strArr[f], cursor.getInt(cursor.getColumnIndexOrThrow("is_recycled")));
                jSONObject.put(strArr[g], cursor.getInt(cursor.getColumnIndexOrThrow("invalid")));
                jSONObject.put(strArr[h], cursor.getInt(cursor.getColumnIndexOrThrow("datetaken")));
                jSONObject.put(strArr[i], cursor.getInt(cursor.getColumnIndexOrThrow("media_type")));
                return jSONObject;
            } catch (Exception e2) {
                kg8.G(3, "AlbumsBRComponent", "buildJsonObject, e: " + e2);
                return null;
            }
        }

        public static void d(JSONArray jSONArray, ArrayList<String> arrayList) {
            b bVar;
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                try {
                    bVar = new b();
                    String[] strArr = d;
                    bVar.f10425a = jSONObject.getString(strArr[e]);
                    bVar.b = jSONObject.getInt(strArr[f]);
                    bVar.c = jSONObject.getInt(strArr[g]);
                    int i3 = h;
                    if (jSONObject.has(strArr[i3])) {
                        jSONObject.getInt(strArr[i3]);
                    } else if (jSONObject.has("datetaken")) {
                        jSONObject.getInt("datetaken");
                    } else {
                        kg8.b("AlbumsBRComponent", 3, "buildEntry, not found DATE_TAKEN");
                    }
                    jSONObject.getInt(strArr[i]);
                } catch (Exception e2) {
                    kg8.G(3, "AlbumsBRComponent", "buildEntry, e: " + e2);
                    bVar = null;
                }
                if (bVar != null && bVar.c == 0 && bVar.b == 0) {
                    arrayList.add(bVar.f10425a);
                }
            }
        }

        public static Cursor e() {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = new String[]{"_data", "is_trashed AS is_recycled", "invalid", "datetaken", "media_type"};
            aVar.g = "is_favorite = 1 ";
            aVar.m = new e93();
            return (Cursor) aVar.b().a();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean e(android.content.Context r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "restoreAlbumsData, result.length: "
            boolean r1 = android.text.TextUtils.isEmpty(r8)
            r2 = 1
            r3 = 3
            java.lang.String r4 = "AlbumsBRComponent"
            if (r1 == 0) goto L_0x0014
            java.lang.String r7 = "restoreAlbumsData, result is empty!"
            com.oplus.aiunit.vision.kg8.b(r4, r3, r7)
            return r2
        L_0x0014:
            r1 = 0
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: Exception -> 0x003a
            r5.<init>(r0)     // Catch: Exception -> 0x003a
            int r0 = r8.length()     // Catch: Exception -> 0x003a
            r5.append(r0)     // Catch: Exception -> 0x003a
            java.lang.String r0 = r5.toString()     // Catch: Exception -> 0x003a
            com.oplus.aiunit.vision.kg8.b(r4, r3, r0)     // Catch: Exception -> 0x003a
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: Exception -> 0x003a
            r0.<init>(r8)     // Catch: Exception -> 0x003a
            com.oplus.aiunit.vision.v8n r5 = com.oplus.aiunit.vision.v8n.f11143a     // Catch: Exception -> 0x0038
            java.lang.String r8 = f(r8)     // Catch: Exception -> 0x0038
            r5.C(r2, r4, r8, r2)     // Catch: Exception -> 0x0038
            r8 = r2
            goto L_0x0056
        L_0x0038:
            r8 = move-exception
            goto L_0x003c
        L_0x003a:
            r8 = move-exception
            r0 = 0
        L_0x003c:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "restoreAlbumsData, e: "
            r5.<init>(r6)
            r5.append(r8)
            java.lang.String r8 = r5.toString()
            com.oplus.aiunit.vision.kg8.G(r3, r4, r8)
            com.oplus.aiunit.vision.v8n r8 = com.oplus.aiunit.vision.v8n.f11143a
            java.lang.String r5 = "cause is fail"
            r8.C(r2, r4, r5, r1)
            r8 = r1
        L_0x0056:
            if (r0 == 0) goto L_0x00ca
            java.lang.String r5 = "albums_version"
            int r5 = r0.getInt(r5)     // Catch: Exception -> 0x006c
            r6 = 23
            if (r5 < r6) goto L_0x0084
            java.lang.String r5 = "favorites"
            org.json.JSONArray r5 = r0.getJSONArray(r5)     // Catch: Exception -> 0x006c
            com.oplus.aiunit.vision.tn0.b.b(r5)     // Catch: Exception -> 0x006c
            goto L_0x0084
        L_0x006c:
            r8 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "restoreAlbumsData favorites e: "
            r5.<init>(r6)
            java.lang.String r8 = r8.getMessage()
            r5.append(r8)
            java.lang.String r8 = r5.toString()
            com.oplus.aiunit.vision.kg8.G(r3, r4, r8)
            r8 = r1
        L_0x0084:
            java.lang.String r5 = "setting_sort"
            int r5 = r0.getInt(r5)     // Catch: Exception -> 0x009d
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: Exception -> 0x009d
            if (r5 != 0) goto L_0x0095
            com.oplus.aiunit.vision.g3k.a.a(r1, r1)     // Catch: Exception -> 0x009d
            goto L_0x00b8
        L_0x0095:
            int r5 = r5.intValue()     // Catch: Exception -> 0x009d
            com.oplus.aiunit.vision.g3k.a.a(r5, r2)     // Catch: Exception -> 0x009d
            goto L_0x00b8
        L_0x009d:
            r8 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "restoreAlbumsData setting_sort e: "
            r2.<init>(r5)
            java.lang.String r8 = r8.getMessage()
            r2.append(r8)
            java.lang.String r8 = r2.toString()
            com.oplus.aiunit.vision.kg8.G(r3, r4, r8)
            com.oplus.aiunit.vision.g3k.a.a(r1, r1)
            r8 = r1
        L_0x00b8:
            java.lang.String r2 = "album_rename"
            org.json.JSONArray r0 = r0.getJSONArray(r2)     // Catch: Exception -> 0x00c2
            com.oplus.aiunit.vision.tn0.a.b(r0, r7)     // Catch: Exception -> 0x00c2
            goto L_0x00ca
        L_0x00c2:
            r7 = move-exception
            java.lang.String r8 = "restoreAlbumsData, restoreAlbumRenameData e: "
            com.oplus.aiunit.vision.kg8.l(r4, r3, r8, r7)
            goto L_0x00cb
        L_0x00ca:
            r1 = r8
        L_0x00cb:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tn0.e(android.content.Context, java.lang.String):boolean");
    }

    public static String f(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray("favorites");
            JSONArray jSONArray2 = jSONObject.getJSONArray("album_rename");
            int i = jSONObject.getInt("setting_sort");
            int length = jSONArray.length();
            JSONArray jSONArray3 = new JSONArray();
            int i2 = 0;
            while (i2 < jSONArray2.length() && i2 < 100) {
                if (jSONArray2.getJSONObject(i2) != null && jSONArray2.getJSONObject(i2).has("folder_path")) {
                    jSONArray2.getJSONObject(i2).remove("folder_path");
                }
                jSONArray3.put(jSONArray2.getJSONObject(i2));
                i2++;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("favorites_count", length);
            jSONObject2.put("sort_status", i);
            jSONObject2.put("track_rename", jSONArray3);
            return jSONObject2.toString();
        } catch (Exception e) {
            kg8.l("AlbumsBRComponent", 3, "trackBackupAlbumsData, error: ", e);
            return e.getMessage().toString();
        }
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final String a(Context context, AbstractPlugin abstractPlugin, String str) {
        String str2;
        int i;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("favorites", b.a());
            if (e01.j().e()) {
                i = PhotoOrder.ASC.value();
            } else {
                i = PhotoOrder.DESC.value();
            }
            jSONObject.put("setting_sort", i);
            jSONObject.put("albums_version", 800);
            jSONObject.put("album_rename", a.a());
            StringBuilder sb = new StringBuilder("backupAlbumsData, result.length: ");
            sb.append(jSONObject.length());
            sb.append(", backup time: ");
            kg8 kg8 = kg8.f6299a;
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            kg8.b("AlbumsBRComponent", 3, sb.toString());
            str2 = jSONObject.toString();
        } catch (Exception e) {
            kg8.l("AlbumsBRComponent", 3, "backupAlbumsData, error: ", e);
            str2 = null;
        }
        if (str2 != null) {
            StringBuilder a2 = wdo.a(str);
            a2.append(tt7.c);
            a2.append("/Gallery/Albums/Albums.json");
            boolean o = ehc.o(abstractPlugin.getFileDescriptor(a2.toString()), str2);
            v8n.f11143a.C(0, "AlbumsBRComponent", f(str2), o);
            if (o) {
                return "success";
            }
            return "io_exception";
        }
        v8n.f11143a.C(0, "AlbumsBRComponent", "data is null", false);
        return "string_parser_exception";
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final String b(Context context, AbstractPlugin abstractPlugin, String str) {
        try {
            if (e(context, ehc.j(abstractPlugin.getFileDescriptor(vdo.a(wdo.a(str), tt7.c, "/Gallery/Albums/Albums.json"))))) {
                return "success";
            }
            return "string_parser_exception";
        } catch (Exception e) {
            kg8.G(3, "AlbumsBRComponent", "onRestore, error: " + e);
            return "string_parser_exception";
        }
    }

    @Override // com.oplus.aiunit.vision.i4a
    @NonNull
    public final aj1 c(@NonNull AbstractPlugin abstractPlugin, @NonNull String str) {
        return new aj1(0, 1);
    }

    @Override // com.oplus.aiunit.vision.i4a
    @NonNull
    public final aj1 d() {
        return new aj1(0, 1);
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final void onCancel() {
    }
}
