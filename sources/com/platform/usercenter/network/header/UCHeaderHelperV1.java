package com.platform.usercenter.network.header;

import android.content.Context;
import android.util.Base64;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.platform.usercenter.basic.provider.UCCommonXor8Provider;
import com.platform.usercenter.tools.ApkInfoHelper;
import com.platform.usercenter.tools.algorithm.Base64Helper;
import com.platform.usercenter.tools.datastructure.Maps;
import com.platform.usercenter.tools.device.UCDeviceInfoUtil;
import com.platform.usercenter.tools.device.UCDeviceTypeFactory;
import com.platform.usercenter.tools.log.UCLogUtil;
import com.platform.usercenter.tools.net.NetInfoHelper;
import com.platform.usercenter.tools.os.MultiUserUtil;
import com.platform.usercenter.tools.os.UCOSVersionUtil;
import com.platform.usercenter.tools.os.UCRuntimeEnvironment;
import com.platform.usercenter.tools.ui.DisplayUtil;
import java.nio.charset.StandardCharsets;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class UCHeaderHelperV1 {
    public static final String DEFAULT_NULL = "";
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
    public static final String HEADER_X_I_V = "X-I-V";
    public static final String HEADER_X_KEY = UCCommonXor8Provider.getProviderXKeyXor8();
    public static final String HEADER_X_SECURITY = "X-Security";
    public static final String HEADER_X_SYSTEM = "X-System";

    private static Map<String, String> buildCommonHeader(Context context, IBizHeaderManager iBizHeaderManager) {
        HashMap newHashMap = Maps.newHashMap();
        newHashMap.put("Ext-System", createExtSystem(context, iBizHeaderManager));
        newHashMap.put("Ext-Mobile", createExtMobile(false, context, iBizHeaderManager));
        newHashMap.put("accept-language", UCDeviceInfoUtil.getLanguageTag());
        newHashMap.put("X-From-HT", GalleryOpenProvider.STRING_TRUE);
        newHashMap.put("X-Client-package", context.getPackageName());
        newHashMap.put("X-Client-Country", UCDeviceInfoUtil.getCurRegion());
        newHashMap.put("X-Client-Locale", Locale.getDefault().toString());
        newHashMap.put("X-Client-Timezone", Calendar.getInstance().getTimeZone().getID());
        newHashMap.put("X-Client-HTOSVersion", String.valueOf(UCRuntimeEnvironment.mRomVersionCode));
        newHashMap.put("X-BusinessSystem", UCRuntimeEnvironment.getXBusinessSystem());
        newHashMap.put("X-Security", DeviceSecurityHeader.getDeviceSecurityHeader(context, iBizHeaderManager));
        newHashMap.put("X-System", createXSystem(context, iBizHeaderManager));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("wd", DisplayUtil.getRealScreenWidth(context));
            jSONObject.put("ht", DisplayUtil.getRealScreenHeight(context));
            jSONObject.put("devicetype", UCDeviceTypeFactory.getDeviceType(context));
            newHashMap.put("X-Device", Base64Helper.base64Encode(jSONObject.toString()));
        } catch (JSONException unused) {
        }
        return newHashMap;
    }

    public static synchronized Map<String, String> buildHeader(Context context, IBizHeaderManager iBizHeaderManager) {
        HashMap newHashMap;
        synchronized (UCHeaderHelperV1.class) {
            if (iBizHeaderManager == null) {
                iBizHeaderManager = new UCDefaultBizHeader();
            }
            newHashMap = Maps.newHashMap();
            newHashMap.putAll(buildCommonHeader(context, iBizHeaderManager));
            newHashMap.put("X-Client-Device", iBizHeaderManager.userDeviceID());
            newHashMap.put("X-Client-Registerid", iBizHeaderManager.pushId());
            newHashMap.put("Ext-Instant-Version", String.valueOf(iBizHeaderManager.instantVerson()));
            newHashMap.put("Ext-App", iBizHeaderManager.extApp());
        }
        return newHashMap;
    }

    public static String createExtApp(Context context, String str, int i, String str2) {
        return str + "/" + i + "/" + str2;
    }

    public static String createExtMobile(boolean z, Context context, IBizHeaderManager iBizHeaderManager) {
        String str;
        String str2;
        String str3 = "";
        if (iBizHeaderManager != null) {
            str = iBizHeaderManager.getSerialNum();
        } else {
            str = str3;
        }
        StringBuilder sb = new StringBuilder();
        if (z) {
            str3 = str;
        }
        sb.append(str3);
        sb.append("///");
        if (UCRuntimeEnvironment.sIsExp) {
            str2 = "0";
        } else {
            str2 = "1";
        }
        sb.append(str2);
        sb.append("/");
        sb.append(UCDeviceInfoUtil.getCurRegion());
        return sb.toString();
    }

    public static String createExtSystem(Context context, IBizHeaderManager iBizHeaderManager) {
        String str;
        Object obj;
        String str2 = "";
        if (iBizHeaderManager != null) {
            str = iBizHeaderManager.getOperators(context);
        } else {
            str = str2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(UCDeviceInfoUtil.getModel());
        sb.append("/");
        sb.append(UCDeviceInfoUtil.getOsVersionRelease());
        sb.append("/");
        if (UCRuntimeEnvironment.sIsExp) {
            obj = str2;
        } else {
            obj = Integer.valueOf(NetInfoHelper.getNetTypeId(context));
        }
        sb.append(obj);
        sb.append("/");
        if (!UCRuntimeEnvironment.sIsExp) {
            str2 = UCDeviceInfoUtil.getManufactureBySystemInfo();
        }
        sb.append(str2);
        sb.append("/");
        sb.append(UCOSVersionUtil.getOsVersion());
        sb.append("/");
        sb.append(str);
        sb.append("/");
        sb.append(ApkInfoHelper.getVersionCode(context));
        sb.append("/");
        return sb.toString();
    }

    public static String createXSystem(Context context, IBizHeaderManager iBizHeaderManager) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("uid", String.valueOf(MultiUserUtil.getUserId()));
            if (iBizHeaderManager != null) {
                jSONObject.putOpt("usn", String.valueOf(iBizHeaderManager.getSerialNumberForUser(context)));
            }
            jSONObject.putOpt("utype", MultiUserUtil.getUserType(context));
            jSONObject.put("rpname", UCDeviceInfoUtil.getRomProductName());
            jSONObject.put("rotaver", UCDeviceInfoUtil.getRomBuildOtaVersion());
            return Base64.encodeToString(jSONObject.toString().getBytes(StandardCharsets.UTF_8), 2);
        } catch (JSONException e) {
            UCLogUtil.e(e);
            return null;
        }
    }
}
