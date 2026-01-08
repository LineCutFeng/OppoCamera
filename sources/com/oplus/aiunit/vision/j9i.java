package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.heytap.mcssdk.constant.MessageConstant$CommandId;
import com.heytap.msp.push.callback.ICallBackResultService;
import com.heytap.msp.push.callback.IGetAppNotificationCallBackService;
import com.heytap.msp.push.callback.ISetAppNotificationCallBackService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.commons.codec.binary.StringUtils;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class j9i {
    public static final int[] k = {99, 111, 109, 46, 99, 111, 108, 111, 114, 111, 115, 46, 109, 99, 115};
    public static final int[] l = {99, 111, 109, 46, 99, 111, 108, 111, 114, 111, 115, 46, 109, 99, 115, 115, 100, 107, 46, 97, 99, 116, 105, 111, 110, 46, 82, 69, 67, 69, 73, 86, 69, 95, 83, 68, 75, 95, 77, 69, 83, 83, 65, 71, 69};
    public static String m = "";
    public static int n = 0;
    public static String o;
    public static boolean p;

    /* renamed from: a  reason: collision with root package name */
    public Context f5814a;
    public final ArrayList b;
    public final ArrayList c;
    public String d;
    public String e;
    public String f = null;
    public ICallBackResultService g;
    public ISetAppNotificationCallBackService h;
    public IGetAppNotificationCallBackService i;
    public final ConcurrentHashMap<Integer, obo> j;

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final j9i f5815a = new j9i();
    }

    public j9i() {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.c = arrayList2;
        synchronized (j9i.class) {
            int i = n;
            if (i <= 0) {
                n = i + 1;
            } else {
                throw new RuntimeException("PushService can't create again!");
            }
        }
        vbo vbo = new vbo();
        synchronized (this) {
            arrayList2.add(vbo);
        }
        xao xao = new xao();
        synchronized (this) {
            arrayList2.add(xao);
        }
        sbo sbo = new sbo();
        synchronized (this) {
            arrayList.add(sbo);
        }
        kao kao = new kao();
        synchronized (this) {
            arrayList.add(kao);
        }
        this.j = new ConcurrentHashMap<>();
    }

    public static int d(int i) {
        switch (i) {
            case 12289:
                return -1;
            case MessageConstant$CommandId.COMMAND_UNREGISTER:
                return -2;
            case MessageConstant$CommandId.COMMAND_STATISTIC:
                return -14;
            default:
                switch (i) {
                    case MessageConstant$CommandId.COMMAND_SET_PUSH_TIME:
                        return -11;
                    case MessageConstant$CommandId.COMMAND_PAUSE_PUSH:
                        return -3;
                    case MessageConstant$CommandId.COMMAND_RESUME_PUSH:
                        return -4;
                    default:
                        switch (i) {
                            case MessageConstant$CommandId.COMMAND_GET_PUSH_STATUS:
                                return -10;
                            case MessageConstant$CommandId.COMMAND_SET_NOTIFICATION_TYPE:
                                return -6;
                            case MessageConstant$CommandId.COMMAND_CLEAR_NOTIFICATION_TYPE:
                                return -7;
                            case MessageConstant$CommandId.COMMAND_GET_NOTIFICATION_STATUS:
                                return -5;
                            case MessageConstant$CommandId.COMMAND_SET_NOTIFICATION_SETTINGS:
                                return -8;
                            case MessageConstant$CommandId.COMMAND_CLEAR_PKG_NOTIFICATION:
                                return -9;
                            case MessageConstant$CommandId.COMMAND_SEND_INSTANT_ACK:
                                return -13;
                            case MessageConstant$CommandId.COMMAND_NOTIFICATION_ALLOWANCE:
                                return -12;
                            default:
                                switch (i) {
                                    case MessageConstant$CommandId.COMMAND_APP_NOTIFICATION_OPEN:
                                        return -15;
                                    case MessageConstant$CommandId.COMMAND_APP_NOTIFICATION_CLOSE:
                                        return -16;
                                    case MessageConstant$CommandId.COMMAND_APP_NOTIFICATION_GET:
                                        return -17;
                                    default:
                                        return 0;
                                }
                        }
                }
        }
    }

    public static String f(Context context) {
        boolean z;
        if (o == null) {
            String g = g(context);
            if (g == null) {
                o = r9n.a(k);
                z = false;
            } else {
                o = g;
                z = true;
            }
            p = z;
        }
        return o;
    }

    public static String g(Context context) {
        boolean z;
        boolean z2;
        if (TextUtils.isEmpty(m)) {
            m = new String(new mbo().decode(StringUtils.getBytesUtf8("Y29tLm1jcy5hY3Rpb24uUkVDRUlWRV9TREtfTUVTU0FHRQ==")));
        }
        for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentServices(new Intent(m), 8192)) {
            String str = resolveInfo.serviceInfo.packageName;
            try {
                z = false;
                if ((context.getPackageManager().getApplicationInfo(str, 0).flags & 1) == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (context.getPackageManager().getPackageUid(str, 0) == context.getPackageManager().getPackageUid("android", 0)) {
                    z = true;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (z2 || z) {
                return str;
            }
        }
        return null;
    }

    public static String h(Context context) {
        if (o == null) {
            g(context);
        }
        if (!p) {
            return r9n.a(l);
        }
        if (TextUtils.isEmpty(m)) {
            m = new String(new mbo().decode(StringUtils.getBytesUtf8("Y29tLm1jcy5hY3Rpb24uUkVDRUlWRV9TREtfTUVTU0FHRQ==")));
        }
        return m;
    }

    public final boolean a() {
        boolean z;
        if (!c()) {
            return false;
        }
        if (this.f != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        return false;
    }

    public final boolean b(int i) {
        obo obo;
        boolean z;
        String str;
        ConcurrentHashMap<Integer, obo> concurrentHashMap = this.j;
        if (concurrentHashMap.containsKey(Integer.valueOf(i))) {
            obo = concurrentHashMap.get(Integer.valueOf(i));
            long j = obo.f7976a;
            long currentTimeMillis = System.currentTimeMillis();
            StringBuilder a2 = gq.a("checkTimeNeedUpdate : lastedTime ", j, " currentTime:");
            a2.append(currentTimeMillis);
            x7i.a(a2.toString());
            if (currentTimeMillis - j > 1000) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                obo.b = 1;
                obo.f7976a = System.currentTimeMillis();
                str = "addCommandToMap : appLimitBean.setCount(1)";
            } else {
                obo.b++;
                str = "addCommandToMap :appLimitBean.getCount() + 1";
            }
            x7i.a(str);
        } else {
            obo obo2 = new obo(System.currentTimeMillis());
            concurrentHashMap.put(Integer.valueOf(i), obo2);
            x7i.a("addCommandToMap :appBean is null");
            obo = obo2;
        }
        if (i == 12291 || i == 12312 || obo.b <= 2) {
            return false;
        }
        return true;
    }

    public final boolean c() {
        if (this.f5814a != null) {
            return true;
        }
        return false;
    }

    public final Intent e(JSONObject jSONObject, int i, String str) {
        Intent intent = new Intent();
        intent.setAction(h(this.f5814a));
        intent.setPackage(f(this.f5814a));
        intent.putExtra("type", i);
        JSONObject jSONObject2 = new JSONObject();
        try {
            Context context = this.f5814a;
            jSONObject2.putOpt("versionName", r9n.c(context, context.getPackageName()));
            Context context2 = this.f5814a;
            jSONObject2.putOpt("versionCode", Integer.valueOf(r9n.b(context2, context2.getPackageName())));
            if (jSONObject != null) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    jSONObject2.putOpt(next, jSONObject.get(next));
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            intent.putExtra("extra", jSONObject2.toString());
            throw th;
        }
        intent.putExtra("extra", jSONObject2.toString());
        intent.putExtra("params", str);
        intent.putExtra("appPackage", this.f5814a.getPackageName());
        intent.putExtra("appKey", this.d);
        intent.putExtra("appSecret", this.e);
        intent.putExtra("registerID", this.f);
        intent.putExtra("sdkVersion", "3.0.0");
        return intent;
    }

    public final void i(Context context) {
        boolean z;
        Context applicationContext = context.getApplicationContext();
        this.f5814a = applicationContext;
        if (o == null) {
            String g = g(applicationContext);
            if (g == null) {
                o = r9n.a(k);
                z = false;
            } else {
                o = g;
                z = true;
            }
            p = z;
        }
    }

    public final boolean j(Context context) {
        ApplicationInfo applicationInfo;
        boolean z;
        if (this.f5814a == null) {
            this.f5814a = context.getApplicationContext();
        }
        String f = f(this.f5814a);
        if (!r9n.d(this.f5814a, f) || r9n.b(this.f5814a, f) < 1019) {
            return false;
        }
        try {
            applicationInfo = this.f5814a.getPackageManager().getApplicationInfo(f, 128);
        } catch (PackageManager.NameNotFoundException e) {
            x7i.d("isSupportPush NameNotFoundException:" + e.getMessage());
            applicationInfo = null;
        }
        if (applicationInfo == null || !applicationInfo.metaData.getBoolean("supportOpenPush", false)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        return false;
    }

    public final void k(int i, JSONObject jSONObject) {
        l(jSONObject, i, "");
    }

    public final void l(JSONObject jSONObject, int i, String str) {
        if (b(i)) {
            ICallBackResultService iCallBackResultService = this.g;
            if (iCallBackResultService != null) {
                iCallBackResultService.onError(d(i), "api_call_too_frequently");
                return;
            }
            return;
        }
        try {
            this.f5814a.startService(e(jSONObject, i, str));
        } catch (Exception e) {
            x7i.d("startMcsService--Exception" + e.getMessage());
        }
    }
}
