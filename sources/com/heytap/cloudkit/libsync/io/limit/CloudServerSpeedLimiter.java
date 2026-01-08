package com.heytap.cloudkit.libsync.io.limit;

import com.oplus.aiunit.vision.mu7;

/* loaded from: classes6.dex */
public class CloudServerSpeedLimiter implements ICloudSpeedLimiter {
    private double limitPercent = 1.0d;
    private long limitToTs;

    @Override // com.heytap.cloudkit.libsync.io.limit.ICloudSpeedLimiter
    public String getType() {
        return CloudSpeedLimitType.SERVER.type;
    }

    @Override // com.heytap.cloudkit.libsync.io.limit.ICloudSpeedLimiter
    public boolean isLimit() {
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.limitToTs;
        if (j <= 0 || j <= currentTimeMillis) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            this.limitPercent = 1.0d;
        }
        return z;
    }

    @Override // com.heytap.cloudkit.libsync.io.limit.ICloudSpeedLimiter
    public double limitPercent() {
        return this.limitPercent;
    }

    @Override // com.heytap.cloudkit.libsync.io.limit.ICloudSpeedLimiter
    public long limitToTs() {
        return this.limitToTs;
    }

    @Override // com.heytap.cloudkit.libsync.io.limit.ICloudSpeedLimiter
    public void setLimitPercent(double d) {
        this.limitPercent = d;
    }

    @Override // com.heytap.cloudkit.libsync.io.limit.ICloudSpeedLimiter
    public void setLimitToTs(long j) {
        this.limitToTs = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CloudServerSpeedLimiter{isLimit=");
        sb.append(isLimit());
        sb.append(", limitPercent=");
        sb.append(this.limitPercent);
        sb.append(", limitToTs=");
        return mu7.a(sb, this.limitToTs, '}');
    }

    @Override // com.heytap.cloudkit.libsync.io.limit.ICloudSpeedLimiter
    public void setLimit(boolean z) {
    }
}
