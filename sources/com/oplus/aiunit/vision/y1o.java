package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class y1o implements s7a {
    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        Cursor cursor = (Cursor) obj;
        JSONArray jSONArray = new JSONArray();
        int columnIndex = cursor.getColumnIndex("widget_code");
        int columnIndex2 = cursor.getColumnIndex(RequestParamConstant.RSP_KEY_MODE);
        int columnIndex3 = cursor.getColumnIndex("last_display_data");
        int columnIndex4 = cursor.getColumnIndex("dirty");
        while (cursor.moveToNext()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("widget_code", cursor.getString(columnIndex));
            jSONObject.put(RequestParamConstant.RSP_KEY_MODE, cursor.getInt(columnIndex2));
            jSONObject.put("last_display_data", cursor.getString(columnIndex3));
            jSONObject.put("dirty", cursor.getInt(columnIndex4));
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }
}
