package com.oplus.tblplayer.managers;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.tji;
import com.oplus.aiunit.vision.yxh;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.tblplayer.Constants;
import com.oplus.tblplayer.IMediaPlayer;
import com.oplus.tblplayer.utils.CommonUtil;
import com.oplus.tblplayer.utils.LogUtil;

/* loaded from: classes10.dex */
public class SlowMotionManager {
    public static int INVALID_FPS;
    private static final int SLOW_MOTION_INTERNAL_MS;
    private static final int SLOW_MOTION_STATUS_NEED_STOP;
    private static final int SLOW_MOTION_STATUS_RUNNING;
    private static final int SLOW_MOTION_STATUS_STOPPED;
    private static final String TAG;
    private IMediaPlayer player;
    private long realDuration;
    private float realFps;
    private long slowDuration;
    private int slowFps;
    private float timesOfSlows;
    private SlowMotionInfo[] slowIfs = new SlowMotionInfo[2];
    private int slowInfoLen = 0;
    private boolean isHsr = false;
    private boolean isSlow = false;
    private int status = 2;
    private Handler handler = new Handler(getLooper());
    private Runnable updatePlaybackRateAction = new tji(this, 13);

    /* loaded from: classes10.dex */
    public static class SlowMotionInfo {
        private long end;
        private long slowEnd;
        private long slowStart;
        private long start;

        public SlowMotionInfo() {
        }

        public long getDiff(long j, boolean z) {
            if (z) {
                long j2 = this.start;
                if (j <= j2) {
                    return 0;
                }
                long j3 = this.end;
                if (j <= j3) {
                    return j - j2;
                }
                return j3 - j2;
            }
            long j4 = this.slowStart;
            if (j < j4) {
                return 0;
            }
            if (j <= j4 || j > this.slowEnd) {
                return this.slowEnd - j4;
            }
            return j - j4;
        }

        public long getEnd() {
            return this.end;
        }

        public long getSlowEnd() {
            return this.slowEnd;
        }

        public long getSlowStart() {
            return this.slowStart;
        }

        public long getStart() {
            return this.start;
        }

        public boolean isInside(long j, boolean z) {
            if (z) {
                if (j < this.start || j >= this.end) {
                    return false;
                }
                return true;
            } else if (j < this.slowStart || j >= this.slowEnd) {
                return false;
            } else {
                return true;
            }
        }

        public SlowMotionInfo(long j, long j2, long j3, float f) {
            this.start = j;
            this.end = j2;
            long j4 = j3 + j;
            this.slowStart = j4;
            this.slowEnd = (long) ((((float) (j2 - j)) * f) + ((float) j4));
        }
    }

    public SlowMotionManager(IMediaPlayer iMediaPlayer, int i, float f) {
        this.slowFps = i;
        this.realFps = f;
        this.player = iMediaPlayer;
    }

    public static SlowMotionManager create(Context context, IMediaPlayer iMediaPlayer, String str, float f, int i, long j) {
        if (!CommonUtil.isSlowMotionHsr(str) || i <= 0 || j <= 0) {
            LogUtil.e(TAG, "title = " + str + ", realFps = " + f + ", duration = " + j);
            return null;
        }
        SlowMotionManager slowMotionManager = new SlowMotionManager(iMediaPlayer, i, f);
        if (!slowMotionManager.parseHsrInfo(str, j)) {
            return null;
        }
        return slowMotionManager;
    }

    private boolean needToSlow(long j, boolean z) {
        for (int i = 0; i < this.slowInfoLen; i++) {
            if (this.slowIfs[i].isInside(j, z)) {
                return true;
            }
        }
        return false;
    }

    public void updatePlaybackRateTask() {
        if (this.status == 2) {
            LogUtil.d(TAG, "need to stop slow");
            this.player.setVolume(1.0f);
            this.player.setPlaybackRate(1.0f);
            return;
        }
        long currentPosition = this.player.getCurrentPosition();
        if (!this.isSlow && needToSlow(currentPosition, false)) {
            LogUtil.d(TAG, "need to slow, pos: " + currentPosition);
            this.player.setVolume(0.0f);
            this.player.setPlaybackRate(1.0f / this.timesOfSlows);
            this.isSlow = true;
        } else if (this.isSlow && !needToSlow(currentPosition, false)) {
            LogUtil.d(TAG, "need to real, pos: " + currentPosition);
            this.player.setVolume(1.0f);
            this.player.setPlaybackRate(1.0f);
            this.isSlow = false;
        }
        this.handler.postDelayed(this.updatePlaybackRateAction, 10);
    }

    public long adaptPosition(long j, boolean z) {
        long j2;
        if (!this.isHsr) {
            return j;
        }
        if (z && j >= this.slowDuration) {
            return this.realDuration;
        }
        if (!z && j >= this.realDuration) {
            return this.slowDuration;
        }
        long j3 = 0;
        for (int i = 0; i < this.slowInfoLen; i++) {
            j3 += this.slowIfs[i].getDiff(j, !z);
        }
        if (z) {
            long j4 = (long) (((float) j) - ((1.0f - (1.0f / this.timesOfSlows)) * ((float) j3)));
            j2 = this.realDuration;
            if (j4 < j2) {
                return j4;
            }
        } else {
            float f = this.timesOfSlows;
            long a2 = (long) kw5.a(f, 1.0f, (float) j3, (float) j);
            j2 = this.slowDuration;
            if (a2 < j2) {
                return a2;
            }
        }
        return j2;
    }

    public Looper getLooper() {
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            return myLooper;
        }
        return Looper.getMainLooper();
    }

    public boolean parseHsrInfo(String str, long j) {
        if (this.realFps == ((float) INVALID_FPS)) {
            String substring = str.substring(str.indexOf(Constants.SLOW_MOTION_HSR_HEAD), str.indexOf(EventType.EventAssociationExtra.JOINT));
            LogUtil.d(TAG, "parseHsrInfo: hsrPrefixTitle = " + substring);
            String substring2 = substring.substring(16);
            this.realFps = (float) Integer.parseInt(substring2);
            StringBuilder a2 = yxh.a("Parse fps form title is ", substring2, ", realFps: ");
            a2.append(this.realFps);
            LogUtil.d(TAG, a2.toString());
        }
        this.timesOfSlows = this.realFps / ((float) this.slowFps);
        LogUtil.d(TAG, "timesOfSlows: " + this.timesOfSlows);
        boolean z = true;
        String[] split = str.substring(str.indexOf(EventType.EventAssociationExtra.JOINT) + 1).split(",");
        long[] jArr = new long[4];
        int i = 0;
        while (i < split.length && i < 4) {
            StringBuilder a3 = be8.a("sHsrInfo[", i, "]: ");
            a3.append(split[i]);
            LogUtil.d(TAG, a3.toString());
            jArr[i] = Long.parseLong(split[i]);
            i++;
        }
        long j2 = jArr[0];
        if (j2 >= 0 && j2 < j) {
            long j3 = jArr[1];
            if (j3 > j2) {
                long min = Math.min(j3, j);
                SlowMotionInfo[] slowMotionInfoArr = this.slowIfs;
                int i2 = this.slowInfoLen;
                this.slowInfoLen = i2 + 1;
                slowMotionInfoArr[i2] = new SlowMotionInfo(j2, min, 0, this.timesOfSlows);
            }
        }
        long j4 = jArr[2];
        if (j4 >= jArr[1] && j4 < j) {
            long j5 = jArr[3];
            if (j5 > j4) {
                long min2 = Math.min(j5, j);
                SlowMotionInfo[] slowMotionInfoArr2 = this.slowIfs;
                int i3 = this.slowInfoLen;
                this.slowInfoLen = i3 + 1;
                slowMotionInfoArr2[i3] = new SlowMotionInfo(j4, min2, ((slowMotionInfoArr2[0].getSlowEnd() - this.slowIfs[0].getSlowStart()) - this.slowIfs[0].getEnd()) + this.slowIfs[0].getStart(), this.timesOfSlows);
            }
        }
        LogUtil.d(TAG, "slowInfoLen: " + this.slowInfoLen);
        this.realDuration = j;
        this.slowDuration = j;
        for (int i4 = 0; i4 < this.slowInfoLen; i4++) {
            this.slowDuration = ((this.slowIfs[i4].getSlowEnd() - this.slowIfs[i4].getSlowStart()) - this.slowIfs[i4].getEnd()) + this.slowIfs[i4].getStart() + this.slowDuration;
        }
        LogUtil.d(TAG, "realDuration: " + this.realDuration + ", slowDuration: " + this.slowDuration);
        if (this.slowInfoLen <= 0) {
            z = false;
        }
        this.isHsr = z;
        return z;
    }

    public void resetSlowMotionInfo() {
        this.slowIfs = null;
        this.isHsr = false;
        this.isSlow = false;
        this.slowInfoLen = 0;
        this.status = 2;
        this.slowFps = 30;
        this.realFps = 30.0f;
    }

    public void start() {
        if (this.isHsr) {
            if (this.status != 2) {
                this.status = 0;
                return;
            }
            this.status = 0;
            this.handler.postDelayed(this.updatePlaybackRateAction, 10);
        }
    }

    public void stop() {
        if (this.isHsr) {
            resetSlowMotionInfo();
        }
    }
}
