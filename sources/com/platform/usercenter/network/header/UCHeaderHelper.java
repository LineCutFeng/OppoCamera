package com.platform.usercenter.network.header;

import android.content.Context;
import android.util.Base64;
import com.google.common.net.HttpHeaders;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.basic.provider.UCCommonXor8Provider;
import com.platform.usercenter.tools.ApkInfoHelper;
import com.platform.usercenter.tools.algorithm.MD5Util;
import com.platform.usercenter.tools.datastructure.StringUtil;
import com.platform.usercenter.tools.device.UCDeviceInfoUtil;
import com.platform.usercenter.tools.log.UCLogUtil;
import com.platform.usercenter.tools.net.NetInfoHelper;
import com.platform.usercenter.tools.os.MultiUserUtil;
import com.platform.usercenter.tools.os.UCOSVersionUtil;
import com.platform.usercenter.tools.os.UCRuntimeEnvironment;
import java.nio.charset.StandardCharsets;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

@Keep
@Deprecated
/* loaded from: classes4.dex */
public class UCHeaderHelper {
    private static final String DEFAULT_NULL = "";
    public static final String HEADER_ACCEPT_LANGUAGE = "accept-language";
    public static final String HEADER_APP = "Ext-App";
    public static final String HEADER_INSTANT_VERSION = "Ext-Instant-Version";
    public static final String HEADER_MOBILE = "Ext-Mobile";
    public static final String HEADER_SYSTEM = "Ext-System";
    @Deprecated
    public static final String HEADER_USER = "Ext-USER";
    public static final String HEADER_X_BUSINESS_SYSTEM = "X-BusinessSystem";
    public static final String HEADER_X_CLIENT_COLOR_OSVERSION = "X-Client-HTOSVersion";
    public static final String HEADER_X_CLIENT_COUNTRY = "X-Client-Country";
    public static final String HEADER_X_CLIENT_DEVICE = "X-Client-Device";
    @Deprecated
    public static final String HEADER_X_CLIENT_DEVICE_NAME = "X-Client-DeviceName";
    public static final String HEADER_X_CLIENT_LOCALE = "X-Client-Locale";
    public static final String HEADER_X_CLIENT_PACKAGE = "X-Client-package";
    public static final String HEADER_X_CLIENT_REGISTER_ID = "X-Client-Registerid";
    public static final String HEADER_X_CLIENT_TIME_ZONE = "X-Client-Timezone";
    @Deprecated
    public static final String HEADER_X_CLIENT_WIFISSID = "X-Client-Wifissid";
    public static final String HEADER_X_DEVICE = "X-Device";
    public static final String HEADER_X_FROM_HT = "X-From-HT";
    public static final String HEADER_X_SECURITY = "X-Security";
    public static final String HEADER_X_SYSTEM = "X-System";

    public static String createExtApp(Context context) {
        if (context == null) {
            return "";
        }
        return "/" + ApkInfoHelper.getVersionCode(context) + "/" + context.getApplicationContext().getPackageName();
    }

    public static String createExtMobile(Context context, boolean z, IBizHeaderManager iBizHeaderManager) {
        String str;
        String str2;
        String str3 = "";
        if (iBizHeaderManager != null) {
            str = iBizHeaderManager.getSerialNum();
        } else {
            str = str3;
        }
        StringBuilder sb = new StringBuilder();
        if (!z) {
            str3 = str;
        }
        sb.append(str3);
        sb.append("///");
        if (z) {
            str2 = "0";
        } else {
            str2 = "1";
        }
        sb.append(str2);
        sb.append("/");
        sb.append(UCOSVersionUtil.getCurRegion());
        return sb.toString();
    }

    public static String createExtSystem(Context context, boolean z, IBizHeaderManager iBizHeaderManager) {
        String str;
        String str2;
        Object obj;
        String str3;
        String str4;
        String str5 = "";
        if (iBizHeaderManager != null) {
            str = iBizHeaderManager.getOperators(context);
        } else {
            str = str5;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(UCDeviceInfoUtil.getModel());
        sb.append("/");
        if (z) {
            str2 = str5;
        } else {
            str2 = UCDeviceInfoUtil.getAndroidVersion();
        }
        sb.append(str2);
        sb.append("/");
        if (z) {
            obj = str5;
        } else {
            obj = Integer.valueOf(NetInfoHelper.getNetTypeId(context));
        }
        sb.append(obj);
        sb.append("/");
        if (z) {
            str3 = str5;
        } else {
            str3 = UCDeviceInfoUtil.getManufacture();
        }
        sb.append(str3);
        sb.append("/");
        if (z) {
            str4 = str5;
        } else {
            str4 = UCOSVersionUtil.getOsVersion();
        }
        sb.append(str4);
        sb.append("/");
        if (!z) {
            str5 = str;
        }
        sb.append(str5);
        sb.append("/");
        sb.append(ApkInfoHelper.getVersionCode(context));
        sb.append("/");
        return sb.toString();
    }

    public static String createExtUser(Context context, boolean z, IBizHeaderManager iBizHeaderManager) {
        if (context == null || iBizHeaderManager == null) {
            return "";
        }
        String imei = iBizHeaderManager.getImei(context);
        if (StringUtil.isEmpty(imei)) {
            return imei;
        }
        if (z) {
            return MD5Util.md5Hex(imei);
        }
        return imei;
    }

    @Deprecated
    public static String createXSystem(Context context, IBizHeaderManager iBizHeaderManager) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("uid", String.valueOf(MultiUserUtil.getUserId()));
            if (iBizHeaderManager != null) {
                jSONObject.putOpt("usn", String.valueOf(iBizHeaderManager.getSerialNumberForUser(context)));
            }
            jSONObject.putOpt("utype", MultiUserUtil.getUserType(context));
            return Base64.encodeToString(jSONObject.toString().getBytes(StandardCharsets.UTF_8), 2);
        } catch (JSONException e) {
            UCLogUtil.e(e);
            return null;
        }
    }

    @Deprecated
    public static String getHeaderXBusinessSystem(boolean z) {
        if (z) {
            return UCCommonXor8Provider.getBrandOrange();
        }
        return UCCommonXor8Provider.getBrandGreen();
    }

    public static HashMap<String, String> getHeaders(Context context) {
        return getHeaders(context, null);
    }

    public static HashMap<String, String> getHeaders(Context context, IBizHeaderManager iBizHeaderManager) {
        boolean z = UCRuntimeEnvironment.sIsExp;
        HashMap<String, String> hashMap = new HashMap<>();
        String createExtSystem = createExtSystem(context, z, iBizHeaderManager);
        String createExtUser = createExtUser(context, z, iBizHeaderManager);
        String createExtApp = createExtApp(context);
        String createExtMobile = createExtMobile(context, z, iBizHeaderManager);
        hashMap.put(HttpHeaders.CONTENT_TYPE, "application/x-www-form-urlencoded;charset=UTF-8");
        hashMap.put("Ext-System", createExtSystem);
        hashMap.put("Ext-USER", createExtUser);
        hashMap.put("Ext-App", createExtApp);
        hashMap.put("Ext-Mobile", createExtMobile);
        int oSVersionCode = UCOSVersionUtil.getOSVersionCode();
        hashMap.put("accept-language", UCDeviceInfoUtil.getLanguageTag());
        hashMap.put("X-BusinessSystem", UCRuntimeEnvironment.getXBusinessSystem());
        hashMap.put("X-Client-HTOSVersion", String.valueOf(oSVersionCode));
        hashMap.put("X-Client-Country", UCOSVersionUtil.getCurRegion());
        hashMap.put("X-Client-Locale", Locale.getDefault().toString());
        hashMap.put("X-Client-Timezone", Calendar.getInstance().getTimeZone().getID());
        return hashMap;
    }
}
