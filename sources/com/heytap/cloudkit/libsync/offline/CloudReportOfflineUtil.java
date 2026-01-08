package com.heytap.cloudkit.libsync.offline;

import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.netrequest.CloudHostService;
import com.heytap.cloudkit.libsync.offline.CloudReportOfflineUtil;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.aiunit.vision.dv3;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.r6a;
import com.oplus.aiunit.vision.xf3;

/* loaded from: classes6.dex */
public class CloudReportOfflineUtil {
    public static final String TAG = "CloudOfflineReport";

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$reportOfflineOperation$0(String str, CloudDataType cloudDataType, String str2, r6a r6a) {
        el3.d(TAG, "CloudOfflineReport callback");
        CloudBaseResponse execute = CloudHttpProxy.execute(((CloudHostService) xf3.a(CloudHostService.class)).offlineReport(str, cloudDataType.getType(), str2));
        int i = execute.code;
        if (i == 200) {
            r6a.onSuccess(Boolean.TRUE);
            return;
        }
        CloudKitError createByFormat = CloudKitError.createByFormat(CloudKitError.REPORT_OFFLINE_ERROR, String.valueOf(i), execute.errmsg);
        CloudKitError.setServerRspInfo(createByFormat, execute);
        el3.b(TAG, "CloudOfflineReport error" + createByFormat);
        if (r6a != null) {
            r6a.onError(createByFormat);
        }
    }

    public static void reportOfflineOperation(String str, CloudDataType cloudDataType, String str2, r6a<Boolean> r6a) {
        dv3.e(new Runnable(str, cloudDataType, str2, r6a) { // from class: com.oplus.aiunit.vision.iq3

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f5600a;
            public final /* synthetic */ CloudDataType b;
            public final /* synthetic */ String c;
            public final /* synthetic */ r6a d;

            {
                this.f5600a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudReportOfflineUtil.lambda$reportOfflineOperation$0(this.f5600a, this.b, this.c, this.d);
            }
        });
    }
}
