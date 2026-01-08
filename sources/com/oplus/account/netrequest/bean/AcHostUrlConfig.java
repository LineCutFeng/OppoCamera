package com.oplus.account.netrequest.bean;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class AcHostUrlConfig {

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f1592a = new ConcurrentHashMap();

    public static AcHostUrlConfig a(String str) {
        AcHostUrlConfig acHostUrlConfig = new AcHostUrlConfig();
        if (TextUtils.isEmpty(str)) {
            return acHostUrlConfig;
        }
        acHostUrlConfig.f1592a.putAll((Map) new Gson().fromJson(str, new TypeToken<Map<String, String>>() { // from class: com.oplus.account.netrequest.bean.AcHostUrlConfig.1
        }.getType()));
        return acHostUrlConfig;
    }
}
