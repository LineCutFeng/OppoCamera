package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.os.Process;
import android.os.UserManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.customer.feedback.sdk.model.RequestData;
import com.google.common.net.HttpHeaders;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Objects;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.apache.commons.codec.language.Soundex;
import org.json.JSONObject;

/* compiled from: HeaderInterceptor.java */
/* loaded from: classes11.dex */
public final class ou9 implements Interceptor {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8227a;

    public ou9(Context context) {
        this.f8227a = context;
    }

    @Override // okhttp3.Interceptor
    @NonNull
    public final Response intercept(Interceptor.Chain chain) {
        int i;
        int i2;
        Display display;
        Display display2;
        long j;
        String str;
        boolean z;
        Request.Builder newBuilder = chain.request().newBuilder();
        String str2 = "";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put(UCHeaderHelperV2.X_SAFETY, t0d.d());
        linkedHashMap.putAll(linkedHashMap2);
        Context context = this.f8227a;
        Context applicationContext = context.getApplicationContext();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        JSONObject jSONObject = new JSONObject();
        try {
            String h = zzb.h(s58.M("zg&j}adl&~mz{agf&gxd}{zge"));
            if (TextUtils.isEmpty(h)) {
                h = zzb.h(s58.M("zg&j}adl&~mz{agf&gxxgzge"));
            }
            jSONObject.put("romVersion", h);
            jSONObject.put("osVersion", Build.VERSION.RELEASE);
            jSONObject.put("androidVersion", String.valueOf(Build.VERSION.SDK_INT));
            jSONObject.put("osVersionCode", c6f.b());
            jSONObject.put("osBuildTime", Build.TIME);
            jSONObject.put("ouid", str2);
            jSONObject.put("auid", str2);
            jSONObject.put("duid", str2);
            jSONObject.put("guid", str2);
            jSONObject.put("apid", str2);
            jSONObject.put("uid", String.valueOf(Process.myUid() / 100000));
            Object systemService = applicationContext.getSystemService("user");
            if (systemService instanceof UserManager) {
                j = ((UserManager) systemService).getSerialNumberForUser(Process.myUserHandle());
            } else {
                j = 0;
            }
            jSONObject.put("usn", String.valueOf(j));
            if (Process.myUid() / 100000 == 0) {
                str = "P";
            } else {
                Object systemService2 = applicationContext.getSystemService("user");
                if (systemService2 instanceof UserManager) {
                    z = ((UserManager) systemService2).isDemoUser();
                } else {
                    z = false;
                }
                if (z) {
                    str = "D";
                } else {
                    str = ExifInterface.LATITUDE_SOUTH;
                }
            }
            jSONObject.put("utype", str);
            jSONObject.put("betaEnv", applicationContext.getPackageManager().hasSystemFeature(s58.M("gxxg&kgeegfWkmf|mz&ei{|mz")));
            linkedHashMap3.put(UCHeaderHelperV2.HeaderXSystem.X_SYSTEM, URLEncoder.encode(jSONObject.toString(), UCHeaderHelperV2.UTF_8));
        } catch (Exception e) {
            e.printStackTrace();
        }
        linkedHashMap.putAll(linkedHashMap3);
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("country", c6f.a());
            jSONObject2.put("maskRegion", str2);
            jSONObject2.put("timeZone", Calendar.getInstance().getTimeZone().getID());
            jSONObject2.put("locale", Locale.getDefault().toString());
            linkedHashMap4.put(UCHeaderHelperV2.HeaderXContext.X_CONTEXT, URLEncoder.encode(jSONObject2.toString(), UCHeaderHelperV2.UTF_8));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        linkedHashMap.putAll(linkedHashMap4);
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put(RequestData.TYPE_MODEL, Build.MODEL);
            Object systemService3 = context.getApplicationContext().getSystemService("window");
            if (systemService3 instanceof WindowManager) {
                Display defaultDisplay = ((WindowManager) systemService3).getDefaultDisplay();
                try {
                    Point point = new Point();
                    defaultDisplay.getRealSize(point);
                    i = point.y;
                } catch (Exception unused) {
                    i = display2.getHeight();
                }
            } else {
                i = 0;
            }
            jSONObject3.put("ht", i);
            Object systemService4 = context.getApplicationContext().getSystemService("window");
            if (systemService4 instanceof WindowManager) {
                Display defaultDisplay2 = ((WindowManager) systemService4).getDefaultDisplay();
                try {
                    Point point2 = new Point();
                    defaultDisplay2.getRealSize(point2);
                    i2 = point2.x;
                } catch (Exception unused2) {
                    i2 = display.getWidth();
                }
            } else {
                i2 = 0;
            }
            jSONObject3.put("wd", i2);
            jSONObject3.put(RequestData.TYPE_BRAND, Build.BRAND);
            jSONObject3.put("hardwareType", th5.a(context.getApplicationContext()));
            linkedHashMap5.put(UCHeaderHelperV2.HeaderXDevice.X_DEVICE, URLEncoder.encode(jSONObject3.toString(), UCHeaderHelperV2.UTF_8));
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        linkedHashMap.putAll(linkedHashMap5);
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        try {
            linkedHashMap6.put(UCHeaderHelperV2.HeaderXSDK.X_SDK, URLEncoder.encode(new JSONObject().toString(), UCHeaderHelperV2.UTF_8));
        } catch (UnsupportedEncodingException e4) {
            e4.printStackTrace();
        }
        linkedHashMap.putAll(linkedHashMap6);
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        try {
            String packageName = context.getPackageName();
            linkedHashMap7.put("hostPackage", packageName);
            try {
                str2 = context.getPackageManager().getPackageInfo(packageName, 0).versionName;
            } catch (Exception unused3) {
            }
            linkedHashMap7.put("hostVersion", str2);
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        linkedHashMap.putAll(linkedHashMap7);
        StringBuilder sb = new StringBuilder();
        Locale locale = Locale.getDefault();
        sb.append(locale.getLanguage());
        sb.append(Soundex.SILENT_MARKER);
        sb.append(locale.getCountry());
        linkedHashMap.put(HttpHeaders.ACCEPT_LANGUAGE, sb.toString());
        for (String str3 : linkedHashMap.keySet()) {
            String str4 = (String) linkedHashMap.get(str3);
            Objects.requireNonNull(str4);
            newBuilder.addHeader(str3, str4);
        }
        return chain.proceed(newBuilder.build());
    }
}
