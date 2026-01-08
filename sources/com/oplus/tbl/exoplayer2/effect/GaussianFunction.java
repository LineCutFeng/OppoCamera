package com.oplus.tbl.exoplayer2.effect;

import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import java.util.Objects;

@UnstableApi
/* loaded from: classes11.dex */
public final class GaussianFunction implements ConvolutionFunction1D {
    private final float numStdDev;
    private final float sigma;

    public GaussianFunction(@FloatRange(from = 0.0d, fromInclusive = false) float f, @FloatRange(from = 0.0d, fromInclusive = false) float f2) {
        boolean z;
        if (f <= 0.0f || f2 <= 0.0f) {
            z = false;
        } else {
            z = true;
        }
        Assertions.checkArgument(z);
        this.sigma = f;
        this.numStdDev = f2;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.ConvolutionFunction1D
    public float domainEnd() {
        return this.numStdDev * this.sigma;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.ConvolutionFunction1D
    public float domainStart() {
        return (-this.numStdDev) * this.sigma;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GaussianFunction)) {
            return false;
        }
        GaussianFunction gaussianFunction = (GaussianFunction) obj;
        if (Float.compare(gaussianFunction.sigma, this.sigma) == 0 && Float.compare(gaussianFunction.numStdDev, this.numStdDev) == 0) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Float.valueOf(this.sigma), Float.valueOf(this.numStdDev));
    }

    @Override // com.oplus.tbl.exoplayer2.effect.ConvolutionFunction1D
    public float value(float f) {
        float abs = Math.abs(f);
        float f2 = this.numStdDev;
        float f3 = this.sigma;
        if (abs > f2 * f3) {
            return 0.0f;
        }
        float f4 = f / f3;
        return (float) ((Math.exp((double) (((-f4) * f4) / 2.0f)) / Math.sqrt(6.283185307179586d)) / ((double) this.sigma));
    }
}
