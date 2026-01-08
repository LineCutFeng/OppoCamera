package com.oplus.aiunit.core.protocol.common;

import com.oplus.aiunit.core.protocol.ValueType;
import java.math.BigDecimal;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class Rect2Pt implements ValueType {
    Float xmax;
    Float xmin;
    Float ymax;
    Float ymin;

    public Rect2Pt() {
    }

    public static Rect2Pt fromJson(String str) {
        Rect2Pt rect2Pt = new Rect2Pt();
        try {
            JSONObject jSONObject = new JSONObject(str);
            rect2Pt.ymin = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("ymin")).floatValue());
            rect2Pt.xmin = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("xmin")).floatValue());
            rect2Pt.ymax = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("ymax")).floatValue());
            rect2Pt.xmax = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("xmax")).floatValue());
            return rect2Pt;
        } catch (Exception unused) {
            return null;
        }
    }

    public Float getXmax() {
        return this.xmax;
    }

    public Float getXmin() {
        return this.xmin;
    }

    public Float getYmax() {
        return this.ymax;
    }

    public Float getYmin() {
        return this.ymin;
    }

    public void setXmax(Float f) {
        this.xmax = f;
    }

    public void setXmin(Float f) {
        this.xmin = f;
    }

    public void setYmax(Float f) {
        this.ymax = f;
    }

    public void setYmin(Float f) {
        this.ymin = f;
    }

    @Override // com.oplus.aiunit.core.protocol.ValueType
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ymin", this.ymin);
            jSONObject.put("xmin", this.xmin);
            jSONObject.put("ymax", this.ymax);
            jSONObject.put("xmax", this.xmax);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public Rect2Pt(Float f, Float f2, Float f3, Float f4) {
        this.ymin = f;
        this.xmin = f2;
        this.ymax = f3;
        this.xmax = f4;
    }
}
