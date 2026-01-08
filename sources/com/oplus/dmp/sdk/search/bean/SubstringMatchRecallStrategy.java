package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.Keep;
import com.oplus.dmp.sdk.common.utils.GsonHelper;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes5.dex */
public final class SubstringMatchRecallStrategy extends RecallStrategy {
    private final SubstringMatchRecallStrategyParam paramEntity;
    private final String params;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SubstringMatchRecallStrategy(SubstringMatchRecallStrategyParam substringMatchRecallStrategyParam, int i) {
        super(i, null);
        Intrinsics.checkNotNullParameter(substringMatchRecallStrategyParam, "paramEntity");
        this.paramEntity = substringMatchRecallStrategyParam;
        String json = GsonHelper.getGsonOfSearchRequest().toJson(substringMatchRecallStrategyParam);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        this.params = json;
    }

    public final SubstringMatchRecallStrategyParam getParamEntity() {
        return this.paramEntity;
    }

    public final String getParams() {
        return this.params;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public SubstringMatchRecallStrategy(SubstringMatchRecallStrategyParam substringMatchRecallStrategyParam) {
        this(substringMatchRecallStrategyParam, 1);
        Intrinsics.checkNotNullParameter(substringMatchRecallStrategyParam, "paramEntity");
    }
}
