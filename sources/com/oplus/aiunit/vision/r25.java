package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: DSLUtils.kt */
/* loaded from: classes11.dex */
public final class r25 implements s9a {
    public static void a(JSONObject jSONObject, String str, String str2, Object obj) {
        Intrinsics.checkNotNullParameter(jSONObject, "jsonObject");
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "key");
        if (Intrinsics.areEqual(str, jSONObject.optString("id"))) {
            if (obj == null) {
                jSONObject.remove(str2);
            } else {
                jSONObject.put(str2, obj);
            }
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("child");
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (Intrinsics.areEqual("constraint", optJSONObject.getString("type"))) {
                    Intrinsics.checkNotNullExpressionValue(optJSONObject, "entityObject");
                    a(optJSONObject, str, str2, obj);
                } else {
                    Intrinsics.checkNotNullExpressionValue(optJSONObject, "entityObject");
                    if (Intrinsics.areEqual(str, optJSONObject.optString("id"))) {
                        if (obj == null) {
                            optJSONObject.remove(str2);
                        } else {
                            optJSONObject.put(str2, obj);
                        }
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.s9a
    public void onError(int i, String str) {
        kg8.l("Search.MultiModalAbilityImpl", 3, dl2.a("createEngine. code: ", i, ", msg: ", str), null);
    }
}
