package com.oplus.tbl.exoplayer2.effect;

import android.opengl.Matrix;
import androidx.annotation.FloatRange;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.GlUtil;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import java.util.Arrays;

@UnstableApi
/* loaded from: classes11.dex */
public final class RgbAdjustment implements RgbMatrix {
    private final float[] rgbMatrix;

    /* loaded from: classes11.dex */
    public static final class Builder {
        private float redScale = 1.0f;
        private float greenScale = 1.0f;
        private float blueScale = 1.0f;

        public RgbAdjustment build() {
            float[] create4x4IdentityMatrix = GlUtil.create4x4IdentityMatrix();
            Matrix.scaleM(create4x4IdentityMatrix, 0, this.redScale, this.greenScale, this.blueScale);
            return new RgbAdjustment(create4x4IdentityMatrix);
        }

        @CanIgnoreReturnValue
        public Builder setBlueScale(@FloatRange(from = 0.0d) float f) {
            boolean z;
            if (0.0f <= f) {
                z = true;
            } else {
                z = false;
            }
            Assertions.checkArgument(z, "Blue scale needs to be non-negative.");
            this.blueScale = f;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setGreenScale(@FloatRange(from = 0.0d) float f) {
            boolean z;
            if (0.0f <= f) {
                z = true;
            } else {
                z = false;
            }
            Assertions.checkArgument(z, "Green scale needs to be non-negative.");
            this.greenScale = f;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setRedScale(@FloatRange(from = 0.0d) float f) {
            boolean z;
            if (0.0f <= f) {
                z = true;
            } else {
                z = false;
            }
            Assertions.checkArgument(z, "Red scale needs to be non-negative.");
            this.redScale = f;
            return this;
        }
    }

    @Override // com.oplus.tbl.exoplayer2.effect.RgbMatrix
    public float[] getMatrix(long j, boolean z) {
        return this.rgbMatrix;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlEffect
    public boolean isNoOp(int i, int i2) {
        return Arrays.equals(this.rgbMatrix, GlUtil.create4x4IdentityMatrix());
    }

    private RgbAdjustment(float[] fArr) {
        this.rgbMatrix = fArr;
    }
}
