package com.oplus.aiunit.core.protocol.common;

import com.oplus.aiunit.core.protocol.ValueType;
import java.math.BigDecimal;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class Rect2f implements ValueType {
    Float height;
    Float width;
    Float x;
    Float y;

    public Rect2f() {
    }

    public static Rect2f fromJson(String str) {
        Rect2f rect2f = new Rect2f();
        try {
            JSONObject jSONObject = new JSONObject(str);
            rect2f.x = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("x")).floatValue());
            rect2f.y = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("y")).floatValue());
            rect2f.width = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("width")).floatValue());
            rect2f.height = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("height")).floatValue());
            return rect2f;
        } catch (Exception unused) {
            return null;
        }
    }

    public Float getHeight() {
        return this.height;
    }

    public Float getWidth() {
        return this.width;
    }

    public Float getX() {
        return this.x;
    }

    public Float getY() {
        return this.y;
    }

    public void setHeight(Float f) {
        this.height = f;
    }

    public void setWidth(Float f) {
        this.width = f;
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
            jSONObject.put("width", this.width);
            jSONObject.put("height", this.height);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public Rect2f(Float f, Float f2, Float f3, Float f4) {
        this.x = f;
        this.y = f2;
        this.width = f3;
        this.height = f4;
    }
}
