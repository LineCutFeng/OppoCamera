package com.heytap.cloudkit.libcommon.config;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.n6a;
import com.oplus.aiunit.vision.zm3;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Keep
/* loaded from: classes6.dex */
public class CloudConfig {
    public static final int DEFAULT_PARALLEL_FILE_COUNT = 2;
    public static final int MAX_PARALLEL_FILE_COUNT = 4;
    public static final int MAX_PARALLEL_SLICE_COUNT = 4;
    private String appId;
    private String appKey;
    private String appPkgId;
    private String appSecretKey;
    private final Application application;
    private final n6a cloudConsoleLogProvider;
    private Map<String, zm3> cloudModuleParallelConfigMap;
    private final CloudRepeatFileConfig cloudRepeatFileConfig;
    private List<String> cloudSupportRegionList;
    private CloudLogLevel consoleLogLevel;
    private final boolean enableHttp;
    private final boolean enableRequestNet;
    private CloudEnv env;
    private final int expiredDay;
    private final CloudIOProgressConfig ioProgressConfig;
    private boolean isWriteLogFile;
    private int maxWaitFileCount;
    private long minAvailableLocalSpace;
    private Set<String> moduleDownloadStorageInternalDirSet;
    private int parallelFileCount;
    private int parallelSliceCount;
    private int parallelThumbFileCount;
    private final int uploadBufferSize;

    public static String getModuleAndIOTypeKey(String str, int i) {
        StringBuffer stringBuffer = new StringBuffer(str);
        stringBuffer.append("_");
        stringBuffer.append(i);
        return stringBuffer.toString();
    }

    public String getAppId() {
        return this.appId;
    }

    public String getAppKey() {
        return this.appKey;
    }

    public String getAppPkgId() {
        return this.appPkgId;
    }

    public String getAppSecretKey() {
        return this.appSecretKey;
    }

    public Application getApplication() {
        return this.application;
    }

    public n6a getCloudConsoleLogProvider() {
        return null;
    }

    public zm3 getCloudModuleParallelConfig(String str, int i) {
        return this.cloudModuleParallelConfigMap.get(getModuleAndIOTypeKey(str, i));
    }

    public CloudRepeatFileConfig getCloudRepeatFileConfig() {
        return this.cloudRepeatFileConfig;
    }

    public List<String> getCloudSupportRegionList() {
        return this.cloudSupportRegionList;
    }

    public CloudLogLevel getConsoleLogLevel() {
        return this.consoleLogLevel;
    }

    public CloudEnv getEnv() {
        return this.env;
    }

    public int getExpiredDay() {
        return this.expiredDay;
    }

    public CloudIOProgressConfig getIoProgressConfig() {
        return this.ioProgressConfig;
    }

    public int getMaxWaitFileCount() {
        return this.maxWaitFileCount;
    }

    public long getMinAvailableLocalSpace() {
        return this.minAvailableLocalSpace;
    }

    public Set<String> getModuleDownloadStorageInDataDirSet() {
        return this.moduleDownloadStorageInternalDirSet;
    }

    public int getParallelFileCount() {
        return this.parallelFileCount;
    }

    public int getParallelSliceCount() {
        return this.parallelSliceCount;
    }

    public int getParallelThumbFileCount() {
        return this.parallelThumbFileCount;
    }

    public int getUploadBufferSize() {
        return this.uploadBufferSize;
    }

    public boolean isEnableHttp() {
        return this.enableHttp;
    }

    public boolean isEnableRequestNet() {
        return this.enableRequestNet;
    }

    public boolean isWriteLogFile() {
        return this.isWriteLogFile;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setAppKey(String str) {
        this.appKey = str;
    }

    public void setAppPkgId(String str) {
        this.appPkgId = str;
    }

    public void setAppSecretKey(String str) {
        this.appSecretKey = str;
    }

    public void setEnv(CloudEnv cloudEnv) {
        this.env = cloudEnv;
    }

    public void setMaxWaitFileCount(int i) {
        this.maxWaitFileCount = i;
    }

    public void setParallelFileCount(int i) {
        this.parallelFileCount = i;
    }

    public void setParallelSliceCount(int i) {
        this.parallelSliceCount = i;
    }

    private CloudConfig(Builder builder) {
        this.cloudModuleParallelConfigMap = new HashMap();
        this.appId = builder.appId;
        this.appPkgId = builder.appPkgId;
        this.appKey = builder.appKey;
        this.appSecretKey = builder.appSecretKey;
        this.env = builder.env;
        this.consoleLogLevel = builder.consoleCloudLogLevel;
        this.application = builder.application;
        this.parallelFileCount = builder.parallelFileCount;
        this.parallelThumbFileCount = builder.parallelThumbFileCount;
        this.parallelSliceCount = builder.parallelSliceCount;
        this.maxWaitFileCount = builder.maxWaitFileCount;
        this.minAvailableLocalSpace = builder.minAvailableLocalSpace;
        this.enableRequestNet = builder.enableRequestNet;
        this.enableHttp = builder.enableHttp;
        this.isWriteLogFile = builder.isWriteLogFile;
        builder.getClass();
        this.cloudRepeatFileConfig = builder.cloudRepeatFileConfig;
        this.expiredDay = builder.expiredDay;
        this.cloudSupportRegionList = builder.cloudSupportRegionList;
        this.uploadBufferSize = builder.uploadBufferSize;
        this.cloudModuleParallelConfigMap = builder.cloudModuleParallelConfigMap;
        this.moduleDownloadStorageInternalDirSet = builder.moduleDownloadStorageInternalDirSet;
        this.ioProgressConfig = builder.cloudIOProgressConfig;
    }

    @Keep
    /* loaded from: classes6.dex */
    public static class Builder {
        private static final String TAG = "CloudConfig";
        private String appId;
        private String appKey;
        private String appPkgId;
        private String appSecretKey;
        private final Application application;
        private n6a cloudConsoleLogProvider;
        private List<String> cloudSupportRegionList;
        private boolean enableHttp;
        private boolean enableRequestNet;
        private CloudEnv env;
        private int uploadBufferSize;
        private CloudLogLevel consoleCloudLogLevel = CloudLogLevel.LEVEL_NONE;
        private int parallelFileCount = 2;
        private int parallelThumbFileCount = 4;
        private int parallelSliceCount = 4;
        private int maxWaitFileCount = 100;
        private long minAvailableLocalSpace = 2147483648L;
        private CloudRepeatFileConfig cloudRepeatFileConfig = CloudRepeatFileConfig.getDefault();
        private boolean isWriteLogFile = true;
        private int expiredDay = 3;
        private final Map<String, zm3> cloudModuleParallelConfigMap = new HashMap();
        private final HashSet<String> moduleDownloadStorageInternalDirSet = new HashSet<>();
        private CloudIOProgressConfig cloudIOProgressConfig = new CloudIOProgressConfig();

        public Builder(Application application) {
            this.application = application;
        }

        public Builder addCloudModuleParallelConfig(zm3 zm3) {
            zm3.getClass();
            throw null;
        }

        public CloudConfig build() {
            if (TextUtils.isEmpty(this.appId)) {
                throw new IllegalArgumentException("appId must mot be null or empty");
            } else if (TextUtils.isEmpty(this.appPkgId)) {
                throw new IllegalArgumentException("appPkgId must mot be null or empty");
            } else if (TextUtils.isEmpty(this.appKey)) {
                throw new IllegalArgumentException("appKey must mot be null or empty");
            } else if (!TextUtils.isEmpty(this.appSecretKey)) {
                List<String> list = this.cloudSupportRegionList;
                if (list == null || list.isEmpty()) {
                    throw new IllegalArgumentException("cloud support region list must mot be null or empty");
                }
                if (this.env == null) {
                    this.env = CloudEnv.RELEASE;
                }
                return new CloudConfig(this);
            } else {
                throw new IllegalArgumentException("appSecretKey must mot be null or empty");
            }
        }

        public Builder setAppId(String str) {
            this.appId = str;
            return this;
        }

        public Builder setAppKey(String str) {
            this.appKey = str;
            return this;
        }

        public Builder setAppPkgId(String str) {
            this.appPkgId = str;
            return this;
        }

        public Builder setAppSecretKey(String str) {
            this.appSecretKey = str;
            return this;
        }

        public Builder setCloudIOProgressConfig(CloudIOProgressConfig cloudIOProgressConfig) {
            this.cloudIOProgressConfig = cloudIOProgressConfig;
            return this;
        }

        public Builder setCloudSupportRegionList(List<String> list) {
            this.cloudSupportRegionList = list;
            return this;
        }

        public Builder setConsoleLogLevel(CloudLogLevel cloudLogLevel) {
            this.consoleCloudLogLevel = cloudLogLevel;
            return this;
        }

        public Builder setEnableHttp(boolean z) {
            this.enableHttp = z;
            return this;
        }

        public Builder setEnableRequestNet(boolean z) {
            this.enableRequestNet = z;
            return this;
        }

        public Builder setEnv(CloudEnv cloudEnv) {
            this.env = cloudEnv;
            Log.i(TAG, "setEnv:" + cloudEnv.toString());
            return this;
        }

        public Builder setFileExpiredDay(int i) {
            this.expiredDay = i;
            return this;
        }

        public Builder setMaxWaitFileCount(int i) {
            this.maxWaitFileCount = i;
            Log.i(TAG, "setMaxWaitFileCount maxWaitFileCount:" + i);
            return this;
        }

        public Builder setMinAvailableLocalSpace(long j) {
            this.minAvailableLocalSpace = j;
            return this;
        }

        public Builder setModuleStorageInternalDir(String str) {
            this.moduleDownloadStorageInternalDirSet.add(str);
            return this;
        }

        public Builder setParallelFileCount(int i) {
            this.parallelFileCount = i;
            if (i > 4) {
                el3.b(TAG, "setParallelFileCount please set parallelFileCount < 4 for memory");
            }
            Log.i(TAG, "setParallelFileCount parallelFileCount:" + i);
            return this;
        }

        public Builder setParallelSliceCount(int i) {
            this.parallelSliceCount = i;
            if (i > 4) {
                el3.b(TAG, "setParallelSliceCount please set parallelSliceCount < 4 for memory");
            }
            Log.i(TAG, "setParallelFileCount parallelFileCount:" + this.parallelFileCount);
            return this;
        }

        public Builder setParallelThumbFileCount(int i) {
            this.parallelThumbFileCount = i;
            Log.i(TAG, "setParallelFileCount parallelFileCount:" + i);
            return this;
        }

        public Builder setRepeatFileInOneDayConfig(CloudRepeatFileConfig cloudRepeatFileConfig) {
            this.cloudRepeatFileConfig = cloudRepeatFileConfig;
            return this;
        }

        public Builder setUploadBufferSize(int i) {
            this.uploadBufferSize = i;
            Log.i(TAG, "setUploadBufferSize uploadBufferSize:" + i);
            return this;
        }

        public Builder setWriteLogFile(boolean z) {
            this.isWriteLogFile = z;
            return this;
        }

        public Builder setCloudConsoleLogProvider(n6a n6a) {
            return this;
        }
    }
}
