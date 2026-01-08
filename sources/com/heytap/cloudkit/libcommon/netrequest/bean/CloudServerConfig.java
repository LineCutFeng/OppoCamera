package com.heytap.cloudkit.libcommon.netrequest.bean;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.heytap.cloudkit.libcommon.config.CloudConfig;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.mu7;
import com.oplus.aiunit.vision.tsb;
import com.oplus.aiunit.vision.yxh;
import java.util.List;

@Keep
/* loaded from: classes6.dex */
public class CloudServerConfig {
    public static final int REPORT_MIN_COUNT = 300;
    public String albumDNS;
    public int batchUploadCount;
    public ClientForbidden clientForbidden;
    public ClientQps clientLogQps;
    public ClientQps clientQps;
    @SerializedName("fullRecoveryBatchSize")
    private List<CloudFullRecoveryBatchConfig> cloudFullRecoveryBatchConfigs;
    public Gzip gzip;
    public int maxIoIdleConnections;
    public int parallelSliceCount;
    public String payH5Url;
    public long stateCacheTtlMillSeconds;
    public int switchRecheckSize;
    public int switchRecheckTime;
    public a tokenChecker;
    private final String TAG = "CloudServerConfig";
    public boolean isReport = true;
    public int minUploadCount = 300;
    public boolean shutdownSyncService = false;
    public boolean temporaryShutDown = false;
    public int maxLogCheckReportInOneDay = -1;
    public boolean isDiskWriteSync = true;
    public boolean isCheckFileMd5 = false;

    @Keep
    /* loaded from: classes6.dex */
    public static class ClientForbidden {
        public long endTime;
        public long startTime;

        public String toString() {
            StringBuilder sb = new StringBuilder("ClientForbidden{startTime=");
            sb.append(this.startTime);
            sb.append(", endTime=");
            return mu7.a(sb, this.endTime, '}');
        }
    }

    @Keep
    /* loaded from: classes6.dex */
    public static class ClientQps {
        public int count;
        public long time;

        public String toString() {
            StringBuilder sb = new StringBuilder("ClientQps{time=");
            sb.append(this.time);
            sb.append(", count=");
            return kj1.a(sb, this.count, '}');
        }
    }

    @Keep
    /* loaded from: classes6.dex */
    public static class Gzip {
        public boolean enable;
        public long size;

        public String toString() {
            StringBuilder sb = new StringBuilder("Gzip{enable=");
            sb.append(this.enable);
            sb.append(", size=");
            return mu7.a(sb, this.size, '}');
        }
    }

    /* loaded from: classes6.dex */
    public static class a {
    }

    public int getFullRecoveryBatchSize(String str) {
        List<CloudFullRecoveryBatchConfig> list;
        if (TextUtils.isEmpty(str) || (list = this.cloudFullRecoveryBatchConfigs) == null || list.isEmpty()) {
            StringBuilder a2 = yxh.a("getFullRecoveryBatchSize empty module:", str, ", ");
            a2.append(this.cloudFullRecoveryBatchConfigs);
            el3.h("CloudServerConfig", a2.toString());
            return -1;
        }
        CloudConfig cloudConfig = tsb.c;
        if (cloudConfig == null || cloudConfig.getAppId() == null) {
            el3.b("CloudServerConfig", "getCloudConfig is null or appId is null");
            return -1;
        }
        String appId = tsb.c.getAppId();
        for (CloudFullRecoveryBatchConfig cloudFullRecoveryBatchConfig : this.cloudFullRecoveryBatchConfigs) {
            if (appId.equals(cloudFullRecoveryBatchConfig.getAppId()) && str.equals(cloudFullRecoveryBatchConfig.getContainer())) {
                if (cloudFullRecoveryBatchConfig.getBatchSize() > 0) {
                    return cloudFullRecoveryBatchConfig.getBatchSize();
                }
                el3.b("CloudServerConfig", "getFullRecoveryBatchSize cloudFullRecoveryBatchConfig 0 " + cloudFullRecoveryBatchConfig);
                return -1;
            }
        }
        return -1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CloudServerConfig{payH5Url='");
        sb.append(this.payH5Url);
        sb.append("', albumDNS='");
        sb.append(this.albumDNS);
        sb.append("', switchRecheckSize=");
        sb.append(this.switchRecheckSize);
        sb.append(", switchRecheckTime=");
        sb.append(this.switchRecheckTime);
        sb.append(", clientQps=");
        sb.append(this.clientQps);
        sb.append(", clientLogQps=");
        sb.append(this.clientLogQps);
        sb.append(", clientForbidden=");
        sb.append(this.clientForbidden);
        sb.append(", isReport=");
        sb.append(this.isReport);
        sb.append(", minUploadCount=");
        sb.append(this.minUploadCount);
        sb.append(", batchUploadCount=");
        sb.append(this.batchUploadCount);
        sb.append(", gzip=");
        sb.append(this.gzip);
        sb.append(", parallelSliceCount=");
        sb.append(this.parallelSliceCount);
        sb.append(", maxIoIdleConnections=");
        sb.append(this.maxIoIdleConnections);
        sb.append(", shutdownSyncService=");
        sb.append(this.shutdownSyncService);
        sb.append(", temporaryShutDown=");
        sb.append(this.temporaryShutDown);
        sb.append(", tokenChecker=null, fullRecoveryBatchSize=");
        return irl.a(sb, this.cloudFullRecoveryBatchConfigs, '}');
    }
}
