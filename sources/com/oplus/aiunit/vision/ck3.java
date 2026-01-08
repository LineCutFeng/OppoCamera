package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Log;
import com.heytap.cloudkit.libcommon.netrequest.CloudCommonService;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudInitRequest;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudServerConfig;
import com.heytap.cloudkit.libcommon.provider.CloudAcrossProcDataProvider;
import com.heytap.cloudkit.libsync.service.CloudDataType;

/* compiled from: CloudInitUtil.java */
/* loaded from: classes6.dex */
public final class ck3 {
    public static CloudBaseResponse<CloudServerConfig> a(String str, CloudCommonService cloudCommonService, String str2) {
        String str3;
        el3.d(str, "requestConfig");
        CloudBaseResponse<CloudServerConfig> execute = CloudHttpProxy.execute(cloudCommonService.requestConfig());
        if (execute == null || 200 != execute.code) {
            if (("requestConfig status error: " + execute) == null) {
                str3 = "null";
            } else {
                str3 = "" + execute.code;
            }
            el3.d(str, str3);
        } else {
            CloudServerConfig cloudServerConfig = execute.data;
            if (cloudServerConfig != null) {
                CloudServerConfig cloudServerConfig2 = cloudServerConfig;
                tsb.e = cloudServerConfig2;
                el3.a(str, "setCloudServerConfig:" + cloudServerConfig2);
                jd3.k(CloudAcrossProcDataProvider.CLOUD_SP_KEY_SERVER_CONFIG, t65.d(cloudServerConfig2));
                int i = cloudServerConfig2.maxLogCheckReportInOneDay;
                Log.i("CloudKitLogUtil", "setMaxReportCountInOneDayFromServer maxReportCountInOneDay:" + i);
                CloudDataType cloudDataType = CloudDataType.PUBLIC;
                jd3.i(i, cloudDataType, CloudAcrossProcDataProvider.CLOUD_SP_KEY_MAX_LOG_CHECK_REPORT_COUNT);
                boolean z = cloudServerConfig2.shutdownSyncService;
                if (zp3.b(str2)) {
                    try {
                        ehc.l(CloudAcrossProcDataProvider.CLOUD_SP_KEY_SHUTDOWN_SYNC, z, cloudDataType);
                    } catch (Exception e) {
                        s65.a(e, new StringBuilder("saveDataNeedCrossProcess exception "), "CloudInitUtil");
                    }
                    el3.d("CloudInitUtil", "remote process save shutdown config:" + z);
                }
                return execute;
            }
            el3.d(str, "requestConfig body error: " + execute);
        }
        return execute;
    }

    /* JADX WARN: Type inference failed for: r6v16, types: [T, java.lang.String] */
    public static CloudBaseResponse<String> b(String str, CloudCommonService cloudCommonService, String str2, boolean z) {
        CloudBaseResponse<CloudServerConfig> cloudBaseResponse;
        String str3;
        boolean z2 = true;
        if (tsb.e == null) {
            el3.d(str, "local server config is null go to requestconfig");
            cloudBaseResponse = a(str, cloudCommonService, str2);
            if (cloudBaseResponse.code != 200) {
                z2 = false;
            }
        } else {
            el3.d(str, "server config in memory");
            cloudBaseResponse = null;
        }
        if (!z2) {
            el3.d(str, "request config fail return null: " + z2);
            CloudBaseResponse<String> cloudBaseResponse2 = new CloudBaseResponse<>();
            cloudBaseResponse2.code = cloudBaseResponse.code;
            cloudBaseResponse2.errmsg = cloudBaseResponse.errmsg;
            return cloudBaseResponse2;
        }
        el3.d(str, "requestInit in Interceptor");
        CloudInitRequest cloudInitRequest = new CloudInitRequest();
        String str4 = tsb.d;
        if (TextUtils.isEmpty(str4)) {
            str4 = "";
        }
        cloudInitRequest.pushRegId = str4;
        if (TextUtils.isEmpty(vf3.b) || z) {
            CloudBaseResponse<String> execute = CloudHttpProxy.execute(cloudCommonService.requestInit(cloudInitRequest));
            if (execute == null || 200 != execute.code) {
                if (("requestInitInInterceptor status error: " + execute) == null) {
                    str3 = "null";
                } else {
                    str3 = "" + execute.code;
                }
                el3.d(str, str3);
                return execute;
            } else if (!TextUtils.isEmpty(execute.data)) {
                vf3.b = execute.data;
                return execute;
            } else {
                el3.d(str, "requestInitInInterceptor body error: " + execute);
                return execute;
            }
        } else {
            CloudBaseResponse<String> cloudBaseResponse3 = new CloudBaseResponse<>();
            cloudBaseResponse3.code = 200;
            cloudBaseResponse3.data = vf3.b;
            cloudBaseResponse3.errmsg = "create local rsp init success 200";
            el3.d(str, "create local rsp body: " + cloudBaseResponse3 + "code:" + cloudBaseResponse3.code);
            return cloudBaseResponse3;
        }
    }
}
