package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import com.coui.appcompat.baseview.util.FoldSettingsHelper;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: UCHeaderHelperV2.java */
/* loaded from: classes4.dex */
public final class q2n {

    /* renamed from: a  reason: collision with root package name */
    public static HashMap<String, String> f8791a;

    /* compiled from: UCHeaderHelperV2.java */
    /* loaded from: classes4.dex */
    public static class a {
        public static HashMap<String, String> a(Context context, q4a q4a) {
            String str;
            HashMap<String, String> hashMap = new HashMap<>();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("ucVersion", q4a.getUcVersion());
                jSONObject.put("ucPackage", q4a.getUcPackage());
                jSONObject.put("acVersion", q4a.getAcVersion());
                jSONObject.put("acPackage", q4a.getAcPackage());
                jSONObject.put("payVersion", q4a.getPayVersion());
                jSONObject.put("appPackage", q4a.fromPkg(context));
                jSONObject.put("deviceId", q4a.userDeviceID());
                jSONObject.put(RequestParamConstant.PARAM_KEY_APP_VERSION, q4a.fromPkgVersion(context, context.getPackageName()));
                jSONObject.put("registerId", q4a.pushId());
                jSONObject.put("instantVersion", q4a.instantVerson());
                jSONObject.put("hostPackage", context.getPackageName());
                int i = l01.f6563a;
                jSONObject.put("hostVersion", l01.a(context, context.getPackageName()));
                jSONObject.put("fromHT", GalleryOpenProvider.STRING_TRUE);
                jSONObject.put("overseaClient", String.valueOf(r2n.f9257a));
                try {
                    str = Settings.Global.getString(context.getContentResolver(), FoldSettingsHelper.SYSTEM_FOLDING_MODE_KEY);
                } catch (Exception e) {
                    jn3.a("UCDeviceInfoUtil", e.toString());
                    str = null;
                }
                if (str == null) {
                    str = "";
                }
                jSONObject.put("foldMode", str);
                Map<String, String> appMap = q4a.getAppMap();
                if (appMap != null) {
                    for (Map.Entry<String, String> entry : appMap.entrySet()) {
                        if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                            jSONObject.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
                hashMap.put(UCHeaderHelperV2.HeaderXApp.X_APP, URLEncoder.encode(jSONObject.toString(), UCHeaderHelperV2.UTF_8));
            } catch (UnsupportedEncodingException | JSONException e2) {
                jn3.a("UCHeaderHelperV2", e2.toString());
            }
            return hashMap;
        }
    }

    /* compiled from: UCHeaderHelperV2.java */
    /* loaded from: classes4.dex */
    public static class b {
        public static HashMap a() {
            HashMap hashMap = new HashMap();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("country", o2n.a());
                jSONObject.put("maskRegion", o2n.d());
                jSONObject.put("timeZone", Calendar.getInstance().getTimeZone().getID());
                jSONObject.put("locale", Locale.getDefault().toString());
                hashMap.put(UCHeaderHelperV2.HeaderXContext.X_CONTEXT, URLEncoder.encode(jSONObject.toString(), UCHeaderHelperV2.UTF_8));
            } catch (UnsupportedEncodingException | JSONException e) {
                jn3.a("UCHeaderHelperV2", e.toString());
            }
            return hashMap;
        }
    }

    /* compiled from: UCHeaderHelperV2.java */
    /* loaded from: classes4.dex */
    public static class c extends JSONObject {
        public static HashMap<String, String> a(Context context) {
            HashMap<String, String> hashMap = new HashMap<>();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(RequestData.TYPE_MODEL, Build.MODEL);
                jSONObject.put("ht", s58.B(context));
                jSONObject.put("wd", s58.C(context));
                jSONObject.put(RequestData.TYPE_BRAND, Build.BRAND);
                jSONObject.put("hardwareType", fo7.i(context));
                jSONObject.put("nfc", context.getPackageManager().hasSystemFeature("android.hardware.nfc"));
                boolean z = true;
                if (!context.getPackageManager().hasSystemFeature("oplus.feature.largescreen") && !o2n.g("oplus.hardware.type.tablet") && !o2n.g("oplus.hardware.type.fold")) {
                    z = false;
                }
                jSONObject.put("lsd", z);
                hashMap.put(UCHeaderHelperV2.HeaderXDevice.X_DEVICE, URLEncoder.encode(jSONObject.toString(), UCHeaderHelperV2.UTF_8));
            } catch (UnsupportedEncodingException | JSONException e) {
                jn3.a("UCHeaderHelperV2", e.toString());
            }
            return hashMap;
        }
    }

    /* compiled from: UCHeaderHelperV2.java */
    /* loaded from: classes4.dex */
    public static class d {
        public static HashMap a(Context context) {
            HashMap hashMap = new HashMap();
            try {
                JSONObject jSONObject = new JSONObject(context.getSharedPreferences("net_request", 0).getString("last_location_info", ""));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("latitude", jSONObject.optString("latitude"));
                jSONObject2.put("longitude", jSONObject.optString("longitude"));
                hashMap.put(UCHeaderHelperV2.HeaderXLocation.X_LOCATION, URLEncoder.encode(jSONObject2.toString(), UCHeaderHelperV2.UTF_8));
            } catch (Exception e) {
                jn3.a("UCHeaderHelperV2", e.toString());
            }
            return hashMap;
        }
    }

    /* compiled from: UCHeaderHelperV2.java */
    /* loaded from: classes4.dex */
    public static class e {
        public static HashMap<String, String> a() {
            HashMap<String, String> hashMap = new HashMap<>();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("sdkName", UCHeaderHelperV2.HeaderXSDK.SDK_NAME);
                jSONObject.put("sdkBuildTime", "2024-01-16 14:58:22");
                jSONObject.put("sdkVersionName", "2.0.8");
                jSONObject.put("headerRevisedVersion", 1);
                hashMap.put(UCHeaderHelperV2.HeaderXSDK.X_SDK, URLEncoder.encode(jSONObject.toString(), UCHeaderHelperV2.UTF_8));
            } catch (Exception e) {
                jn3.a("UCHeaderHelperV2", e.toString());
            }
            return hashMap;
        }
    }

    /* compiled from: UCHeaderHelperV2.java */
    /* loaded from: classes4.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        public static JSONObject f8792a;
        public static HashMap<String, String> b;

        public static HashMap<String, String> a(Context context, q4a q4a) {
            boolean z;
            if (b == null) {
                b = new HashMap<>();
            }
            if (f8792a == null) {
                JSONObject jSONObject = new JSONObject();
                f8792a = jSONObject;
                try {
                    jSONObject.put("romVersion", lbd.f());
                    f8792a.put("osVersion", Build.VERSION.RELEASE);
                    f8792a.put("androidVersion", String.valueOf(Build.VERSION.SDK_INT));
                    f8792a.put("osVersionCode", lbd.e());
                    f8792a.put("osBuildTime", Build.TIME);
                    f8792a.put("uid", String.valueOf(Process.myUid() / 100000));
                    f8792a.put("usn", q4a.getSerialNumberForUser());
                    f8792a.put("utype", gq1.m(context));
                    JSONObject jSONObject2 = f8792a;
                    if (context == null) {
                        z = false;
                    } else {
                        z = context.getPackageManager().hasSystemFeature(bse.d("gxxg&kgeegfWkmf|mz&ei{|mz"));
                    }
                    jSONObject2.put("betaEnv", z);
                    JSONObject jSONObject3 = f8792a;
                    String str = s2n.f9740a;
                    jSONObject3.put("rpname", epl.a(e7j.h("zg&xzgl}k|&fiem"), ""));
                    f8792a.put("rotaver", epl.a(e7j.h("zg&j}adl&~mz{agf&g|i"), ""));
                    b.put(UCHeaderHelperV2.HeaderXSystem.X_SYSTEM, URLEncoder.encode(f8792a.toString(), UCHeaderHelperV2.UTF_8));
                } catch (UnsupportedEncodingException | JSONException e) {
                    jn3.a("UCHeaderHelperV2", e.toString());
                }
            }
            try {
                if (!f8792a.has("guid")) {
                    f8792a.put("auid", q4a.getAuid());
                    f8792a.put("ouid", q4a.getOuid());
                    f8792a.put("duid", q4a.getDuid());
                    f8792a.put("guid", q4a.getGuid());
                    f8792a.put("apid", q4a.getApid());
                    b.put(UCHeaderHelperV2.HeaderXSystem.X_SYSTEM, URLEncoder.encode(f8792a.toString(), UCHeaderHelperV2.UTF_8));
                }
            } catch (UnsupportedEncodingException | JSONException e2) {
                jn3.a("UCHeaderHelperV2", e2.toString());
            }
            return b;
        }
    }

    public static synchronized HashMap<String, String> a(Context context, q4a q4a) {
        HashMap<String, String> hashMap;
        synchronized (q2n.class) {
            if (q4a == null) {
                q4a = new yu1();
            }
            HashMap<String, String> hashMap2 = f8791a;
            if (hashMap2 == null || hashMap2.size() == 0) {
                HashMap<String, String> hashMap3 = new HashMap<>();
                f8791a = hashMap3;
                hashMap3.putAll(c.a(context));
                f8791a.putAll(b.a());
                f8791a.putAll(e.a());
                f8791a.putAll(d.a(context));
            }
            f8791a.putAll(f.a(context, q4a));
            f8791a.put("accept-language", o2n.c());
            f8791a.put(UCHeaderHelperV2.X_SAFETY, yh5.a(context, q4a));
            f8791a.putAll(a.a(context, q4a));
            f8791a.put(UCHeaderHelperV2.X_OP_UPGRADE, GalleryOpenProvider.STRING_TRUE);
            hashMap = f8791a;
        }
        return hashMap;
    }
}
