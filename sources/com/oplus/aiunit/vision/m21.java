package com.oplus.aiunit.vision;

import android.content.Context;
import com.platform.account.net.app.AppConfig;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.HttpUrl;

/* compiled from: AppContext.java */
/* loaded from: classes4.dex */
public final class m21 {

    /* renamed from: a  reason: collision with root package name */
    public static Context f7015a;
    public static AppConfig b;
    public static final ConcurrentHashMap c = new ConcurrentHashMap();

    public static yz9 a(String str) {
        if (str == null) {
            return null;
        }
        try {
            HttpUrl parse = HttpUrl.parse(str);
            if (parse != null) {
                str = new HttpUrl.Builder().host(parse.host()).scheme(parse.scheme()).build().toString();
            }
        } catch (Exception e) {
            jn3.e("AppContext", "exception = " + e.getMessage());
        }
        return (yz9) c.get(str);
    }
}
