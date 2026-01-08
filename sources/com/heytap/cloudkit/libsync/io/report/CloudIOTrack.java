package com.heytap.cloudkit.libsync.io.report;

import android.text.TextUtils;
import com.heytap.cloudkit.libcommon.bean.io.CloudIOType;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libcommon.track.CloudTrackType;
import com.heytap.cloudkit.libsync.io.CloudIOFileListener;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.kv3;
import com.oplus.aiunit.vision.pv3;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class CloudIOTrack {
    private static final String EVENT_TYPE = "development";
    private static final String KEY_BIZERRTYPE = "bizErrType";
    private static final String KEY_CHECK_PAYLOAD = "check_payload";
    private static final String KEY_CLOUDIOFILE_LISTENER = "cloudIOFileListener";
    private static final String KEY_CLOUD_ID = "cloud_id";
    private static final String KEY_CONTAINER = "container";
    private static final String KEY_COUNT = "count";
    private static final String KEY_DATA_TYPE = "data_type";
    private static final String KEY_ERROR_CODE = "error_code";
    private static final String KEY_ERROR_MSG = "error_msg";
    private static final String KEY_ERRTYPE = "errType";
    private static final String KEY_EVENT = "event";
    private static final String KEY_FILE_PATH = "file_path";
    private static final String KEY_FILE_SIZE = "file_size";
    private static final String KEY_FILE_URI = "file_uri";
    private static final String KEY_IO_URL = "io_url";
    private static final String KEY_MD5 = "md5";
    private static final String KEY_MODULE = "module";
    private static final String KEY_OPCODE = "opCode";
    private static final String KEY_RECORD_ID = "record_id";
    private static final String KEY_REQUEST_ID = "requestId";
    private static final String KEY_SERVER_ERROR_CODE = "server_error_code";
    private static final String KEY_SHARE_INFO = "is_share";
    private static final String KEY_SUB_ERROR_CODE = "sub_error_code";
    private static final String KEY_THUMB_INFO = "is_thumb";
    private static final String KEY_TYPE = "type";
    private static final String KEY_ZONE = "zone";
    private static final String SUB_DOWNLOAD_TYPE = "sub_download_type";

    /* loaded from: classes6.dex */
    public enum CloudSpaceResultType {
        NO_SPACE(0),
        SUCCESS(1),
        NETWORK_ERROR(2),
        FAIL(-1);
        
        public final int type;

        CloudSpaceResultType(int i) {
            this.type = i;
        }
    }

    private static void addReportCloudIO(kv3.a aVar, CloudIOFile cloudIOFile, CloudDataType cloudDataType) {
        if (!TextUtils.isEmpty(cloudIOFile.getRecordId())) {
            aVar.a(cloudIOFile.getRecordId(), KEY_RECORD_ID);
        }
        aVar.a(cloudDataType.getType(), KEY_DATA_TYPE);
        aVar.a(Integer.valueOf(cloudIOFile.getType()), "type");
        aVar.a(cloudIOFile.getModule(), KEY_MODULE);
        if (!TextUtils.isEmpty(cloudIOFile.getFileUri())) {
            aVar.a(cloudIOFile.getFileUri(), KEY_FILE_URI);
        }
        if (!TextUtils.isEmpty(cloudIOFile.getFilePath())) {
            aVar.a(cloudIOFile.getFilePath(), "file_path");
        }
        if (!TextUtils.isEmpty(cloudIOFile.getMd5())) {
            aVar.a(cloudIOFile.getMd5(), KEY_MD5);
        }
        if (!TextUtils.isEmpty(cloudIOFile.getCloudId())) {
            aVar.a(cloudIOFile.getCloudId(), KEY_CLOUD_ID);
        }
        if (!TextUtils.isEmpty(cloudIOFile.getCheckPayload())) {
            aVar.a(cloudIOFile.getCheckPayload(), KEY_CHECK_PAYLOAD);
        }
        if (!TextUtils.isEmpty(cloudIOFile.getCloudId())) {
            aVar.a(1, KEY_SHARE_INFO);
        } else {
            aVar.a(0, KEY_SHARE_INFO);
        }
        if (!TextUtils.isEmpty(cloudIOFile.getCloudThumbInfo())) {
            aVar.a(1, KEY_THUMB_INFO);
        } else {
            aVar.a(0, KEY_THUMB_INFO);
        }
        if (cloudIOFile.getFileSize() > 0) {
            aVar.a(Long.valueOf(cloudIOFile.getFileSize()), KEY_FILE_SIZE);
        }
        if (cloudIOFile.getType() == CloudIOType.DOWNLOAD.getType()) {
            aVar.a(Integer.valueOf(cloudIOFile.getSubDownloadType()), SUB_DOWNLOAD_TYPE);
            if (!TextUtils.isEmpty(cloudIOFile.getIoUrl())) {
                aVar.a(cloudIOFile.getIoUrl(), KEY_IO_URL);
            }
        }
    }

    public static void cloudSpaceResult(CloudIOFile cloudIOFile, CloudSpaceResultType cloudSpaceResultType, int i, String str) {
        kv3.a aVar = new kv3.a("cloud_space");
        String module = cloudIOFile.getModule();
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_MODULE, module);
        hashMap.put(KEY_SERVER_ERROR_CODE, Integer.valueOf(i));
        hashMap.put(KEY_ERROR_MSG, str);
        hashMap.put("status", Integer.valueOf(cloudSpaceResultType.type));
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void downloadFileInValidMd5(CloudIOFile cloudIOFile, String str, long j) {
        kv3.a aVar = new kv3.a(EVENT_TYPE, "download_file_illegal_md5");
        String module = cloudIOFile.getModule();
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_MODULE, module);
        hashMap.put("server_md5", cloudIOFile.getServerMd5());
        hashMap.put("client_md5", str);
        hashMap.put("client_file_size", Long.valueOf(j));
        hashMap.put("server_size", Long.valueOf(cloudIOFile.getFileSize()));
        hashMap.put("cloudId", cloudIOFile.getCloudId());
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void fileDownloadFileCountExceed(int i) {
        kv3.a aVar = new kv3.a("file_download_count_exceed");
        aVar.f6481a.put("count", Integer.valueOf(i));
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void fileExist(CloudIOFile cloudIOFile) {
        kv3.a aVar = new kv3.a("file_exist");
        String module = cloudIOFile.getModule();
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_MODULE, module);
        hashMap.put(KEY_FILE_SIZE, Long.valueOf(cloudIOFile.getFileSize()));
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void fileSliceRecordCountExceed(int i) {
        kv3.a aVar = new kv3.a("file_slice_record_count_exceed");
        aVar.f6481a.put("count", Integer.valueOf(i));
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void fileTaskCountExceed(int i) {
        kv3.a aVar = new kv3.a("file_task_count_exceed");
        aVar.f6481a.put("count", Integer.valueOf(i));
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void fileTimeExpire(CloudIOFile cloudIOFile) {
        kv3.a aVar = new kv3.a("file_time_expire");
        String module = cloudIOFile.getModule();
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_MODULE, module);
        hashMap.put("type", Integer.valueOf(cloudIOFile.getType()));
        hashMap.put(KEY_FILE_SIZE, Long.valueOf(cloudIOFile.getFileSize()));
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void fileTransferSpeed(CloudIOFile cloudIOFile, CloudDataType cloudDataType, int i, long j, long j2) {
        kv3.a aVar = new kv3.a("file_transfer_speed");
        String module = cloudIOFile.getModule();
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_MODULE, module);
        hashMap.put("type", Integer.valueOf(cloudIOFile.getType()));
        hashMap.put(KEY_DATA_TYPE, cloudDataType.getType());
        hashMap.put("net_type", Integer.valueOf(i));
        hashMap.put("cost", Long.valueOf(j));
        hashMap.put("transfer_size", Long.valueOf(j2));
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void serviceFinishTransferFile(String str, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudKitError cloudKitError, CloudIOFileListener cloudIOFileListener) {
        kv3.a aVar = new kv3.a("service_finish_transferfile");
        addReportCloudIO(aVar, cloudIOFile, cloudDataType);
        if (!TextUtils.isEmpty(str)) {
            aVar.a(str, "requestId");
        }
        if (cloudIOFileListener != null) {
            aVar.a(cloudIOFileListener.toString(), KEY_CLOUDIOFILE_LISTENER);
        }
        aVar.a(Integer.valueOf(cloudKitError.getInnerErrorCode()), "error_code");
        aVar.a(Integer.valueOf(cloudKitError.getBizSubErrorCode()), KEY_SUB_ERROR_CODE);
        aVar.a(Integer.valueOf(cloudKitError.getSubServerErrorCode()), KEY_SERVER_ERROR_CODE);
        aVar.a(cloudIOFile.getErrorMsg(), KEY_ERROR_MSG);
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void serviceStartTransferFile(String str, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOFileListener cloudIOFileListener) {
        kv3.a aVar = new kv3.a("service_start_transferfile");
        if (!TextUtils.isEmpty(str)) {
            aVar.a(str, "requestId");
        }
        if (cloudIOFileListener != null) {
            aVar.a(cloudIOFileListener.toString(), KEY_CLOUDIOFILE_LISTENER);
        }
        addReportCloudIO(aVar, cloudIOFile, cloudDataType);
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void stopReport(CloudIOFile cloudIOFile, int i, int i2) {
        int i3;
        int type = cloudIOFile.getType();
        kv3.a aVar = new kv3.a();
        aVar.e = CloudTrackType.LOG;
        HashMap hashMap = aVar.f6481a;
        hashMap.put("event", "ioStop");
        hashMap.put("container", cloudIOFile.getModule());
        hashMap.put(KEY_ZONE, cloudIOFile.getZone());
        if (type == CloudIOType.UPLOAD.getType()) {
            i3 = 5010;
        } else {
            i3 = 5020;
        }
        hashMap.put(KEY_OPCODE, Integer.valueOf(i3));
        hashMap.put(KEY_ERRTYPE, Integer.valueOf(i));
        hashMap.put(KEY_BIZERRTYPE, Integer.valueOf(i2));
        pv3.a.f8700a.a(new kv3(aVar));
    }
}
