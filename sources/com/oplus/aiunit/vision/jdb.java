package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: JsonContainer.kt */
/* loaded from: classes11.dex */
public final class jdb {

    /* renamed from: a  reason: collision with root package name */
    public final JSONObject f5848a;

    public jdb(JSONObject jSONObject) {
        this.f5848a = jSONObject;
    }

    public final long a(String str) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        if (c(str)) {
            return 0;
        }
        return this.f5848a.getLong(str);
    }

    public final String b(String str) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        if (c(str)) {
            return null;
        }
        return this.f5848a.optString(str);
    }

    public final boolean c(String str) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        JSONObject jSONObject = this.f5848a;
        if (!jSONObject.isNull(str) && jSONObject.opt(str) != null) {
            return false;
        }
        return true;
    }

    public final String toString() {
        String jSONObject = this.f5848a.toString();
        Intrinsics.checkExpressionValueIsNotNull(jSONObject, "jsonObject.toString()");
        return jSONObject;
    }
}
