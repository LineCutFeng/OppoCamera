package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Rect;
import com.google.common.net.HttpHeaders;
import com.oplus.aiunit.vision.ebi;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: TagsJsonUtils.java */
/* loaded from: classes9.dex */
public final class jsl {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f6028a = {"group_id", "group_name", "_data", "thumb_width", "thumb_height", "rect_left", "rect_top", "rect_right", "rect_bottom", "is_chosen"};

    /* compiled from: TagsJsonUtils.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f6029a;
        public int b;
        public int c;
        public String d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int i;

        @SuppressLint({HttpHeaders.RANGE})
        public static a a(Cursor cursor) {
            a aVar = new a();
            aVar.f6029a = cursor.getString(cursor.getColumnIndex("_data"));
            String a2 = mhc.a(new tt7(aVar.f6029a));
            if (a2 == null) {
                a2 = "";
            }
            aVar.d = a2;
            aVar.i = cursor.getInt(cursor.getColumnIndex("is_chosen"));
            int i = cursor.getInt(cursor.getColumnIndex("thumb_width"));
            int i2 = cursor.getInt(cursor.getColumnIndex("thumb_height"));
            Rect rect = new Rect(cursor.getInt(cursor.getColumnIndex("rect_left")), cursor.getInt(cursor.getColumnIndex("rect_top")), cursor.getInt(cursor.getColumnIndex("rect_right")), cursor.getInt(cursor.getColumnIndex("rect_bottom")));
            float max = 960.0f / ((float) Math.max(i, i2));
            if (max < 1.0f) {
                i = (int) (((float) i) * max);
                i2 = (int) (((float) i2) * max);
                oya.k(rect, max);
            }
            aVar.b = i;
            aVar.c = i2;
            aVar.e = rect.left;
            aVar.f = rect.right;
            aVar.g = rect.top;
            aVar.h = rect.bottom;
            return aVar;
        }

        public static JSONObject b(a aVar) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("mFilePath", aVar.f6029a);
                jSONObject.put("mThumbW", aVar.b);
                jSONObject.put("mThumbH", aVar.c);
                jSONObject.put("mFileMD5", aVar.d);
                jSONObject.put("mRectLeft", aVar.e);
                jSONObject.put("mRectRight", aVar.f);
                jSONObject.put("mRectTop", aVar.g);
                jSONObject.put("mRectBottom", aVar.h);
                jSONObject.put("mIsChosenCover", aVar.i);
                return jSONObject;
            } catch (Exception e) {
                kg8.M("JsonUtils", e);
                return null;
            }
        }
    }

    /* compiled from: TagsJsonUtils.java */
    /* loaded from: classes9.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f6030a;
        public String b;
        public final ArrayList<a> c = new ArrayList<>();

        public static JSONObject a(b bVar) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("mGroupId", bVar.f6030a);
                jSONObject.put("mGroupName", bVar.b);
                JSONArray jSONArray = new JSONArray();
                int i = 0;
                while (true) {
                    ArrayList<a> arrayList = bVar.c;
                    if (i < arrayList.size()) {
                        jSONArray.put(i, a.b(arrayList.get(i)));
                        i++;
                    } else {
                        jSONObject.put("mFaces", jSONArray);
                        return jSONObject;
                    }
                }
            } catch (Exception e) {
                kg8.M("JsonUtils", e);
                return null;
            }
        }
    }

    public static void a(Context context) {
        Throwable th;
        Exception e;
        HashMap hashMap = new HashMap();
        Cursor cursor = null;
        try {
            try {
                ebi.a aVar = new ebi.a();
                int i = 0;
                aVar.f6623a = 0;
                aVar.b = 6;
                aVar.f = f6028a;
                aVar.g = "no_face != 1 AND group_id > 2";
                aVar.m = new e93();
                Cursor cursor2 = (Cursor) j35.b.c(aVar.b());
                if (cursor2 != null) {
                    try {
                        try {
                            int columnIndex = cursor2.getColumnIndex("group_id");
                            int columnIndex2 = cursor2.getColumnIndex("group_name");
                            while (cursor2.moveToNext()) {
                                int i2 = cursor2.getInt(columnIndex);
                                b bVar = (b) hashMap.get(Integer.valueOf(i2));
                                if (bVar == null) {
                                    bVar = new b();
                                    bVar.f6030a = i2;
                                    bVar.b = cursor2.getString(columnIndex2);
                                    hashMap.put(Integer.valueOf(i2), bVar);
                                }
                                bVar.c.add(a.a(cursor2));
                            }
                            try {
                                JSONObject jSONObject = new JSONObject();
                                JSONObject jSONObject2 = new JSONObject();
                                JSONArray jSONArray = new JSONArray();
                                for (b bVar2 : hashMap.values()) {
                                    jSONArray.put(i, b.a(bVar2));
                                    i++;
                                }
                                jSONObject2.put("intervalDays", 10);
                                jSONObject2.put("version", 79000000);
                                jSONObject2.put("clusterCats", jSONArray);
                                jSONObject.put("code", 200);
                                jSONObject.put("errmsg", "success");
                                jSONObject.put("data", jSONObject2);
                                b(context, jSONObject.toString());
                            } catch (Exception e2) {
                                kg8.M("JsonUtils", e2);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = cursor2;
                            yfa.a(cursor);
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        cursor = cursor2;
                        kg8.M("JsonUtils", e);
                        yfa.a(cursor);
                        return;
                    }
                }
                yfa.a(cursor2);
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static void b(Context context, String str) {
        Throwable th;
        Exception e;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                String str2 = context.getExternalCacheDir().getAbsolutePath() + "/FaceGroup.json";
                kg8.d("JsonUtils", "writeJsonToFile, filePath: " + str2);
                fileOutputStream = new FileOutputStream(str2);
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            fileOutputStream.write(str.getBytes("UTF-8"));
            fileOutputStream.flush();
            yfa.a(fileOutputStream);
        } catch (Exception e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            kg8.M("JsonUtils", e);
            yfa.a(fileOutputStream2);
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            yfa.a(fileOutputStream2);
            throw th;
        }
    }
}
