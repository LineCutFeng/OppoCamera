package com.heytap.cloudkit.libsync.netrequest;

import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudExcludeInterceptors;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudForceAllow;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudIOConverter;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudNeedEncrypt;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudRandomHost;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudRetry;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudSwitchInterceptor;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudCode402Interceptor;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudCode429Interceptor;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudRefreshIORouteInterceptor;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudTokenExpireRetryInterceptor;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.a;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.b;
import com.heytap.cloudkit.libsync.bean.CloudApplySpaceRequest;
import com.heytap.cloudkit.libsync.bean.CloudQueryMetaDataRequest;
import com.heytap.cloudkit.libsync.cloudswitch.bean.GetSyncSwitchOpenDeviceResponse;
import com.heytap.cloudkit.libsync.cloudswitch.bean.SwitchNameRequest;
import com.heytap.cloudkit.libsync.io.transfer.download.GetFileInfoRspData;
import com.heytap.cloudkit.libsync.io.transfer.upload.CloudSliceFileUploadData;
import com.heytap.cloudkit.libsync.io.transfer.upload.CloudSmallFileUploadData;
import com.heytap.cloudkit.libsync.io.transfer.upload.PrepareUploadRequest;
import com.heytap.cloudkit.libsync.io.transfer.upload.PrepareUploadRspData;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CancelSpaceRequest;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudCompleteUploadRequest;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudCompleteUploadRsp;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudFileExistRequest;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudFileExistRspData;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudInitUploadRsp;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudSpaceApplyRspData;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudBackupRequest;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudBackupResponseData;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudGetMetaCountRequest;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudGetMetaDataRequest;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudGetMetaDataRspData;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryResponseData;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudReportEndRspData;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudReportSyncEndRequest;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudReportSysVersionRequest;
import com.oplus.aiunit.vision.b92;
import com.oplus.aiunit.vision.be3;
import com.oplus.aiunit.vision.ce3;
import com.oplus.aiunit.vision.d8n;
import com.oplus.aiunit.vision.ee8;
import com.oplus.aiunit.vision.eue;
import com.oplus.aiunit.vision.ie3;
import com.oplus.aiunit.vision.jf3;
import com.oplus.aiunit.vision.ke3;
import com.oplus.aiunit.vision.kj3;
import com.oplus.aiunit.vision.le3;
import com.oplus.aiunit.vision.p9i;
import com.oplus.aiunit.vision.qu9;
import com.oplus.aiunit.vision.toe;
import com.oplus.aiunit.vision.vf3;
import com.oplus.aiunit.vision.wdl;
import com.oplus.aiunit.vision.xv2;
import java.util.Map;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* loaded from: classes6.dex */
public interface CloudHostService {
    @CloudNeedEncrypt(version = "v1")
    @CloudSwitchInterceptor
    @CloudRetry(maxRetryCount = 3, retryTypes = {"2", "1"})
    @toe("/oos/{container}/v1/{dataType}/applyPackSpace")
    xv2<CloudBaseResponse<CloudSpaceApplyRspData>> applySpace(@eue("container") String str, @eue("dataType") String str2, @b92 CloudApplySpaceRequest cloudApplySpaceRequest);

    @CloudNeedEncrypt(version = "v1")
    @CloudSwitchInterceptor
    @CloudRetry(maxRetryCount = 3, retryTypes = {"2"})
    @toe("/oos/{container}/v1/{dataType}/cancelApplySpace")
    xv2<CloudBaseResponse<Object>> cancelSpace(@eue("container") String str, @eue("dataType") String str2, @b92 CancelSpaceRequest cancelSpaceRequest);

    @CloudRetry(maxRetryCount = 3, retryTypes = {"1", "2"})
    @CloudSwitchInterceptor
    @toe
    xv2<CloudBaseResponse<CloudCompleteUploadRsp>> completeLargerUpload(@d8n String str, @qu9 Map<String, String> map, @b92 CloudCompleteUploadRequest cloudCompleteUploadRequest);

    @CloudNeedEncrypt(version = "v1")
    @CloudSwitchInterceptor
    @toe("/ods/{container}/v1/{dataType}/records/fetch")
    xv2<CloudBaseResponse<CloudRecoveryResponseData>> downloadBatchMetaData(@eue("container") String str, @eue("dataType") String str2, @b92 Object obj);

    @CloudSwitchInterceptor
    @wdl
    @ee8
    @CloudRetry(maxRetryCount = 3, retryTypes = {"1", "2"})
    xv2<ResponseBody> downloadFile(@d8n String str, @qu9 Map<String, String> map, @p9i("x-kit-process") String str2);

    @CloudExcludeInterceptors(interceptors = {b.class, vf3.class, kj3.class, ce3.class, be3.class, CloudCode402Interceptor.class, ke3.class, le3.class, CloudTokenExpireRetryInterceptor.class, ie3.class, jf3.class, a.class, CloudCode429Interceptor.class, CloudRefreshIORouteInterceptor.class})
    @wdl
    @ee8
    @CloudRetry(maxRetryCount = 3, retryTypes = {"1"})
    xv2<ResponseBody> downloadFileForUrl(@d8n String str, @qu9 Map<String, String> map);

    @CloudRandomHost
    @CloudSwitchInterceptor
    @wdl
    @ee8("/oos/{container}/v1/{dataType}/get/{ocloudId}")
    @CloudRetry(maxRetryCount = 3, retryTypes = {"1", "2"})
    xv2<ResponseBody> downloadThumbFile(@eue("container") String str, @eue("dataType") String str2, @eue("ocloudId") String str3, @qu9 Map<String, String> map, @p9i("x-kit-process") String str4);

    @CloudRandomHost
    @CloudSwitchInterceptor
    @ee8("/oos/{container}/v1/{dataType}/stat/{ocloudId}")
    @CloudRetry(maxRetryCount = 3, retryTypes = {"1", "2"})
    xv2<CloudBaseResponse<GetFileInfoRspData>> getFileInfo(@eue("container") String str, @eue("dataType") String str2, @eue("ocloudId") String str3, @qu9 Map<String, String> map);

    @CloudNeedEncrypt(version = "v1")
    @CloudSwitchInterceptor
    @toe("/ods/{container}/v1/{dataType}/records/query")
    xv2<CloudBaseResponse<CloudGetMetaDataRspData>> getMetaDataList(@eue("container") String str, @eue("dataType") String str2, @b92 CloudQueryMetaDataRequest cloudQueryMetaDataRequest);

    @CloudNeedEncrypt(version = "v1")
    @CloudSwitchInterceptor
    @toe("/ods/{container}/v1/{dataType}/records/lookup")
    xv2<CloudBaseResponse<CloudGetMetaDataRspData>> getMetaDataList(@eue("container") String str, @eue("dataType") String str2, @b92 CloudGetMetaDataRequest cloudGetMetaDataRequest);

    @CloudNeedEncrypt(version = "v1")
    @toe("/covid/{container}/v1/{dataType}/resource/fetch")
    xv2<CloudBaseResponse<String>> getOperationData(@eue("container") String str, @eue("dataType") String str2, @b92 String str3);

    @CloudNeedEncrypt(version = "v1")
    @toe("/ods/{container}/v1/{dataType}/records/count")
    xv2<CloudBaseResponse<Long>> getServerMetaCount(@eue("container") String str, @eue("dataType") String str2, @b92 CloudGetMetaCountRequest cloudGetMetaCountRequest);

    @CloudForceAllow(true)
    @toe("/switch/ocloud_switch/v1/private/getSyncSwitchOpenDeviceList")
    xv2<CloudBaseResponse<GetSyncSwitchOpenDeviceResponse>> getSyncSwitchOpenDeviceList(@b92 SwitchNameRequest switchNameRequest);

    @CloudRandomHost
    @CloudIOConverter
    @CloudSwitchInterceptor
    @CloudRetry(maxRetryCount = 3, retryTypes = {"1", "2"})
    @toe("/oos/{container}/v2/{dataType}/initupload")
    xv2<CloudBaseResponse<CloudInitUploadRsp>> initLargerUpload(@eue("container") String str, @eue("dataType") String str2, @qu9 Map<String, String> map);

    @CloudNeedEncrypt(version = "v1")
    @CloudSwitchInterceptor
    @CloudRetry(maxRetryCount = 3, retryTypes = {"2", "1"})
    @toe("/oos/{container}/v1/{dataType}/isFilesInCloud")
    xv2<CloudBaseResponse<CloudFileExistRspData>> isFilesInCloud(@eue("container") String str, @eue("dataType") String str2, @b92 CloudFileExistRequest cloudFileExistRequest);

    @CloudNeedEncrypt(version = "v1")
    @toe("/ods/{container}/v1/{dataType}/offline/report")
    xv2<CloudBaseResponse<Object>> offlineReport(@eue("container") String str, @eue("dataType") String str2, @b92 String str3);

    @CloudNeedEncrypt(version = "v1")
    @CloudSwitchInterceptor
    @CloudRetry(maxRetryCount = 3, retryTypes = {"1", "2"})
    @toe("/oos/{container}/v1/{dataType}/prepareUpload")
    xv2<CloudBaseResponse<PrepareUploadRspData>> prepareUpload(@qu9 Map<String, String> map, @eue("container") String str, @eue("dataType") String str2, @b92 PrepareUploadRequest prepareUploadRequest);

    @CloudNeedEncrypt(version = "v1")
    @toe("/ods/{container}/v1/{dataType}/records/reportVersion")
    xv2<CloudBaseResponse<String>> reportMetaDataSysVersion(@eue("container") String str, @eue("dataType") String str2, @b92 CloudReportSysVersionRequest cloudReportSysVersionRequest);

    @CloudNeedEncrypt(version = "v1")
    @toe("/ods/{container}/v1/{dataType}/records/reportEnd")
    xv2<CloudBaseResponse<CloudReportEndRspData>> reportSyncEnd(@eue("container") String str, @eue("dataType") String str2, @b92 CloudReportSyncEndRequest cloudReportSyncEndRequest);

    @CloudNeedEncrypt(version = "v1")
    @toe("/basic/unicorn/logout/v1/quit")
    xv2<CloudBaseResponse<String>> requestLogout();

    @CloudNeedEncrypt(version = "v1")
    @CloudSwitchInterceptor
    @toe("/ods/{container}/v1/{dataType}/records/operator")
    xv2<CloudBaseResponse<CloudBackupResponseData>> uploadBatchMetaData(@eue("container") String str, @eue("dataType") String str2, @b92 CloudBackupRequest cloudBackupRequest);

    @CloudIOConverter
    @CloudSwitchInterceptor
    @CloudRetry(maxRetryCount = 3, retryTypes = {"1", "2"})
    @toe
    xv2<CloudBaseResponse<CloudSliceFileUploadData>> uploadSliceFile(@d8n String str, @qu9 Map<String, String> map, @b92 RequestBody requestBody);

    @CloudRandomHost
    @CloudIOConverter
    @CloudSwitchInterceptor
    @CloudRetry(maxRetryCount = 3, retryTypes = {"1", "2"})
    @toe("/oos/{container}/v2/{dataType}/upload")
    xv2<CloudBaseResponse<CloudSmallFileUploadData>> uploadSmallFile(@eue("container") String str, @eue("dataType") String str2, @qu9 Map<String, String> map, @b92 RequestBody requestBody);
}
