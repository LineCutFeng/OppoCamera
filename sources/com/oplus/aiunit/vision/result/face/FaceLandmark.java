package com.oplus.aiunit.vision.result.face;

import com.oplus.aiunit.core.protocol.ValueType;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class FaceLandmark implements ValueType {

    /* renamed from: a  reason: collision with root package name */
    public List<Float> f9406a;

    public FaceLandmark() {
        this.f9406a = new ArrayList();
    }

    public static FaceLandmark fromJson(String str) {
        FaceLandmark faceLandmark = new FaceLandmark();
        try {
            JSONArray optJSONArray = new JSONObject(str).optJSONArray("lmk");
            if (optJSONArray == null) {
                return faceLandmark;
            }
            for (int i = 0; i < optJSONArray.length(); i++) {
                faceLandmark.f9406a.add(Float.valueOf(BigDecimal.valueOf(optJSONArray.getDouble(i)).floatValue()));
            }
            return faceLandmark;
        } catch (Exception unused) {
            return null;
        }
    }

    public List<Float> getLmk() {
        return this.f9406a;
    }

    public void setLmk(List<Float> list) {
        this.f9406a = list;
    }

    @Override // com.oplus.aiunit.core.protocol.ValueType
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.f9406a.size(); i++) {
                jSONArray.put(this.f9406a.get(i));
            }
            jSONObject.put("lmk", jSONArray);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public FaceLandmark(List<Float> list) {
        new ArrayList();
        this.f9406a = list;
    }
}
