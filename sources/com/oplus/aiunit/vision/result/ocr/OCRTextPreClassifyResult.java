package com.oplus.aiunit.vision.result.ocr;

import com.oplus.aiunit.core.protocol.ValueType;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class OCRTextPreClassifyResult implements ValueType {

    /* renamed from: a  reason: collision with root package name */
    public Integer f9416a;

    public OCRTextPreClassifyResult() {
    }

    public static OCRTextPreClassifyResult fromJson(String str) {
        OCRTextPreClassifyResult oCRTextPreClassifyResult = new OCRTextPreClassifyResult();
        try {
            oCRTextPreClassifyResult.f9416a = Integer.valueOf(new JSONObject(str).getInt("result"));
            return oCRTextPreClassifyResult;
        } catch (Exception unused) {
            return null;
        }
    }

    public Integer getResult() {
        return this.f9416a;
    }

    public void setResult(Integer num) {
        this.f9416a = num;
    }

    @Override // com.oplus.aiunit.core.protocol.ValueType
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", this.f9416a);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public OCRTextPreClassifyResult(Integer num) {
        this.f9416a = num;
    }
}
