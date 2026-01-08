package com.heytap.cloudkit.libsync.ext;

import androidx.annotation.NonNull;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.ext.CloudOperationManager;
import com.heytap.cloudkit.libsync.netrequest.CloudHostService;
import com.oplus.aiunit.vision.dv3;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.xdo;
import com.oplus.aiunit.vision.xf3;

/* loaded from: classes6.dex */
public class CloudOperationManager {
    public static final String TAG = "CloudOperationManager";
    private static volatile CloudOperationManager sINSTANCE;

    /* loaded from: classes6.dex */
    public interface ICloudOperationsCallback {
        void onError(String str, CloudKitError cloudKitError);

        void onSuccess(String str);
    }

    private CloudOperationManager() {
    }

    public static CloudOperationManager getInstance() {
        if (sINSTANCE == null) {
            synchronized (CloudOperationManager.class) {
                if (sINSTANCE == null) {
                    sINSTANCE = new CloudOperationManager();
                }
            }
        }
        return sINSTANCE;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$getOperationData$0(String str, String str2, String str3, ICloudOperationsCallback iCloudOperationsCallback) {
        StringBuilder a2 = xdo.a("getOperationData module:", str, " requestPath:", str2, " requestData:");
        a2.append(str3);
        el3.d(TAG, a2.toString());
        CloudBaseResponse execute = CloudHttpProxy.execute(((CloudHostService) xf3.a(CloudHostService.class)).getOperationData(str, str2, str3));
        int i = execute.code;
        if (i == 200) {
            iCloudOperationsCallback.onSuccess((String) execute.data);
            return;
        }
        CloudKitError createByFormat = CloudKitError.createByFormat(CloudKitError.GET_OPERATION_ERROR, String.valueOf(i), execute.errmsg);
        CloudKitError.setServerRspInfo(createByFormat, execute);
        el3.b(TAG, "getOperationData error" + createByFormat);
        iCloudOperationsCallback.onError(str2, createByFormat);
    }

    public void getOperationData(String str, String str2, String str3, @NonNull ICloudOperationsCallback iCloudOperationsCallback) {
        if (iCloudOperationsCallback != null) {
            dv3.e(new Runnable(str, str2, str3, iCloudOperationsCallback) { // from class: com.oplus.aiunit.vision.pn3

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ String f8574a;
                public final /* synthetic */ String b;
                public final /* synthetic */ String c;
                public final /* synthetic */ CloudOperationManager.ICloudOperationsCallback d;

                {
                    this.f8574a = r1;
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    CloudOperationManager.a(this.f8574a, this.b, this.c, this.d);
                }
            });
        }
    }
}
