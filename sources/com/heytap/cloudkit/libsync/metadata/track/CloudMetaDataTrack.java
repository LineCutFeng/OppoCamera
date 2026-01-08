package com.heytap.cloudkit.libsync.metadata.track;

import com.google.gson.Gson;
import com.heytap.cloudkit.libcommon.track.CloudTrackType;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudBackupResponseError;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudBackupResponseRecord;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord;
import com.oplus.aiunit.vision.kv3;
import com.oplus.aiunit.vision.pv3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes6.dex */
public class CloudMetaDataTrack {
    private static final int BATCH_METADATA_COUNT = 500;
    private static final String BIND_SERVICE_FAILED = "bind_service_failed";
    private static final String BIND_SERVICE_FAILED_WITHOUT_MODULE = "bind_service_failed_without_module";
    private static final String CLEAR_SYS_VERSION = "clear_sys_version";
    private static final String CLEAR_SYS_VERSION_IMPL = "clear_sys_version_impl";
    private static final String CLEAR_SYS_VERSION_STUB_SERVICE = "clear_sys_version_stub_service";
    private static final String COMPLETE_RECOVERY = "complete_recovery";
    private static final String COMPLETE_RECOVERY_IMPL = "complete_recovery_impl";
    private static final String COMPLETE_RECOVERY_STUB_SERVICE = "complete_recovery_stub_service";
    private static final String ERROR_BACKUP = "error_backup";
    private static final String ERROR_BACKUP_CALLBACK_SERVICE = "error_backup_callback_service";
    private static final String ERROR_BACKUP_IMPL = "error_backup_impl";
    private static final String ERROR_RECOVERY = "error_recovery";
    private static final String ERROR_RECOVERY_CALLBACK_SERVICE = "error_recovery_callback_service";
    private static final String ERROR_RECOVERY_IMPL = "error_recovery_impl";
    private static final String EVENT_TYPE = "development";
    private static final String KEY_BACKUP_REQUEST_METADATA_COUNT = "backup_request_metadata_count";
    private static final String KEY_BACKUP_REQUEST_SOURCE = "backup_request_source";
    private static final String KEY_BACKUP_RESPONSE_ERROR_COUNT = "backup_response_error_count";
    private static final String KEY_BACKUP_RESPONSE_SUCCESS_COUNT = "backup_response_success_count";
    private static final String KEY_BACKUP_SINGLE_SERVER_ERROR_CODE = "backup_single_server_error_code";
    private static final String KEY_BATCH_ID = "batch_id";
    private static final String KEY_BIZ_ERR_TYPE = "bizErrType";
    private static final String KEY_CLOUD_DATA_TYPE = "cloud_data_type";
    private static final String KEY_CONTAINER = "container";
    private static final String KEY_ERR_TYPE = "errType";
    private static final String KEY_EVENT = "event";
    private static final String KEY_FILE_URI = "file_uri";
    private static final String KEY_HAS_MORE_DATA = "has_more_data";
    private static final String KEY_INNER_ERROR_CODE = "inner_error_code";
    private static final String KEY_INNER_ERROR_MSG = "inner_error_msg";
    private static final String KEY_IS_SUCCESS = "is_success";
    private static final String KEY_METHOD_NAME = "method_name";
    private static final String KEY_MODULE = "module";
    private static final String KEY_OPCODE = "opCode";
    private static final String KEY_OPERATOR_TYPE = "operator_type";
    private static final String KEY_RECOVERY_REQUEST_SOURCE = "recovery_request_source";
    private static final String KEY_RECOVERY_RESPONSE_METADATA_COUNT = "recovery_response_metadata_count";
    private static final String KEY_REMAIN_COUNT = "remain_count";
    private static final String KEY_SYS_DATA_TYPE = "sys_data_type";
    private static final String KEY_SYS_RECORD_ID = "sys_record_id";
    private static final String KEY_SYS_STATUS = "sys_status";
    private static final String KEY_SYS_VERSION = "sys_version";
    private static final String KEY_TOTAL_COUNT = "total_count";
    private static final String KEY_ZONE = "zone";
    private static final String METADATA_STOP_EVENT = "metaStop";
    private static final int OP_CODE_STOP_BACKUP = 5110;
    private static final int OP_CODE_STOP_RECOVERY = 5120;
    private static final String START_BACKUP = "start_backup";
    private static final String START_BACKUP_BATCH = "start_backup_batch";
    private static final String START_BACKUP_CALLBACK_SERVICE = "start_backup_callback_service";
    private static final String START_BACKUP_ERROR_DATA = "start_backup_error_data";
    private static final String START_BACKUP_ERROR_DATA_BATCH = "start_backup_error_data_batch";
    private static final String START_BACKUP_IMPL = "start_backup_impl";
    private static final String START_BACKUP_STUB_SERVICE = "start_backup_stub_service";
    private static final String START_BACKUP_SUCCESS_DATA = "start_backup_success_data";
    private static final String START_BACKUP_SUCCESS_DATA_BATCH = "start_backup_success_data_batch";
    private static final String START_RECOVERY = "start_recovery";
    private static final String START_RECOVERY_CALLBACK_SERVICE = "start_recovery_callback_service";
    private static final String START_RECOVERY_IMPL = "start_recovery_impl";
    private static final String START_RECOVERY_RESPONSE_DATA = "start_recovery_response_data";
    private static final String START_RECOVERY_RESPONSE_DATA_BATCH = "start_recovery_response_data_batch";
    private static final String START_RECOVERY_STUB_SERVICE = "start_recovery_stub_service";

    /* loaded from: classes6.dex */
    public interface Callback<V> {
        void call(List<V> list, int i);
    }

    private CloudMetaDataTrack() {
    }

    private static <T> void batchCall(List<T> list, Callback<T> callback) {
        if (!(list == null || list.isEmpty() || callback == null)) {
            if (list.size() <= 500) {
                callback.call(list, -1);
                return;
            }
            int i = 500;
            int i2 = 0;
            for (int i3 = 0; i3 < i && i <= list.size(); i3 = i) {
                callback.call(list.subList(i3, i), i2);
                i2++;
                i = Math.min(i + 500, list.size());
            }
        }
    }

    public static void clearSysVersion(String str, String str2) {
        kv3.a aVar = new kv3.a(CLEAR_SYS_VERSION);
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_METHOD_NAME, str);
        hashMap.put(KEY_CLOUD_DATA_TYPE, str2);
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void clearSysVersionImpl(String str, String str2) {
        kv3.a aVar = new kv3.a(CLEAR_SYS_VERSION_IMPL);
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_METHOD_NAME, str);
        hashMap.put(KEY_CLOUD_DATA_TYPE, str2);
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void clearSysVersionStubService(String str, String str2) {
        kv3.a aVar = new kv3.a(CLEAR_SYS_VERSION_STUB_SERVICE);
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_METHOD_NAME, str);
        hashMap.put(KEY_CLOUD_DATA_TYPE, str2);
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void completeRecoveryMetaData(String str, boolean z, String str2) {
        kv3.a aVar = new kv3.a(COMPLETE_RECOVERY);
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_METHOD_NAME, str);
        hashMap.put(KEY_IS_SUCCESS, Boolean.valueOf(z));
        hashMap.put(KEY_CLOUD_DATA_TYPE, str2);
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void completeRecoveryMetaDataImpl(String str, boolean z, String str2, long j) {
        kv3.a aVar = new kv3.a(COMPLETE_RECOVERY_IMPL);
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_METHOD_NAME, str);
        hashMap.put(KEY_IS_SUCCESS, Boolean.valueOf(z));
        hashMap.put(KEY_CLOUD_DATA_TYPE, str2);
        hashMap.put(KEY_SYS_VERSION, Long.valueOf(j));
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void completeRecoveryMetaDataStubService(String str, boolean z, String str2) {
        kv3.a aVar = new kv3.a(COMPLETE_RECOVERY_STUB_SERVICE);
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_METHOD_NAME, str);
        hashMap.put(KEY_IS_SUCCESS, Boolean.valueOf(z));
        hashMap.put(KEY_CLOUD_DATA_TYPE, str2);
        pv3.a.f8700a.a(new kv3(aVar));
    }

    /* access modifiers changed from: private */
    public static void doStartBackupMetaData(String str, String str2, String str3, String str4, List<CloudMetaDataRecord> list, String str5, int i) {
        if (!(list == null || list.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (CloudMetaDataRecord cloudMetaDataRecord : list) {
                arrayList.add(cloudMetaDataRecord.getSysRecordId());
                arrayList2.add(Integer.valueOf(cloudMetaDataRecord.getSysDataType()));
                arrayList3.add(Long.valueOf(cloudMetaDataRecord.getSysVersion()));
                arrayList4.add(cloudMetaDataRecord.getOperatorType());
            }
            Gson gson = new Gson();
            kv3.a aVar = new kv3.a(START_BACKUP_BATCH);
            HashMap hashMap = aVar.f6481a;
            hashMap.put(KEY_MODULE, str);
            hashMap.put(KEY_METHOD_NAME, str2);
            hashMap.put(KEY_BACKUP_REQUEST_SOURCE, str3);
            hashMap.put(KEY_CLOUD_DATA_TYPE, str4);
            hashMap.put(KEY_FILE_URI, str5);
            hashMap.put(KEY_BACKUP_REQUEST_METADATA_COUNT, Integer.valueOf(list.size()));
            hashMap.put(KEY_BATCH_ID, Integer.valueOf(i));
            hashMap.put(KEY_SYS_RECORD_ID, gson.toJson(arrayList));
            hashMap.put(KEY_SYS_DATA_TYPE, gson.toJson(arrayList2));
            hashMap.put(KEY_SYS_VERSION, gson.toJson(arrayList3));
            hashMap.put(KEY_OPERATOR_TYPE, gson.toJson(arrayList4));
            pv3.a.f8700a.a(new kv3(aVar));
        }
    }

    /* access modifiers changed from: private */
    public static void doStartBackupMetaDataErrorData(String str, List<CloudBackupResponseError> list, String str2, String str3, int i) {
        if (!(list == null || list.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (CloudBackupResponseError cloudBackupResponseError : list) {
                arrayList.add(cloudBackupResponseError.getSysRecordId());
                arrayList2.add(Integer.valueOf(cloudBackupResponseError.getCloudKitError().getSubServerErrorCode()));
            }
            Gson gson = new Gson();
            kv3.a aVar = new kv3.a(START_BACKUP_ERROR_DATA_BATCH);
            HashMap hashMap = aVar.f6481a;
            hashMap.put(KEY_METHOD_NAME, str);
            hashMap.put(KEY_FILE_URI, str2);
            hashMap.put(KEY_CLOUD_DATA_TYPE, str3);
            hashMap.put(KEY_BACKUP_RESPONSE_ERROR_COUNT, Integer.valueOf(list.size()));
            hashMap.put(KEY_BATCH_ID, Integer.valueOf(i));
            hashMap.put(KEY_SYS_RECORD_ID, gson.toJson(arrayList));
            hashMap.put(KEY_BACKUP_SINGLE_SERVER_ERROR_CODE, gson.toJson(arrayList2));
            pv3.a.f8700a.a(new kv3(aVar));
        }
    }

    /* access modifiers changed from: private */
    public static void doStartBackupMetaDataSuccessData(String str, List<CloudBackupResponseRecord> list, String str2, String str3, int i) {
        if (!(list == null || list.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (CloudBackupResponseRecord cloudBackupResponseRecord : list) {
                arrayList.add(cloudBackupResponseRecord.getSysRecordId());
                arrayList2.add(Long.valueOf(cloudBackupResponseRecord.getSysVersion()));
                arrayList3.add(cloudBackupResponseRecord.getOperatorType());
            }
            Gson gson = new Gson();
            kv3.a aVar = new kv3.a(START_BACKUP_SUCCESS_DATA_BATCH);
            HashMap hashMap = aVar.f6481a;
            hashMap.put(KEY_METHOD_NAME, str);
            hashMap.put(KEY_FILE_URI, str2);
            hashMap.put(KEY_CLOUD_DATA_TYPE, str3);
            hashMap.put(KEY_BACKUP_RESPONSE_SUCCESS_COUNT, Integer.valueOf(list.size()));
            hashMap.put(KEY_BATCH_ID, Integer.valueOf(i));
            hashMap.put(KEY_SYS_RECORD_ID, gson.toJson(arrayList));
            hashMap.put(KEY_SYS_VERSION, gson.toJson(arrayList2));
            hashMap.put(KEY_OPERATOR_TYPE, gson.toJson(arrayList3));
            pv3.a.f8700a.a(new kv3(aVar));
        }
    }

    /* access modifiers changed from: private */
    public static void doStartRecoveryMetaDataResponseData(String str, String str2, List<CloudMetaDataRecord> list, String str3, int i) {
        if (!(list == null || list.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (CloudMetaDataRecord cloudMetaDataRecord : list) {
                arrayList.add(cloudMetaDataRecord.getSysRecordId());
                arrayList2.add(Integer.valueOf(cloudMetaDataRecord.getSysDataType()));
                arrayList3.add(Long.valueOf(cloudMetaDataRecord.getSysVersion()));
                arrayList4.add(Integer.valueOf(cloudMetaDataRecord.getSysStatus()));
            }
            Gson gson = new Gson();
            kv3.a aVar = new kv3.a(START_RECOVERY_RESPONSE_DATA_BATCH);
            HashMap hashMap = aVar.f6481a;
            hashMap.put(KEY_METHOD_NAME, str);
            hashMap.put(KEY_FILE_URI, str3);
            hashMap.put(KEY_CLOUD_DATA_TYPE, str2);
            hashMap.put(KEY_RECOVERY_RESPONSE_METADATA_COUNT, Integer.valueOf(list.size()));
            hashMap.put(KEY_BATCH_ID, Integer.valueOf(i));
            hashMap.put(KEY_SYS_RECORD_ID, gson.toJson(arrayList));
            hashMap.put(KEY_SYS_DATA_TYPE, gson.toJson(arrayList2));
            hashMap.put(KEY_SYS_VERSION, gson.toJson(arrayList3));
            hashMap.put(KEY_SYS_STATUS, gson.toJson(arrayList4));
            pv3.a.f8700a.a(new kv3(aVar));
        }
    }

    public static void onBackupCallbackServiceError(String str, int i, String str2) {
        kv3.a aVar = new kv3.a(ERROR_BACKUP_CALLBACK_SERVICE);
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_METHOD_NAME, str);
        hashMap.put(KEY_INNER_ERROR_CODE, Integer.valueOf(i));
        hashMap.put(KEY_INNER_ERROR_MSG, str2);
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void onBackupError(String str, String str2, int i, String str3) {
        kv3.a aVar = new kv3.a(ERROR_BACKUP);
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_MODULE, str);
        hashMap.put(KEY_METHOD_NAME, str2);
        hashMap.put(KEY_INNER_ERROR_CODE, Integer.valueOf(i));
        hashMap.put(KEY_INNER_ERROR_MSG, str3);
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void onBackupImplError(String str, String str2, int i, String str3) {
        kv3.a aVar = new kv3.a(ERROR_BACKUP_IMPL);
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_MODULE, str);
        hashMap.put(KEY_METHOD_NAME, str2);
        hashMap.put(KEY_INNER_ERROR_CODE, Integer.valueOf(i));
        hashMap.put(KEY_INNER_ERROR_MSG, str3);
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void onBindServiceFailed(String str, String str2) {
        kv3.a aVar = new kv3.a(BIND_SERVICE_FAILED);
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_MODULE, str);
        hashMap.put(KEY_METHOD_NAME, str2);
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void onRecoveryCallbackServiceError(String str, int i, String str2) {
        kv3.a aVar = new kv3.a(ERROR_RECOVERY_CALLBACK_SERVICE);
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_METHOD_NAME, str);
        hashMap.put(KEY_INNER_ERROR_CODE, Integer.valueOf(i));
        hashMap.put(KEY_INNER_ERROR_MSG, str2);
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void onRecoveryError(String str, String str2, int i, String str3) {
        kv3.a aVar = new kv3.a(ERROR_RECOVERY);
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_MODULE, str);
        hashMap.put(KEY_METHOD_NAME, str2);
        hashMap.put(KEY_INNER_ERROR_CODE, Integer.valueOf(i));
        hashMap.put(KEY_INNER_ERROR_MSG, str3);
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void onRecoveryImplError(String str, String str2, int i, String str3) {
        kv3.a aVar = new kv3.a(ERROR_RECOVERY_IMPL);
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_MODULE, str);
        hashMap.put(KEY_METHOD_NAME, str2);
        hashMap.put(KEY_INNER_ERROR_CODE, Integer.valueOf(i));
        hashMap.put(KEY_INNER_ERROR_MSG, str3);
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void startBackupMetaData(String str, String str2, String str3, String str4, List<CloudMetaDataRecord> list, String str5) {
        batchCall(list, new Callback(str, str2, str3, str4, str5) { // from class: com.heytap.cloudkit.libsync.metadata.track.d

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f1541a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;
            public final /* synthetic */ String e;

            {
                this.f1541a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
            }

            @Override // com.heytap.cloudkit.libsync.metadata.track.CloudMetaDataTrack.Callback
            public final void call(List list2, int i) {
                CloudMetaDataTrack.doStartBackupMetaData(this.f1541a, this.b, this.c, this.d, list2, this.e, i);
            }
        });
    }

    public static void startBackupMetaDataCallbackService(String str, String str2, String str3) {
        kv3.a aVar = new kv3.a(START_BACKUP_CALLBACK_SERVICE);
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_METHOD_NAME, str);
        hashMap.put(KEY_FILE_URI, str2);
        hashMap.put(KEY_CLOUD_DATA_TYPE, str3);
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void startBackupMetaDataErrorData(String str, List<CloudBackupResponseError> list, String str2, String str3) {
        batchCall(list, new Callback(str, str2, str3) { // from class: com.heytap.cloudkit.libsync.metadata.track.a

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f1538a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;

            {
                this.f1538a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.heytap.cloudkit.libsync.metadata.track.CloudMetaDataTrack.Callback
            public final void call(List list2, int i) {
                CloudMetaDataTrack.doStartBackupMetaDataErrorData(this.f1538a, list2, this.b, this.c, i);
            }
        });
    }

    public static void startBackupMetaDataImpl(String str, String str2, String str3, String str4, String str5) {
        kv3.a aVar = new kv3.a(START_BACKUP_IMPL);
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_MODULE, str);
        hashMap.put(KEY_METHOD_NAME, str2);
        hashMap.put(KEY_BACKUP_REQUEST_SOURCE, str3);
        hashMap.put(KEY_CLOUD_DATA_TYPE, str4);
        hashMap.put(KEY_FILE_URI, str5);
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void startBackupMetaDataStubService(String str, String str2, String str3, String str4, String str5) {
        kv3.a aVar = new kv3.a(START_BACKUP_STUB_SERVICE);
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_MODULE, str);
        hashMap.put(KEY_METHOD_NAME, str2);
        hashMap.put(KEY_BACKUP_REQUEST_SOURCE, str3);
        hashMap.put(KEY_CLOUD_DATA_TYPE, str4);
        hashMap.put(KEY_FILE_URI, str5);
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void startBackupMetaDataSuccessData(String str, List<CloudBackupResponseRecord> list, String str2, String str3) {
        batchCall(list, new Callback(str, str2, str3) { // from class: com.heytap.cloudkit.libsync.metadata.track.c

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f1540a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;

            {
                this.f1540a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.heytap.cloudkit.libsync.metadata.track.CloudMetaDataTrack.Callback
            public final void call(List list2, int i) {
                CloudMetaDataTrack.doStartBackupMetaDataSuccessData(this.f1540a, list2, this.b, this.c, i);
            }
        });
    }

    public static void startRecoveryMetaData(String str, String str2, String str3, String str4) {
        kv3.a aVar = new kv3.a(START_RECOVERY);
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_MODULE, str);
        hashMap.put(KEY_METHOD_NAME, str2);
        hashMap.put(KEY_RECOVERY_REQUEST_SOURCE, str3);
        hashMap.put(KEY_CLOUD_DATA_TYPE, str4);
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void startRecoveryMetaDataCallbackService(String str, String str2, String str3, boolean z, long j, long j2) {
        kv3.a aVar = new kv3.a(START_RECOVERY_CALLBACK_SERVICE);
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_METHOD_NAME, str);
        hashMap.put(KEY_FILE_URI, str2);
        hashMap.put(KEY_CLOUD_DATA_TYPE, str3);
        hashMap.put(KEY_HAS_MORE_DATA, Boolean.valueOf(z));
        hashMap.put(KEY_TOTAL_COUNT, Long.valueOf(j));
        hashMap.put(KEY_REMAIN_COUNT, Long.valueOf(j2));
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void startRecoveryMetaDataImpl(String str, String str2, String str3, String str4, String str5, long j, boolean z, long j2, long j3) {
        kv3.a aVar = new kv3.a(START_RECOVERY_IMPL);
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_MODULE, str);
        hashMap.put(KEY_METHOD_NAME, str2);
        hashMap.put(KEY_RECOVERY_REQUEST_SOURCE, str3);
        hashMap.put(KEY_CLOUD_DATA_TYPE, str4);
        hashMap.put(KEY_FILE_URI, str5);
        hashMap.put(KEY_SYS_VERSION, Long.valueOf(j));
        hashMap.put(KEY_HAS_MORE_DATA, Boolean.valueOf(z));
        hashMap.put(KEY_TOTAL_COUNT, Long.valueOf(j2));
        hashMap.put(KEY_REMAIN_COUNT, Long.valueOf(j3));
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void startRecoveryMetaDataResponseData(String str, String str2, List<CloudMetaDataRecord> list, String str3) {
        batchCall(list, new Callback(str, str2, str3) { // from class: com.heytap.cloudkit.libsync.metadata.track.b

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f1539a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;

            {
                this.f1539a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.heytap.cloudkit.libsync.metadata.track.CloudMetaDataTrack.Callback
            public final void call(List list2, int i) {
                CloudMetaDataTrack.doStartRecoveryMetaDataResponseData(this.f1539a, this.b, list2, this.c, i);
            }
        });
    }

    public static void startRecoveryMetaDataStubService(String str, String str2, String str3, String str4) {
        kv3.a aVar = new kv3.a(START_RECOVERY_STUB_SERVICE);
        HashMap hashMap = aVar.f6481a;
        hashMap.put(KEY_MODULE, str);
        hashMap.put(KEY_METHOD_NAME, str2);
        hashMap.put(KEY_RECOVERY_REQUEST_SOURCE, str3);
        hashMap.put(KEY_CLOUD_DATA_TYPE, str4);
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void stopBackup(String str, String str2, int i, int i2) {
        kv3.a aVar = new kv3.a();
        aVar.e = CloudTrackType.LOG;
        HashMap hashMap = aVar.f6481a;
        hashMap.put("event", METADATA_STOP_EVENT);
        hashMap.put("container", str);
        hashMap.put(KEY_OPCODE, Integer.valueOf((int) OP_CODE_STOP_BACKUP));
        hashMap.put(KEY_ZONE, str2);
        hashMap.put(KEY_ERR_TYPE, Integer.valueOf(i));
        hashMap.put(KEY_BIZ_ERR_TYPE, Integer.valueOf(i2));
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void stopRecovery(String str, String str2, int i, int i2) {
        kv3.a aVar = new kv3.a();
        aVar.e = CloudTrackType.LOG;
        HashMap hashMap = aVar.f6481a;
        hashMap.put("event", METADATA_STOP_EVENT);
        hashMap.put("container", str);
        hashMap.put(KEY_OPCODE, 5120);
        hashMap.put(KEY_ZONE, str2);
        hashMap.put(KEY_ERR_TYPE, Integer.valueOf(i));
        hashMap.put(KEY_BIZ_ERR_TYPE, Integer.valueOf(i2));
        pv3.a.f8700a.a(new kv3(aVar));
    }

    public static void onBindServiceFailed(String str) {
        kv3.a aVar = new kv3.a(BIND_SERVICE_FAILED_WITHOUT_MODULE);
        aVar.f6481a.put(KEY_METHOD_NAME, str);
        pv3.a.f8700a.a(new kv3(aVar));
    }
}
