package com.baidu.mapsdkplatform.comapi.map;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.VersionInfo;
import com.baidu.mapapi.common.BaiduMapSDKException;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapsdkplatform.comapi.Initializer;
import com.baidu.mapsdkplatform.comapi.NativeLoader;
import com.baidu.mapsdkplatform.comapi.commonutils.SysUpdateUtil;
import com.baidu.mapsdkplatform.comapi.commonutils.a;
import com.baidu.mapsdkplatform.comapi.util.SysUpdateObservable;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.logstatistics.LogStatistics;
import com.baidu.platform.comapi.longlink.BNLongLink;
import com.baidu.platform.comjni.engine.NAEngine;

/* compiled from: EngineManager.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static int f921a;
    private static Context b = BMapManager.getContext();

    static {
        if (!Initializer.isInitialized()) {
            NativeLoader.getInstance().loadLibrary(VersionInfo.getKitName());
        }
        if (VersionInfo.getApiVersion().equals(VersionInfo.getApiVersion())) {
            NativeLoader.getInstance().loadLibrary(VersionInfo.getKitName());
            return;
        }
        throw new BaiduMapSDKException("the version of map is not match with base");
    }

    public static void a() {
        f921a--;
        if (OpenLogUtil.isMapLogEnable()) {
            a.a().a("BasicMap destroy mRef = " + f921a);
        }
        if (f921a == 0) {
            SysUpdateObservable.getInstance().clearObserver();
            a.a().c();
            LogStatistics.getInstance().a();
            JNIInitializer.destroy();
        }
    }

    public static int b() {
        return f921a;
    }

    public static void c() {
        if (f921a == 0) {
            if (b == null) {
                Context cachedContext = JNIInitializer.getCachedContext();
                b = cachedContext;
                if (cachedContext == null) {
                    Log.e("BDMapSDK", "you have not supplyed the global app context info from SDKInitializer.initialize(Context) function.");
                    return;
                }
            }
            SysOSUtil.updateCuid();
            a.a().b();
            JNIInitializer.attach((Application) b, true, false, false, true);
            JNIInitializer.initEngine();
            JNIInitializer.initEngineResource(new AppResList());
            com.baidu.platform.comapi.util.e.a();
            BNLongLink.initLongLink();
            NAEngine.b();
            NAEngine.startRunningRequest();
            SysUpdateObservable.getInstance().addObserver(new SysUpdateUtil());
            SysUpdateObservable.getInstance().init("");
            com.baidu.platform.comapi.util.e.d();
        }
        f921a++;
        if (OpenLogUtil.isMapLogEnable()) {
            a.a().a("BasicMap init mRef = " + f921a);
        }
    }
}
