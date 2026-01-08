package com.oplus.aiunit.ocr.result;

import com.oplus.aiunit.core.protocol.ValueType;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class OCRTextPreClassifyResult implements ValueType {
    public Integer result;

    public OCRTextPreClassifyResult() {
    }

    public static OCRTextPreClassifyResult fromJson(String str) {
        OCRTextPreClassifyResult oCRTextPreClassifyResult = new OCRTextPreClassifyResult();
        try {
            oCRTextPreClassifyResult.result = Integer.valueOf(new JSONObject(str).getInt("result"));
            return oCRTextPreClassifyResult;
        } catch (Exception unused) {
            return null;
        }
    }

    public Integer getResult() {
        return this.result;
    }

    public void setResult(Integer num) {
        this.result = num;
    }

    @Override // com.oplus.aiunit.core.protocol.ValueType
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", this.result);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public OCRTextPreClassifyResult(Integer num) {
        this.result = num;
    }
}
