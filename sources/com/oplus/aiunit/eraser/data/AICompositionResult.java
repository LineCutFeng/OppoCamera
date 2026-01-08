package com.oplus.aiunit.eraser.data;

import android.util.Log;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.nx9;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class AICompositionResult {
    public static final Companion Companion = new Companion(null);
    public String c;
    public String d;
    public String e;
    public double f;
    public String h;
    public double i;
    public double j;
    public int k;

    /* renamed from: a  reason: collision with root package name */
    public int f1666a = -1;
    public int b = -1;
    public List<AICompositionDataItem> g = new ArrayList();

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final AICompositionResult fromJson(int i, String str) {
            JSONObject jSONObject;
            String str2;
            String str3;
            JSONObject jSONObject2;
            double d;
            int i2;
            double d2;
            JSONArray jSONArray;
            double d3;
            int i3;
            int i4;
            double d4;
            String str4;
            JSONArray jSONArray2;
            int[] iArr;
            double[] dArr;
            String str5 = "ratio_type";
            Intrinsics.checkNotNullParameter(str, "jsonStr");
            try {
                AILog.d("AICompositionResult", "jsonStr = " + str);
                JSONObject jSONObject3 = new JSONObject(str);
                int optInt = jSONObject3.optInt("code", -1);
                int optInt2 = jSONObject3.optInt("specificCode", -1);
                String optString = jSONObject3.optString("message");
                String optString2 = jSONObject3.optString("reqId");
                Object remove = jSONObject3.remove("data");
                if (remove instanceof JSONObject) {
                    jSONObject = (JSONObject) remove;
                } else {
                    jSONObject = null;
                }
                double d5 = 0.0d;
                if (jSONObject != null) {
                    d5 = jSONObject.optDouble("rotation_angle", 0.0d);
                }
                String str6 = "";
                if (jSONObject != null) {
                    str2 = jSONObject.optString("version", str6);
                } else {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = str6;
                }
                int i5 = 0;
                if (jSONObject != null) {
                    str3 = optString2;
                    i5 = jSONObject.optInt("scene_category", 0);
                } else {
                    str3 = optString2;
                }
                if (jSONObject != null) {
                    jSONObject2 = jSONObject.optJSONObject("perspective_angle");
                } else {
                    jSONObject2 = null;
                }
                Log.i("AIUnit-AICompositionResult", "perspective angle = " + jSONObject2);
                if (jSONObject2 != null) {
                    i2 = optInt2;
                    d2 = jSONObject2.optDouble("x_angle", 0.0d);
                    d = jSONObject2.optDouble("y_angle", 0.0d);
                } else {
                    i2 = optInt2;
                    d = 0.0d;
                    d2 = 0.0d;
                }
                if (jSONObject != null) {
                    jSONArray = jSONObject.optJSONArray("crop_boxes");
                } else {
                    jSONArray = null;
                }
                JSONArray jSONArray3 = new JSONArray();
                ArrayList arrayList = new ArrayList();
                if (optInt != 0 || jSONArray == null) {
                    i4 = optInt;
                    d3 = d2;
                    i3 = i5;
                } else {
                    i4 = optInt;
                    int length = jSONArray.length();
                    i3 = i5;
                    Log.i("AIUnit-AICompositionResult", "cropArray = " + length);
                    int i6 = 0;
                    while (i6 < length) {
                        Object obj = jSONArray.get(i6);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                        JSONObject jSONObject4 = (JSONObject) obj;
                        String optString3 = jSONObject4.optString(str5, str6);
                        jSONObject4.remove(str5);
                        jSONObject4.put("ratioType", optString3);
                        JSONArray optJSONArray = jSONObject4.optJSONArray("type");
                        if (optJSONArray != null) {
                            Intrinsics.checkNotNull(optJSONArray);
                            jSONArray2 = jSONArray;
                            int length2 = optJSONArray.length();
                            str4 = str6;
                            iArr = new int[length2];
                            d4 = d2;
                            for (int i7 = 0; i7 < length2; i7++) {
                                iArr[i7] = optJSONArray.optInt(i7);
                            }
                        } else {
                            jSONArray2 = jSONArray;
                            d4 = d2;
                            str4 = str6;
                            iArr = null;
                        }
                        JSONArray optJSONArray2 = jSONObject4.optJSONArray("coordinates");
                        if (optJSONArray2 != null) {
                            Intrinsics.checkNotNull(optJSONArray2);
                            int length3 = optJSONArray2.length();
                            dArr = new double[length3];
                            for (int i8 = 0; i8 < length3; i8++) {
                                dArr[i8] = optJSONArray2.optDouble(i8);
                            }
                        } else {
                            dArr = null;
                        }
                        AICompositionDataItem aICompositionDataItem = new AICompositionDataItem(iArr, optString3, dArr);
                        aICompositionDataItem.setJsonStr(jSONObject4.toString());
                        jSONArray3.put(jSONObject4);
                        arrayList.add(aICompositionDataItem);
                        i6++;
                        length = length;
                        str5 = str5;
                        jSONArray = jSONArray2;
                        str6 = str4;
                        d2 = d4;
                    }
                    d3 = d2;
                }
                Log.d("AIUnit-AICompositionResult", "boxList size = " + arrayList.size());
                Log.d("AIUnit-AICompositionResult", "cropBoxJson size = " + jSONArray3.length());
                jSONObject3.put("version", str2);
                jSONObject3.put("rotationAngle", d5);
                jSONObject3.put("cropBoxes", jSONArray3);
                jSONObject3.put("rotationX", d3);
                jSONObject3.put("rotationY", d);
                jSONObject3.put("sceneCategory", i3);
                AICompositionResult aICompositionResult = new AICompositionResult();
                aICompositionResult.setCode(i4);
                aICompositionResult.setSpecificCode(i2);
                aICompositionResult.setMessage(optString);
                aICompositionResult.setReqId(str3);
                aICompositionResult.setJsonStr(jSONObject3.toString());
                aICompositionResult.setCropBoxes(arrayList);
                aICompositionResult.setRotationAngle(d5);
                aICompositionResult.setVersion(str2);
                aICompositionResult.setRotationX(d3);
                aICompositionResult.setRotationY(d);
                aICompositionResult.setSceneCategory(i3);
                return aICompositionResult;
            } catch (Exception e) {
                Log.e("AIUnit-AICompositionResult", "fromJson err = " + e);
                AICompositionResult aICompositionResult2 = new AICompositionResult();
                aICompositionResult2.setCode(i);
                aICompositionResult2.setMessage(nx9.a("AICompositionResult(code = ", aICompositionResult2.getCode(), ", specificCode = ", aICompositionResult2.getSpecificCode(), ")"));
                return aICompositionResult2;
            }
        }
    }

    @JvmStatic
    public static final AICompositionResult fromJson(int i, String str) {
        return Companion.fromJson(i, str);
    }

    public final int getCode() {
        return this.f1666a;
    }

    public final List<AICompositionDataItem> getCropBoxes() {
        return this.g;
    }

    public final String getJsonStr() {
        return this.h;
    }

    public final String getMessage() {
        return this.c;
    }

    public final String getReqId() {
        return this.d;
    }

    public final double getRotationAngle() {
        return this.f;
    }

    public final double getRotationX() {
        return this.i;
    }

    public final double getRotationY() {
        return this.j;
    }

    public final int getSceneCategory() {
        return this.k;
    }

    public final int getSpecificCode() {
        return this.b;
    }

    public final String getVersion() {
        return this.e;
    }

    public final void setCode(int i) {
        this.f1666a = i;
    }

    public final void setCropBoxes(List<AICompositionDataItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.g = list;
    }

    public final void setJsonStr(String str) {
        this.h = str;
    }

    public final void setMessage(String str) {
        this.c = str;
    }

    public final void setReqId(String str) {
        this.d = str;
    }

    public final void setRotationAngle(double d) {
        this.f = d;
    }

    public final void setRotationX(double d) {
        this.i = d;
    }

    public final void setRotationY(double d) {
        this.j = d;
    }

    public final void setSceneCategory(int i) {
        this.k = i;
    }

    public final void setSpecificCode(int i) {
        this.b = i;
    }

    public final void setVersion(String str) {
        this.e = str;
    }

    public String toString() {
        String str = this.h;
        if (str != null) {
            return str;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("code", Integer.valueOf(this.f1666a));
        jSONObject.putOpt("specificCode", Integer.valueOf(this.b));
        jSONObject.putOpt("message", this.c);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        return jSONObject2;
    }
}
