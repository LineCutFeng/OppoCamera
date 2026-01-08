package com.oplus.tbl.exoplayer2.video;

import com.oplus.tbl.exoplayer2.util.Log;

/* loaded from: classes5.dex */
public class VideoDropFrameManager implements DropFrameManager {
    private static final String TAG = "VideoDropFrameManager";
    private static final float UNSET_FPS = -1.0f;
    public static final int VIDEO_DROP_FRAME_POLICY_FORCE_120FPS = 6;
    public static final int VIDEO_DROP_FRAME_POLICY_FORCE_24FPS = 1;
    public static final int VIDEO_DROP_FRAME_POLICY_FORCE_30FPS = 2;
    public static final int VIDEO_DROP_FRAME_POLICY_FORCE_60FPS = 4;
    public static final int VIDEO_DROP_FRAME_POLICY_FORCE_90FPS = 5;
    public static final int VIDEO_DROP_FRAME_POLICY_FORCE_HALF_FPS = 3;
    public static final int VIDEO_DROP_FRAME_POLICY_NONE = 0;
    private int dropFramePolicy = 0;
    private float realFps = -1.0f;
    private float dstFps = -1.0f;
    private long lastRenderIndex = -1;
    private long willRenderIndex = -1;

    private void updateDstFpsInternal() {
        float f = this.realFps;
        if (f <= 0.0f) {
            Log.d(TAG, "UpdateDstFpsInternal invalid realFps:" + this.realFps);
            return;
        }
        switch (this.dropFramePolicy) {
            case 1:
                if (f > 24.0f) {
                    this.dstFps = 24.0f;
                    return;
                }
                return;
            case 2:
                if (f > 31.0f) {
                    this.dstFps = 30.0f;
                    return;
                }
                return;
            case 3:
                this.dstFps = f / 2.0f;
                return;
            case 4:
                if (f > 61.0f) {
                    this.dstFps = 60.0f;
                    return;
                }
                return;
            case 5:
                if (f > 91.0f) {
                    this.dstFps = 90.0f;
                    return;
                }
                return;
            case 6:
                if (f > 121.0f) {
                    this.dstFps = 120.0f;
                    return;
                }
                return;
            default:
                this.dstFps = -1.0f;
                return;
        }
    }

    @Override // com.oplus.tbl.exoplayer2.video.DropFrameManager
    public long adjustPresentTimeUs(long j) {
        if (this.dropFramePolicy != 0) {
            float f = this.realFps;
            if (f > 0.0f) {
                float f2 = this.dstFps;
                if (f2 > 0.0f && f > f2) {
                    return (long) (((float) ((Math.round((((double) j) * ((double) f2)) / 1000000.0d) * 1000) * 1000)) / this.dstFps);
                }
            }
        }
        return j;
    }

    @Override // com.oplus.tbl.exoplayer2.video.DropFrameManager
    public boolean canRender(long j) {
        float f = this.realFps;
        if (f <= 0.0f) {
            return true;
        }
        float f2 = this.dstFps;
        if (f2 <= 0.0f) {
            return true;
        }
        switch (this.dropFramePolicy) {
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
                if (f <= f2) {
                    return true;
                }
                long round = Math.round((((double) j) * ((double) f2)) / 1000000.0d);
                this.willRenderIndex = round;
                if (round != this.lastRenderIndex) {
                    return true;
                }
                return false;
            case 3:
                if (Math.round((((double) j) * ((double) f)) / 1000000.0d) % 2 == 0) {
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    @Override // com.oplus.tbl.exoplayer2.video.DropFrameManager
    public void doRender() {
        this.lastRenderIndex = this.willRenderIndex;
    }

    @Override // com.oplus.tbl.exoplayer2.video.DropFrameManager
    public void initialize(int i) {
        Log.d(TAG, "Initialize policy:" + i);
        if (i == this.dropFramePolicy) {
            Log.d(TAG, "initialize with same policy:" + i);
            return;
        }
        this.dstFps = -1.0f;
        this.dropFramePolicy = i;
        this.willRenderIndex = -1;
        this.lastRenderIndex = -1;
        updateDstFpsInternal();
    }

    @Override // com.oplus.tbl.exoplayer2.video.DropFrameManager
    public boolean isAvailable() {
        if (this.dropFramePolicy == 0 || this.dstFps == -1.0f) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.tbl.exoplayer2.video.DropFrameManager
    public void setRealFps(float f) {
        if (f <= 0.0f || f == this.realFps) {
            Log.d(TAG, "SetRealFps invalid fps:" + f);
            return;
        }
        this.realFps = f;
        this.dstFps = -1.0f;
        updateDstFpsInternal();
    }
}
