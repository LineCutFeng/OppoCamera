package com.oplus.tblplayer.config;

import com.oplus.aiunit.vision.cic;

/* loaded from: classes9.dex */
public class LoadControlConfig {
    public final int bufferForPlaybackAfterRebufferMs;
    public final int bufferForPlaybackMs;
    public final boolean loadControlEnable;
    public final int maxBufferMs;
    public final int minBufferMs;

    /* loaded from: classes9.dex */
    public static final class Builder {
        public int maxBufferMs = 50000;
        public int minBufferMs = 50000;
        public int bufferForPlaybackMs = 500;
        public int bufferForPlaybackAfterRebufferMs = 5000;
        public boolean loadControlEnable = false;

        public LoadControlConfig build() {
            return new LoadControlConfig(this.loadControlEnable, this.maxBufferMs, this.minBufferMs, this.bufferForPlaybackMs, this.bufferForPlaybackAfterRebufferMs);
        }

        public Builder setBufferForPlaybackAfterRebufferMs(int i) {
            this.bufferForPlaybackAfterRebufferMs = i;
            return this;
        }

        public Builder setBufferForPlaybackMs(int i) {
            this.bufferForPlaybackMs = i;
            return this;
        }

        public Builder setLoadControlEnable(boolean z) {
            this.loadControlEnable = z;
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
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CustomizedLoadControlConfig{loadControlEnable=");
        sb.append(this.loadControlEnable);
        sb.append(", maxBufferMs=");
        sb.append(this.maxBufferMs);
        sb.append(", minBufferMs=");
        sb.append(this.minBufferMs);
        sb.append(", bufferForPlaybackMs=");
        sb.append(this.bufferForPlaybackMs);
        sb.append(", bufferForPlaybackAfterRebufferMs=");
        return cic.a(sb, this.bufferForPlaybackAfterRebufferMs, "}");
    }

    private LoadControlConfig(boolean z, int i, int i2, int i3, int i4) {
        this.loadControlEnable = z;
        this.maxBufferMs = i;
        this.minBufferMs = i2;
        this.bufferForPlaybackMs = i3;
        this.bufferForPlaybackAfterRebufferMs = i4;
    }
}
