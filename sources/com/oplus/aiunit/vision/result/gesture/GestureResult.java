package com.oplus.aiunit.vision.result.gesture;

import com.oplus.aiunit.core.protocol.ValueType;
import com.oplus.aiunit.core.protocol.common.Rect2Pt;
import java.math.BigDecimal;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class GestureResult implements ValueType {

    /* renamed from: a  reason: collision with root package name */
    public Integer f9411a;
    public GestureType b;
    public Rect2Pt c;
    public GestureLandmark d;
    public Float e;

    public GestureResult() {
    }

    public static GestureResult fromJson(String str) {
        GestureResult gestureResult = new GestureResult();
        try {
            JSONObject jSONObject = new JSONObject(str);
            gestureResult.f9411a = Integer.valueOf(jSONObject.getInt("handId"));
            gestureResult.b = GestureType.find(jSONObject.getInt("label"));
            gestureResult.c = Rect2Pt.fromJson(jSONObject.getJSONObject("boundingBox").toString());
            gestureResult.d = GestureLandmark.fromJson(jSONObject.getJSONObject("landmark").toString());
            gestureResult.e = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("handScore")).floatValue());
            return gestureResult;
        } catch (Exception unused) {
            return null;
        }
    }

    public Rect2Pt getBoundingBox() {
        return this.c;
    }

    public Integer getHandId() {
        return this.f9411a;
    }

    public Float getHandScore() {
        return this.e;
    }

    public GestureType getLabel() {
        return this.b;
    }

    public GestureLandmark getLandmark() {
        return this.d;
    }

    public void setBoundingBox(Rect2Pt rect2Pt) {
        this.c = rect2Pt;
    }

    public void setHandId(Integer num) {
        this.f9411a = num;
    }

    public void setHandScore(Float f) {
        this.e = f;
    }

    public void setLabel(GestureType gestureType) {
        this.b = gestureType;
    }

    public void setLandmark(GestureLandmark gestureLandmark) {
        this.d = gestureLandmark;
    }

    @Override // com.oplus.aiunit.core.protocol.ValueType
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("handId", this.f9411a);
            jSONObject.put("label", this.b.value());
            jSONObject.put("boundingBox", this.c.toJson());
            jSONObject.put("landmark", this.d.toJson());
            jSONObject.put("handScore", this.e);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public GestureResult(Integer num, GestureType gestureType, Rect2Pt rect2Pt, GestureLandmark gestureLandmark, Float f) {
        this.f9411a = num;
        this.b = gestureType;
        this.c = rect2Pt;
        this.d = gestureLandmark;
        this.e = f;
    }
}
