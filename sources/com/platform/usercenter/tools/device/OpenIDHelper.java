package com.platform.usercenter.tools.device;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.oplus.aiunit.vision.ws4;
import com.oplus.aiunit.vision.yxh;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.basic.provider.OpenIdBean;
import com.platform.usercenter.basic.provider.OpenIdFactory;
import com.platform.usercenter.tools.env.EnvConstantManager;
import com.platform.usercenter.tools.log.UCLogUtil;
import com.platform.usercenter.tools.os.UCOSVersionUtil;
import com.platform.usercenter.tools.thread.BackgroundExecutor;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

@Keep
/* loaded from: classes4.dex */
public class OpenIDHelper {
    public static final String APID;
    public static final String AUID;
    public static final String DUID;
    public static final String GUID;
    public static final String HEADER_X_CLIENT_APID;
    public static final String HEADER_X_CLIENT_AUID;
    public static final String HEADER_X_CLIENT_DUID;
    public static final String HEADER_X_CLIENT_GUID;
    public static final String HEADER_X_CLIENT_OUID;
    public static final String OPENID_PACKAGE_NAME;
    public static final String OUID;
    private static final String TAG;
    private static ConcurrentHashMap<String, String> sOpenidMap = new ConcurrentHashMap<>(5);

    private static String checkNullValue(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        UCLogUtil.i(TAG, "id is NULL");
        return "";
    }

    public static String getAPID() {
        ConcurrentHashMap<String, String> concurrentHashMap = sOpenidMap;
        if (concurrentHashMap == null) {
            return null;
        }
        return concurrentHashMap.get("X-Client-APID");
    }

    public static String getAUID() {
        ConcurrentHashMap<String, String> concurrentHashMap = sOpenidMap;
        if (concurrentHashMap == null) {
            return null;
        }
        return concurrentHashMap.get("X-Client-AUID");
    }

    @Deprecated
    public static String getDUID() {
        return "";
    }

    public static String getGUID() {
        ConcurrentHashMap<String, String> concurrentHashMap = sOpenidMap;
        if (concurrentHashMap == null) {
            return null;
        }
        return concurrentHashMap.get("X-Client-GUID");
    }

    public static String getOUID() {
        ConcurrentHashMap<String, String> concurrentHashMap = sOpenidMap;
        if (concurrentHashMap == null) {
            return null;
        }
        return concurrentHashMap.get("X-Client-OUID");
    }

    public static String getOpenIDJson(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(OPENID_PACKAGE_NAME, context.getPackageName());
            OpenIdBean openIdBean = (OpenIdBean) OpenIdFactory.getInstance(context).iterator();
            if (openIdBean != null) {
                jSONObject.put(GUID, openIdBean.getGuid());
                jSONObject.put(OUID, openIdBean.getOuid());
                jSONObject.put(DUID, openIdBean.getDuid());
                jSONObject.put(AUID, openIdBean.getAuid());
                jSONObject.put(APID, openIdBean.getApid());
            }
            String jSONObject2 = jSONObject.toString();
            if (EnvConstantManager.getInstance().DEBUG()) {
                UCLogUtil.i("openId = " + jSONObject2);
            }
            return jSONObject2;
        } catch (Exception e) {
            UCLogUtil.i("bean0 = " + e.getMessage());
            return jSONObject.toString();
        }
    }

    public static void getOpenId(Context context) {
        OpenIdBean openIdBean = (OpenIdBean) OpenIdFactory.getInstance(context).iterator();
        if (openIdBean != null) {
            sOpenidMap.put("X-Client-GUID", checkNullValue(openIdBean.getGuid()));
            sOpenidMap.put("X-Client-OUID", checkNullValue(openIdBean.getOuid()));
            sOpenidMap.put("X-Client-DUID", checkNullValue(openIdBean.getDuid()));
            sOpenidMap.put("X-Client-AUID", checkNullValue(openIdBean.getAuid()));
            sOpenidMap.put("X-Client-APID", checkNullValue(openIdBean.getApid()));
        }
        if (EnvConstantManager.getInstance().DEBUG()) {
            for (String str : sOpenidMap.keySet()) {
                StringBuilder a2 = yxh.a("k = ", str, " , values = ");
                a2.append(sOpenidMap.get(str));
                UCLogUtil.d(a2.toString());
            }
        }
    }

    public static ConcurrentHashMap<String, String> getOpenIdHeader(Context context, boolean z) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        try {
            concurrentHashMap = sOpenidMap;
        } catch (Exception e) {
            UCLogUtil.e(e);
        }
        if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
            return sOpenidMap;
        }
        if (z) {
            return sOpenidMap;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            UCLogUtil.i("getOpenIdHeader Cannot run on MainThread");
            return sOpenidMap;
        }
        if (!(UCOSVersionUtil.getOSVersionCode() == 19 || UCOSVersionUtil.getOSVersionCode() == 20 || UCOSVersionUtil.getOSVersionCode() == 21)) {
            getOpenId(context);
            return sOpenidMap;
        }
        BackgroundExecutor.runOnWorkThread(new ws4(context, 7));
        return sOpenidMap;
    }

    public static ConcurrentHashMap<String, String> getOpenIdHeader(Context context) {
        return getOpenIdHeader(context, false);
    }
}
