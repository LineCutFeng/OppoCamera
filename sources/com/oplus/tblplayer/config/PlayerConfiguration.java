package com.oplus.tblplayer.config;

import com.oplus.tblplayer.Constants;

/* loaded from: classes9.dex */
public class PlayerConfiguration {
    public static final PlayerConfiguration DEFAULT = new Builder().build();
    public final boolean activeReportModeEnabled;
    public final long allowedVideoJoiningTimeMs;
    public final int bufferForPlaybackAfterRebufferMs;
    public final int bufferForPlaybackMs;
    public final long detachSurfaceTimeOutMs;
    public final boolean deviceVolumeControlEnabled;
    public final boolean encryptDataSourceEnabled;
    public final int exoTsExtractorTimestampSearchBytes;
    public final boolean highPerformanceEnabled;
    public final boolean loadBufferConfigEnable;
    public final boolean lowMemoryModeEnabled;
    public final int mExtractorMode;
    public final int mRendererMode;
    public final boolean mSubtitleEnabled;
    public final int mVideoSoftRenderMode;
    public final int maxBufferMs;
    public final int minBufferMs;
    public final boolean oplusVPPFilterEnabled;
    public final boolean retryWithHttpUrl;
    public final boolean videoEffectModeEnabled;

    /* loaded from: classes9.dex */
    public static final class Builder {
        boolean activeReportModeEnabled;
        int bufferForPlaybackAfterRebufferMs;
        int bufferForPlaybackMs;
        long detachSurfaceTimeOutMs;
        boolean deviceVolumeControlEnabled;
        boolean encryptDataSourceEnabled;
        int exoTsExtractorTimestampSearchBytes;
        boolean highPerformanceEnabled;
        boolean loadBufferConfigEnable;
        boolean lowMemoryModeEnabled;
        long mAllowedVideoJoiningTimeMs;
        private int mExtractorMode;
        private int mRendererMode;
        boolean mSubtitleEnabled;
        private int mVideoSoftRenderMode;
        int maxBufferMs;
        int minBufferMs;
        boolean oplusVPPFilterEnabled;
        boolean retryWithHttpUrl;
        boolean videoEffectModeEnabled;

        public PlayerConfiguration build() {
            return new PlayerConfiguration(this);
        }

        public Builder setActiveReportModeEnabled(boolean z) {
            this.activeReportModeEnabled = z;
            return this;
        }

        public Builder setAllowedVideoJoiningTimeMs(long j) {
            this.mAllowedVideoJoiningTimeMs = j;
            return this;
        }

        public Builder setBufferForPlaybackAfterRebufferMs(int i) {
            this.bufferForPlaybackAfterRebufferMs = i;
            return this;
        }

        public Builder setBufferForPlaybackMs(int i) {
            this.bufferForPlaybackMs = i;
            return this;
        }

        public Builder setDetachSurfaceTimeOutMs(long j) {
            this.detachSurfaceTimeOutMs = j;
            return this;
        }

        public Builder setDeviceVolumeControlEnabled(boolean z) {
            this.deviceVolumeControlEnabled = z;
            return this;
        }

        public Builder setExtractorMode(int i) {
            this.mExtractorMode = i;
            return this;
        }

        public Builder setHighPerformanceEnabled(boolean z) {
            this.highPerformanceEnabled = z;
            return this;
        }

        public Builder setLoadBufferConfigEnable(boolean z) {
            this.loadBufferConfigEnable = z;
            return this;
        }

        public Builder setLowMemoryModeEnabled(boolean z) {
            this.lowMemoryModeEnabled = z;
            return this;
        }

        public Builder setMaxBufferMs(int i) {
            this.maxBufferMs = i;
            return this;
        }

        public Builder setMinBufferMs(int i) {
            this.minBufferMs = i;
            return this;
        }

        public Builder setOplusVPPFilterEnabled(boolean z) {
            this.oplusVPPFilterEnabled = z;
            return this;
        }

        public Builder setRendererMode(int i) {
            this.mRendererMode = i;
            return this;
        }

        public Builder setRetryWithHttpUrl(boolean z) {
            this.retryWithHttpUrl = z;
            return this;
        }

        public Builder setSubtitleEnabled(boolean z) {
            this.mSubtitleEnabled = z;
            return this;
        }

        public Builder setTBLEncryptDataSourceEnabled(boolean z) {
            this.encryptDataSourceEnabled = z;
            return this;
        }

        public Builder setTsExtractorTimestampSearchBytes(int i) {
            this.exoTsExtractorTimestampSearchBytes = i;
            return this;
        }

        public Builder setVideoEffectModeEnabled(boolean z) {
            this.videoEffectModeEnabled = z;
            return this;
        }

        public Builder setVideoSoftRenderMode(int i) {
            this.mVideoSoftRenderMode = i;
            return this;
        }

        public Builder() {
            this.mRendererMode = 0;
            this.mExtractorMode = 0;
            this.mVideoSoftRenderMode = 0;
            this.highPerformanceEnabled = false;
            this.oplusVPPFilterEnabled = false;
            this.lowMemoryModeEnabled = false;
            this.activeReportModeEnabled = false;
            this.encryptDataSourceEnabled = false;
            this.loadBufferConfigEnable = false;
            this.retryWithHttpUrl = false;
            this.maxBufferMs = 50000;
            this.minBufferMs = 50000;
            this.bufferForPlaybackMs = 500;
            this.bufferForPlaybackAfterRebufferMs = 5000;
            this.videoEffectModeEnabled = false;
            this.deviceVolumeControlEnabled = false;
            this.detachSurfaceTimeOutMs = 2000;
            this.exoTsExtractorTimestampSearchBytes = Constants.DEFAULT_TBL_INCREASED_TS_SEARCH_BYTES;
            this.mSubtitleEnabled = false;
            this.mAllowedVideoJoiningTimeMs = 5000;
        }

        private Builder(PlayerConfiguration playerConfiguration) {
            this.mRendererMode = playerConfiguration.mRendererMode;
            this.mExtractorMode = playerConfiguration.mExtractorMode;
            this.highPerformanceEnabled = playerConfiguration.highPerformanceEnabled;
            this.oplusVPPFilterEnabled = playerConfiguration.oplusVPPFilterEnabled;
            this.lowMemoryModeEnabled = playerConfiguration.lowMemoryModeEnabled;
            this.activeReportModeEnabled = playerConfiguration.activeReportModeEnabled;
            this.encryptDataSourceEnabled = playerConfiguration.encryptDataSourceEnabled;
            this.retryWithHttpUrl = playerConfiguration.retryWithHttpUrl;
            this.loadBufferConfigEnable = playerConfiguration.loadBufferConfigEnable;
            this.maxBufferMs = playerConfiguration.maxBufferMs;
            this.minBufferMs = playerConfiguration.minBufferMs;
            this.bufferForPlaybackMs = playerConfiguration.bufferForPlaybackMs;
            this.bufferForPlaybackAfterRebufferMs = playerConfiguration.bufferForPlaybackAfterRebufferMs;
            this.videoEffectModeEnabled = playerConfiguration.videoEffectModeEnabled;
            this.deviceVolumeControlEnabled = playerConfiguration.deviceVolumeControlEnabled;
            this.detachSurfaceTimeOutMs = playerConfiguration.detachSurfaceTimeOutMs;
            this.exoTsExtractorTimestampSearchBytes = playerConfiguration.exoTsExtractorTimestampSearchBytes;
            this.mSubtitleEnabled = playerConfiguration.mSubtitleEnabled;
            this.mAllowedVideoJoiningTimeMs = playerConfiguration.allowedVideoJoiningTimeMs;
        }
    }

    public Builder buildUpon() {
        return new Builder();
    }

    private PlayerConfiguration(Builder builder) {
        this.mRendererMode = builder.mRendererMode;
        this.mExtractorMode = builder.mExtractorMode;
        this.highPerformanceEnabled = builder.highPerformanceEnabled;
        this.oplusVPPFilterEnabled = builder.oplusVPPFilterEnabled;
        this.lowMemoryModeEnabled = builder.lowMemoryModeEnabled;
        this.mVideoSoftRenderMode = builder.mVideoSoftRenderMode;
        this.activeReportModeEnabled = builder.activeReportModeEnabled;
        this.encryptDataSourceEnabled = builder.encryptDataSourceEnabled;
        this.loadBufferConfigEnable = builder.loadBufferConfigEnable;
        this.retryWithHttpUrl = builder.retryWithHttpUrl;
        this.maxBufferMs = builder.maxBufferMs;
        this.minBufferMs = builder.minBufferMs;
        this.bufferForPlaybackMs = builder.bufferForPlaybackMs;
        this.bufferForPlaybackAfterRebufferMs = builder.bufferForPlaybackAfterRebufferMs;
        this.videoEffectModeEnabled = builder.videoEffectModeEnabled;
        this.deviceVolumeControlEnabled = builder.deviceVolumeControlEnabled;
        this.detachSurfaceTimeOutMs = builder.detachSurfaceTimeOutMs;
        this.exoTsExtractorTimestampSearchBytes = builder.exoTsExtractorTimestampSearchBytes;
        this.mSubtitleEnabled = builder.mSubtitleEnabled;
        this.allowedVideoJoiningTimeMs = builder.mAllowedVideoJoiningTimeMs;
    }
}
