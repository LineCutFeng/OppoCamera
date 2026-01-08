package com.oplus.aiunit.core.protocol.common;

import com.oplus.aiunit.core.protocol.ValueType;
import java.math.BigDecimal;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class Point implements ValueType {
    Float x;
    Float y;

    public Point() {
    }

    public static Point fromJson(String str) {
        Point point = new Point();
        try {
            JSONObject jSONObject = new JSONObject(str);
            point.x = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("x")).floatValue());
            point.y = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("y")).floatValue());
            return point;
        } catch (Exception unused) {
            return null;
        }
    }

    public Float getX() {
        return this.x;
    }

    public Float getY() {
        return this.y;
    }

    public void setX(Float f) {
        this.x = f;
    }

    public void setY(Float f) {
        this.y = f;
    }

    @Override // com.oplus.aiunit.core.protocol.ValueType
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", this.x);
            jSONObject.put("y", this.y);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public Point(Float f, Float f2) {
        this.x = f;
        this.y = f2;
    }
}
