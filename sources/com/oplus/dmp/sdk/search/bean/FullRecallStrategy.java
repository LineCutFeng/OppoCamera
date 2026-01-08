package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.Keep;
import com.oplus.dmp.sdk.common.utils.GsonHelper;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes5.dex */
public final class FullRecallStrategy extends RecallStrategy {
    private final String params;

    public FullRecallStrategy(int i) {
        super(i, null);
        String json = GsonHelper.getGsonOfSearchRequest().toJson(SearchExpr.INTERNAL_FULL_SEARCH_EXPR);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        this.params = json;
    }

    public final String getParams() {
        return this.params;
    }

    public FullRecallStrategy() {
        this(1);
    }
}
