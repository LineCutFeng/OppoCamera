package com.oplus.aiunit.ocr.result;

import com.oplus.aiunit.core.protocol.common.Point;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class OCRItem {
    public int angle;
    public double[][] charBoxes;
    public double[][] charBoxesRect;
    public int isEndOfLine;
    public int itemId;
    public int paragraphNo;
    public double[] paragraphPolygon;
    public double[] polygon;
    public double[] probabilities;
    public double[] rect;
    public String text;

    public OCRItem() {
        this.angle = 0;
        this.text = "";
        this.probabilities = new double[0];
        this.polygon = new double[0];
        this.rect = new double[0];
        this.charBoxes = new double[0];
        this.charBoxesRect = new double[0];
        this.itemId = -1;
        this.isEndOfLine = 1;
        this.paragraphNo = 0;
        this.paragraphPolygon = new double[0];
    }

    public List<Point> getRect() {
        ArrayList arrayList = new ArrayList();
        if (this.rect != null) {
            int i = 0;
            while (true) {
                double[] dArr = this.rect;
                if (i >= dArr.length) {
                    break;
                }
                arrayList.add(new Point(Float.valueOf(BigDecimal.valueOf(dArr[i]).floatValue()), Float.valueOf(BigDecimal.valueOf(this.rect[i + 1]).floatValue())));
                i += 2;
            }
        }
        return arrayList;
    }

    public String getText() {
        return this.text;
    }

    public JSONObject toJson(double d, double d2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("x", d);
        jSONObject.put("y", d2);
        return jSONObject;
    }

    public String toString(String str) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (str.equals("polygon") || str.equals("poly")) {
            double[] dArr = this.polygon;
            int length = dArr.length;
            while (i < length) {
                sb.append((int) dArr[i]);
                sb.append(",");
                i++;
            }
            sb.append("@@##$$,");
        } else if (str.equals("rect")) {
            double[] dArr2 = this.rect;
            int length2 = dArr2.length;
            while (i < length2) {
                sb.append((int) dArr2[i]);
                sb.append(",");
                i++;
            }
        }
        sb.append(this.text);
        return sb.toString();
    }

    public JSONArray toJson(double[] dArr) {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < dArr.length; i += 2) {
            jSONArray.put(toJson(dArr[i], dArr[i + 1]));
        }
        return jSONArray;
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("angle", this.angle);
        jSONObject.put("text", this.text);
        jSONObject.put("item_id", this.itemId);
        jSONObject.put("is_end_of_line", this.isEndOfLine);
        jSONObject.put("rect", toJson(this.rect));
        jSONObject.put("polygon", toJson(this.polygon));
        JSONArray jSONArray = new JSONArray();
        for (double[] dArr : this.charBoxes) {
            jSONArray.put(toJson(dArr));
        }
        jSONObject.put("char_boxes", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        for (double[] dArr2 : this.charBoxesRect) {
            jSONArray2.put(toJson(dArr2));
        }
        jSONObject.put("char_boxes_rect", jSONArray2);
        if (this.probabilities != null) {
            JSONArray jSONArray3 = new JSONArray();
            for (double d : this.probabilities) {
                jSONArray3.put(d);
            }
            jSONObject.put("probabilities", jSONArray3);
        }
        return jSONObject;
    }

    public OCRItem(JSONObject jSONObject) {
        this.angle = 0;
        this.text = "";
        this.probabilities = new double[0];
        this.polygon = new double[0];
        this.rect = new double[0];
        this.charBoxes = new double[0];
        this.charBoxesRect = new double[0];
        this.itemId = -1;
        this.isEndOfLine = 1;
        this.paragraphNo = 0;
        this.paragraphPolygon = new double[0];
        this.angle = jSONObject.getInt("angle");
        this.text = jSONObject.getString("text");
        this.itemId = jSONObject.getInt("item_id");
        try {
            this.isEndOfLine = jSONObject.getInt("is_end_of_line");
        } catch (JSONException unused) {
            this.isEndOfLine = 1;
        }
        if (this.text.isEmpty()) {
            this.probabilities = null;
        } else {
            JSONArray jSONArray = jSONObject.getJSONArray("probabilities");
            this.probabilities = new double[jSONArray.length()];
            for (int i = 0; i < jSONArray.length(); i++) {
                this.probabilities[i] = jSONArray.getDouble(i);
            }
        }
        JSONArray jSONArray2 = jSONObject.getJSONArray("polygon");
        this.polygon = new double[jSONArray2.length() * 2];
        int i2 = 0;
        for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
            JSONObject jSONObject2 = jSONArray2.getJSONObject(i3);
            int i4 = i2 + 1;
            this.polygon[i2] = jSONObject2.getDouble("x");
            i2 = i4 + 1;
            this.polygon[i4] = jSONObject2.getDouble("y");
        }
        JSONArray jSONArray3 = jSONObject.getJSONArray("rect");
        this.rect = new double[jSONArray3.length() * 2];
        int i5 = 0;
        for (int i6 = 0; i6 < jSONArray3.length(); i6++) {
            JSONObject jSONObject3 = jSONArray3.getJSONObject(i6);
            int i7 = i5 + 1;
            this.rect[i5] = jSONObject3.getDouble("x");
            i5 = i7 + 1;
            this.rect[i7] = jSONObject3.getDouble("y");
        }
        JSONArray jSONArray4 = jSONObject.getJSONArray("char_boxes");
        this.charBoxes = new double[jSONArray4.length()];
        for (int i8 = 0; i8 < jSONArray4.length(); i8++) {
            JSONArray jSONArray5 = jSONArray4.getJSONArray(i8);
            double[] dArr = new double[jSONArray5.length() * 2];
            int i9 = 0;
            for (int i10 = 0; i10 < jSONArray5.length(); i10++) {
                JSONObject jSONObject4 = jSONArray5.getJSONObject(i10);
                int i11 = i9 + 1;
                dArr[i9] = jSONObject4.getDouble("x");
                i9 = i11 + 1;
                dArr[i11] = jSONObject4.getDouble("y");
            }
            this.charBoxes[i8] = dArr;
        }
        JSONArray jSONArray6 = jSONObject.getJSONArray("char_boxes_rect");
        this.charBoxesRect = new double[jSONArray6.length()];
        for (int i12 = 0; i12 < jSONArray6.length(); i12++) {
            JSONArray jSONArray7 = jSONArray6.getJSONArray(i12);
            double[] dArr2 = new double[jSONArray7.length() * 2];
            int i13 = 0;
            for (int i14 = 0; i14 < jSONArray7.length(); i14++) {
                JSONObject jSONObject5 = jSONArray7.getJSONObject(i14);
                int i15 = i13 + 1;
                dArr2[i13] = jSONObject5.getDouble("x");
                i13 = i15 + 1;
                dArr2[i15] = jSONObject5.getDouble("y");
            }
            this.charBoxesRect[i12] = dArr2;
        }
    }
}
