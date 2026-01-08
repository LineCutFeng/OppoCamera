package com.oplus.aiunit.aikit.base.request;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class BaseRequest {
    private Map<String, ? extends Object> extension;
    private String requestId = "";
    private int timeout = 30000;

    public final Map<String, Object> getExtension() {
        return this.extension;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final int getTimeout() {
        return this.timeout;
    }

    public final void setExtension(Map<String, ? extends Object> map) {
        this.extension = map;
    }

    public final void setRequestId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requestId = str;
    }

    public final void setTimeout(int i) {
        this.timeout = i;
    }
}
