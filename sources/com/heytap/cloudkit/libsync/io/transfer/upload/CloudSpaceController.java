package com.heytap.cloudkit.libsync.io.transfer.upload;

import android.text.TextUtils;
import com.heytap.cloudkit.libcommon.bean.io.CloudIOType;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.bean.CloudApplySpaceRequest;
import com.heytap.cloudkit.libsync.bean.CloudApplySpaceResult;
import com.heytap.cloudkit.libsync.bean.CloudFilesInCloudResult;
import com.heytap.cloudkit.libsync.ext.ICloudApplySpaceCallback;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.slicerule.CloudSliceRuleController;
import com.heytap.cloudkit.libsync.io.transfer.upload.CloudSpaceController;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CancelSpaceRequest;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudFileExistRequest;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudFileExistRspData;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudSpaceApplyRspData;
import com.heytap.cloudkit.libsync.netrequest.CloudHostService;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.dv3;
import com.oplus.aiunit.vision.lj3;
import com.oplus.aiunit.vision.pd3;
import com.oplus.aiunit.vision.xf3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class CloudSpaceController {
    private static final String TAG = "ApplySpaceController";

    private CloudSpaceController() {
    }

    public static void applySpace(String str, CloudDataType cloudDataType, CloudApplySpaceRequest cloudApplySpaceRequest, ICloudApplySpaceCallback iCloudApplySpaceCallback) {
        dv3.e(new Runnable(str, cloudDataType, cloudApplySpaceRequest, iCloudApplySpaceCallback) { // from class: com.oplus.aiunit.vision.or3

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f8177a;
            public final /* synthetic */ CloudDataType b;
            public final /* synthetic */ CloudApplySpaceRequest c;
            public final /* synthetic */ ICloudApplySpaceCallback d;

            {
                this.f8177a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudSpaceController.lambda$applySpace$0(this.f8177a, this.b, this.c, this.d);
            }
        });
    }

    public static CloudFilesInCloudResult isFilesExist(String str, CloudDataType cloudDataType, CloudFileExistRequest cloudFileExistRequest) {
        CloudIOLogger.i(TAG, String.format("isFilesExist cloudFileDescList: %s", cloudFileExistRequest));
        CloudBaseResponse execute = CloudHttpProxy.execute(((CloudHostService) xf3.a(CloudHostService.class)).isFilesInCloud(str, cloudDataType.getType(), cloudFileExistRequest));
        CloudFilesInCloudResult cloudFilesInCloudResult = new CloudFilesInCloudResult();
        int i = execute.code;
        if (i != 200) {
            CloudKitError createByFormat = CloudKitError.createByFormat(CloudKitError.IO_FILE_EXIST_RSP_ERROR, String.valueOf(i), execute.errmsg);
            CloudKitError.setServerRspInfo(createByFormat, execute);
            CloudIOLogger.e(TAG, "isFilesExist rsp error " + createByFormat.getErrorMsg());
            cloudFilesInCloudResult.setCloudKitError(createByFormat);
        } else if (execute.data != 0) {
            cloudFilesInCloudResult.setCloudKitError(CloudKitError.NO_ERROR);
            cloudFilesInCloudResult.setCloudFileExists(((CloudFileExistRspData) execute.data).getCloudExistFiles());
        } else {
            cloudFilesInCloudResult.setCloudKitError(CloudKitError.IO_FILE_EXIST_RSP_NULL_ERROR);
            CloudIOLogger.e(TAG, "isFilesExist rsp.data == null");
        }
        return cloudFilesInCloudResult;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$applySpace$0(String str, CloudDataType cloudDataType, CloudApplySpaceRequest cloudApplySpaceRequest, ICloudApplySpaceCallback iCloudApplySpaceCallback) {
        iCloudApplySpaceCallback.onResult(applySpace(str, cloudDataType, cloudApplySpaceRequest));
    }

    public static void releaseSpace(CloudDataType cloudDataType, List<CloudIOFile> list) {
        HashMap hashMap = new HashMap();
        for (CloudIOFile cloudIOFile : list) {
            if (cloudIOFile.getIgnoreSpaceLogic() != 1) {
                String module = cloudIOFile.getModule();
                if (!TextUtils.isEmpty(module) && cloudIOFile.getType() == CloudIOType.UPLOAD.getType() && !TextUtils.isEmpty(cloudIOFile.getSpaceId())) {
                    List list2 = (List) hashMap.get(module);
                    if (list2 == null || list2.isEmpty()) {
                        list2 = new ArrayList();
                        hashMap.put(module, list2);
                    }
                    list2.add(cloudIOFile.getSpaceId());
                }
            }
        }
        CloudDataBase k = CloudDataBase.k(cloudDataType);
        for (Map.Entry entry : hashMap.entrySet()) {
            List list3 = (List) entry.getValue();
            if (releaseSpace((String) entry.getKey(), cloudDataType, list3)) {
                int c = k.f().b().g().c(list3);
                CloudIOLogger.i(TAG, "releaseSpace1 clearUploadSpaceIdResult:" + c + " spaceIds:" + list3);
            }
        }
    }

    private static CloudApplySpaceResult applySpace(String str, CloudDataType cloudDataType, CloudApplySpaceRequest cloudApplySpaceRequest) {
        CloudIOLogger.i(TAG, "applySpace module:" + str + ", cloudDataType:" + cloudDataType + ", SpaceRequestID:" + cloudApplySpaceRequest.requestId);
        CloudBaseResponse execute = CloudHttpProxy.execute(((CloudHostService) xf3.a(CloudHostService.class)).applySpace(str, cloudDataType.getType(), cloudApplySpaceRequest));
        int i = execute.code;
        if (i == 200) {
            T t = execute.data;
            if (t == 0) {
                CloudIOLogger.e(TAG, "isFilesExist rsp.data == null");
                return new CloudApplySpaceResult(CloudKitError.IO_FILE_APPLY_SPACE_DATA_NULL);
            } else if (((CloudSpaceApplyRspData) t).spaceApply == null) {
                CloudIOLogger.e(TAG, "isFilesExist rsp.data.spaceApply == null");
                return new CloudApplySpaceResult(CloudKitError.IO_FILE_APPLY_SPACE_SPACEAPPLY_NULL);
            } else {
                if (((CloudSpaceApplyRspData) t).userRoute != null) {
                    lj3.d(str, cloudDataType, ((CloudSpaceApplyRspData) t).userRoute, "applySpace");
                }
                T t2 = execute.data;
                if (((CloudSpaceApplyRspData) t2).sliceRule != null) {
                    CloudSliceRuleController.saveSliceRule(((CloudSpaceApplyRspData) t2).sliceRule);
                }
                CloudKitError cloudKitError = CloudKitError.NO_ERROR;
                T t3 = execute.data;
                return new CloudApplySpaceResult(cloudKitError, ((CloudSpaceApplyRspData) t3).spaceApply, ((CloudSpaceApplyRspData) t3).applySucFiles);
            }
        } else {
            CloudKitError createByFormat = CloudKitError.createByFormat(CloudKitError.IO_FILE_APPLY_SPACE_RSP_ERROR, String.valueOf(i), execute.errmsg);
            CloudKitError.setServerRspInfo(createByFormat, execute);
            CloudIOLogger.e(TAG, "applySpace rsp error " + createByFormat.getErrorMsg());
            return new CloudApplySpaceResult(createByFormat);
        }
    }

    public static boolean releaseSpace(CloudIOFile cloudIOFile, CloudDataType cloudDataType) {
        if (cloudIOFile.getIgnoreSpaceLogic() == 1 || cloudIOFile.getType() != CloudIOType.UPLOAD.getType() || TextUtils.isEmpty(cloudIOFile.getSpaceId())) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(cloudIOFile.getSpaceId());
        boolean releaseSpace = releaseSpace(cloudIOFile.getModule(), cloudDataType, arrayList);
        if (releaseSpace) {
            int c = CloudDataBase.k(cloudDataType).f().b().g().c(arrayList);
            CloudIOLogger.i(TAG, "releaseSpace2 clearUploadSpaceIdResult:" + c + " spaceIds:" + arrayList + "," + CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile));
        } else {
            CloudIOLogger.i(TAG, "releaseSpace2 fail spaceIds:" + arrayList + "," + CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile));
        }
        return releaseSpace;
    }

    public static boolean releaseSpace(String str, CloudDataType cloudDataType, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        return releaseSpace(str, cloudDataType, arrayList);
    }

    public static boolean releaseSpace(String str, CloudDataType cloudDataType, List<String> list) {
        if (list == null || list.isEmpty()) {
            CloudIOLogger.i(TAG, "releaseSpace no need, spaceIds is empty , " + list);
            return false;
        }
        CancelSpaceRequest cancelSpaceRequest = new CancelSpaceRequest();
        cancelSpaceRequest.setApplyIds(list);
        CloudBaseResponse execute = CloudHttpProxy.execute(((CloudHostService) xf3.a(CloudHostService.class)).cancelSpace(str, cloudDataType.getType(), cancelSpaceRequest));
        if (execute.code == 200) {
            return true;
        }
        StringBuilder sb = new StringBuilder("releaseSpace fail spaceIds:");
        sb.append(list);
        sb.append(" code:");
        sb.append(execute.code);
        sb.append(" errmsg:");
        pd3.a(sb, execute.errmsg, TAG);
        return false;
    }
}
