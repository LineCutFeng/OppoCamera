package com.oplus.tbl.exoplayer2;

import com.oplus.aiunit.vision.mu7;

/* loaded from: classes11.dex */
public class BufferingStuckResult {
    public static final int BUFFERING_STUCK_BUFFERING_TIME_OVER_MAX_THRESHOLD = 4;
    public static final int BUFFERING_STUCK_BUFFERING_TIME_OVER_MIN_THRESHOLD = 3;
    public static final int BUFFERING_STUCK_NONE = 0;
    public static final int BUFFERING_STUCK_TOTAL_BUFFERING_COUNT_OVER = 1;
    public static final int BUFFERING_STUCK_TOTAL_BUFFERING_TIME_OVER = 2;
    public long stuckDurationMs;
    public long stuckTimeMs;
    public int stuckType;

    public BufferingStuckResult(int i, long j, long j2) {
        this.stuckType = i;
        this.stuckTimeMs = j;
        this.stuckDurationMs = j2;
    }

    public static BufferingStuckResult createResult(int i, long j, long j2) {
        return new BufferingStuckResult(i, j, j2);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BufferingStuckResult{stuckType=");
        sb.append(this.stuckType);
        sb.append(", stuckTimeMs=");
        sb.append(this.stuckTimeMs);
        sb.append(", stuckDurationMs=");
        return mu7.a(sb, this.stuckDurationMs, '}');
    }
}
