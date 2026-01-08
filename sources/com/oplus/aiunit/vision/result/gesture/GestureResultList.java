package com.oplus.aiunit.vision.result.gesture;

import com.oplus.aiunit.core.protocol.ValueType;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class GestureResultList implements ValueType {

    /* renamed from: a  reason: collision with root package name */
    public List<GestureResult> f9412a;

    public GestureResultList() {
        this.f9412a = new ArrayList();
    }

    public static GestureResultList fromJson(String str) {
        GestureResultList gestureResultList = new GestureResultList();
        try {
            JSONArray optJSONArray = new JSONObject(str).optJSONArray("list");
            if (optJSONArray == null) {
                return gestureResultList;
            }
            for (int i = 0; i < optJSONArray.length(); i++) {
                gestureResultList.f9412a.add(GestureResult.fromJson(optJSONArray.getString(i)));
            }
            return gestureResultList;
        } catch (Exception unused) {
            return null;
        }
    }

    public List<GestureResult> getList() {
        return this.f9412a;
    }

    public void setList(List<GestureResult> list) {
        this.f9412a = list;
    }

    @Override // com.oplus.aiunit.core.protocol.ValueType
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.f9412a.size(); i++) {
                jSONArray.put(this.f9412a.get(i).toJson());
            }
            jSONObject.put("list", jSONArray);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public GestureResultList(List<GestureResult> list) {
        new ArrayList();
        this.f9412a = list;
    }
}
