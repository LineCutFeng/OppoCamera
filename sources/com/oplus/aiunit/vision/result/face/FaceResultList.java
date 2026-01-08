package com.oplus.aiunit.vision.result.face;

import com.oplus.aiunit.core.protocol.ValueType;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class FaceResultList implements ValueType {

    /* renamed from: a  reason: collision with root package name */
    public List<FaceResult> f9408a;

    public FaceResultList() {
        this.f9408a = new ArrayList();
    }

    public static FaceResultList fromJson(String str) {
        FaceResultList faceResultList = new FaceResultList();
        try {
            JSONArray optJSONArray = new JSONObject(str).optJSONArray("faceResultList");
            if (optJSONArray == null) {
                return faceResultList;
            }
            for (int i = 0; i < optJSONArray.length(); i++) {
                faceResultList.f9408a.add(FaceResult.fromJson(optJSONArray.getString(i)));
            }
            return faceResultList;
        } catch (Exception unused) {
            return null;
        }
    }

    public List<FaceResult> getFaceResultList() {
        return this.f9408a;
    }

    public void setFaceResultList(List<FaceResult> list) {
        this.f9408a = list;
    }

    @Override // com.oplus.aiunit.core.protocol.ValueType
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.f9408a.size(); i++) {
                jSONArray.put(this.f9408a.get(i).toJson());
            }
            jSONObject.put("faceResultList", jSONArray);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public FaceResultList(List<FaceResult> list) {
        new ArrayList();
        this.f9408a = list;
    }
}
