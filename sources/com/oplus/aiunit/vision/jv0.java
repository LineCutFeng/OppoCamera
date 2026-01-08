package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: AnimEntity.kt */
/* loaded from: classes11.dex */
public final class jv0 {

    /* renamed from: a  reason: collision with root package name */
    public final JSONObject f6059a;

    public jv0(String str) {
        Intrinsics.checkNotNullParameter(str, "id");
        JSONObject jSONObject = new JSONObject();
        this.f6059a = jSONObject;
        jSONObject.put("id", str);
    }
}
