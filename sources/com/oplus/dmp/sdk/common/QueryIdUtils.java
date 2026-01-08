package com.oplus.dmp.sdk.common;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: QueryIdUtils.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/oplus/dmp/sdk/common/QueryIdUtils;", "", "()V", "getQueryId", "", "common_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class QueryIdUtils {
    public static final QueryIdUtils INSTANCE = new QueryIdUtils();

    private QueryIdUtils() {
    }

    @JvmStatic
    public static final String getQueryId() {
        return String.valueOf(System.currentTimeMillis());
    }
}
