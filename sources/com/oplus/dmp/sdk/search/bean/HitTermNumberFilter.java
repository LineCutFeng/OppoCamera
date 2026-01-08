package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Keep
/* loaded from: classes5.dex */
public final class HitTermNumberFilter extends Filter {
    public HitTermNumberFilter(double d, boolean z) {
        super(null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("filterOnlyDefaultRecall", z);
        jSONObject.put("filterPercent", d);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        setParams(jSONObject2);
    }

    public HitTermNumberFilter(double d) {
        this(d, true);
    }
}
