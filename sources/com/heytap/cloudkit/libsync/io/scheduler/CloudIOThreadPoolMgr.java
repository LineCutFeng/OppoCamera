package com.heytap.cloudkit.libsync.io.scheduler;

import androidx.annotation.NonNull;
import com.heytap.cloudkit.libcommon.bean.io.CloudIOType;
import com.heytap.cloudkit.libcommon.config.CloudConfig;
import com.heytap.cloudkit.libsync.io.CloudIOConfig;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.dv3;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.tsb;
import com.oplus.aiunit.vision.zm3;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public class CloudIOThreadPoolMgr {
    private static final String TAG = "CloudIOThreadPoolMgr";
    private static ThreadPoolExecutor defaultIoFileThreadExecutor;
    private static ThreadPoolExecutor defaultThumbIoFileThreadExecutor;
    private static final Map<String, ThreadPoolExecutor> parallelFileThreadPool = new HashMap();

    private CloudIOThreadPoolMgr() {
    }

    public static boolean executeIoFileRunnable(CloudIOFile cloudIOFile, @NonNull Runnable runnable) {
        CloudIOComparator cloudIOComparator = new CloudIOComparator();
        zm3 cloudModuleParallelConfig = CloudIOConfig.getCloudModuleParallelConfig(cloudIOFile);
        int maxWaitQueueFileCount = CloudIOConfig.getMaxWaitQueueFileCount(cloudIOFile);
        if (isDownloadThumb(cloudIOFile)) {
            return executeThumbIoFileRunnable(runnable, maxWaitQueueFileCount, cloudIOComparator);
        }
        if (cloudModuleParallelConfig == null) {
            return executeIoFileRunnableByDefault(runnable, CloudIOConfig.getMaxParallelFileCount(), maxWaitQueueFileCount, cloudIOComparator);
        }
        ThreadPoolExecutor threadPoolExecutor = getThreadPoolExecutor(cloudIOFile, 0, cloudIOComparator);
        int size = threadPoolExecutor.getQueue().size();
        if (maxWaitQueueFileCount <= threadPoolExecutor.getQueue().size()) {
            el3.b(TAG, "executeIoRunnable module:" + cloudIOFile.getModule() + ", maxQueueCount:" + maxWaitQueueFileCount + "<= currentQueueSize:" + size);
            return false;
        }
        threadPoolExecutor.execute(runnable);
        return true;
    }

    private static boolean executeIoFileRunnableByDefault(@NonNull Runnable runnable, int i, int i2, Comparator<? extends Runnable> comparator) {
        initIOExecutor(i, comparator);
        int size = defaultIoFileThreadExecutor.getQueue().size();
        if (i2 <= defaultIoFileThreadExecutor.getQueue().size()) {
            el3.b(TAG, "executeIoRunnable maxQueueCount:" + i2 + "<= currentQueueSize:" + size);
            return false;
        }
        defaultIoFileThreadExecutor.execute(runnable);
        return true;
    }

    private static boolean executeThumbIoFileRunnable(@NonNull Runnable runnable, int i, Comparator<? extends Runnable> comparator) {
        int i2;
        if (defaultThumbIoFileThreadExecutor == null) {
            CloudConfig cloudConfig = tsb.c;
            if (cloudConfig == null) {
                i2 = 2;
            } else {
                i2 = Math.min(cloudConfig.getParallelThumbFileCount(), Runtime.getRuntime().availableProcessors());
            }
            el3.h(TAG, "executeThumbIoFileRunnable threadCount:" + i2);
            defaultThumbIoFileThreadExecutor = new dv3.g(i2, i2, TimeUnit.SECONDS, new PriorityBlockingQueue(11, comparator), new dv3.f("ThumbIOFile"), new dv3.e());
        }
        int size = defaultThumbIoFileThreadExecutor.getQueue().size();
        if (i <= defaultThumbIoFileThreadExecutor.getQueue().size()) {
            el3.b(TAG, "executeThumbIoFileRunnable maxQueueCount:" + i + "<= currentQueueSize:" + size);
            return false;
        }
        defaultThumbIoFileThreadExecutor.execute(runnable);
        return true;
    }

    private static ThreadPoolExecutor getThreadPoolExecutor(CloudIOFile cloudIOFile, int i, Comparator<? extends Runnable> comparator) {
        String moduleAndIOTypeKey = CloudConfig.getModuleAndIOTypeKey(cloudIOFile.getModule(), cloudIOFile.getType());
        Map<String, ThreadPoolExecutor> map = parallelFileThreadPool;
        ThreadPoolExecutor threadPoolExecutor = map.get(moduleAndIOTypeKey);
        if (threadPoolExecutor != null) {
            return threadPoolExecutor;
        }
        dv3.g gVar = new dv3.g(i, i, TimeUnit.SECONDS, new PriorityBlockingQueue(11, comparator), new dv3.f("ModuleIOFile"), new dv3.e());
        map.put(moduleAndIOTypeKey, gVar);
        return gVar;
    }

    private static void initIOExecutor(int i, Comparator<? super Runnable> comparator) {
        if (defaultIoFileThreadExecutor == null) {
            defaultIoFileThreadExecutor = new dv3.g(i, i, TimeUnit.SECONDS, new PriorityBlockingQueue(11, comparator), new dv3.f("IOFile"), new dv3.e());
        }
    }

    public static boolean isDownloadThumb(CloudIOFile cloudIOFile) {
        if (cloudIOFile.getType() != CloudIOType.DOWNLOAD.getType() || cloudIOFile.getCloudThumbInfo() == null || cloudIOFile.getCloudThumbInfo().isEmpty()) {
            return false;
        }
        return true;
    }

    public static boolean removeIoFileRunnable(CloudIOFile cloudIOFile, @NonNull Runnable runnable) {
        zm3 cloudModuleParallelConfig = CloudIOConfig.getCloudModuleParallelConfig(cloudIOFile);
        if (isDownloadThumb(cloudIOFile)) {
            return removeThumbIoFileRunnable(runnable);
        }
        if (cloudModuleParallelConfig == null) {
            return removeIoFileRunnableByDefault(runnable);
        }
        return removeIoFileRunnableByModule(cloudIOFile, runnable);
    }

    private static boolean removeIoFileRunnableByDefault(@NonNull Runnable runnable) {
        ThreadPoolExecutor threadPoolExecutor = defaultIoFileThreadExecutor;
        if (threadPoolExecutor == null) {
            return false;
        }
        return threadPoolExecutor.remove(runnable);
    }

    private static boolean removeIoFileRunnableByModule(CloudIOFile cloudIOFile, @NonNull Runnable runnable) {
        ThreadPoolExecutor threadPoolExecutor = parallelFileThreadPool.get(CloudConfig.getModuleAndIOTypeKey(cloudIOFile.getModule(), cloudIOFile.getType()));
        if (threadPoolExecutor == null) {
            return false;
        }
        return threadPoolExecutor.remove(runnable);
    }

    private static boolean removeThumbIoFileRunnable(@NonNull Runnable runnable) {
        ThreadPoolExecutor threadPoolExecutor = defaultThumbIoFileThreadExecutor;
        if (threadPoolExecutor == null) {
            return false;
        }
        return threadPoolExecutor.remove(runnable);
    }
}
