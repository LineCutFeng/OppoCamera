package com.baidu.mapsdkplatform.comapi;

import android.content.Context;
import android.content.IntentFilter;
import android.util.Log;
import com.baidu.mapapi.JNIInitializer;
import com.baidu.mapapi.VersionInfo;
import com.baidu.mapapi.common.BaiduMapSDKException;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.mapsdkplatform.comapi.util.SysUpdateObservable;
import com.baidu.mapsdkplatform.comapi.util.c;
import com.baidu.mapsdkplatform.comapi.util.f;
import com.baidu.mapsdkplatform.comjni.tools.a;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class BMapManagerInternal implements PermissionCheck.d {

    /* renamed from: a  reason: collision with root package name */
    private static BMapManagerInternal f869a;
    private Context b;
    private NetworkListener c;
    private int d;
    private CopyOnWriteArrayList<MapAuthListener> e = new CopyOnWriteArrayList<>();

    static {
        NativeLoader.getInstance().loadLibrary(VersionInfo.getKitName());
        a.a();
    }

    private BMapManagerInternal() {
    }

    private void b() {
        Context context;
        NetworkListener networkListener = this.c;
        if (networkListener != null && (context = this.b) != null) {
            context.unregisterReceiver(networkListener);
        }
    }

    public static BMapManagerInternal getInstance() {
        if (f869a == null) {
            f869a = new BMapManagerInternal();
        }
        return f869a;
    }

    public void a(Context context) {
        this.b = context;
    }

    public void c() {
        int i = this.d - 1;
        this.d = i;
        if (i == 0) {
            b();
            Iterator<MapAuthListener> it = this.e.iterator();
            while (it.hasNext()) {
                this.e.remove(it.next());
            }
            f.v();
        }
    }

    public Context d() {
        if (this.b == null) {
            this.b = JNIInitializer.getCachedContext();
        }
        return this.b;
    }

    public void e() {
        if (this.d == 0) {
            if (this.b == null) {
                Context cachedContext = JNIInitializer.getCachedContext();
                this.b = cachedContext;
                if (cachedContext == null) {
                    Log.e("BDMapSDK", "BDMapSDKException: you have not supplyed the global app context info from SDKInitializer.initialize(Context) function.");
                    return;
                }
            }
            this.c = new NetworkListener();
            a();
            SysUpdateObservable.getInstance().updateNetworkInfo(this.b);
        }
        this.d++;
    }

    public boolean permcheck() {
        if (this.b == null) {
            Context cachedContext = JNIInitializer.getCachedContext();
            this.b = cachedContext;
            if (cachedContext == null) {
                Log.e("BDMapSDK", "BDMapSDKException: you have not supplyed the global app context info from SDKInitializer.initialize(Context) function.");
                return false;
            }
        }
        f.e(this.b);
        if (!Initializer.isAgreePrivacyMode()) {
            PermissionCheck.setPrivacyMode(false);
        } else {
            PermissionCheck.setPrivacyMode(true);
        }
        f.b(this.b);
        c.b().a(this.b);
        f.w();
        PermissionCheck.init(this.b);
        PermissionCheck.setPermissionCheckResultListener(this);
        PermissionCheck.permissionCheck();
        if (Initializer.isAgreePrivacyMode()) {
            return true;
        }
        throw new BaiduMapSDKException("not agree privacyMode, please invoke SDKInitializer.setAgreePrivacy(Context, boolean) function");
    }

    public void removeMapAuthListener(MapAuthListener mapAuthListener) {
        if (mapAuthListener != null) {
            this.e.remove(mapAuthListener);
        }
    }

    public void setMapAuthListener(MapAuthListener mapAuthListener) {
        if (mapAuthListener != null) {
            this.e.add(mapAuthListener);
        }
    }

    private void a() {
        NetworkListener networkListener;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        Context context = this.b;
        if (context != null && (networkListener = this.c) != null) {
            context.registerReceiver(networkListener, intentFilter);
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.util.PermissionCheck.d
    public void a(PermissionCheck.c cVar) {
        if (cVar != null) {
            if (cVar.f941a == 0) {
                f.F = cVar.e;
                Iterator<MapAuthListener> it = this.e.iterator();
                while (it.hasNext()) {
                    MapAuthListener next = it.next();
                    if (next != null) {
                        next.setAuthParam(f.F);
                    }
                }
                f.a(cVar.b, cVar.c);
            } else {
                Log.e("baidumapsdk", "Authentication Error\n" + cVar.toString());
            }
            int i = cVar.f941a;
            if (i != PermissionCheck.l && i != PermissionCheck.k && i != PermissionCheck.m && i != PermissionCheck.n && i != PermissionCheck.o) {
                c.b().c(cVar.f);
                c.b().d(cVar.g);
            }
        }
    }
}
