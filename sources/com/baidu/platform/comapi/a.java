package com.baidu.platform.comapi;

import android.content.Context;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.platform.comjni.engine.MessageProxy;
import com.baidu.platform.comjni.engine.NAEngine;

/* compiled from: EngineManager.java */
/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    static boolean f1037a = false;
    private NAEngine b;

    public boolean a(Context context) {
        f1037a = false;
        this.b = new NAEngine();
        boolean a2 = NAEngine.a(context, null);
        if (OpenLogUtil.isMapLogEnable()) {
            com.baidu.mapsdkplatform.comapi.commonutils.a a3 = com.baidu.mapsdkplatform.comapi.commonutils.a.a();
            a3.a("initEngine isEngineSuccess = " + a2);
        }
        if (a2) {
            return a2;
        }
        com.baidu.platform.comapi.c.a.a().a("engine_init_failed");
        return false;
    }

    public boolean b(Context context) {
        boolean initLongLinkClient = NAEngine.initLongLinkClient();
        if (!initLongLinkClient) {
            return false;
        }
        return initLongLinkClient;
    }

    public boolean b() {
        f1037a = false;
        return true;
    }

    public void a() {
        if (f1037a) {
            b();
        }
        MessageProxy.destroy();
        NAEngine.c();
        if (this.b != null) {
            this.b = null;
        }
    }
}
