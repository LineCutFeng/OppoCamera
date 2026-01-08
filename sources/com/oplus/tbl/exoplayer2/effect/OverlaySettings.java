package com.oplus.tbl.exoplayer2.effect;

import android.util.Pair;
import androidx.annotation.FloatRange;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.UnstableApi;

@UnstableApi
/* loaded from: classes11.dex */
public final class OverlaySettings {
    public final float alphaScale;
    public final Pair<Float, Float> backgroundFrameAnchor;
    public final Pair<Float, Float> overlayFrameAnchor;
    public final float rotationDegrees;
    public final Pair<Float, Float> scale;
    public final boolean useHdr;

    /* loaded from: classes11.dex */
    public static final class Builder {
        private float alphaScale;
        private Pair<Float, Float> backgroundFrameAnchor;
        private Pair<Float, Float> overlayFrameAnchor;
        private float rotationDegrees;
        private Pair<Float, Float> scale;
        private boolean useHdr;

        public OverlaySettings build() {
            return new OverlaySettings(this.useHdr, this.alphaScale, this.backgroundFrameAnchor, this.overlayFrameAnchor, this.scale, this.rotationDegrees);
        }

        @CanIgnoreReturnValue
        public Builder setAlphaScale(@FloatRange(from = 0.0d) float f) {
            boolean z;
            if (0.0f <= f) {
                z = true;
            } else {
                z = false;
            }
            Assertions.checkArgument(z, "alphaScale needs to be greater than or equal to zero.");
            this.alphaScale = f;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setBackgroundFrameAnchor(@FloatRange(from = -1.0d, to = 1.0d) float f, @FloatRange(from = -1.0d, to = 1.0d) float f2) {
            boolean z;
            boolean z2 = true;
            if (-1.0f > f || f > 1.0f) {
                z = false;
            } else {
                z = true;
            }
            Assertions.checkArgument(z);
            if (-1.0f > f2 || f2 > 1.0f) {
                z2 = false;
            }
            Assertions.checkArgument(z2);
            this.backgroundFrameAnchor = Pair.create(Float.valueOf(f), Float.valueOf(f2));
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setOverlayFrameAnchor(@FloatRange(from = -1.0d, to = 1.0d) float f, @FloatRange(from = -1.0d, to = 1.0d) float f2) {
            boolean z;
            boolean z2 = true;
            if (-1.0f > f || f > 1.0f) {
                z = false;
            } else {
                z = true;
            }
            Assertions.checkArgument(z);
            if (-1.0f > f2 || f2 > 1.0f) {
                z2 = false;
            }
            Assertions.checkArgument(z2);
            this.overlayFrameAnchor = Pair.create(Float.valueOf(f), Float.valueOf(f2));
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setRotationDegrees(float f) {
            this.rotationDegrees = f;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setScale(float f, float f2) {
            this.scale = Pair.create(Float.valueOf(f), Float.valueOf(f2));
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setUsesHdr(boolean z) {
            this.useHdr = z;
            return this;
        }

        public Builder() {
            Float valueOf = Float.valueOf(1.0f);
            this.alphaScale = 1.0f;
            Float valueOf2 = Float.valueOf(0.0f);
            this.backgroundFrameAnchor = Pair.create(valueOf2, valueOf2);
            this.overlayFrameAnchor = Pair.create(valueOf2, valueOf2);
            this.scale = Pair.create(valueOf, valueOf);
            this.rotationDegrees = 0.0f;
        }

        private Builder(OverlaySettings overlaySettings) {
            this.useHdr = overlaySettings.useHdr;
            this.alphaScale = overlaySettings.alphaScale;
            this.backgroundFrameAnchor = overlaySettings.backgroundFrameAnchor;
            this.overlayFrameAnchor = overlaySettings.overlayFrameAnchor;
            this.scale = overlaySettings.scale;
            this.rotationDegrees = overlaySettings.rotationDegrees;
        }
    }

    public Builder buildUpon() {
        return new Builder();
    }

    private OverlaySettings(boolean z, float f, Pair<Float, Float> pair, Pair<Float, Float> pair2, Pair<Float, Float> pair3, float f2) {
        this.useHdr = z;
        this.alphaScale = f;
        this.backgroundFrameAnchor = pair;
        this.overlayFrameAnchor = pair2;
        this.scale = pair3;
        this.rotationDegrees = f2;
    }
}
