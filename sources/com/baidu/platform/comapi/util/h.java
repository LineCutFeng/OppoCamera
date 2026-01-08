package com.baidu.platform.comapi.util;

import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.platform.comjni.base.sdkauth.NASDKAuth;
import com.baidu.platform.comjni.base.sdkauth.a;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.zm7;

/* compiled from: MapAuthManager.java */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private static volatile h f1172a;
    private NASDKAuth b = new NASDKAuth();

    private h() {
    }

    public static void a() {
        if (f1172a != null) {
            synchronized (h.class) {
                if (f1172a != null) {
                    f1172a.c();
                    f1172a = null;
                }
            }
        }
    }

    public static h b() {
        if (f1172a == null) {
            synchronized (h.class) {
                if (f1172a == null) {
                    f1172a = new h();
                }
            }
        }
        return f1172a;
    }

    private void c() {
        this.b.dispose();
    }

    public boolean a(String str, int i) {
        if (str == null) {
            return false;
        }
        a aVar = a.ParkingSpace;
        if ((aVar.a() & i) != 0) {
            this.b.a(str, aVar.a());
        }
        a aVar2 = a.WaterMark;
        if ((i & aVar2.a()) == 0) {
            return true;
        }
        String str2 = "token=" + AppMD5.encodeUrlParamsValue(str);
        StringBuilder b = zm7.b(str2, "&sign=");
        b.append(AppMD5.getSignMD5String(str2));
        this.b.a(lda.b("https://api.map.baidu.com/sdkproxy/lbs_androidsdk/api_watermark/sdk_get_auth?", b.toString()), aVar2.a());
        return true;
    }
}
