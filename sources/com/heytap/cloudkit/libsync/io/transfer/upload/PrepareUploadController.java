package com.heytap.cloudkit.libsync.io.transfer.upload;

import android.text.TextUtils;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.net.CloudIOCommHeader;
import com.heytap.cloudkit.libsync.io.report.CloudIOTrack;
import com.heytap.cloudkit.libsync.io.slicerule.CloudSliceRuleController;
import com.heytap.cloudkit.libsync.netrequest.CloudHostService;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.bg3;
import com.oplus.aiunit.vision.lj3;
import com.oplus.aiunit.vision.xf3;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class PrepareUploadController {
    private static final int MB = 1048576;
    private static final String TAG = "PrepareUploadController";

    private PrepareUploadController() {
        throw new IllegalStateException("new PrepareUploadController");
    }

    public static PrepareUploadResult doProcess(CloudIOFile cloudIOFile, CloudDataType cloudDataType) {
        CloudKitError cloudKitError;
        String printLog = CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile);
        if (cloudIOFile.getIgnoreSpaceLogic() == 1) {
            if (TextUtils.isEmpty(cloudIOFile.getSpaceId())) {
                CloudIOLogger.i(TAG, String.format("run YES_IGNORE prepare failed spaceId is null %s", printLog));
                return new PrepareUploadResult(false, false, CloudKitError.UPLOAD_CLOUD_IGNORE_SPACE_ID_EMPTY);
            }
            CloudIOLogger.i(TAG, String.format("run YES_IGNORE no need prepare spaceId:%s, %s", cloudIOFile.getSpaceId(), printLog));
            return new PrepareUploadResult(true, false, CloudKitError.NO_ERROR);
        } else if (!TextUtils.isEmpty(cloudIOFile.getSpaceId())) {
            CloudIOLogger.i(TAG, "no need prepare spaceId:" + cloudIOFile.getSpaceId() + ", " + printLog);
            return new PrepareUploadResult(true, false, CloudKitError.NO_ERROR);
        } else {
            CloudIOLogger.i(TAG, "need prepare , spaceId is empty " + printLog);
            CloudBaseResponse<PrepareUploadRspData> prepare = prepare(cloudIOFile, cloudDataType);
            int i = prepare.code;
            if (i != 200) {
                CloudIOLogger.e(TAG, String.format("run prepare failed,  code:%s, error_msg:%s, %s", Integer.valueOf(i), prepare.errmsg, printLog));
                int i2 = prepare.code;
                if (i2 == 9530) {
                    CloudIOTrack.cloudSpaceResult(cloudIOFile, CloudIOTrack.CloudSpaceResultType.NO_SPACE, i2, prepare.errmsg);
                    cloudKitError = CloudKitError.createByTemplate(CloudKitError.UPLOAD_NO_CLOUD_SPACE);
                    PrepareUploadRspData prepareUploadRspData = prepare.data;
                    if (!(prepareUploadRspData == null || prepareUploadRspData.spaceApply == null)) {
                        CloudIOLogger.w(TAG, "freeSpace " + prepare.data.spaceApply.freeSpace);
                        cloudKitError.setFreeSpace(prepare.data.spaceApply.freeSpace);
                    }
                } else if (i2 == CloudHttpProxy.CloudProxyRspError.NETWORK_ERROR.getError()) {
                    CloudIOTrack.cloudSpaceResult(cloudIOFile, CloudIOTrack.CloudSpaceResultType.NETWORK_ERROR, prepare.code, prepare.errmsg);
                    cloudKitError = CloudKitError.createByFormat(CloudKitError.PREPARE_UPLOAD_NETWORK_ERROR, String.valueOf(prepare.code), prepare.errmsg);
                } else {
                    CloudIOTrack.cloudSpaceResult(cloudIOFile, CloudIOTrack.CloudSpaceResultType.FAIL, prepare.code, prepare.errmsg);
                    cloudKitError = CloudKitError.createByFormat(CloudKitError.PREPARE_UPLOAD_FAIL, String.valueOf(prepare.code), prepare.errmsg);
                }
                CloudKitError.setServerRspInfo(cloudKitError, prepare);
                return new PrepareUploadResult(false, false, cloudKitError);
            }
            CloudDataBase k = CloudDataBase.k(cloudDataType);
            PrepareUploadRspData prepareUploadRspData2 = prepare.data;
            if (prepareUploadRspData2.existingFile == null || TextUtils.isEmpty(prepareUploadRspData2.existingFile.ocloudId)) {
                PrepareUploadRspData prepareUploadRspData3 = prepare.data;
                if (prepareUploadRspData3.spaceApply == null || TextUtils.isEmpty(prepareUploadRspData3.spaceApply.applyId)) {
                    CloudIOLogger.e(TAG, String.format("run prepare failed, rsp spaceId is empty, %s", printLog));
                    CloudIOTrack.cloudSpaceResult(cloudIOFile, CloudIOTrack.CloudSpaceResultType.FAIL, -100, "run prepare failed, rsp spaceId is empty");
                    return new PrepareUploadResult(false, false, CloudKitError.RSP_SPACE_ID_EMPTY);
                }
                CloudIOTrack.cloudSpaceResult(cloudIOFile, CloudIOTrack.CloudSpaceResultType.SUCCESS, 0, "success");
                cloudIOFile.setSpaceId(prepare.data.spaceApply.applyId);
                bg3 f = k.f();
                String str = prepare.data.spaceApply.applyId;
                CloudIOLogger.i(TAG, String.format("run prepare success , applyId:%s, db.result:%s, %s", cloudIOFile.getSpaceId(), Integer.valueOf(f.b().g().s(cloudIOFile.getType(), str, cloudIOFile.getModule(), cloudIOFile.getZone(), cloudIOFile.getFileUri(), cloudIOFile.getMd5(), cloudIOFile.getShareInfo())), printLog));
                return new PrepareUploadResult(true, false, CloudKitError.NO_ERROR);
            }
            cloudIOFile.setCloudId(prepare.data.existingFile.ocloudId);
            if (TextUtils.isEmpty(prepare.data.existingFile.checkPayload)) {
                CloudIOLogger.e(TAG, "run prepare exist checkPayload is empty " + printLog);
            }
            CloudIOTrack.fileExist(cloudIOFile);
            String str2 = prepare.data.existingFile.checkPayload;
            cloudIOFile.setCheckPayload(str2);
            PrepareUploadRspData prepareUploadRspData4 = prepare.data;
            if (prepareUploadRspData4.spaceApply != null && !TextUtils.isEmpty(prepareUploadRspData4.spaceApply.applyId)) {
                cloudIOFile.setSpaceId(prepare.data.spaceApply.applyId);
            }
            CloudIOLogger.i(TAG, String.format("run prepare upload success exist in server db.result:%s,checkPayload:%s, %s", Integer.valueOf(k.f().d(cloudIOFile.getCloudId(), cloudIOFile.getCheckPayload(), cloudIOFile)), str2, printLog));
            return new PrepareUploadResult(true, true, CloudKitError.NO_ERROR);
        }
    }

    private static int getSizeByM(long j) {
        return (int) ((j / 1048576) + 1);
    }

    private static CloudBaseResponse<PrepareUploadRspData> prepare(CloudIOFile cloudIOFile, CloudDataType cloudDataType) {
        boolean z;
        int sizeByM = getSizeByM(cloudIOFile.getFileSize());
        String valueOf = String.valueOf(cloudIOFile.getFileSize());
        if (2 == cloudIOFile.getIgnoreSpaceLogic()) {
            z = true;
        } else {
            z = false;
        }
        PrepareUploadRequest prepareUploadRequest = new PrepareUploadRequest(sizeByM, cloudIOFile.getSpaceId(), cloudIOFile.getMd5(), cloudIOFile.getShareInfo(), valueOf, cloudIOFile.getCloudId(), z);
        String printLog = CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile);
        String module = cloudIOFile.getModule();
        String serverExtra = cloudIOFile.getServerExtra();
        HashMap hashMap = new HashMap();
        hashMap.put(CloudIOCommHeader.KEY_TRANSPARENT, serverExtra);
        CloudBaseResponse<PrepareUploadRspData> execute = CloudHttpProxy.execute(((CloudHostService) xf3.a(CloudHostService.class)).prepareUpload(hashMap, module, cloudDataType.getType(), prepareUploadRequest));
        if (execute.code == 200) {
            PrepareUploadRspData prepareUploadRspData = execute.data;
            if (prepareUploadRspData.userRoute != null) {
                lj3.d(module, cloudDataType, prepareUploadRspData.userRoute, "prepare");
            } else {
                CloudIOLogger.e(TAG, "prepare get userRoute null " + printLog);
            }
            PrepareUploadRspData prepareUploadRspData2 = execute.data;
            if (prepareUploadRspData2.sliceRule != null) {
                CloudSliceRuleController.saveSliceRule(prepareUploadRspData2.sliceRule);
            } else {
                CloudIOLogger.e(TAG, "prepare get sliceRule null " + printLog);
            }
        }
        return execute;
    }
}
