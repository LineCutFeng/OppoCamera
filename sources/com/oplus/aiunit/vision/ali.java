package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RecycleMediaEntry.java */
/* loaded from: classes10.dex */
public final class ali {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f1981a = {"_id", GalleryOpenProvider.COLUMN_MEDIA_ID, "_data", "_original_data", "is_trashed", "bucket_id", "cshot_id", "media_type", "title", "mime_type", GalleryOpenProvider.COLUMN_DATE_ADD, GalleryOpenProvider.COLUMN_ITEM_MODIFIED, "datetaken", "orientation", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, "width", "height", "duration", "cshot_id", "tagflags", GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, "latitude", "longitude", GalleryOpenProvider.COLUMN_VOLUME_NAME, "invalid", "local_file_status"};
    public static final String[] b = {"_id", "_global_id", GalleryOpenProvider.COLUMN_MEDIA_ID, "_data", "media_type", "width", "height", GalleryOpenProvider.COLUMN_VOLUME_NAME, "cshot_id", "date_recycled", "tagflags", "invalid"};

    public static ContentValues a(Cursor cursor) {
        if (cursor.getColumnIndex("backup_data") == -1) {
            ContentValues contentValues = new ContentValues();
            for (int i = 0; i < cursor.getColumnCount(); i++) {
                String columnName = cursor.getColumnName(i);
                if ("latitude".equals(columnName) || "longitude".equals(columnName)) {
                    contentValues.put(cursor.getColumnName(i), Double.valueOf(cursor.getDouble(i)));
                } else {
                    contentValues.put(cursor.getColumnName(i), cursor.getString(i));
                }
            }
            return contentValues;
        }
        String str = zt4.f13129a.getApplicationInfo().packageName;
        ContentValues contentValues2 = new ContentValues();
        String string = cursor.getString(cursor.getColumnIndex(Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH));
        if (Boolean.parseBoolean(qxi.j(R$string.op_change_permission, zt4.f13129a))) {
            n21.a(16, "/files");
            contentValues2.put("_data", string.substring(0, string.indexOf("com")) + str + string.substring(string.indexOf("/files")));
        } else {
            contentValues2.put("_data", string);
        }
        contentValues2.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Long.valueOf(cursor.getLong(cursor.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE))));
        contentValues2.put("date_recycled", Long.valueOf(cursor.getLong(cursor.getColumnIndex("date_recycled"))));
        try {
            JSONObject jSONObject = new JSONObject(cursor.getString(cursor.getColumnIndex("backup_data")));
            String optString = jSONObject.optString("_data", "");
            contentValues2.put("_original_data", optString);
            contentValues2.put("media_type", Integer.valueOf(jSONObject.optInt("media_type", 0)));
            contentValues2.put("title", jSONObject.optString("title", ""));
            contentValues2.put(GalleryOpenProvider.COLUMN_DATE_ADD, Long.valueOf(jSONObject.optLong(GalleryOpenProvider.COLUMN_DATE_ADD, 0)));
            contentValues2.put(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, Long.valueOf(jSONObject.optLong(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, 0)));
            contentValues2.put("latitude", Double.valueOf(jSONObject.optDouble("latitude", 0.0d)));
            contentValues2.put("longitude", Double.valueOf(jSONObject.optDouble("longitude", 0.0d)));
            contentValues2.put("datetaken", Long.valueOf(jSONObject.optLong("datetaken", 0)));
            contentValues2.put("width", Integer.valueOf(jSONObject.optInt("width", 0)));
            contentValues2.put("height", Integer.valueOf(jSONObject.optInt("height", 0)));
            contentValues2.put("mime_type", jSONObject.optString("mime_type", ""));
            contentValues2.put("orientation", Integer.valueOf(jSONObject.optInt("orientation", 0)));
            contentValues2.put("duration", Integer.valueOf(jSONObject.optInt("duration", 0)));
            contentValues2.put("bucket_id", a.d(optString));
            contentValues2.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, a.h(optString));
            contentValues2.put("relative_path", a.t(optString, true));
            contentValues2.put(GalleryOpenProvider.COLUMN_VOLUME_NAME, a.B(optString));
            contentValues2.put("cshot_id", Integer.valueOf(m65.r(optString)));
            contentValues2.put("is_op", Boolean.TRUE);
        } catch (JSONException e) {
            kg8.o("RecycleMediaEntry", "backupCVS exception : " + e, null);
        }
        return contentValues2;
    }

    public static void b(String str, int i, ContentValues contentValues) {
        if (!TextUtils.isEmpty(str)) {
            contentValues.put(str, Integer.valueOf(i));
        }
    }

    public static void c(String str, String str2, ContentValues contentValues) {
        if (!TextUtils.isEmpty(str) && str2 != null) {
            contentValues.put(str, str2);
        }
    }
}
