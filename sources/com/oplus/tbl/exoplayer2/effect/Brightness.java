package com.oplus.tbl.exoplayer2.effect;

import android.opengl.Matrix;
import androidx.annotation.FloatRange;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.GlUtil;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import java.util.Arrays;

@UnstableApi
/* loaded from: classes11.dex */
public final class Brightness implements RgbMatrix {
    private final float[] rgbMatrix;

    public Brightness(@FloatRange(from = -1.0d, to = 1.0d) float f) {
        boolean z;
        if (f < -1.0f || f > 1.0f) {
            z = false;
        } else {
            z = true;
        }
        Assertions.checkArgument(z, "brightness value outside of range from -1f to 1f, inclusive");
        float[] create4x4IdentityMatrix = GlUtil.create4x4IdentityMatrix();
        this.rgbMatrix = create4x4IdentityMatrix;
        Matrix.translateM(create4x4IdentityMatrix, 0, f, f, f);
    }

    @Override // com.oplus.tbl.exoplayer2.effect.RgbMatrix
    public float[] getMatrix(long j, boolean z) {
        Assertions.checkArgument(!z, "HDR is not supported.");
        return this.rgbMatrix;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlEffect
    public boolean isNoOp(int i, int i2) {
        return Arrays.equals(this.rgbMatrix, GlUtil.create4x4IdentityMatrix());
    }
}
