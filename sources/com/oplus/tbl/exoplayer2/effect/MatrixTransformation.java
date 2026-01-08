package com.oplus.tbl.exoplayer2.effect;

import android.graphics.Matrix;
import com.oplus.tbl.exoplayer2.util.UnstableApi;

@UnstableApi
/* loaded from: classes11.dex */
public interface MatrixTransformation extends GlMatrixTransformation {
    @Override // com.oplus.tbl.exoplayer2.effect.GlMatrixTransformation
    default float[] getGlMatrixArray(long j) {
        return MatrixUtils.getGlMatrixArray(getMatrix(j));
    }

    Matrix getMatrix(long j);
}
