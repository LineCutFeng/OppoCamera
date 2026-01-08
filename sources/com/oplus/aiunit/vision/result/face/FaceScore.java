package com.oplus.aiunit.vision.result.face;

import com.oplus.aiunit.core.protocol.ValueType;
import java.math.BigDecimal;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class FaceScore implements ValueType {

    /* renamed from: a  reason: collision with root package name */
    public Float f9409a;

    public FaceScore() {
    }

    public static FaceScore fromJson(String str) {
        FaceScore faceScore = new FaceScore();
        try {
            faceScore.f9409a = Float.valueOf(BigDecimal.valueOf(new JSONObject(str).getDouble("score")).floatValue());
            return faceScore;
        } catch (Exception unused) {
            return null;
        }
    }

    public Float getScore() {
        return this.f9409a;
    }

    public void setScore(Float f) {
        this.f9409a = f;
    }

    @Override // com.oplus.aiunit.core.protocol.ValueType
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("score", this.f9409a);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public FaceScore(Float f) {
        this.f9409a = f;
    }
}
