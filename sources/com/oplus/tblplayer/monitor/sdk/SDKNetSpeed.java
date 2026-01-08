package com.oplus.tblplayer.monitor.sdk;

import android.os.Process;
import com.oplus.tblplayer.utils.NetSpeedUtil;

/* loaded from: classes10.dex */
public class SDKNetSpeed {
    private long lastTotalRxBytes = 0;
    private long lastTimeStamp = 0;

    public SDKNetSpeed() {
        resetInternal();
    }

    private void resetInternal() {
        this.lastTimeStamp = System.currentTimeMillis();
        this.lastTotalRxBytes = NetSpeedUtil.getTotalRxBytes(Process.myUid());
    }

    public long getNetSpeed() {
        long totalRxBytes = NetSpeedUtil.getTotalRxBytes(Process.myUid());
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.lastTimeStamp;
        if (j <= 0) {
            return 0;
        }
        long j2 = ((totalRxBytes - this.lastTotalRxBytes) * 1000) / j;
        this.lastTimeStamp = currentTimeMillis;
        this.lastTotalRxBytes = totalRxBytes;
        return j2;
    }

    public void reset() {
        resetInternal();
    }
}
