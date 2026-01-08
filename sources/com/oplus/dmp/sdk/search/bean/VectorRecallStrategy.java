package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.Keep;
import com.oplus.dmp.sdk.common.utils.GsonHelper;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes5.dex */
public final class VectorRecallStrategy extends RecallStrategy {
    private final VectorRecallStrategyParam paramEntity;
    private final String params;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public VectorRecallStrategy(VectorRecallStrategyParam vectorRecallStrategyParam, int i) {
        super(i, null);
        Intrinsics.checkNotNullParameter(vectorRecallStrategyParam, "paramEntity");
        this.paramEntity = vectorRecallStrategyParam;
        String json = GsonHelper.toJson(vectorRecallStrategyParam);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        this.params = json;
    }

    public final VectorRecallStrategyParam getParamEntity() {
        return this.paramEntity;
    }

    public final String getParams() {
        return this.params;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public VectorRecallStrategy(VectorRecallStrategyParam vectorRecallStrategyParam) {
        this(vectorRecallStrategyParam, 1);
        Intrinsics.checkNotNullParameter(vectorRecallStrategyParam, "paramEntity");
    }
}
