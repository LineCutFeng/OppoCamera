package com.heytap.cloudkit.libsync.io.limit;

/* access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public interface ICloudSpeedLimiter {
    String getType();

    boolean isLimit();

    double limitPercent();

    long limitToTs();

    void setLimit(boolean z);

    void setLimitPercent(double d);

    void setLimitToTs(long j);
}
