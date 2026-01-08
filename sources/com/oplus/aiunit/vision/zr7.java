package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class zr7 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13108a;

    public /* synthetic */ zr7(int i) {
        this.f13108a = i;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        switch (this.f13108a) {
            case 0:
                Void r9 = (Void) obj;
                ContentValues contentValues = new ContentValues();
                contentValues.put("is_favorite", (Integer) 0);
                return contentValues;
            default:
                Cursor cursor = (Cursor) obj;
                JSONArray jSONArray = new JSONArray();
                int columnIndex = cursor.getColumnIndex("_data");
                int columnIndex2 = cursor.getColumnIndex("display_list_id");
                int columnIndex3 = cursor.getColumnIndex("invalid");
                while (cursor.moveToNext()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("_data", cursor.getString(columnIndex));
                    jSONObject.put("display_list_id", cursor.getString(columnIndex2));
                    jSONObject.put("invalid", cursor.getInt(columnIndex3));
                    jSONArray.put(jSONObject);
                }
                return jSONArray;
        }
    }
}
