package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AnimatorEntity.kt */
/* loaded from: classes11.dex */
public final class xy0 {

    /* renamed from: a  reason: collision with root package name */
    public final JSONObject f12317a;

    public xy0(String str, float... fArr) {
        Intrinsics.checkNotNullParameter(str, "paramsName");
        Intrinsics.checkNotNullParameter(fArr, "values");
        JSONObject jSONObject = new JSONObject();
        this.f12317a = jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray(fArr);
        jSONObject.put("params", jSONObject2);
        switch (str.hashCode()) {
            case -1225497657:
                if (str.equals("translationX")) {
                    jSONObject2.put("translationX", jSONArray);
                    return;
                }
                return;
            case -1225497656:
                if (str.equals("translationY")) {
                    jSONObject2.put("translationY", jSONArray);
                    return;
                }
                return;
            case -908189618:
                if (str.equals("scaleX")) {
                    jSONObject2.put("scaleX", jSONArray);
                    return;
                }
                return;
            case -908189617:
                if (str.equals("scaleY")) {
                    jSONObject2.put("scaleY", jSONArray);
                    return;
                }
                return;
            case -40300674:
                if (str.equals("rotation")) {
                    jSONObject2.put("rotation", jSONArray);
                    return;
                }
                return;
            case 92909918:
                if (str.equals("alpha")) {
                    jSONObject2.put("alpha", jSONArray);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
