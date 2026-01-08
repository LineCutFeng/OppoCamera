package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.Keep;
import com.oplus.dmp.sdk.common.utils.GsonHelper;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes5.dex */
public final class CommonBriefFilter extends Filter {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CommonBriefFilter(String str, FilterCondition filterCondition) {
        super(null);
        Intrinsics.checkNotNullParameter(str, "fieldName");
        Intrinsics.checkNotNullParameter(filterCondition, "filterCondition");
        String json = GsonHelper.toJson(filterCondition);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        setParams(json);
        setFieldName(str);
    }
}
