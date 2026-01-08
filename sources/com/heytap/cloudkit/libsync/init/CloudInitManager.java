package com.heytap.cloudkit.libsync.init;

import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.heytap.cloudkit.libcommon.config.CloudLogLevel;
import com.heytap.cloudkit.libcommon.netrequest.CloudCommonService;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudInitRequest;
import com.heytap.cloudkit.libsync.cloudswitch.report.CloudSwitchReportManager;
import com.heytap.cloudkit.libsync.netrequest.CloudHostService;
import com.oplus.aiunit.vision.ak3;
import com.oplus.aiunit.vision.cl3;
import com.oplus.aiunit.vision.dv3;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.i31;
import com.oplus.aiunit.vision.nyi;
import com.oplus.aiunit.vision.tsb;
import com.oplus.aiunit.vision.vf3;
import com.oplus.aiunit.vision.xf3;
import com.oplus.aiunit.vision.zd3;
import com.oplus.aiunit.vision.zj3;

/* loaded from: classes6.dex */
public class CloudInitManager {
    private static final String TAG;
    private static volatile boolean isCheckUpload;

    public static void asyncInitCheckUpload() {
        dv3.f(new zj3(0));
    }

    @WorkerThread
    public static void initCheckUpload() {
        if (!isCheckUpload) {
            synchronized (CloudInitManager.class) {
                if (!isCheckUpload) {
                    if (zd3.c) {
                        CloudLogLevel cloudLogLevel = el3.f3734a;
                        dv3.b(new cl3(0));
                        CloudSwitchReportManager.getInstance().reportUnSyncSwitch();
                        isCheckUpload = true;
                    }
                }
            }
        }
    }

    public static void lambda$requestInitOnPush$0() {
        String str;
        CloudCommonService cloudCommonService = (CloudCommonService) xf3.a(CloudCommonService.class);
        el3.d(TAG, "requestInitOnPush");
        el3.d("CloudInitUtil", "requestInit----");
        try {
            CloudInitRequest cloudInitRequest = new CloudInitRequest();
            String str2 = tsb.d;
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            cloudInitRequest.pushRegId = str2;
            nyi<CloudBaseResponse<String>> execute = cloudCommonService.requestInit(cloudInitRequest).execute();
            if (execute == null || 200 != execute.a()) {
                if (("requestInit status error: " + execute) == null) {
                    str = "null";
                } else {
                    str = "" + execute.a();
                }
                el3.d("CloudInitUtil", str);
                return;
            }
            CloudBaseResponse<String> cloudBaseResponse = execute.b;
            if (200 != cloudBaseResponse.code || TextUtils.isEmpty(cloudBaseResponse.data)) {
                el3.d("CloudInitUtil", "requestInit body error: " + execute.b);
                return;
            }
            vf3.b = cloudBaseResponse.data;
        } catch (Exception e) {
            el3.d("CloudInitUtil", "requestInit error is: " + e.getMessage());
        }
    }

    public static void lambda$requestLogout$1() {
        try {
            nyi<CloudBaseResponse<String>> execute = ((CloudHostService) xf3.a(CloudHostService.class)).requestLogout().execute();
            if (execute == null || 200 != execute.a()) {
                el3.d(TAG, "get requestLogout response null :" + execute);
                return;
            }
            el3.d(TAG, "get requestLogout is:" + execute.b);
        } catch (Exception e) {
            while (true) {
                el3.d(TAG, "requestLogout catch error is:" + e.getMessage());
                return;
            }
        }
    }

    public static void requestInitOnPush() {
        dv3.e(new i31(1));
    }

    public static void requestLogout() {
        dv3.e(new ak3());
    }
}
