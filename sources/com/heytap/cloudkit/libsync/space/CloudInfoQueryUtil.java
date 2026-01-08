package com.heytap.cloudkit.libsync.space;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.cloudkit.libcommon.netrequest.CloudCommonService;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.service.CloudSpaceInfo;
import com.heytap.cloudkit.libsync.service.ICloudSpaceInfoInterface;
import com.oplus.aiunit.vision.dv3;
import com.oplus.aiunit.vision.e31;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.nyi;
import com.oplus.aiunit.vision.r6a;
import com.oplus.aiunit.vision.xf3;

/* loaded from: classes6.dex */
public class CloudInfoQueryUtil {
    private static final String TAG;

    public static /* synthetic */ void lambda$requestCloudSpaceInfo$0(r6a r6a) {
        el3.d(TAG, "requestCloudSpaceInfo callback");
        CloudBaseResponse<CloudSpaceInfo> requestCloudSpaceInfo = requestCloudSpaceInfo();
        int i = requestCloudSpaceInfo.code;
        if (i == 200) {
            CloudSpaceInfo cloudSpaceInfo = requestCloudSpaceInfo.data;
            if (cloudSpaceInfo == null) {
                el3.b(TAG, "requestCloudSpaceInfo cloudSpaceInfo is null");
                if (r6a != null) {
                    r6a.onError(CloudKitError.GET_SPACE_INFO_IS_NULL);
                    return;
                }
                return;
            }
            el3.d(TAG, "requestCloudSpaceInfo result " + cloudSpaceInfo);
            if (r6a != null) {
                r6a.onSuccess(cloudSpaceInfo);
                return;
            }
            return;
        }
        CloudKitError createByFormat = CloudKitError.createByFormat(CloudKitError.GET_SPACE_INFO_ERROR, String.valueOf(i), requestCloudSpaceInfo.errmsg);
        CloudKitError.setServerRspInfo(createByFormat, requestCloudSpaceInfo);
        el3.b(TAG, "requestCloudSpaceInfo error" + createByFormat);
        if (r6a != null) {
            r6a.onError(createByFormat);
        }
    }

    public static void requestCloudSpaceInfo(final ICloudSpaceInfoInterface iCloudSpaceInfoInterface) {
        dv3.e(new Runnable() { // from class: com.heytap.cloudkit.libsync.space.CloudInfoQueryUtil.1
            @Override // java.lang.Runnable
            public void run() {
                String str;
                CloudSpaceInfo cloudSpaceInfo;
                el3.d(CloudInfoQueryUtil.TAG, "requestCloudSpaceInfo");
                try {
                    nyi<CloudBaseResponse<CloudSpaceInfo>> execute = ((CloudCommonService) xf3.a(CloudCommonService.class)).getCloudSpaceInfo().execute();
                    if (execute != null) {
                        int a2 = execute.a();
                        CloudBaseResponse<CloudSpaceInfo> cloudBaseResponse = execute.b;
                        if (200 == a2) {
                            CloudBaseResponse<CloudSpaceInfo> cloudBaseResponse2 = cloudBaseResponse;
                            if (cloudBaseResponse2 == null || 200 != cloudBaseResponse2.code || (cloudSpaceInfo = cloudBaseResponse2.data) == null) {
                                el3.d(CloudInfoQueryUtil.TAG, "requestCloudSpaceInfo body error: " + cloudBaseResponse);
                                iCloudSpaceInfoInterface.onResult(null);
                                return;
                            }
                            iCloudSpaceInfoInterface.onResult(cloudSpaceInfo);
                            return;
                        }
                    }
                    if (("requestCloudSpaceInfo status error: " + execute) == null) {
                        str = "null";
                    } else {
                        str = "" + execute.a();
                    }
                    el3.d(CloudInfoQueryUtil.TAG, str);
                    iCloudSpaceInfoInterface.onResult(null);
                } catch (Exception e) {
                    el3.d(CloudInfoQueryUtil.TAG, "requestCloudSpaceInfo error is: " + e.getMessage());
                }
            }
        });
    }

    @NonNull
    public static CloudBaseResponse<CloudSpaceInfo> requestCloudSpaceInfo() {
        el3.d(TAG, "requestCloudSpaceInfo");
        return CloudHttpProxy.execute(((CloudCommonService) xf3.a(CloudCommonService.class)).getCloudSpaceInfo());
    }

    public static void requestCloudSpaceInfo(@Nullable r6a<CloudSpaceInfo> r6a) {
        dv3.e(new e31(r6a, 2));
    }
}
