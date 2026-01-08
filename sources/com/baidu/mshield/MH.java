package com.baidu.mshield;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mshield.rp.Receiver;
import com.baidu.mshield.utility.g;
import com.baidu.mshield.x0.EngineImpl;
import com.baidu.sec.privacy.b.b;
import java.util.HashMap;

/* loaded from: classes.dex */
public class MH {
    private static boolean isLoad = false;
    private static Receiver sdkRceiver;

    /* loaded from: classes.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Context f954a;
        public final /* synthetic */ HashMap b;

        /* renamed from: com.baidu.mshield.MH$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0035a implements com.baidu.sec.privacy.a {
            public C0035a(a aVar) {
            }

            @Override // com.baidu.sec.privacy.a
            public boolean a() {
                com.baidu.mshield.b.c.a.b("MethodImpl.isAgreePolicy()=" + com.baidu.mshield.core.a.a());
                return com.baidu.mshield.core.a.a();
            }
        }

        public a(Context context, HashMap hashMap) {
            this.f954a = context;
            this.b = hashMap;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.baidu.mshield.b.c.a.b("===pre isUserAuthPrv===");
            com.baidu.xclient.gdid.a.f(this.f954a);
            b.a(this.f954a, "mshield", new C0035a(this));
            com.baidu.mshield.b.a.a.f957a = "985050001";
            if (MH.initAppkey(this.f954a)) {
                com.baidu.mshield.utility.b.a(this.f954a).b();
                String[] i = com.baidu.mshield.utility.a.i(this.f954a);
                if (i.length == 2) {
                    MH.registerSDKReceiver(this.f954a);
                    String str = i[0];
                    com.baidu.mshield.b.a.a.f957a = str;
                    com.baidu.mshield.core.a.a(this.f954a, str, i[1], this.b, 0);
                }
            }
        }
    }

    private MH() {
    }

    public static String getVersion(Context context) {
        return "4.2.6";
    }

    public static String gz(Context context) {
        return com.baidu.mshield.core.a.b(context);
    }

    public static String gzfi(Context context, String str, int i, String str2, HashMap<String, String> hashMap) {
        try {
            if (com.baidu.mshield.utility.a.h(context) == 1) {
                if (!isLoad) {
                    init(context, hashMap);
                }
                return com.baidu.mshield.core.a.a(context, str, i, str2);
            }
            Bundle bundle = new Bundle();
            bundle.putString("accountId", str);
            bundle.putInt("scene", i);
            bundle.putString("para", str2);
            bundle.putBundle("property", obtainBundleFromProperties(hashMap));
            return g.a(context, "gzfi", bundle).getString("result", "");
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return "";
        }
    }

    public static String init(Context context, HashMap<String, String> hashMap) {
        try {
            if (com.baidu.mshield.utility.a.h(context) != 1) {
                return g.a(context, "init", obtainBundleFromProperties(hashMap)).getString("result", "");
            }
            if (!isLoad) {
                initPlugin(context, hashMap);
                isLoad = true;
            }
            return gz(context);
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return "";
        }
    }

    /* access modifiers changed from: private */
    public static boolean initAppkey(Context context) {
        boolean z;
        String[] c = com.baidu.mshield.utility.a.c(context);
        if (c == null || c.length != 2 || TextUtils.isEmpty(c[0]) || TextUtils.isEmpty(c[1])) {
            z = true;
        } else {
            z = false;
        }
        if (!z || com.baidu.mshield.key.a.a(context)) {
            return true;
        }
        return false;
    }

    private static void initPlugin(Context context, HashMap<String, String> hashMap) {
        new Thread(new a(context, hashMap)).start();
    }

    private static Bundle obtainBundleFromProperties(HashMap<String, String> hashMap) {
        Bundle bundle = new Bundle();
        if (hashMap != null) {
            try {
                for (String str : hashMap.keySet()) {
                    bundle.putString(str, hashMap.get(str));
                }
            } catch (Throwable th) {
                com.baidu.mshield.utility.a.a(th);
            }
        }
        return bundle;
    }

    /* access modifiers changed from: private */
    public static void registerSDKReceiver(Context context) {
        try {
            sdkRceiver = new Receiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.b.r.p");
            context.registerReceiver(sdkRceiver, intentFilter, 4);
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }

    public static void setAgreePolicy(Context context, boolean z) {
        try {
            if (com.baidu.mshield.utility.a.h(context) == 1) {
                com.baidu.mshield.core.a.a(z);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("_agree_policy", z);
            g.a(context, "setAgreePolicy", bundle);
        } catch (Throwable th) {
            while (true) {
                com.baidu.mshield.utility.a.a(th);
                return;
            }
        }
    }

    public static void setAppStatus(Context context, boolean z) {
        try {
            if (com.baidu.mshield.utility.a.h(context) != 1) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("_app_status", z);
                g.a(context, "setAppStatus", bundle);
            } else if (isLoad) {
                com.baidu.mshield.core.a.b(z);
            }
        } catch (Throwable th) {
            while (true) {
                com.baidu.mshield.utility.a.a(th);
                return;
            }
        }
    }

    public static void ud(Context context, HashMap<String, String> hashMap) {
        try {
            if (com.baidu.mshield.utility.a.h(context) != 1) {
                g.a(context, "ud", obtainBundleFromProperties(hashMap));
            } else if (isLoad) {
                com.baidu.mshield.core.a.a(context, hashMap);
            }
        } catch (Throwable th) {
            while (true) {
                com.baidu.mshield.utility.a.a(th);
                return;
            }
        }
    }

    public static void unInitPlugin(Context context) {
        try {
            unregisterSDKReceiver(context);
            EngineImpl.getInstance(context).unload();
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }

    private static void unregisterSDKReceiver(Context context) {
        try {
            Receiver receiver = sdkRceiver;
            if (receiver != null) {
                context.unregisterReceiver(receiver);
                sdkRceiver = null;
            }
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }

    public static String gzfi(Context context, String str, int i, HashMap<String, String> hashMap) {
        return gzfi(context, str, i, null, hashMap);
    }
}
