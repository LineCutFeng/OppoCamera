package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.oplus.account.netrequest.bean.AcHostUrlConfig;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: AcHostConfigManager.java */
/* loaded from: classes6.dex */
public final class lr {

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap<String, AcHostUrlConfig> f6882a = new ConcurrentHashMap<>();
    public volatile String b;
    public String c;

    /* compiled from: AcHostConfigManager.java */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final lr f6883a = new lr();
    }

    public final void a(Context context, String str, String str2, Map<String, String> map) {
        AcHostUrlConfig acHostUrlConfig = new AcHostUrlConfig();
        acHostUrlConfig.f1592a.putAll(map);
        this.f6882a.put(str, acHostUrlConfig);
        this.c = str2;
        sr a2 = sr.a(context);
        long a3 = cs.a();
        SharedPreferences.Editor editor = a2.b;
        editor.putLong("key_last_fetch_config_time", a3);
        editor.commit();
        String json = new Gson().toJson(map);
        sr a4 = sr.a(context);
        a4.getClass();
        SharedPreferences.Editor editor2 = a4.b;
        editor2.putString("key_host_config" + str, json);
        editor2.commit();
        sr a5 = sr.a(context);
        String str3 = this.c;
        SharedPreferences.Editor editor3 = a5.b;
        editor3.putString("key_user_region", str3);
        editor3.commit();
    }
}
