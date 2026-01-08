package com.heytap.nearx.cloudconfig.api;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AreaCode.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"areaUrl", "", "Lcom/heytap/nearx/cloudconfig/api/AreaCode;", "com.heytap.nearx.cloudconfig"}, k = 2, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class AreaCodeKt {
    public static final String areaUrl(AreaCode areaCode) {
        Intrinsics.checkParameterIsNotNull(areaCode, "$this$areaUrl");
        return areaCode.host() + "/v2/checkUpdate";
    }
}
