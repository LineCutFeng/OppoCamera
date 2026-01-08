package com.heytap.cloudkit.libcommon.config;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes6.dex */
public class CloudIOProgressConfig {
    public long minLargeFileTimeInterval;
    public double minLargeFileUpdateProgress;
    public long minSmallFileTimeInterval;
    public double minSmallFileUpdateProgress;

    public CloudIOProgressConfig(double d, long j, double d2, long j2) {
        this.minSmallFileUpdateProgress = d;
        this.minSmallFileTimeInterval = j;
        this.minLargeFileUpdateProgress = d2;
        this.minLargeFileTimeInterval = j2;
    }

    public CloudIOProgressConfig() {
        this.minSmallFileUpdateProgress = 0.5d;
        this.minSmallFileTimeInterval = 500;
        this.minLargeFileUpdateProgress = 0.5d;
        this.minLargeFileTimeInterval = 1000;
    }
}
