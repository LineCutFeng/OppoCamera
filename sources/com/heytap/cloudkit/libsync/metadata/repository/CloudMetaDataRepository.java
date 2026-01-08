package com.heytap.cloudkit.libsync.metadata.repository;

import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libsync.bean.CloudQueryMetaDataRequest;
import com.heytap.cloudkit.libsync.metadata.CloudMetaDataSyncImpl;
import com.heytap.cloudkit.libsync.metadata.helper.Utils;
import com.heytap.cloudkit.libsync.metadata.repository.CloudMetaDataRepository;
import com.heytap.cloudkit.libsync.metadata.track.CloudMetaDataTrack;
import com.heytap.cloudkit.libsync.netrequest.CloudHostService;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudBackupResponseData;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudGetMetaCountRequest;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudGetMetaDataRequest;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudGetMetaDataRspData;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudParallelFullRecoveryRequest;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryRequest;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryResponseData;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudReportEndRspData;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudReportSyncEndRequest;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.aiunit.vision.dec;
import com.oplus.aiunit.vision.dv3;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.k03;
import com.oplus.aiunit.vision.tsb;
import com.oplus.aiunit.vision.xf3;
import com.oplus.aiunit.vision.xv2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public class CloudMetaDataRepository {
    private static final String TAG;
    private static volatile CloudMetaDataRepository sInstance;
    private final Map<String, xv2<CloudBaseResponse<CloudBackupResponseData>>> mBackupCallMap = new ConcurrentHashMap();
    private final Map<String, List<xv2<CloudBaseResponse<CloudRecoveryResponseData>>>> mRecoveryCallMap = new ConcurrentHashMap();

    private CloudMetaDataRepository() {
    }

    private synchronized void addRecoveryCall(CloudDataType cloudDataType, String str, String str2, xv2<CloudBaseResponse<CloudRecoveryResponseData>> xv2) {
        this.mRecoveryCallMap.computeIfAbsent(Utils.getKey(cloudDataType, str, str2), new dec(1)).add(xv2);
    }

    private synchronized void cancelRecoveryCall(String str) {
        List<xv2<CloudBaseResponse<CloudRecoveryResponseData>>> list = this.mRecoveryCallMap.get(str);
        if (list != null) {
            for (xv2<CloudBaseResponse<CloudRecoveryResponseData>> xv2 : list) {
                xv2.cancel();
            }
            this.mRecoveryCallMap.remove(str);
            el3.d(TAG, "stopDownload, key = " + str);
        }
    }

    public static CloudMetaDataRepository getInstance() {
        if (sInstance == null) {
            synchronized (CloudMetaDataRepository.class) {
                if (sInstance == null) {
                    sInstance = new CloudMetaDataRepository();
                }
            }
        }
        return sInstance;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryResponseData] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse<com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryResponseData> getParallelMetaDataFullRecoveryRsp(java.util.List<java.util.concurrent.Future<com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse<com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryResponseData>>> r8) {
        /*
            r7 = this;
            com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse r7 = new com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse
            r7.<init>()
            r0 = 200(0xc8, float:2.8E-43)
            r7.code = r0
            com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryResponseData r1 = new com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryResponseData
            r1.<init>()
            r7.data = r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.setRecords(r2)
            java.util.Iterator r8 = r8.iterator()
            r1 = 0
        L_0x001e:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto L_0x009c
            java.lang.Object r3 = r8.next()
            java.util.concurrent.Future r3 = (java.util.concurrent.Future) r3
            java.lang.Object r3 = r3.get()     // Catch: Exception -> 0x008e
            com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse r3 = (com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse) r3     // Catch: Exception -> 0x008e
            int r4 = r3.code     // Catch: Exception -> 0x008e
            if (r4 == r0) goto L_0x003f
            r7.code = r4     // Catch: Exception -> 0x008e
            java.lang.String r4 = r3.errmsg     // Catch: Exception -> 0x008e
            r7.errmsg = r4     // Catch: Exception -> 0x008e
            long r3 = r3.delayRetryTime     // Catch: Exception -> 0x008e
            r7.delayRetryTime = r3     // Catch: Exception -> 0x008e
            goto L_0x001e
        L_0x003f:
            T r3 = r3.data     // Catch: Exception -> 0x008e
            com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryResponseData r3 = (com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryResponseData) r3     // Catch: Exception -> 0x008e
            T r4 = r7.data     // Catch: Exception -> 0x008e
            com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryResponseData r4 = (com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryResponseData) r4     // Catch: Exception -> 0x008e
            java.util.List r4 = r4.getRecords()     // Catch: Exception -> 0x008e
            java.util.List r5 = r3.getRecords()     // Catch: Exception -> 0x008e
            r4.addAll(r5)     // Catch: Exception -> 0x008e
            T r4 = r7.data     // Catch: Exception -> 0x008e
            com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryResponseData r4 = (com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryResponseData) r4     // Catch: Exception -> 0x008e
            long r5 = r3.getTotalCount()     // Catch: Exception -> 0x008e
            r4.setTotalCount(r5)     // Catch: Exception -> 0x008e
            T r4 = r7.data     // Catch: Exception -> 0x008e
            com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryResponseData r4 = (com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryResponseData) r4     // Catch: Exception -> 0x008e
            boolean r5 = r3.isHasMore()     // Catch: Exception -> 0x008e
            r4.setHasMore(r5)     // Catch: Exception -> 0x008e
            long r4 = r3.getRemainderCount()     // Catch: Exception -> 0x008e
            long r1 = java.lang.Math.max(r1, r4)     // Catch: Exception -> 0x008e
            T r4 = r7.data     // Catch: Exception -> 0x008e
            com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryResponseData r4 = (com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryResponseData) r4     // Catch: Exception -> 0x008e
            r4.setRemainderCount(r1)     // Catch: Exception -> 0x008e
            T r4 = r7.data     // Catch: Exception -> 0x008e
            com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryResponseData r4 = (com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryResponseData) r4     // Catch: Exception -> 0x008e
            long r5 = r3.getSysVersion()     // Catch: Exception -> 0x008e
            r4.setSysVersion(r5)     // Catch: Exception -> 0x008e
            T r4 = r7.data     // Catch: Exception -> 0x008e
            com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryResponseData r4 = (com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryResponseData) r4     // Catch: Exception -> 0x008e
            java.lang.String r3 = r3.getTransparent()     // Catch: Exception -> 0x008e
            r4.setTransparent(r3)     // Catch: Exception -> 0x008e
            goto L_0x001e
        L_0x008e:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "downloadParallelMetaDataFullRecovery exception "
            r4.<init>(r5)
            java.lang.String r5 = "CloudMetaDataRepository"
            com.oplus.aiunit.vision.s65.a(r3, r4, r5)
            goto L_0x001e
        L_0x009c:
            int r8 = r7.code
            if (r8 == r0) goto L_0x00a3
            r8 = 0
            r7.data = r8
        L_0x00a3:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.cloudkit.libsync.metadata.repository.CloudMetaDataRepository.getParallelMetaDataFullRecoveryRsp(java.util.List):com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse");
    }

    public static /* synthetic */ List lambda$addRecoveryCall$1(String str) {
        return new ArrayList();
    }

    public /* synthetic */ CloudBaseResponse lambda$downloadParallelMetaDataFullRecovery$0(CloudParallelFullRecoveryRequest cloudParallelFullRecoveryRequest, String str, CloudDataType cloudDataType, String str2, long j) {
        el3.d(TAG, "downloadParallelMetaDataFullRecovery request " + cloudParallelFullRecoveryRequest);
        xv2<CloudBaseResponse<CloudRecoveryResponseData>> downloadBatchMetaData = ((CloudHostService) xf3.a(CloudHostService.class)).downloadBatchMetaData(str, cloudDataType.getType(), cloudParallelFullRecoveryRequest);
        addRecoveryCall(cloudDataType, str, str2, downloadBatchMetaData);
        CloudBaseResponse execute = CloudHttpProxy.execute(downloadBatchMetaData);
        if (execute.code != 200) {
            el3.b(TAG, "downloadParallelMetaDataFullRecovery rsp error " + execute);
        } else {
            StringBuilder a2 = gq.a("downloadParallelMetaDataFullRecovery rsp request.sysVersion:", j, ", pageNumber:");
            a2.append(cloudParallelFullRecoveryRequest.getPageNo());
            a2.append(", rsp.data:");
            a2.append(execute.data);
            el3.d(TAG, a2.toString());
        }
        removeRecoveryCall(cloudDataType, str, str2, downloadBatchMetaData);
        return execute;
    }

    private synchronized void removeRecoveryCall(CloudDataType cloudDataType, String str, String str2, xv2<CloudBaseResponse<CloudRecoveryResponseData>> xv2) {
        List<xv2<CloudBaseResponse<CloudRecoveryResponseData>>> list = this.mRecoveryCallMap.get(Utils.getKey(cloudDataType, str, str2));
        if (list != null) {
            list.remove(xv2);
        }
    }

    @WorkerThread
    public CloudBaseResponse<CloudRecoveryResponseData> downloadBatchMetaDataSync(String str, String str2, String str3, CloudDataType cloudDataType, long j, boolean z, int i) {
        int i2;
        if (tsb.e != null) {
            i2 = tsb.e.getFullRecoveryBatchSize(str);
            el3.d(TAG, "downloadBatchMetaDataSync ServerConfig fullRecoveryBatchSize:" + i2);
        } else {
            i2 = -1;
        }
        el3.d(TAG, "downloadBatchMetaDataSync fullRecoveryBatchSize:" + i2);
        if (i2 <= 0 || !z) {
            return downloadSinglePageMetaDataSync(str, str2, str3, cloudDataType, j, z, i);
        }
        return downloadParallelMetaDataFullRecovery(str, str2, str3, cloudDataType, j, i, i2);
    }

    public CloudBaseResponse<CloudRecoveryResponseData> downloadParallelMetaDataFullRecovery(String str, String str2, String str3, CloudDataType cloudDataType, long j, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        dv3.g gVar = new dv3.g(i2, i2, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(99), new dv3.f(k03.b("MetaDataFullRecovery_", str, "_", str2)), new dv3.e());
        String fullRecoveryTransparent = CloudMetaDataSyncImpl.getInstance().getFullRecoveryTransparent(cloudDataType, str, str2);
        boolean z = true;
        int i3 = i2;
        int i4 = 1;
        while (i4 <= i3) {
            arrayList.add(gVar.submit(new dv3.a(new Callable(RequestParamWrapper.getDownloadParallelMetaDataParam(str2, str3, j, true, fullRecoveryTransparent, i, i4, i2), str, cloudDataType, str2, j) { // from class: com.oplus.aiunit.vision.sl3
                public final /* synthetic */ CloudParallelFullRecoveryRequest b;
                public final /* synthetic */ String c;
                public final /* synthetic */ CloudDataType d;
                public final /* synthetic */ String e;
                public final /* synthetic */ long f;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                    this.f = r6;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return CloudMetaDataRepository.this.lambda$downloadParallelMetaDataFullRecovery$0(this.b, this.c, this.d, this.e, this.f);
                }
            }, z)));
            i4++;
            i3 = i2;
            z = z;
            gVar = gVar;
            arrayList = arrayList;
        }
        return getParallelMetaDataFullRecoveryRsp(arrayList);
    }

    @WorkerThread
    public CloudBaseResponse<CloudRecoveryResponseData> downloadSinglePageMetaDataSync(String str, String str2, String str3, CloudDataType cloudDataType, long j, boolean z, int i) {
        String str4;
        if (z) {
            str4 = CloudMetaDataSyncImpl.getInstance().getFullRecoveryTransparent(cloudDataType, str, str2);
        } else {
            str4 = "";
        }
        CloudRecoveryRequest downloadSinglePageMetaDataParam = RequestParamWrapper.getDownloadSinglePageMetaDataParam(str2, str3, j, z, str4, i);
        el3.d(TAG, "downloadSinglePageMetaDataSync request :" + downloadSinglePageMetaDataParam);
        xv2<CloudBaseResponse<CloudRecoveryResponseData>> downloadBatchMetaData = ((CloudHostService) xf3.a(CloudHostService.class)).downloadBatchMetaData(str, cloudDataType.getType(), downloadSinglePageMetaDataParam);
        addRecoveryCall(cloudDataType, str, str2, downloadBatchMetaData);
        CloudBaseResponse<CloudRecoveryResponseData> execute = CloudHttpProxy.execute(downloadBatchMetaData);
        if (execute.code != 200) {
            el3.b(TAG, "downloadSinglePageMetaDataSync error " + execute);
        }
        removeRecoveryCall(cloudDataType, str, str2, downloadBatchMetaData);
        return execute;
    }

    public CloudBaseResponse<CloudGetMetaDataRspData> getMetaDataList(String str, String str2, String str3, CloudDataType cloudDataType, List<String> list) {
        return CloudHttpProxy.execute(((CloudHostService) xf3.a(CloudHostService.class)).getMetaDataList(str, cloudDataType.getType(), new CloudGetMetaDataRequest(list, str2, str3)));
    }

    @WorkerThread
    public CloudBaseResponse<Long> getServerMetaCount(String str, CloudDataType cloudDataType, String str2, String str3) {
        CloudGetMetaCountRequest cloudGetMetaCountRequest = new CloudGetMetaCountRequest();
        cloudGetMetaCountRequest.setZone(str2);
        cloudGetMetaCountRequest.setRequestSource(str3);
        return CloudHttpProxy.execute(((CloudHostService) xf3.a(CloudHostService.class)).getServerMetaCount(str, cloudDataType.getType(), cloudGetMetaCountRequest));
    }

    public CloudBaseResponse<String> reportMetaDataSysVersion(String str, String str2, CloudDataType cloudDataType, long j, long j2, String str3, boolean z, String str4, String str5) {
        return CloudHttpProxy.execute(((CloudHostService) xf3.a(CloudHostService.class)).reportMetaDataSysVersion(str, cloudDataType.getType(), RequestParamWrapper.getReportMetaDataSysVersionParam(str2, j, j2, str3, z, str4, str5).getParam()));
    }

    public CloudBaseResponse<CloudReportEndRspData> reportSyncEnd(String str, CloudDataType cloudDataType, CloudReportSyncEndRequest cloudReportSyncEndRequest) {
        return CloudHttpProxy.execute(((CloudHostService) xf3.a(CloudHostService.class)).reportSyncEnd(str, cloudDataType.getType(), cloudReportSyncEndRequest));
    }

    @WorkerThread
    public void stopDownload(String str, int i, int i2) {
        if (!TextUtils.isEmpty(str)) {
            CloudMetaDataTrack.stopRecovery(Utils.getContainerFromFullKey(str), Utils.getZoneFromFullKey(str), i, i2);
            cancelRecoveryCall(str);
        }
    }

    @WorkerThread
    public void stopUpload(String str, int i, int i2) {
        if (!TextUtils.isEmpty(str)) {
            CloudMetaDataTrack.stopBackup(Utils.getContainerFromFullKey(str), Utils.getZoneFromFullKey(str), i, i2);
            xv2<CloudBaseResponse<CloudBackupResponseData>> xv2 = this.mBackupCallMap.get(str);
            if (xv2 != null) {
                this.mBackupCallMap.remove(str);
                xv2.cancel();
                el3.d(TAG, "stopUpload, key = " + str);
            }
        }
    }

    @WorkerThread
    public CloudBaseResponse<CloudBackupResponseData> uploadBatchMetaDataSync(String str, String str2, String str3, CloudDataType cloudDataType, long j, int i, List<CloudMetaDataRecord> list) {
        xv2<CloudBaseResponse<CloudBackupResponseData>> uploadBatchMetaData = ((CloudHostService) xf3.a(CloudHostService.class)).uploadBatchMetaData(str, cloudDataType.getType(), RequestParamWrapper.getUploadBatchMetaDataParam(str2, str3, list, j, i).getParam());
        this.mBackupCallMap.put(Utils.getKey(cloudDataType, str, str2), uploadBatchMetaData);
        CloudBaseResponse<CloudBackupResponseData> execute = CloudHttpProxy.execute(uploadBatchMetaData);
        this.mBackupCallMap.remove(Utils.getKey(cloudDataType, str, str2));
        return execute;
    }

    public CloudBaseResponse<CloudGetMetaDataRspData> getMetaDataList(String str, CloudDataType cloudDataType, CloudQueryMetaDataRequest cloudQueryMetaDataRequest) {
        return CloudHttpProxy.execute(((CloudHostService) xf3.a(CloudHostService.class)).getMetaDataList(str, cloudDataType.getType(), cloudQueryMetaDataRequest));
    }
}
