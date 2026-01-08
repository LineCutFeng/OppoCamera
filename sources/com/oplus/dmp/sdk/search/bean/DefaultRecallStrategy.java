package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.Keep;
import com.oplus.dmp.sdk.common.utils.GsonHelper;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes5.dex */
public final class DefaultRecallStrategy extends RecallStrategy {
    private final String params;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultRecallStrategy(SearchExpr searchExpr, int i) {
        super(i, null);
        Intrinsics.checkNotNullParameter(searchExpr, "searchExpr");
        String json = GsonHelper.getGsonOfSearchRequest().toJson(searchExpr);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        this.params = json;
    }

    public final String getParams() {
        return this.params;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public DefaultRecallStrategy(SearchExpr searchExpr) {
        this(searchExpr, 1);
        Intrinsics.checkNotNullParameter(searchExpr, "searchExpr");
    }
}
