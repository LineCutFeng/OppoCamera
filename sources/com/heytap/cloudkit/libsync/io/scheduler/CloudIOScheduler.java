package com.heytap.cloudkit.libsync.io.scheduler;

import android.annotation.SuppressLint;
import android.content.Context;
import com.heytap.cloudkit.libcommon.bean.io.CloudIOStatus;
import com.heytap.cloudkit.libcommon.bean.io.CloudIOType;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.ext.ICloudQueryIOCallback;
import com.heytap.cloudkit.libsync.helper.CloudOifaceBindHelper;
import com.heytap.cloudkit.libsync.io.CloudIOConfig;
import com.heytap.cloudkit.libsync.io.CloudIOFileListener;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.report.CloudIOTrack;
import com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler;
import com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferFactory;
import com.heytap.cloudkit.libsync.io.transfer.CloudReportTransferTaskListener;
import com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask;
import com.heytap.cloudkit.libsync.io.transfer.download.CloudDownloadCacheUtil;
import com.heytap.cloudkit.libsync.io.transfer.upload.CloudSpaceController;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bg3;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.df8;
import com.oplus.aiunit.vision.dv3;
import com.oplus.aiunit.vision.ef8;
import com.oplus.aiunit.vision.g9n;
import com.oplus.aiunit.vision.h9n;
import com.oplus.aiunit.vision.nj3;
import com.oplus.aiunit.vision.ogc;
import com.oplus.aiunit.vision.pj3;
import com.oplus.aiunit.vision.sj3;
import com.oplus.aiunit.vision.tsb;
import com.oplus.aiunit.vision.uj3;
import com.oplus.aiunit.vision.xdo;
import com.oplus.aiunit.vision.xr4;
import com.oplus.aiunit.vision.yxh;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class CloudIOScheduler {
    private static final String TAG;
    private static final String TAG_EXCEPTION;
    private final CloudIOFileListenerMgr cloudIOFileListenerMgr;
    private volatile Context context;
    private final Map<String, dv3.b<?>> executingCloudIOFileTaskMap;

    /* loaded from: classes6.dex */
    public static class CloudIOSchedulerHolder {
        @SuppressLint({"StaticFieldLeak"})
        public static final CloudIOScheduler cloudIOScheduler = new CloudIOScheduler();

        private CloudIOSchedulerHolder() {
        }
    }

    /* loaded from: classes6.dex */
    public interface IStopMatcher {
        String getCallMethod();

        List<CloudIOFile> getReleaseSpaceFiles(CloudDataType cloudDataType);

        boolean isStop(ICloudIOTransferTask iCloudIOTransferTask);
    }

    private void checkAbortWaitingTask(dv3.b<?> bVar, CloudKitError cloudKitError, String str) {
        ICloudIOTransferTask iCloudIOTransferTask = (ICloudIOTransferTask) bVar.b;
        if (iCloudIOTransferTask.isAbortOtherTask()) {
            CloudIOLogger.i(TAG, "checkAbortWaitingTask AbortOtherTask executingCloudIOFileTaskMap.size:" + this.executingCloudIOFileTaskMap.size() + " by " + str);
            for (Map.Entry<String, dv3.b<?>> entry : this.executingCloudIOFileTaskMap.entrySet()) {
                ((ICloudIOTransferTask) entry.getValue().b).abort(iCloudIOTransferTask.getCloudIOFile(), cloudKitError);
            }
            CloudIOLogger.i(TAG, "checkAbortWaitingTask end");
        }
    }

    private void deleteAllImpl() {
        CloudIOLogger.i(TAG, "deleteAllImpl ");
        lambda$stopAll$6(1, 0);
        CloudDataType.forEach(new uj3(this));
    }

    private void deleteByDataTypeImpl(CloudDataType cloudDataType) {
        CloudIOLogger.i(TAG, "deleteByDataTypeImpl " + cloudDataType);
        lambda$stopByDataType$5(cloudDataType, 1, 0);
        deleteAllImpl(cloudDataType);
    }

    private void deleteExpireDataImpl() {
        int expiredDay = CloudIOConfig.getExpiredDay();
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - (((long) (((expiredDay * 24) * 60) * 60)) * 1000);
        CloudDataBase k = CloudDataBase.k(CloudDataType.PRIVATE);
        ArrayList<CloudIOFile> w = k.f().b().g().w(j);
        StringBuilder sb = new StringBuilder("deleteExpireDataImpl currentTs:");
        sb.append(currentTimeMillis);
        sb.append(",expiredDay:");
        sb.append(expiredDay);
        ogc.b(sb, ", expiredTs:", j, ", expiredCloudList.size:");
        sb.append(w.size());
        CloudIOLogger.i(TAG, sb.toString());
        for (CloudIOFile cloudIOFile : w) {
            if (cloudIOFile.getType() == CloudIOType.DOWNLOAD.getType()) {
                CloudDownloadCacheUtil.deleteDownloadCacheFile(tsb.b, cloudIOFile);
            }
            CloudIOTrack.fileTimeExpire(cloudIOFile);
            int a2 = k.f().a(cloudIOFile);
            k.i().d(cloudIOFile.getId());
            CloudIOLogger.w(TAG, "deleteExpireDataImpl expiredTask result:" + a2 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + CloudIOLogger.getPrintLog(cloudIOFile));
        }
        int a3 = k.f().b().g().a();
        if (a3 >= CloudIOConfig.getExpiredFileDbCount()) {
            CloudIOTrack.fileTaskCountExceed(a3);
            k.f().b().g().b();
            int b = k.i().b();
            CloudIOLogger.w(TAG, "deleteExpireDataImpl fileCount:" + a3 + ", sliceCount:" + b);
        }
        int a4 = k.i().a();
        if (a4 >= CloudIOConfig.getExpiredSliceFileDbCount()) {
            CloudIOTrack.fileSliceRecordCountExceed(a4);
            k.i().b();
            CloudIOLogger.w(TAG, "deleteExpireDataImpl sliceCount:" + a4);
        }
        int deleteExpiredDownloadCacheFile = CloudDownloadCacheUtil.deleteExpiredDownloadCacheFile(tsb.b, currentTimeMillis, expiredDay);
        if (deleteExpiredDownloadCacheFile > 0) {
            CloudIOTrack.fileDownloadFileCountExceed(deleteExpiredDownloadCacheFile);
            CloudIOLogger.w(TAG, "deleteExpireDataImpl deleteDownloadCacheFileCount:" + deleteExpiredDownloadCacheFile);
        }
        CloudRepeatTransferInterceptor.removeExpiredRecord(CloudDataType.PUBLIC);
        CloudRepeatTransferInterceptor.removeExpiredRecord(CloudDataType.PRIVATE);
    }

    private void deleteImpl(CloudIOFile cloudIOFile, CloudDataType cloudDataType) {
        CloudIOLogger.i(TAG, "deleteImpl " + cloudDataType + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + CloudIOLogger.getPrintLog(cloudIOFile));
        CloudDataBase k = CloudDataBase.k(cloudDataType);
        lambda$stopTransferFile$2(1, cloudIOFile, cloudDataType, 0);
        CloudIOFile c = k.f().c(cloudIOFile);
        if (c == null) {
            CloudIOLogger.e(TAG, "deleteImpl error, queryExistCloudIOFile fail " + CloudIOLogger.getPrintLog(cloudIOFile));
            return;
        }
        CloudDownloadCacheUtil.deleteDownloadCacheFile(this.context, c);
        StringBuilder a2 = be8.a("deleteImpl deleteDbFile result:", k.f().a(c), SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        a2.append(CloudIOLogger.getPrintLog(c));
        CloudIOLogger.i(TAG, a2.toString());
        int d = k.i().d(c.getId());
        CloudIOLogger.i(TAG, "deleteImpl cloudSliceFileCount:" + d);
    }

    private void deleteModuleImpl(String str) {
        CloudIOLogger.i(TAG, "deleteModuleImpl1 module:" + str);
        lambda$stopByModule$3(str, 1, 0);
        CloudDataType.forEach(new sj3(this, str));
    }

    private dv3.b<Void> execute(CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOFileListener cloudIOFileListener) {
        CloudKitError cloudKitError;
        if (this.context == null) {
            CloudIOLogger.e(TAG, "execute fail context is null");
            onFinish(CloudKitError.ERROR_INPUT_PARAM, cloudIOFile, cloudDataType, cloudIOFileListener);
            return null;
        }
        ICloudIOTransferTask create = CloudIOTransferFactory.create(this.context, cloudIOFile, cloudDataType, new CloudReportTransferTaskListener() { // from class: com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler.1
            @Override // com.heytap.cloudkit.libsync.io.transfer.CloudReportTransferTaskListener, com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener
            public void onFinish(CloudIOFile cloudIOFile2, CloudDataType cloudDataType2, CloudKitError cloudKitError2) {
                super.onFinish(cloudIOFile2, cloudDataType2, cloudKitError2);
                CloudIOLogger.d(CloudIOScheduler.TAG, "onFinish " + cloudKitError2 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + CloudIOLogger.getPrintLog(cloudDataType2, cloudIOFile2));
                CloudIOScheduler.this.onFinishCall(cloudIOFile2, cloudDataType2, cloudKitError2);
            }

            @Override // com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener
            public void onProcessLimitCall(CloudIOFile cloudIOFile2, CloudDataType cloudDataType2, long j, long j2) {
                CloudIOScheduler.this.cloudIOFileListenerMgr.onProgress(cloudIOFile2, cloudDataType2, ((double) j) / ((double) j2));
            }
        });
        int maxWaitQueueFileCount = CloudIOConfig.getMaxWaitQueueFileCount(cloudIOFile);
        dv3.b<Void> bVar = new dv3.b<>(CloudOifaceBindHelper.isOifaceBind(cloudIOFile), create);
        if (CloudIOThreadPoolMgr.executeIoFileRunnable(cloudIOFile, bVar)) {
            return bVar;
        }
        if (cloudIOFile.getType() == CloudIOType.DOWNLOAD.getType()) {
            cloudKitError = CloudKitError.createByFormat(CloudKitError.DOWNLOAD_EXCEED_LIMIT, String.valueOf(maxWaitQueueFileCount));
        } else {
            cloudKitError = CloudKitError.createByFormat(CloudKitError.UPLOAD_EXCEED_LIMIT, String.valueOf(maxWaitQueueFileCount));
        }
        CloudIOLogger.e(TAG, "execute fail exceedMaxWaitQueue maxWaitQueueFileCount:" + maxWaitQueueFileCount + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + cloudKitError + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile));
        onFinish(cloudKitError, cloudIOFile, cloudDataType, cloudIOFileListener);
        return null;
    }

    public static CloudIOScheduler getInstance() {
        return CloudIOSchedulerHolder.cloudIOScheduler;
    }

    private boolean isRunning(CloudIOFile cloudIOFile, CloudDataType cloudDataType) {
        return this.executingCloudIOFileTaskMap.containsKey(cloudIOFile.getKey(cloudDataType));
    }

    public /* synthetic */ void lambda$delete$10(String str) {
        try {
            deleteModuleImpl(str);
        } catch (Exception e) {
            StringBuilder a2 = yxh.a("delete module:", str, TAG_EXCEPTION);
            a2.append(e.getMessage());
            CloudIOLogger.e(TAG, a2.toString());
        }
    }

    public /* synthetic */ void lambda$delete$12(String str, String str2) {
        try {
            deleteModuleImpl(str, str2);
        } catch (Exception e) {
            StringBuilder a2 = xdo.a("delete module:", str, ", zone:", str2, TAG_EXCEPTION);
            a2.append(e.getMessage());
            CloudIOLogger.e(TAG, a2.toString());
        }
    }

    public /* synthetic */ void lambda$delete$9(CloudIOFile cloudIOFile, CloudDataType cloudDataType) {
        try {
            deleteImpl(cloudIOFile, cloudDataType);
        } catch (Exception e) {
            CloudIOLogger.e(TAG, "delete exception " + e.getMessage());
        }
    }

    public /* synthetic */ void lambda$deleteAll$15() {
        try {
            deleteAllImpl();
        } catch (Exception e) {
            CloudIOLogger.e(TAG, "deleteAll exception:" + e.getMessage());
        }
    }

    public /* synthetic */ void lambda$deleteByDataType$14(CloudDataType cloudDataType) {
        try {
            deleteByDataTypeImpl(cloudDataType);
        } catch (Exception e) {
            CloudIOLogger.e(TAG, "deleteByDataType cloudDataType:" + cloudDataType + TAG_EXCEPTION + e.getMessage());
        }
    }

    public /* synthetic */ void lambda$deleteExpireData$0() {
        try {
            deleteExpireDataImpl();
        } catch (Exception e) {
            CloudIOLogger.e(TAG, "deleteExpireData exception:" + e.getMessage());
        }
    }

    public /* synthetic */ void lambda$query$7(String str, CloudDataType cloudDataType, int i, ICloudQueryIOCallback iCloudQueryIOCallback) {
        String str2;
        try {
            queryImpl(str, cloudDataType, i, iCloudQueryIOCallback);
        } catch (Exception e) {
            CloudIOLogger.e(TAG, "query module:" + str + ", cloudDataType:" + cloudDataType + TAG_EXCEPTION + e.getMessage());
            if (e.getMessage() != null) {
                str2 = e.getMessage();
            } else {
                str2 = "";
            }
            iCloudQueryIOCallback.onResult(CloudKitError.createByFormat(CloudKitError.IO_QUERY_EXCEPTION_ERROR, str2), new ArrayList());
        }
    }

    public static /* synthetic */ void lambda$stopImpl$8(IStopMatcher iStopMatcher, CloudDataType cloudDataType) {
        List<CloudIOFile> releaseSpaceFiles = iStopMatcher.getReleaseSpaceFiles(cloudDataType);
        if (releaseSpaceFiles != null && !releaseSpaceFiles.isEmpty()) {
            CloudSpaceController.releaseSpace(cloudDataType, releaseSpaceFiles);
        }
    }

    public /* synthetic */ void lambda$transferFile$1(CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOFileListener cloudIOFileListener) {
        try {
            transferFileImpl(cloudIOFile, cloudDataType, cloudIOFileListener);
        } catch (Exception e) {
            CloudIOLogger.e(TAG, "transferFile exception " + e.getMessage());
        }
    }

    private void onFinish(CloudKitError cloudKitError, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOFileListener cloudIOFileListener) {
        cloudIOFile.setErrorCode(cloudKitError.getInnerErrorCode());
        cloudIOFile.setErrorMsg(cloudKitError.getErrorMsg());
        cloudIOFileListener.onFinish(cloudIOFile, cloudDataType, cloudKitError);
    }

    public synchronized void onFinishCall(CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudKitError cloudKitError) {
        String printLog = CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile);
        CloudIOLogger.d(TAG, "onFinishCall start " + cloudKitError + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + printLog);
        this.cloudIOFileListenerMgr.finish(cloudIOFile, cloudDataType, cloudKitError);
        String key = cloudIOFile.getKey(cloudDataType);
        this.executingCloudIOFileTaskMap.remove(key);
        checkAbortWaitingTask(this.executingCloudIOFileTaskMap.get(key), cloudKitError, printLog);
        CloudRepeatTransferInterceptor.recordTransferResult(cloudDataType, cloudIOFile, cloudKitError);
        CloudIOLogger.d(TAG, "onFinishCall end executing.size:" + this.executingCloudIOFileTaskMap.size() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + cloudKitError + " cloudIOFile:" + printLog);
    }

    private void queryImpl(String str, CloudDataType cloudDataType, int i, ICloudQueryIOCallback iCloudQueryIOCallback) {
        ArrayList o = CloudDataBase.k(cloudDataType).f().b().g().o(i, str);
        CloudIOLogger.i(TAG, String.format("queryImpl module:%s, cloudDataType:%s, limitSize:%s, resultSize:%s", str, cloudDataType, Integer.valueOf(i), Integer.valueOf(o.size())));
        iCloudQueryIOCallback.onResult(CloudKitError.NO_ERROR, o);
    }

    private void stop(int i, int i2, IStopMatcher iStopMatcher) {
        try {
            stopImpl(i, i2, iStopMatcher);
        } catch (Exception e) {
            CloudIOLogger.e(TAG, "stop exception:" + e.getMessage());
        }
    }

    /* renamed from: stopAllImpl */
    public void lambda$stopAll$6(int i, int i2) {
        stop(i, i2, new IStopMatcher() { // from class: com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler.5
            @Override // com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler.IStopMatcher
            public String getCallMethod() {
                return "stopAllImpl";
            }

            @Override // com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler.IStopMatcher
            public List<CloudIOFile> getReleaseSpaceFiles(CloudDataType cloudDataType) {
                return CloudDataBase.k(cloudDataType).f().b().g().f(CloudIOStatus.SUCCESS.getStatus(), CloudIOType.UPLOAD.getType());
            }

            @Override // com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler.IStopMatcher
            public boolean isStop(ICloudIOTransferTask iCloudIOTransferTask) {
                return true;
            }
        });
    }

    /* renamed from: stopByDataTypeImpl */
    public void lambda$stopByDataType$5(final CloudDataType cloudDataType, int i, int i2) {
        stop(i, i2, new IStopMatcher() { // from class: com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler.6
            @Override // com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler.IStopMatcher
            public String getCallMethod() {
                return "stopByDataTypeImpl";
            }

            @Override // com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler.IStopMatcher
            public List<CloudIOFile> getReleaseSpaceFiles(CloudDataType cloudDataType2) {
                if (cloudDataType2.getType().equals(cloudDataType.getType())) {
                    return CloudDataBase.k(cloudDataType).f().b().g().f(CloudIOStatus.SUCCESS.getStatus(), CloudIOType.UPLOAD.getType());
                }
                return new ArrayList();
            }

            @Override // com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler.IStopMatcher
            public boolean isStop(ICloudIOTransferTask iCloudIOTransferTask) {
                return iCloudIOTransferTask.getCloudDataType().getType().equals(cloudDataType.getType());
            }
        });
    }

    private void stopImpl(int i, int i2, IStopMatcher iStopMatcher) {
        ArrayList arrayList = new ArrayList();
        String callMethod = iStopMatcher.getCallMethod();
        StringBuilder b = xr4.b("stop ", callMethod, " stopType:", i, ",limitErrorCode:");
        b.append(i2);
        b.append(" executing.size");
        b.append(this.executingCloudIOFileTaskMap.size());
        CloudIOLogger.i(TAG, b.toString());
        for (Map.Entry<String, dv3.b<?>> entry : this.executingCloudIOFileTaskMap.entrySet()) {
            dv3.b<?> value = entry.getValue();
            ICloudIOTransferTask iCloudIOTransferTask = (ICloudIOTransferTask) value.b;
            if (iStopMatcher.isStop(iCloudIOTransferTask)) {
                boolean removeIoFileRunnable = CloudIOThreadPoolMgr.removeIoFileRunnable(iCloudIOTransferTask.getCloudIOFile(), value);
                StringBuilder a2 = ddo.a("stop removeQueueResult:", removeIoFileRunnable, " stop ");
                a2.append(CloudIOLogger.getPrintLog(iCloudIOTransferTask.getCloudIOFile()));
                CloudIOLogger.i(TAG, a2.toString());
                iCloudIOTransferTask.stop(i, i2);
                if (removeIoFileRunnable) {
                    iCloudIOTransferTask.run();
                } else {
                    arrayList.add(value);
                }
            }
        }
        StringBuilder a3 = yxh.a("stop ", callMethod, " realRunningTaskList.size:");
        a3.append(arrayList.size());
        CloudIOLogger.i(TAG, a3.toString());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            dv3.b bVar = (dv3.b) it.next();
            String printLog = CloudIOLogger.getPrintLog(((ICloudIOTransferTask) bVar.b).getCloudIOFile());
            try {
                CloudIOLogger.d(TAG, "stop cloudFutureTask get start " + printLog);
                bVar.get();
                CloudIOLogger.d(TAG, "stop cloudFutureTask get end " + printLog);
            } catch (Exception e) {
                CloudIOLogger.e(TAG, "stop stop get exception " + e.getMessage() + printLog);
            }
        }
        CloudDataType.forEach(new CloudDataType.CloudDataTypeAction() { // from class: com.heytap.cloudkit.libsync.io.scheduler.b
            @Override // com.heytap.cloudkit.libsync.service.CloudDataType.CloudDataTypeAction
            public final void forEach(CloudDataType cloudDataType) {
                CloudIOScheduler.lambda$stopImpl$8(CloudIOScheduler.IStopMatcher.this, cloudDataType);
            }
        });
        CloudIOLogger.i(TAG, "stop over " + callMethod + " stopType:" + i + ",  limitErrorCode:" + i2);
    }

    /* renamed from: stopModuleImpl */
    public void lambda$stopByModule$3(final String str, int i, int i2) {
        stop(i, i2, new IStopMatcher() { // from class: com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler.4
            @Override // com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler.IStopMatcher
            public String getCallMethod() {
                return "stopModuleImpl2 module:" + str;
            }

            @Override // com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler.IStopMatcher
            public List<CloudIOFile> getReleaseSpaceFiles(CloudDataType cloudDataType) {
                bg3 f = CloudDataBase.k(cloudDataType).f();
                return f.b().g().k(CloudIOStatus.SUCCESS.getStatus(), CloudIOType.UPLOAD.getType(), str);
            }

            @Override // com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler.IStopMatcher
            public boolean isStop(ICloudIOTransferTask iCloudIOTransferTask) {
                return iCloudIOTransferTask.getCloudIOFile().getModule().equals(str);
            }
        });
    }

    /* renamed from: stopModuleZoneImpl */
    public void lambda$stopByModuleZone$4(final String str, final String str2, int i, int i2) {
        stop(i, i2, new IStopMatcher() { // from class: com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler.3
            @Override // com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler.IStopMatcher
            public String getCallMethod() {
                return "stopModuleZoneImpl module:" + str + ", zone:" + str2;
            }

            @Override // com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler.IStopMatcher
            public List<CloudIOFile> getReleaseSpaceFiles(CloudDataType cloudDataType) {
                bg3 f = CloudDataBase.k(cloudDataType).f();
                return f.b().g().n(CloudIOStatus.SUCCESS.getStatus(), CloudIOType.UPLOAD.getType(), str, str2);
            }

            @Override // com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler.IStopMatcher
            public boolean isStop(ICloudIOTransferTask iCloudIOTransferTask) {
                if (!iCloudIOTransferTask.getCloudIOFile().getModule().equals(str) || !iCloudIOTransferTask.getCloudIOFile().getZone().equals(str2)) {
                    return false;
                }
                return true;
            }
        });
    }

    /* renamed from: stopTransferFileImpl */
    public void lambda$stopTransferFile$2(int i, final CloudIOFile cloudIOFile, final CloudDataType cloudDataType, int i2) {
        final String key = cloudIOFile.getKey(cloudDataType);
        stop(i, i2, new IStopMatcher() { // from class: com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler.2
            @Override // com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler.IStopMatcher
            public String getCallMethod() {
                return "stopTransferFileImpl ";
            }

            @Override // com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler.IStopMatcher
            public List<CloudIOFile> getReleaseSpaceFiles(CloudDataType cloudDataType2) {
                CloudDataBase k = CloudDataBase.k(cloudDataType2);
                ArrayList arrayList = new ArrayList();
                CloudIOFile c = k.f().c(cloudIOFile);
                if (c != null) {
                    arrayList.add(c);
                }
                return arrayList;
            }

            @Override // com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler.IStopMatcher
            public boolean isStop(ICloudIOTransferTask iCloudIOTransferTask) {
                return iCloudIOTransferTask.getCloudIOFile().getKey(cloudDataType).equals(key);
            }
        });
    }

    private synchronized void transferFileImpl(CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOFileListener cloudIOFileListener) {
        String printLog = CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile);
        if (CloudRepeatTransferInterceptor.intercept(cloudDataType, cloudIOFile)) {
            CloudIOLogger.e(TAG, "transferFileImpl intercept true " + printLog);
            onFinish(CloudKitError.IO_REPEAT_FILE_TRANSFER_ERROR, cloudIOFile, cloudDataType, cloudIOFileListener);
        } else if (isRunning(cloudIOFile, cloudDataType)) {
            CloudIOLogger.i(TAG, "transferFileImpl already run executing.size:" + this.executingCloudIOFileTaskMap.size() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + printLog);
            this.cloudIOFileListenerMgr.addCloudIOFileListener(cloudIOFile, cloudDataType, cloudIOFileListener);
        } else {
            dv3.b<Void> execute = execute(cloudIOFile, cloudDataType, cloudIOFileListener);
            if (execute != null) {
                this.executingCloudIOFileTaskMap.put(cloudIOFile.getKey(cloudDataType), execute);
                this.cloudIOFileListenerMgr.addCloudIOFileListener(cloudIOFile, cloudDataType, cloudIOFileListener);
                CloudIOLogger.i(TAG, "transferFileImpl execute success executing.size:" + this.executingCloudIOFileTaskMap.size() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + printLog);
            } else {
                CloudIOLogger.i(TAG, "transferFileImpl execute fail executing.size:" + this.executingCloudIOFileTaskMap.size() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + printLog);
            }
        }
    }

    public void delete(CloudIOFile cloudIOFile, CloudDataType cloudDataType) {
        dv3.a(new h9n(1, this, cloudIOFile, cloudDataType), true);
    }

    public void deleteAll() {
        CloudIOLogger.i(TAG, "deleteAll ");
        dv3.a(new ef8(this, 1), true);
    }

    public void deleteByDataType(CloudDataType cloudDataType) {
        dv3.a(new g9n(2, this, cloudDataType), true);
    }

    public void deleteExpireData() {
        dv3.a(new df8(this, 1), true);
    }

    public void init() {
        this.context = tsb.b;
    }

    public void query(String str, CloudDataType cloudDataType, int i, ICloudQueryIOCallback iCloudQueryIOCallback) {
        dv3.a(new Runnable(str, cloudDataType, i, iCloudQueryIOCallback) { // from class: com.oplus.aiunit.vision.oj3
            public final /* synthetic */ String b;
            public final /* synthetic */ CloudDataType c;
            public final /* synthetic */ int d;
            public final /* synthetic */ ICloudQueryIOCallback e;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudIOScheduler.this.lambda$query$7(this.b, this.c, this.d, this.e);
            }
        }, true);
    }

    public void stopAll(int i, int i2) {
        CloudIOLogger.i(TAG, "stopAll stopType:" + i + ",  limitErrorCode:" + i2);
        dv3.a(new Runnable(i, i2) { // from class: com.oplus.aiunit.vision.tj3
            public final /* synthetic */ int b;
            public final /* synthetic */ int c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudIOScheduler.this.lambda$stopAll$6(this.b, this.c);
            }
        }, true);
    }

    public void stopByDataType(CloudDataType cloudDataType, int i, int i2) {
        CloudIOLogger.i(TAG, "stopByDataType cloudDataType:" + cloudDataType + ",stopType:" + i + ",limitErrorCode:" + i2);
        dv3.a(new Runnable(cloudDataType, i, i2) { // from class: com.oplus.aiunit.vision.xj3
            public final /* synthetic */ CloudDataType b;
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudIOScheduler.this.lambda$stopByDataType$5(this.b, this.c, this.d);
            }
        }, true);
    }

    public void stopByModule(String str, int i, int i2) {
        CloudIOLogger.i(TAG, "stopByModule module:" + str + ", limitErrorCode:" + i2);
        dv3.a(new Runnable(str, i, i2) { // from class: com.oplus.aiunit.vision.mj3
            public final /* synthetic */ String b;
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudIOScheduler.this.lambda$stopByModule$3(this.b, this.c, this.d);
            }
        }, true);
    }

    public void stopByModuleZone(String str, String str2, int i, int i2) {
        CloudIOLogger.i(TAG, "stopByModuleZone module:" + str + ", limitErrorCode:" + i2);
        dv3.a(new Runnable(str, str2, i, i2) { // from class: com.oplus.aiunit.vision.rj3
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;
            public final /* synthetic */ int d;
            public final /* synthetic */ int e;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudIOScheduler.this.lambda$stopByModuleZone$4(this.b, this.c, this.d, this.e);
            }
        }, true);
    }

    public void stopTransferFile(CloudIOFile cloudIOFile, CloudDataType cloudDataType, int i, int i2) {
        CloudIOLogger.i(TAG, "stopTransferFile stopType:" + i + ",,limitErrorCode:" + i2 + CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile));
        dv3.a(new Runnable(i, cloudIOFile, cloudDataType, i2) { // from class: com.oplus.aiunit.vision.vj3
            public final /* synthetic */ int b;
            public final /* synthetic */ CloudIOFile c;
            public final /* synthetic */ CloudDataType d;
            public final /* synthetic */ int e;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudIOScheduler.this.lambda$stopTransferFile$2(this.b, this.c, this.d, this.e);
            }
        }, true);
    }

    public void transferFile(CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOFileListener cloudIOFileListener) {
        dv3.a(new pj3(0, this, cloudIOFile, cloudDataType, cloudIOFileListener), CloudOifaceBindHelper.isOifaceBind(cloudIOFile));
    }

    private CloudIOScheduler() {
        this.context = null;
        this.cloudIOFileListenerMgr = new CloudIOFileListenerMgr();
        this.executingCloudIOFileTaskMap = new ConcurrentHashMap();
    }

    public void delete(String str) {
        dv3.a(new nj3(0, this, str), true);
    }

    public void deleteAllImpl(CloudDataType cloudDataType) {
        CloudDataBase k = CloudDataBase.k(cloudDataType);
        int b = k.f().b().g().b();
        CloudIOLogger.i(TAG, "deleteAllImpl cloudFileResult:" + b + "," + cloudDataType);
        int b2 = k.i().b();
        CloudIOLogger.i(TAG, "deleteAllImpl cloudSliceFileResult:" + b2 + "," + cloudDataType);
        CloudDownloadCacheUtil.deleteAllDownloadCacheFile(tsb.b);
    }

    private void deleteModuleImpl(String str, String str2) {
        CloudIOLogger.i(TAG, "deleteModuleImpl1 module:" + str);
        lambda$stopByModule$3(str, 1, 0);
        CloudDataType.forEach(new CloudDataType.CloudDataTypeAction(str, str2) { // from class: com.oplus.aiunit.vision.wj3
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // com.heytap.cloudkit.libsync.service.CloudDataType.CloudDataTypeAction
            public final void forEach(CloudDataType cloudDataType) {
                CloudIOScheduler.this.lambda$deleteModuleImpl$13(this.b, this.c, cloudDataType);
            }
        });
    }

    public void delete(String str, String str2) {
        dv3.a(new Runnable(str, str2) { // from class: com.oplus.aiunit.vision.qj3
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudIOScheduler.this.lambda$delete$12(this.b, this.c);
            }
        }, true);
    }

    /* renamed from: deleteModuleImpl */
    public void lambda$deleteModuleImpl$13(String str, String str2, CloudDataType cloudDataType) {
        CloudDataBase k = CloudDataBase.k(cloudDataType);
        for (CloudIOFile cloudIOFile : k.f().b().g().q(str, str2)) {
            CloudDownloadCacheUtil.deleteDownloadCacheFile(this.context, cloudIOFile);
            int d = k.i().d(cloudIOFile.getId());
            CloudIOLogger.i(TAG, "deleteModuleImpl2 module:" + str + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + cloudDataType + ", cloudSliceFileCount:" + d);
        }
        int D = k.f().b().g().D(str, str2);
        CloudIOLogger.i(TAG, "deleteModuleImpl3 module:" + str + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + cloudDataType + ", cloudIOFileCount:" + D);
    }

    /* renamed from: deleteModuleImpl */
    public void lambda$deleteModuleImpl$11(String str, CloudDataType cloudDataType) {
        CloudDataBase k = CloudDataBase.k(cloudDataType);
        for (CloudIOFile cloudIOFile : k.f().b().g().t(str)) {
            CloudDownloadCacheUtil.deleteDownloadCacheFile(this.context, cloudIOFile);
            int d = k.i().d(cloudIOFile.getId());
            CloudIOLogger.i(TAG, "deleteModuleImpl2 module:" + str + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + cloudDataType + ", cloudSliceFileCount:" + d);
        }
        int z = k.f().b().g().z(str);
        CloudIOLogger.i(TAG, "deleteModuleImpl3 module:" + str + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + cloudDataType + ", cloudIOFileCount:" + z);
    }
}
