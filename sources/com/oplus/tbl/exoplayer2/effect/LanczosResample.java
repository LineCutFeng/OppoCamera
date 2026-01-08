package com.oplus.tbl.exoplayer2.effect;

import android.content.Context;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.RequiresApi;
import com.oplus.tbl.exoplayer2.effect.ConvolutionFunction1D;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.Size;
import com.oplus.tbl.exoplayer2.util.UnstableApi;

@UnstableApi
/* loaded from: classes11.dex */
public final class LanczosResample implements GlEffect {
    private static final float DEFAULT_RADIUS = 3.0f;
    private static final float NO_OP_THRESHOLD = 0.01f;
    private final boolean assumeLandscapeOrientation;
    private final int longSide;
    private final float radius;
    private final int shortSide;

    /* loaded from: classes11.dex */
    public static class LanczosResampleScaledFunctionProvider implements ConvolutionFunction1D.Provider {
        private static final float SCALE_UNSET = -3.4028235E38f;
        private final boolean assumeLandscapeOrientation;
        private final int longSide;
        private final float radius;
        private float scale;
        private final int shortSide;

        @Override // com.oplus.tbl.exoplayer2.effect.ConvolutionFunction1D.Provider
        public Size configure(Size size) {
            Size targetSize = LanczosResample.getTargetSize(size.getWidth(), size.getHeight(), this.longSide, this.shortSide, this.assumeLandscapeOrientation);
            this.scale = LanczosResample.scalingFactorToFit(size.getWidth(), size.getHeight(), targetSize.getWidth(), targetSize.getHeight());
            return new Size(Math.round(((float) size.getWidth()) * this.scale), Math.round(((float) size.getHeight()) * this.scale));
        }

        @Override // com.oplus.tbl.exoplayer2.effect.ConvolutionFunction1D.Provider
        public ConvolutionFunction1D getConvolution(long j) {
            return new ScaledLanczosFunction(this.radius, Math.min(this.scale, 1.0f));
        }

        private LanczosResampleScaledFunctionProvider(@FloatRange(from = 0.0d, fromInclusive = false) float f, @IntRange(from = 1) int i, @IntRange(from = 1) int i2, boolean z) {
            boolean z2 = true;
            Assertions.checkArgument(f > 0.0f);
            Assertions.checkArgument(i > 0);
            Assertions.checkArgument(i2 <= 0 ? false : z2);
            this.radius = f;
            this.longSide = i;
            this.shortSide = i2;
            this.assumeLandscapeOrientation = z;
            this.scale = -3.4028235E38f;
        }
    }

    private LanczosResample(float f, int i, int i2, boolean z) {
        this.radius = f;
        this.longSide = i;
        this.shortSide = i2;
        this.assumeLandscapeOrientation = z;
    }

    /* access modifiers changed from: private */
    public static Size getTargetSize(int i, int i2, int i3, int i4, boolean z) {
        if (z || i > i2) {
            return new Size(i3, i4);
        }
        return new Size(i4, i3);
    }

    public static LanczosResample scaleToFit(@IntRange(from = 1) int i, @IntRange(from = 1) int i2) {
        boolean z;
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z);
        if (i2 > 0) {
            z2 = true;
        }
        Assertions.checkArgument(z2);
        return new LanczosResample(3.0f, i, i2, true);
    }

    public static LanczosResample scaleToFitWithFlexibleOrientation(@IntRange(from = 1) int i, @IntRange(from = 1) int i2) {
        boolean z;
        boolean z2 = true;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z);
        if (i2 <= 0) {
            z2 = false;
        }
        Assertions.checkArgument(z2);
        if (i > i2) {
            return new LanczosResample(3.0f, i, i2, false);
        }
        return new LanczosResample(3.0f, i2, i, false);
    }

    /* access modifiers changed from: private */
    public static float scalingFactorToFit(int i, int i2, int i3, int i4) {
        boolean z;
        boolean z2 = true;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z);
        if (i2 <= 0) {
            z2 = false;
        }
        Assertions.checkArgument(z2);
        if (i2 * i3 <= i4 * i) {
            return ((float) i3) / ((float) i);
        }
        return ((float) i4) / ((float) i2);
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlEffect
    public boolean isNoOp(int i, int i2) {
        Size targetSize = getTargetSize(i, i2, this.longSide, this.shortSide, this.assumeLandscapeOrientation);
        if (Math.abs(scalingFactorToFit(i, i2, targetSize.getWidth(), targetSize.getHeight()) - 1.0f) < 0.01f) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlEffect
    @RequiresApi(api = 26)
    public GlShaderProgram toGlShaderProgram(Context context, boolean z) {
        return new SeparableConvolutionShaderProgram(context, z, new LanczosResampleScaledFunctionProvider(this.radius, this.longSide, this.shortSide, this.assumeLandscapeOrientation));
    }
}
