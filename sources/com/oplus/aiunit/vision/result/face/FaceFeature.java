package com.oplus.aiunit.vision.result.face;

import com.oplus.aiunit.core.protocol.ValueType;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class FaceFeature implements ValueType {

    /* renamed from: a  reason: collision with root package name */
    public List<Integer> f9405a;
    public Float b;
    public Boolean c;

    public FaceFeature() {
        this.f9405a = new ArrayList();
    }

    public static FaceFeature fromJson(String str) {
        FaceFeature faceFeature = new FaceFeature();
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray optJSONArray = jSONObject.optJSONArray("feat");
            if (optJSONArray != null) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    faceFeature.f9405a.add(Integer.valueOf(optJSONArray.getInt(i)));
                }
            }
            faceFeature.b = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("score")).floatValue());
            faceFeature.c = Boolean.valueOf(jSONObject.getBoolean("valid"));
            return faceFeature;
        } catch (Exception unused) {
            return null;
        }
    }

    public List<Integer> getFeat() {
        return this.f9405a;
    }

    public Float getScore() {
        return this.b;
    }

    public Boolean getValid() {
        return this.c;
    }

    public void setFeat(List<Integer> list) {
        this.f9405a = list;
    }

    public void setScore(Float f) {
        this.b = f;
    }

    public void setValid(Boolean bool) {
        this.c = bool;
    }

    @Override // com.oplus.aiunit.core.protocol.ValueType
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.f9405a.size(); i++) {
                jSONArray.put(this.f9405a.get(i));
            }
            jSONObject.put("feat", jSONArray);
            jSONObject.put("score", this.b);
            jSONObject.put("valid", this.c);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public FaceFeature(List<Integer> list, Float f, Boolean bool) {
        new ArrayList();
        this.f9405a = list;
        this.b = f;
        this.c = bool;
    }
}
