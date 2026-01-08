package com.platform.usercenter.account.ams;

import androidx.annotation.Keep;
import java.util.Map;

@Keep
/* loaded from: classes4.dex */
public interface ITraceUploader {
    public static final String SDK_TRACE_ID = "sdk_trace_id";

    void init(String str, String str2, String str3);

    void upload(String str, String str2, String str3, Map<String, String> map);
}
