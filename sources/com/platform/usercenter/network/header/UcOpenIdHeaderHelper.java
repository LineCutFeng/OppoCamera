package com.platform.usercenter.network.header;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.oplus.aiunit.vision.bg8;
import com.oplus.aiunit.vision.yxh;
import com.platform.usercenter.network.data.HeaderOpenIdBean;
import com.platform.usercenter.tools.env.EnvConstantManager;
import com.platform.usercenter.tools.log.UCLogUtil;
import com.platform.usercenter.tools.os.UCOSVersionUtil;
import com.platform.usercenter.tools.thread.BackgroundExecutor;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class UcOpenIdHeaderHelper {
    public static final String HEADER_X_CLIENT_APID;
    public static final String HEADER_X_CLIENT_AUID;
    public static final String HEADER_X_CLIENT_DUID;
    public static final String HEADER_X_CLIENT_GUID;
    public static final String HEADER_X_CLIENT_OUID;
    private static final String TAG;
    private final IBizHeaderManager mBizHeaderManager;
    private final ConcurrentHashMap<String, String> sOpenidMap = new ConcurrentHashMap<>(5);

    public UcOpenIdHeaderHelper(IBizHeaderManager iBizHeaderManager) {
        this.mBizHeaderManager = iBizHeaderManager;
    }

    private static String checkNullValue(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        UCLogUtil.i(TAG, "id is NULL");
        return "";
    }

    /* renamed from: getOpenId */
    public void lambda$getOpenIdHeader$0(Context context) {
        IBizHeaderManager iBizHeaderManager = this.mBizHeaderManager;
        if (iBizHeaderManager != null) {
            HeaderOpenIdBean headerOpenId = iBizHeaderManager.getHeaderOpenId(context);
            if (headerOpenId != null) {
                this.sOpenidMap.put("X-Client-GUID", checkNullValue(headerOpenId.getGuid()));
                this.sOpenidMap.put("X-Client-OUID", checkNullValue(headerOpenId.getOuid()));
                this.sOpenidMap.put("X-Client-DUID", checkNullValue(headerOpenId.getDuid()));
                this.sOpenidMap.put("X-Client-AUID", checkNullValue(headerOpenId.getAuid()));
                this.sOpenidMap.put("X-Client-APID", checkNullValue(headerOpenId.getApid()));
            }
            if (EnvConstantManager.getInstance().DEBUG()) {
                for (String str : this.sOpenidMap.keySet()) {
                    StringBuilder a2 = yxh.a("k = ", str, " , values = ");
                    a2.append(this.sOpenidMap.get(str));
                    UCLogUtil.d(a2.toString());
                }
            }
        }
    }

    public String getAPID() {
        ConcurrentHashMap<String, String> concurrentHashMap = this.sOpenidMap;
        if (concurrentHashMap == null) {
            return null;
        }
        return concurrentHashMap.get("X-Client-APID");
    }

    public String getAUID() {
        ConcurrentHashMap<String, String> concurrentHashMap = this.sOpenidMap;
        if (concurrentHashMap == null) {
            return null;
        }
        return concurrentHashMap.get("X-Client-AUID");
    }

    @Deprecated
    public String getDUID() {
        return "";
    }

    public String getGUID() {
        ConcurrentHashMap<String, String> concurrentHashMap = this.sOpenidMap;
        if (concurrentHashMap == null) {
            return null;
        }
        return concurrentHashMap.get("X-Client-GUID");
    }

    public String getOUID() {
        ConcurrentHashMap<String, String> concurrentHashMap = this.sOpenidMap;
        if (concurrentHashMap == null) {
            return null;
        }
        return concurrentHashMap.get("X-Client-OUID");
    }

    public ConcurrentHashMap<String, String> getOpenIdHeader(Context context, boolean z) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        try {
            concurrentHashMap = this.sOpenidMap;
        } catch (Exception e) {
            UCLogUtil.e(e);
        }
        if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
            return this.sOpenidMap;
        }
        if (z) {
            return this.sOpenidMap;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            UCLogUtil.i("getOpenIdHeader Cannot run on MainThread");
            return this.sOpenidMap;
        }
        if (!(UCOSVersionUtil.getOSVersionCode() == 19 || UCOSVersionUtil.getOSVersionCode() == 20 || UCOSVersionUtil.getOSVersionCode() == 21)) {
            lambda$getOpenIdHeader$0(context);
            return this.sOpenidMap;
        }
        BackgroundExecutor.runOnWorkThread(new bg8(4, this, context));
        return this.sOpenidMap;
    }

    public ConcurrentHashMap<String, String> getOpenIdHeader(Context context) {
        return getOpenIdHeader(context, false);
    }
}
