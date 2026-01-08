package com.oplus.tbl.exoplayer2;

import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.mu7;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes11.dex */
public class StreamingStuckResult {
    public static final int TYPE_NORMAL_REPORT = 0;
    public static final int TYPE_RECEIVE_STUCK = 1;
    public static final int TYPE_RENDER_STUCK = 2;
    public long presentationTimeUs;
    public long receiveFrameAverageTimeMs;
    public int receiveFrameCountLastTime;
    public long renderFrameAverageTimeMs;
    public int renderFrameCountLastTime;
    public long stuckDurationMs;
    public long stuckTimeMs;
    public int stuckType;

    private StreamingStuckResult(int i, long j, long j2, long j3, long j4, int i2, long j5, int i3) {
        this.stuckType = i;
        this.stuckTimeMs = j;
        this.stuckDurationMs = j2;
        this.presentationTimeUs = j3;
        this.receiveFrameAverageTimeMs = j4;
        this.receiveFrameCountLastTime = i2;
        this.renderFrameAverageTimeMs = j5;
        this.renderFrameCountLastTime = i3;
    }

    public static StreamingStuckResult createNormalResult(long j, int i, long j2, int i2) {
        return new StreamingStuckResult(0, 0, 0, 0, j, i, j2, i2);
    }

    public static StreamingStuckResult createStuckResult(int i, long j, long j2, long j3) {
        return new StreamingStuckResult(i, j, j2, j3, 0, 0, 0, 0);
    }

    public String stuckTypeToString(int i) {
        if (i == 0) {
            return "Normal report";
        }
        if (i == 1) {
            return "Receive stuck";
        }
        if (i != 2) {
            return "Unexpected value";
        }
        return "Render stuck";
    }

    public String timeFormatToString(long j) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date(j));
    }

    public String toString() {
        if (this.stuckType == 0) {
            StringBuilder sb = new StringBuilder("StreamingStuckResult{stuckType=");
            sb.append(stuckTypeToString(this.stuckType));
            sb.append(", receiveFrameAverageTimeMs= ");
            sb.append(this.receiveFrameAverageTimeMs);
            sb.append(", receiveFrameCountLastTime= ");
            sb.append(this.receiveFrameCountLastTime);
            sb.append(", renderFrameAverageTimeMs= ");
            sb.append(this.renderFrameAverageTimeMs);
            sb.append(", renderFrameCountLastTime= ");
            return kj1.a(sb, this.renderFrameCountLastTime, '}');
        }
        StringBuilder sb2 = new StringBuilder("StreamingStuckResult{stuckType=");
        sb2.append(stuckTypeToString(this.stuckType));
        sb2.append(", stuckTimeMs=");
        sb2.append(timeFormatToString(this.stuckTimeMs));
        sb2.append(", stuckDurationMs=");
        sb2.append(this.stuckDurationMs);
        sb2.append(", pts=");
        return mu7.a(sb2, this.presentationTimeUs, '}');
    }
}
