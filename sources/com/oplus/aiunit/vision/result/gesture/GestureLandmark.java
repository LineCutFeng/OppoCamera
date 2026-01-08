package com.oplus.aiunit.vision.result.gesture;

import com.oplus.aiunit.core.protocol.ValueType;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class GestureLandmark implements ValueType {

    /* renamed from: a  reason: collision with root package name */
    public List<Float> f9410a;

    public GestureLandmark() {
        this.f9410a = new ArrayList();
    }

    public static GestureLandmark fromJson(String str) {
        GestureLandmark gestureLandmark = new GestureLandmark();
        try {
            JSONArray optJSONArray = new JSONObject(str).optJSONArray("lmk");
            if (optJSONArray == null) {
                return gestureLandmark;
            }
            for (int i = 0; i < optJSONArray.length(); i++) {
                gestureLandmark.f9410a.add(Float.valueOf(BigDecimal.valueOf(optJSONArray.getDouble(i)).floatValue()));
            }
            return gestureLandmark;
        } catch (Exception unused) {
            return null;
        }
    }

    public List<Float> getLmk() {
        return this.f9410a;
    }

    public void setLmk(List<Float> list) {
        this.f9410a = list;
    }

    @Override // com.oplus.aiunit.core.protocol.ValueType
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.f9410a.size(); i++) {
                jSONArray.put(this.f9410a.get(i));
            }
            jSONObject.put("lmk", jSONArray);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public GestureLandmark(List<Float> list) {
        new ArrayList();
        this.f9410a = list;
    }
}
