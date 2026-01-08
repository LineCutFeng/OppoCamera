package com.baidu.platform.comapi.b;

import android.util.Log;
import com.baidu.mapsdkplatform.comapi.map.e;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.util.JsonBuilder;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comapi.util.NetworkUtil;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comjni.base.networkdetect.NANetworkDetect;

/* compiled from: NetworkLogic.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private NANetworkDetect f1038a;

    /* compiled from: NetworkLogic.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a("netchanged");
        }
    }

    /* compiled from: NetworkLogic.java */
    /* renamed from: com.baidu.platform.comapi.b.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0045b {

        /* renamed from: a  reason: collision with root package name */
        private static final b f1040a = new b(null);
    }

    public /* synthetic */ b(a aVar) {
        this();
    }

    public void b(String str) {
        String netType = SysOSUtil.getInstance().getNetType();
        Log.d("NetworkLogic", "onNetWorkChanged-" + str + ", oldType = " + netType);
        if (str != null && !str.equals(netType)) {
            MapTaskManager.getSingleThreadPool().submit(new a());
        }
    }

    private b() {
    }

    public static b a() {
        return C0045b.f1040a;
    }

    /* access modifiers changed from: private */
    public void a(String str) {
        if (e.b() > 0) {
            Log.d("NetworkLogic", "NetworkDetect");
            if (this.f1038a == null) {
                this.f1038a = new NANetworkDetect();
            }
            String currentNetMode = NetworkUtil.getCurrentNetMode(JNIInitializer.getCachedContext());
            SysOSUtil.getInstance().updateNetType(currentNetMode);
            if (this.f1038a != null) {
                try {
                    JsonBuilder jsonBuilder = new JsonBuilder();
                    jsonBuilder.object();
                    try {
                        jsonBuilder.key("nettype").value(Integer.parseInt(currentNetMode));
                    } catch (NumberFormatException unused) {
                        jsonBuilder.key("nettype").value(-1);
                    }
                    jsonBuilder.key("telecomtype").value(NetworkUtil.getNetworkOperatorType(JNIInitializer.getCachedContext()));
                    jsonBuilder.key("triggerType").value(str);
                    jsonBuilder.endObject();
                    this.f1038a.a(jsonBuilder.toString());
                } catch (Exception unused2) {
                }
            }
        }
    }
}
