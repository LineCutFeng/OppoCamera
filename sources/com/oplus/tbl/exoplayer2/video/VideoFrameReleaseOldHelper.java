package com.oplus.tbl.exoplayer2.video;

import android.annotation.TargetApi;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.Log;
import com.oplus.tbl.exoplayer2.util.Util;

/* loaded from: classes5.dex */
public final class VideoFrameReleaseOldHelper {
    private static final double DEFAULT_DISPLAY_REFRESH_RATE = -1.0d;
    private static final float DEFAULT_PLAYBACK_SPEED_RATE = 1.0f;
    private static final long MAX_ALLOWED_ADJUSTMENT_NS = 20000000;
    private static final float MAX_INTERVAL_FPS = 1.0f;
    private static final int MINIMUM_FRAMES_WITHOUT_SYNC_TO_CLEAR_SURFACE_FRAME_RATE = 30;
    private static final long MINIMUM_MATCHING_FRAME_DURATION_FOR_HIGH_CONFIDENCE_NS = 5000000000L;
    private static final float MINIMUM_MEDIA_FRAME_RATE_CHANGE_FOR_UPDATE_HIGH_CONFIDENCE = 0.02f;
    private static final float MINIMUM_MEDIA_FRAME_RATE_CHANGE_FOR_UPDATE_LOW_CONFIDENCE = 1.0f;
    private static final String TAG = "VideoFrameReleaseOldHelper";
    private static final long VSYNC_OFFSET_PERCENTAGE = 80;
    private static final long VSYNC_SAMPLE_UPDATE_PERIOD_MS = 500;
    private double currentDisplayRefreshRate;
    @Nullable
    private final DefaultDisplayListener displayListener;
    private float formatFrameRate;
    private long frameIndex;
    private final FixedFrameRateEstimator frameRateEstimator = new FixedFrameRateEstimator();
    private long lastAdjustedFrameIndex;
    private long lastAdjustedReleaseTimeNs;
    private long lastSnappedTimeNs;
    private long pendingLastAdjustedFrameIndex;
    private long pendingLastAdjustedReleaseTimeNs;
    private long pendingLastSnappedTimeNs;
    private float playbackSpeed;
    private boolean started;
    @Nullable
    private Surface surface;
    private float surfaceMediaFrameRate;
    private float surfacePlaybackFrameRate;
    private long vsyncDurationNs;
    private long vsyncOffsetNs;
    @Nullable
    private final VSyncSampler vsyncSampler;
    @Nullable
    private final WindowManager windowManager;

    /* loaded from: classes5.dex */
    public static final class VSyncSampler implements Choreographer.FrameCallback, Handler.Callback {
        private static final int CREATE_CHOREOGRAPHER = 0;
        private static final VSyncSampler INSTANCE = new VSyncSampler();
        private static final int MSG_ADD_OBSERVER = 1;
        private static final int MSG_REMOVE_OBSERVER = 2;
        private Choreographer choreographer;
        private final HandlerThread choreographerOwnerThread;
        private final Handler handler;
        private int observerCount;
        public volatile long sampledVsyncTimeNs = -9223372036854775807L;

        private VSyncSampler() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.choreographerOwnerThread = handlerThread;
            handlerThread.start();
            Handler createHandler = Util.createHandler(handlerThread.getLooper(), this);
            this.handler = createHandler;
            createHandler.sendEmptyMessage(0);
        }

        private void addObserverInternal() {
            int i = this.observerCount + 1;
            this.observerCount = i;
            if (i == 1) {
                ((Choreographer) Assertions.checkNotNull(this.choreographer)).postFrameCallback(this);
            }
        }

        private void createChoreographerInstanceInternal() {
            this.choreographer = Choreographer.getInstance();
        }

        public static VSyncSampler getInstance() {
            return INSTANCE;
        }

        private void removeObserverInternal() {
            int i = this.observerCount - 1;
            this.observerCount = i;
            if (i == 0) {
                ((Choreographer) Assertions.checkNotNull(this.choreographer)).removeFrameCallback(this);
                this.sampledVsyncTimeNs = -9223372036854775807L;
            }
        }

        public void addObserver() {
            this.handler.sendEmptyMessage(1);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            this.sampledVsyncTimeNs = j;
            ((Choreographer) Assertions.checkNotNull(this.choreographer)).postFrameCallbackDelayed(this, 500);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                createChoreographerInstanceInternal();
                return true;
            } else if (i == 1) {
                addObserverInternal();
                return true;
            } else if (i != 2) {
                return false;
            } else {
                removeObserverInternal();
                return true;
            }
        }

        public void removeObserver() {
            this.handler.sendEmptyMessage(2);
        }
    }

    public VideoFrameReleaseOldHelper(@Nullable Context context) {
        DefaultDisplayListener defaultDisplayListener = null;
        if (context != null) {
            context = context.getApplicationContext();
            this.windowManager = (WindowManager) context.getSystemService("window");
        } else {
            this.windowManager = null;
        }
        if (this.windowManager != null) {
            this.displayListener = Util.SDK_INT >= 17 ? maybeBuildDefaultDisplayListenerV17((Context) Assertions.checkNotNull(context)) : defaultDisplayListener;
            this.vsyncSampler = VSyncSampler.getInstance();
        } else {
            this.displayListener = null;
            this.vsyncSampler = null;
        }
        this.vsyncDurationNs = -9223372036854775807L;
        this.vsyncOffsetNs = -9223372036854775807L;
        this.currentDisplayRefreshRate = DEFAULT_DISPLAY_REFRESH_RATE;
        this.formatFrameRate = -1.0f;
        this.playbackSpeed = 1.0f;
    }

    private static boolean adjustmentAllowed(long j, long j2) {
        if (Math.abs(j - j2) <= MAX_ALLOWED_ADJUSTMENT_NS) {
            return true;
        }
        return false;
    }

    private void clearSurfaceFrameRate() {
        Surface surface;
        if (Util.SDK_INT >= 30 && (surface = this.surface) != null && this.surfacePlaybackFrameRate != 0.0f) {
            this.surfacePlaybackFrameRate = 0.0f;
            setSurfaceFrameRateV30(surface, 0.0f);
        }
    }

    private static long closestVsync(long j, long j2, long j3) {
        long j4;
        long j5 = (((j - j2) / j3) * j3) + j2;
        if (j <= j5) {
            j4 = j5 - j3;
        } else {
            j4 = j5;
            j5 = j3 + j5;
        }
        if (j5 - j < j - j4) {
            return j5;
        }
        return j4;
    }

    private boolean deviceNeedsReadjustSnappedTimeNsWorkaround() {
        String str = Util.MODEL;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1935441649:
                if (str.equals("PHY110")) {
                    c = 0;
                    break;
                }
                break;
            case -1935411858:
                if (str.equals("PHZ110")) {
                    c = 1;
                    break;
                }
                break;
            case -1934160636:
                if (str.equals("PJF110")) {
                    c = 2;
                    break;
                }
                break;
            case -1933356279:
                if (str.equals("PKB110")) {
                    c = 3;
                    break;
                }
                break;
            case -1931836938:
                if (str.equals("PLV110")) {
                    c = 4;
                    break;
                }
                break;
            case -1931807147:
                if (str.equals("PLW110")) {
                    c = 5;
                    break;
                }
                break;
            case 1691573122:
                if (str.equals("CPH2625")) {
                    c = 6;
                    break;
                }
                break;
            case 1691573211:
                if (str.equals("CPH2651")) {
                    c = 7;
                    break;
                }
                break;
            case 1691575009:
                if (str.equals("CPH2811")) {
                    c = '\b';
                    break;
                }
                break;
            case 1691575011:
                if (str.equals("CPH2813")) {
                    c = '\t';
                    break;
                }
                break;
            case 2048147134:
                if (str.equals("RMX3851")) {
                    c = '\n';
                    break;
                }
                break;
            case 2048148001:
                if (str.equals("RMX3920")) {
                    c = 11;
                    break;
                }
                break;
            case 2048148002:
                if (str.equals("RMX3921")) {
                    c = '\f';
                    break;
                }
                break;
            case 2048148194:
                if (str.equals("RMX3987")) {
                    c = '\r';
                    break;
                }
                break;
            case 2048148195:
                if (str.equals("RMX3988")) {
                    c = 14;
                    break;
                }
                break;
            case 2048148196:
                if (str.equals("RMX3989")) {
                    c = 15;
                    break;
                }
                break;
            case 2048148218:
                if (str.equals("RMX3990")) {
                    c = 16;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case '\b':
            case '\t':
            case '\n':
            case 11:
            case '\f':
            case '\r':
            case 14:
            case 15:
            case 16:
                return true;
            default:
                return false;
        }
    }

    private long doReadjustSnappedTimeNsWorkaround(long j, long j2, long j3) {
        boolean z;
        long j4;
        long closestVsync;
        long closestVsync2;
        boolean z2 = false;
        if (Math.abs(((double) this.formatFrameRate) - this.currentDisplayRefreshRate) <= 1.0d) {
            z = true;
        } else {
            z = false;
        }
        if (Math.abs(((double) (this.formatFrameRate * 2.0f)) - this.currentDisplayRefreshRate) <= 1.0d) {
            z2 = true;
        }
        String str = Util.MODEL;
        if (str.equals("PHY110") || str.equals("PHZ110") || str.equals("CPH2625")) {
            if (this.playbackSpeed == 1.0f) {
                long j5 = this.lastSnappedTimeNs;
                if (j5 != -1) {
                    long j6 = j - j5;
                    if (z) {
                        if (j6 == 0) {
                            long j7 = this.vsyncDurationNs;
                            j4 = closestVsync(j2 + j7, j3, j7);
                        } else {
                            long j8 = this.vsyncDurationNs;
                            if (j6 == j8 * 2) {
                                j4 = closestVsync(j2 - j8, j3, j8);
                            }
                        }
                        this.pendingLastSnappedTimeNs = j4;
                    } else if (z2) {
                        long j9 = this.vsyncDurationNs;
                        double d = (double) j6;
                        if (((double) j9) * 0.5d <= d && d <= ((double) j9) * 1.5d) {
                            j4 = closestVsync(j2 + j9, j3, j9);
                        } else if (((double) j9) * 2.5d < d) {
                            j4 = closestVsync(j2 - j9, j3, j9);
                        }
                        this.pendingLastSnappedTimeNs = j4;
                    }
                }
            }
            j4 = j;
            this.pendingLastSnappedTimeNs = j4;
        } else {
            j4 = j;
        }
        if (str.equals("PJF110")) {
            if (this.playbackSpeed == 1.0f) {
                long j10 = this.lastSnappedTimeNs;
                if (j10 != -1) {
                    long j11 = j4 - j10;
                    if (z) {
                        double d2 = (double) j11;
                        long j12 = this.vsyncDurationNs;
                        if (d2 >= ((double) j12) * 2.5d && d2 < ((double) j12) * 3.5d) {
                            j4 = closestVsync(j2 - j12, j3, j12);
                        }
                    }
                }
            }
            this.pendingLastSnappedTimeNs = j4;
        }
        if (str.equals("RMX3851")) {
            if (this.playbackSpeed == 1.0f) {
                long j13 = this.lastSnappedTimeNs;
                if (j13 != -1) {
                    long j14 = j4 - j13;
                    if (z2) {
                        long j15 = this.vsyncDurationNs;
                        double d3 = (double) j14;
                        if (((double) j15) * 0.5d <= d3 && d3 <= ((double) j15) * 1.5d) {
                            j4 = closestVsync(j2 + j15, j3, j15);
                        } else if (((double) j15) * 2.5d <= d3 && d3 < ((double) j15) * 10.5d) {
                            j4 = closestVsync(j2 - (((long) (((int) ((d3 - (((double) j15) * 2.5d)) / ((double) j15))) + 1)) * j15), j3, j15);
                        }
                    }
                }
            }
            this.pendingLastSnappedTimeNs = j4;
        }
        if (str.equals("RMX3987") || str.equals("RMX3988") || str.equals("RMX3989") || str.equals("RMX3990") || str.equals("RMX3920") || str.equals("RMX3921") || str.equals("CPH2651") || str.equals("PKB110")) {
            if (this.playbackSpeed == 1.0f) {
                long j16 = this.lastSnappedTimeNs;
                if (j16 != -1) {
                    long j17 = j4 - j16;
                    if (z) {
                        if (j17 == 0) {
                            long j18 = this.vsyncDurationNs;
                            closestVsync2 = closestVsync(j2 + j18, j3, j18);
                        } else {
                            long j19 = this.vsyncDurationNs;
                            if (j17 == j19 * 2) {
                                closestVsync2 = closestVsync(j2 - j19, j3, j19);
                            }
                        }
                        j4 = closestVsync2;
                    }
                }
            }
            this.pendingLastSnappedTimeNs = j4;
        }
        if (str.equals("PLV110") || str.equals("PLW110") || str.equals("CPH2811") || str.equals("CPH2813")) {
            if (this.playbackSpeed == 1.0f) {
                long j20 = this.lastSnappedTimeNs;
                if (j20 != -1) {
                    long j21 = j4 - j20;
                    if (z) {
                        long j22 = this.vsyncDurationNs;
                        if (((double) j21) > ((double) j22) * 1.8d && j21 <= j22 * 2) {
                            closestVsync = closestVsync(j2 - (j21 - j22), j3, j22);
                            j4 = closestVsync;
                        }
                    } else if (z2) {
                        long j23 = this.vsyncDurationNs;
                        if (((double) j21) > ((double) j23) * 2.8d && j21 <= 3 * j23) {
                            closestVsync = closestVsync(j2 - (j21 - (j23 * 2)), j3, j23);
                            j4 = closestVsync;
                        }
                    }
                }
            }
            this.pendingLastSnappedTimeNs = j4;
        }
        return j4;
    }

    @Nullable
    @RequiresApi(17)
    private DefaultDisplayListener maybeBuildDefaultDisplayListenerV17(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService(IndexProtocol.CONFIG_DISPLAY);
        if (displayManager == null) {
            return null;
        }
        return new DefaultDisplayListener(displayManager);
    }

    private void resetAdjustment() {
        this.frameIndex = 0;
        this.lastAdjustedFrameIndex = -1;
        this.pendingLastAdjustedFrameIndex = -1;
        this.lastSnappedTimeNs = -1;
        this.pendingLastSnappedTimeNs = -1;
    }

    @RequiresApi(30)
    private static void setSurfaceFrameRateV30(Surface surface, float f) {
        int i;
        if (f == 0.0f) {
            i = 0;
        } else {
            i = 1;
        }
        try {
            surface.setFrameRate(f, i);
        } catch (IllegalStateException e) {
            Log.e(TAG, "Failed to call Surface.setFrameRate", e);
        }
    }

    /* access modifiers changed from: private */
    public void updateDefaultDisplayRefreshRateParams() {
        Display defaultDisplay = ((WindowManager) Assertions.checkNotNull(this.windowManager)).getDefaultDisplay();
        if (defaultDisplay != null) {
            double refreshRate = (double) defaultDisplay.getRefreshRate();
            long j = (long) (1.0E9d / refreshRate);
            this.vsyncDurationNs = j;
            this.vsyncOffsetNs = (j * VSYNC_OFFSET_PERCENTAGE) / 100;
            this.currentDisplayRefreshRate = refreshRate;
            return;
        }
        Log.w(TAG, "Unable to query display refresh rate");
        this.vsyncDurationNs = -9223372036854775807L;
        this.vsyncOffsetNs = -9223372036854775807L;
        this.currentDisplayRefreshRate = DEFAULT_DISPLAY_REFRESH_RATE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x005c, code lost:
        if (java.lang.Math.abs(r0 - r7.surfaceMediaFrameRate) >= r1) goto L_0x006c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x005f, code lost:
        r6 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x006a, code lost:
        if (r7.frameRateEstimator.getFramesWithoutSyncCount() >= 30) goto L_0x006c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void updateSurfaceMediaFrameRate() {
        /*
            r7 = this;
            int r0 = com.oplus.tbl.exoplayer2.util.Util.SDK_INT
            r1 = 30
            if (r0 < r1) goto L_0x0073
            android.view.Surface r0 = r7.surface
            if (r0 != 0) goto L_0x000c
            goto L_0x0073
        L_0x000c:
            com.oplus.tbl.exoplayer2.video.FixedFrameRateEstimator r0 = r7.frameRateEstimator
            boolean r0 = r0.isSynced()
            if (r0 == 0) goto L_0x001b
            com.oplus.tbl.exoplayer2.video.FixedFrameRateEstimator r0 = r7.frameRateEstimator
            float r0 = r0.getFrameRate()
            goto L_0x001d
        L_0x001b:
            float r0 = r7.formatFrameRate
        L_0x001d:
            float r2 = r7.surfaceMediaFrameRate
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 != 0) goto L_0x0024
            return
        L_0x0024:
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r4 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L_0x0061
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 == 0) goto L_0x0061
            com.oplus.tbl.exoplayer2.video.FixedFrameRateEstimator r1 = r7.frameRateEstimator
            boolean r1 = r1.isSynced()
            if (r1 == 0) goto L_0x0049
            com.oplus.tbl.exoplayer2.video.FixedFrameRateEstimator r1 = r7.frameRateEstimator
            long r1 = r1.getMatchingFrameDurationSumNs()
            r3 = 5000000000(0x12a05f200, double:2.470328229E-314)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 < 0) goto L_0x0049
            r1 = r6
            goto L_0x004a
        L_0x0049:
            r1 = r5
        L_0x004a:
            if (r1 == 0) goto L_0x0050
            r1 = 1017370378(0x3ca3d70a, float:0.02)
            goto L_0x0052
        L_0x0050:
            r1 = 1065353216(0x3f800000, float:1.0)
        L_0x0052:
            float r2 = r7.surfaceMediaFrameRate
            float r2 = r0 - r2
            float r2 = java.lang.Math.abs(r2)
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 < 0) goto L_0x005f
            goto L_0x006c
        L_0x005f:
            r6 = r5
            goto L_0x006c
        L_0x0061:
            if (r4 == 0) goto L_0x0064
            goto L_0x006c
        L_0x0064:
            com.oplus.tbl.exoplayer2.video.FixedFrameRateEstimator r2 = r7.frameRateEstimator
            int r2 = r2.getFramesWithoutSyncCount()
            if (r2 < r1) goto L_0x005f
        L_0x006c:
            if (r6 == 0) goto L_0x0073
            r7.surfaceMediaFrameRate = r0
            r7.updateSurfacePlaybackFrameRate(r5)
        L_0x0073:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbl.exoplayer2.video.VideoFrameReleaseOldHelper.updateSurfaceMediaFrameRate():void");
    }

    private void updateSurfacePlaybackFrameRate(boolean z) {
        Surface surface;
        float f;
        if (Util.SDK_INT >= 30 && (surface = this.surface) != null) {
            if (this.started) {
                float f2 = this.surfaceMediaFrameRate;
                if (f2 != -1.0f) {
                    f = f2 * this.playbackSpeed;
                    if (!z || this.surfacePlaybackFrameRate != f) {
                        this.surfacePlaybackFrameRate = f;
                        setSurfaceFrameRateV30(surface, f);
                    }
                    return;
                }
            }
            f = 0.0f;
            if (!z) {
            }
            this.surfacePlaybackFrameRate = f;
            setSurfaceFrameRateV30(surface, f);
        }
    }

    public long adjustReleaseTime(long j) {
        if (this.lastAdjustedFrameIndex != -1 && this.frameRateEstimator.isSynced()) {
            long frameDurationNs = this.lastAdjustedReleaseTimeNs + ((long) (((float) ((this.frameIndex - this.lastAdjustedFrameIndex) * this.frameRateEstimator.getFrameDurationNs())) / this.playbackSpeed));
            if (adjustmentAllowed(j, frameDurationNs)) {
                j = frameDurationNs;
            } else {
                resetAdjustment();
            }
        }
        this.pendingLastAdjustedFrameIndex = this.frameIndex;
        this.pendingLastAdjustedReleaseTimeNs = j;
        VSyncSampler vSyncSampler = this.vsyncSampler;
        if (vSyncSampler == null || this.vsyncDurationNs == -9223372036854775807L) {
            return j;
        }
        long j2 = vSyncSampler.sampledVsyncTimeNs;
        if (j2 == -9223372036854775807L) {
            return j;
        }
        long closestVsync = closestVsync(j, j2, this.vsyncDurationNs);
        if (deviceNeedsReadjustSnappedTimeNsWorkaround()) {
            closestVsync = doReadjustSnappedTimeNsWorkaround(closestVsync, j, j2);
        }
        return closestVsync - this.vsyncOffsetNs;
    }

    @TargetApi(17)
    public void onDisabled() {
        if (this.windowManager != null) {
            DefaultDisplayListener defaultDisplayListener = this.displayListener;
            if (defaultDisplayListener != null) {
                defaultDisplayListener.unregister();
            }
            ((VSyncSampler) Assertions.checkNotNull(this.vsyncSampler)).removeObserver();
        }
    }

    @TargetApi(17)
    public void onEnabled() {
        if (this.windowManager != null) {
            ((VSyncSampler) Assertions.checkNotNull(this.vsyncSampler)).addObserver();
            DefaultDisplayListener defaultDisplayListener = this.displayListener;
            if (defaultDisplayListener != null) {
                defaultDisplayListener.register();
            }
            updateDefaultDisplayRefreshRateParams();
        }
    }

    public void onFormatChanged(float f) {
        this.formatFrameRate = f;
        this.frameRateEstimator.reset();
        updateSurfaceMediaFrameRate();
    }

    public void onNextFrame(long j) {
        long j2 = this.pendingLastAdjustedFrameIndex;
        if (j2 != -1) {
            this.lastAdjustedFrameIndex = j2;
            this.lastAdjustedReleaseTimeNs = this.pendingLastAdjustedReleaseTimeNs;
            this.lastSnappedTimeNs = this.pendingLastSnappedTimeNs;
        }
        this.frameIndex++;
        this.frameRateEstimator.onNextFrame(j * 1000);
        updateSurfaceMediaFrameRate();
    }

    public void onPlaybackSpeed(float f) {
        this.playbackSpeed = f;
        resetAdjustment();
        updateSurfacePlaybackFrameRate(false);
    }

    public void onPositionReset() {
        resetAdjustment();
    }

    public void onStarted() {
        this.started = true;
        resetAdjustment();
        updateSurfacePlaybackFrameRate(false);
    }

    public void onStopped() {
        this.started = false;
        clearSurfaceFrameRate();
    }

    public void onSurfaceChanged(@Nullable Surface surface) {
        if (this.surface != surface) {
            clearSurfaceFrameRate();
            this.surface = surface;
            updateSurfacePlaybackFrameRate(true);
        }
    }

    @RequiresApi(17)
    /* loaded from: classes5.dex */
    public final class DefaultDisplayListener implements DisplayManager.DisplayListener {
        private final DisplayManager displayManager;

        public DefaultDisplayListener(DisplayManager displayManager) {
            this.displayManager = displayManager;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            if (i == 0) {
                VideoFrameReleaseOldHelper.this.updateDefaultDisplayRefreshRateParams();
            }
        }

        public void register() {
            this.displayManager.registerDisplayListener(this, Util.createHandlerForCurrentLooper());
        }

        public void unregister() {
            this.displayManager.unregisterDisplayListener(this);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }
    }
}
