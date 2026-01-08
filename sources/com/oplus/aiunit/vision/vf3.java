package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Base64;
import com.google.gson.Gson;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudForceAllow;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudNeedEncrypt;
import com.heytap.cloudkit.libcommon.netrequest.bean.ICloudRequestBody;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.oplus.aiunit.vision.id3;
import com.oplus.aiunit.vision.pkl;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.List;
import java.util.TreeMap;
import java.util.stream.Collectors;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* compiled from: CloudHeaderInterceptor.java */
/* loaded from: classes6.dex */
public final class vf3 implements Interceptor {
    public static volatile String b = "";
    public static volatile String c = "";
    public static long d = 0;
    public static int e = 0;
    public static volatile boolean f = false;

    /* renamed from: a  reason: collision with root package name */
    public final Context f11230a;

    public vf3(Context context) {
        this.f11230a = context.getApplicationContext();
    }

    public static String a(Request request, String str) {
        String str2;
        List<String> pathSegments = request.url().pathSegments();
        if (pathSegments.size() < 2) {
            el3.a("Interceptor.CloudHeader", "singStr is empty ! pathSegments < 2");
            return "";
        }
        String appId = tsb.c.getAppId();
        String appPkgId = tsb.c.getAppPkgId();
        TreeMap treeMap = new TreeMap();
        treeMap.put("appId", appId);
        treeMap.put("appPkgId", appPkgId);
        treeMap.put("signAlgorithm", "HMAC1_SK");
        treeMap.put("resourceId", pathSegments.get(1));
        RequestBody body = request.body();
        boolean z = body instanceof ICloudRequestBody;
        if (z) {
            ICloudRequestBody iCloudRequestBody = (ICloudRequestBody) body;
            iCloudRequestBody.setWriteForHead(true);
            iCloudRequestBody.setWriteLengthForHead(1024);
        }
        byte[] bArr = null;
        if (body != null) {
            try {
                rf3 rf3 = new rf3();
                body.writeTo(rf3);
                bArr = rf3.f9441a.readByteArray();
                rf3.close();
            } catch (IOException e2) {
                el3.b("Interceptor.CloudHeader", "calculateBodyMd5 Exception " + e2.getMessage());
            }
        }
        if (z) {
            ((ICloudRequestBody) body).setWriteForHead(false);
        }
        if (bArr != null) {
            str2 = yfj.q(bArr);
            el3.d("Interceptor.CloudHeader", "calculate  bytes.length:" + bArr.length + ", md5:" + str2);
        } else {
            el3.b("Interceptor.CloudHeader", "calculateBodyMd5 readByteArray empty");
            str2 = "";
        }
        treeMap.put("requestBody", str2);
        treeMap.put("requestTime", str);
        StringBuilder a2 = wdo.a((String) treeMap.entrySet().stream().filter(new uf3(0)).map(new xcc(1)).collect(Collectors.joining(BuildHeader.CONNECT_CHAR)));
        a2.append(tsb.c.getAppKey());
        String sb = a2.toString();
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(tsb.c.getAppSecretKey().getBytes(StandardCharsets.UTF_8), "HmacSHA1");
            Mac instance = Mac.getInstance("HmacSHA1");
            instance.init(secretKeySpec);
            return Base64.encodeToString(instance.doFinal(sb.getBytes(StandardCharsets.UTF_8)), 2);
        } catch (Exception e3) {
            s65.a(e3, new StringBuilder("hmacSHA1Encrypt Exception "), "Interceptor.CloudHeader");
            return "";
        }
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        String str;
        boolean z;
        String str2;
        ArrayMap<String, Integer> switchMap;
        if (dk3.b(this, chain)) {
            return chain.proceed(chain.request());
        }
        Request request = chain.request();
        Request.Builder newBuilder = request.newBuilder();
        String valueOf = String.valueOf(fv3.a());
        CloudNeedEncrypt cloudNeedEncrypt = (CloudNeedEncrypt) dk3.a(request, CloudNeedEncrypt.class);
        CloudForceAllow cloudForceAllow = (CloudForceAllow) dk3.a(request, CloudForceAllow.class);
        if (cloudNeedEncrypt != null) {
            str = cloudNeedEncrypt.version();
        } else {
            str = "v1";
        }
        boolean z2 = false;
        if (cloudForceAllow != null) {
            z = cloudForceAllow.value();
        } else {
            z = false;
        }
        newBuilder.addHeader("CLOUD-KIT-OS-VERSION", CloudDeviceInfoUtil.getOsRomVersion());
        newBuilder.addHeader("CLOUD-KIT-OTA-VERSION", CloudDeviceInfoUtil.getOsOtaVersion());
        newBuilder.addHeader("CLOUD-KIT-INIT-TIME", "" + d);
        newBuilder.addHeader("CLOUD-KIT-TIMESTAMP", valueOf);
        newBuilder.addHeader("CLOUD-KIT-NONCE", String.valueOf(new SecureRandom().nextInt(100000000)));
        newBuilder.addHeader("CLOUD-KIT-VERSION", CloudDeviceInfoUtil.getCloudKitVersionName());
        newBuilder.addHeader("CLOUD-KIT-APP-VERSIONNAME", CloudDeviceInfoUtil.getIntegrationAppVersionName(this.f11230a));
        newBuilder.addHeader("CLOUD-KIT-APP-VERSION", CloudDeviceInfoUtil.getIntegrationAppVersionCode(this.f11230a));
        newBuilder.addHeader("CLOUD-KIT-MODEL", URLEncoder.encode(CloudDeviceInfoUtil.getDeviceName(), StandardCharsets.UTF_8.name()));
        newBuilder.addHeader("CLOUD-KIT-BUILD-MODEL", CloudDeviceInfoUtil.getDeviceModel());
        newBuilder.addHeader("CLOUD-KIT-REGION", CloudDeviceInfoUtil.getDeviceRegionMark(this.f11230a));
        newBuilder.addHeader("CLOUD-KIT-BRAND", CloudDeviceInfoUtil.getDeviceBrand());
        newBuilder.addHeader("CLOUD-KIT-LANGUAGE", CloudDeviceInfoUtil.getDeviceLocaleLanguage());
        newBuilder.addHeader("CLOUD-KIT-LANGTAG", CloudDeviceInfoUtil.getDeviceLanguageTag());
        newBuilder.addHeader("CLOUD-KIT-APP-PACKAGE", CloudDeviceInfoUtil.getIntegratedAppPackagename(this.f11230a));
        newBuilder.addHeader("CLOUD-KIT-STDID-GUID", ur3.b(this.f11230a));
        newBuilder.addHeader("CLOUD-KIT-STDID-OUID", ur3.c(this.f11230a));
        newBuilder.addHeader("CLOUD-KIT-STDID-DUID", ur3.a(this.f11230a));
        newBuilder.addHeader("CLOUD-KIT-OS-UID", String.valueOf(Process.myUid() / 100000));
        ed3 d2 = id3.a.f5451a.d();
        newBuilder.addHeader("CLOUD-KIT-TOKEN", d2.c);
        String str3 = null;
        if (!TextUtils.isEmpty(null)) {
            newBuilder.addHeader("CLOUD-KIT-ID-DEVICEID", null);
        }
        if (!TextUtils.isEmpty(null)) {
            newBuilder.addHeader("CLOUD-KIT-ID-BRAND", null);
        }
        if (!TextUtils.isEmpty(null)) {
            newBuilder.addHeader("CLOUD-KIT-ID-COUNTRY", null);
        }
        if (!TextUtils.isEmpty(d2.f3641a)) {
            newBuilder.addHeader("CLOUD-KIT-ID-UID", d2.f3641a);
        }
        newBuilder.addHeader("CLOUD-KIT-SCHR", b);
        newBuilder.addHeader("CLOUD-KIT-APP-ID", tsb.c.getAppId());
        newBuilder.addHeader("CLOUD-KIT-APP-PKGID", tsb.c.getAppPkgId());
        newBuilder.addHeader("CLOUD-KIT-SIGN-ALGORITHM", "HMAC1_SK");
        newBuilder.addHeader("CLOUD-KIT-SIGN", a(request, valueOf));
        newBuilder.addHeader("CLOUD-KIT-ENVELOPE", str);
        StringBuilder sb = new StringBuilder("");
        if (z || f) {
            z2 = true;
        }
        sb.append(z2);
        newBuilder.addHeader("CLOUD-KIT-FORCE-ALLOW", sb.toString());
        newBuilder.addHeader("CLOUD-KIT-ANDROID-OS", CloudDeviceInfoUtil.getAndroidVersion());
        StringBuilder sb2 = new StringBuilder("");
        Context context = tsb.b;
        kn3 a2 = kn3.a();
        if (a2.b == -1) {
            synchronized (a2) {
                if (a2.b == -1) {
                    a2.b = kn3.b(context);
                }
            }
        }
        sb2.append(a2.b);
        newBuilder.addHeader("CLOUD-KIT-NETSTATE", sb2.toString());
        newBuilder.addHeader("CLOUD-KIT-PROCSTATE", "" + e);
        newBuilder.addHeader("CLOUD-KIT-APP-NAME", URLEncoder.encode(CloudDeviceInfoUtil.getIntegratedAppName(this.f11230a), StandardCharsets.UTF_8.name()));
        newBuilder.addHeader("CLOUD-KIT-OTA-ROM-ID", URLEncoder.encode(CloudDeviceInfoUtil.getRomDisplayId(), StandardCharsets.UTF_8.name()));
        newBuilder.addHeader("CLOUD-KIT-OTA-ROM-NAME", URLEncoder.encode(CloudDeviceInfoUtil.getRomDisplayOTA(), StandardCharsets.UTF_8.name()));
        if (!TextUtils.isEmpty(c)) {
            newBuilder.addHeader("CLOUD-KIT-TRACEID", c);
        }
        w6a w6a = pkl.a.f8545a.f8544a;
        if (w6a == null || (switchMap = w6a.getSwitchMap()) == null || switchMap.isEmpty()) {
            str2 = null;
        } else {
            str2 = new Gson().toJson(switchMap);
        }
        el3.d("Interceptor.CloudHeader", "switchJson:" + str2);
        if (TextUtils.isEmpty(str2)) {
            str3 = str2;
        } else {
            try {
                str3 = Base64.encodeToString(str2.getBytes(), 2);
            } catch (Throwable th) {
                el3.b("Interceptor.CloudHeader", "encodeToString:" + th.getMessage());
            }
        }
        if (!TextUtils.isEmpty(str3)) {
            newBuilder.addHeader("CLOUD-KIT-SWITCH-STATE", str3);
        }
        return chain.proceed(newBuilder.build());
    }
}
