package com.oplus.aiunit.eraser.data;

import android.util.Log;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.nx9;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class AutoCorrectionResult {
    public static final Companion Companion = new Companion(null);
    public String c;
    public String d;
    public String e;
    public double f;
    public double g;
    public double h;
    public int i;
    public String j;

    /* renamed from: a  reason: collision with root package name */
    public int f1667a = -1;
    public int b = -1;
    public Boolean k = Boolean.FALSE;

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final AutoCorrectionResult fromJson(int i, String str) {
            String str2;
            Exception e;
            JSONObject jSONObject;
            int optInt;
            int optInt2;
            String optString;
            String optString2;
            JSONObject jSONObject2;
            String str3;
            String str4;
            double d;
            int i2;
            JSONObject jSONObject3;
            Boolean bool;
            double d2;
            double d3;
            Intrinsics.checkNotNullParameter(str, "jsonStr");
            try {
                AILog.d("AutoCorrectionResult", "jsonStr = " + str);
                jSONObject = new JSONObject(str);
                optInt = jSONObject.optInt("code", -1);
                optInt2 = jSONObject.optInt("specificCode", -1);
                optString = jSONObject.optString("message");
                optString2 = jSONObject.optString("reqId");
                Object remove = jSONObject.remove("data");
                if (remove instanceof JSONObject) {
                    jSONObject2 = (JSONObject) remove;
                } else {
                    jSONObject2 = null;
                }
                str3 = "";
                if (jSONObject2 != null) {
                    str4 = jSONObject2.optString("version", str3);
                } else {
                    str4 = null;
                }
                if (str4 != null) {
                    str3 = str4;
                }
                d = 0.0d;
                if (jSONObject2 != null) {
                    d = jSONObject2.optDouble("rotation_angle", 0.0d);
                }
                i2 = 0;
                if (jSONObject2 != null) {
                    i2 = jSONObject2.optInt("scene_category", 0);
                }
                if (jSONObject2 != null) {
                    jSONObject3 = jSONObject2.optJSONObject("perspective_angle");
                } else {
                    jSONObject3 = null;
                }
                if (jSONObject2 != null) {
                    bool = Boolean.valueOf(jSONObject2.optBoolean("out_of_range"));
                } else {
                    bool = null;
                }
                Log.d("AIUnit-AutoCorrectionResult", "perspective angle = " + jSONObject3);
                if (jSONObject3 != null) {
                    double optDouble = jSONObject3.optDouble("x_angle", 0.0d);
                    d2 = jSONObject3.optDouble("y_angle", 0.0d);
                    str2 = "AIUnit-AutoCorrectionResult";
                    d3 = optDouble;
                } else {
                    str2 = "AIUnit-AutoCorrectionResult";
                    d3 = 0.0d;
                    d2 = 0.0d;
                }
            } catch (Exception e2) {
                e = e2;
                str2 = "AIUnit-AutoCorrectionResult";
            }
            try {
                jSONObject.put("version", str3);
                jSONObject.put("rotationX", d3);
                jSONObject.put("rotationY", d2);
                jSONObject.put("rotationZ", d);
                jSONObject.put("sceneCategory", i2);
                jSONObject.put("outOfRange", bool);
                AutoCorrectionResult autoCorrectionResult = new AutoCorrectionResult();
                autoCorrectionResult.setCode(optInt);
                autoCorrectionResult.setSpecificCode(optInt2);
                autoCorrectionResult.setMessage(optString);
                autoCorrectionResult.setReqId(optString2);
                autoCorrectionResult.setJsonStr(jSONObject.toString());
                autoCorrectionResult.setVersion(str3);
                autoCorrectionResult.setRotationX(d3);
                autoCorrectionResult.setRotationY(d2);
                autoCorrectionResult.setRotationZ(d);
                autoCorrectionResult.setSceneCategory(i2);
                autoCorrectionResult.setOutOfRange(bool);
                return autoCorrectionResult;
            } catch (Exception e3) {
                e = e3;
                Log.e(str2, "fromJson err. " + e.getMessage());
                AutoCorrectionResult autoCorrectionResult2 = new AutoCorrectionResult();
                autoCorrectionResult2.setCode(i);
                autoCorrectionResult2.setMessage(nx9.a("ImageCorrectionResult(code = ", autoCorrectionResult2.getCode(), ", specificCode = ", autoCorrectionResult2.getSpecificCode(), ")"));
                return autoCorrectionResult2;
            }
        }
    }

    @JvmStatic
    public static final AutoCorrectionResult fromJson(int i, String str) {
        return Companion.fromJson(i, str);
    }

    public final int getCode() {
        return this.f1667a;
    }

    public final String getJsonStr() {
        return this.j;
    }

    public final String getMessage() {
        return this.c;
    }

    public final Boolean getOutOfRange() {
        return this.k;
    }

    public final String getReqId() {
        return this.d;
    }

    public final double getRotationX() {
        return this.f;
    }

    public final double getRotationY() {
        return this.g;
    }

    public final double getRotationZ() {
        return this.h;
    }

    public final int getSceneCategory() {
        return this.i;
    }

    public final int getSpecificCode() {
        return this.b;
    }

    public final String getVersion() {
        return this.e;
    }

    public final void setCode(int i) {
        this.f1667a = i;
    }

    public final void setJsonStr(String str) {
        this.j = str;
    }

    public final void setMessage(String str) {
        this.c = str;
    }

    public final void setOutOfRange(Boolean bool) {
        this.k = bool;
    }

    public final void setReqId(String str) {
        this.d = str;
    }

    public final void setRotationX(double d) {
        this.f = d;
    }

    public final void setRotationY(double d) {
        this.g = d;
    }

    public final void setRotationZ(double d) {
        this.h = d;
    }

    public final void setSceneCategory(int i) {
        this.i = i;
    }

    public final void setSpecificCode(int i) {
        this.b = i;
    }

    public final void setVersion(String str) {
        this.e = str;
    }

    public String toString() {
        String str = this.j;
        if (str != null) {
            return str;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("code", Integer.valueOf(this.f1667a));
        jSONObject.putOpt("specificCode", Integer.valueOf(this.b));
        jSONObject.putOpt("message", this.c);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        return jSONObject2;
    }
}
