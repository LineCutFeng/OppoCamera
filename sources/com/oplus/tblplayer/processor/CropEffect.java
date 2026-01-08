package com.oplus.tblplayer.processor;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.oplus.tbl.exoplayer2.effect.MatrixTransformation;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import com.oplus.tblplayer.utils.AssertUtil;

@UnstableApi
/* loaded from: classes8.dex */
public final class CropEffect implements MatrixTransformation {
    private static final float OFFSET_NDC = 1.0f;
    private final float mBottom;
    private final float mLeft;
    private final float mRight;
    private final int mRotationDegrees;
    private final float mTop;
    private Matrix mTransformationMatrix;

    public CropEffect(float f, float f2, float f3, float f4, int i) {
        boolean z = true;
        boolean z2 = f2 > f;
        AssertUtil.checkArgument(z2, "right value " + f2 + " should be greater than left value " + f);
        z = f4 <= f3 ? false : z;
        AssertUtil.checkArgument(z, "top value " + f4 + " should be greater than bottom value " + f3);
        this.mLeft = f;
        this.mRight = f2;
        this.mBottom = f3;
        this.mTop = f4;
        this.mRotationDegrees = i;
        this.mTransformationMatrix = new Matrix();
    }

    @RequiresApi(api = 21)
    public static CropEffect createCropEffect(@NonNull Size size, @NonNull Size size2) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (size.getWidth() <= 0 || size.getHeight() <= 0) {
            z = false;
        } else {
            z = true;
        }
        AssertUtil.checkArgument(z, "Input size must be positive.");
        if (size2.getWidth() <= 0 || size2.getHeight() <= 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        AssertUtil.checkArgument(z2, "Output size must be positive.");
        if (size.getWidth() < size2.getWidth() || size.getHeight() < size2.getHeight()) {
            z3 = false;
        }
        AssertUtil.checkArgument(z3, "Output size must be smaller than input size.");
        int width = size.getWidth();
        float f = (float) width;
        float f2 = f / 2.0f;
        float height = (float) size.getHeight();
        float f3 = height / 2.0f;
        float width2 = ((float) size2.getWidth()) / 2.0f;
        float height2 = ((float) size2.getHeight()) / 2.0f;
        return new CropEffect((((f2 - width2) / f) * 2.0f) - 1.0f, (((f2 + width2) / f) * 2.0f) - 1.0f, 1.0f - (((f3 + height2) / height) * 2.0f), 1.0f - (((f3 - height2) / height) * 2.0f));
    }

    @RequiresApi(api = 21)
    public static CropEffect createCropEffectFromRect(@NonNull Size size, int i, @NonNull Rect rect) {
        return createCropEffectFromRectF(size, new RectF(rect), i);
    }

    @RequiresApi(api = 21)
    public static CropEffect createCropEffectFromRectF(@NonNull Size size, @NonNull RectF rectF) {
        return createCropEffectFromRectF(size, new RectF(rectF), 0);
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlMatrixTransformation
    public com.oplus.tbl.exoplayer2.util.Size configure(int i, int i2) {
        boolean z;
        boolean z2 = true;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        AssertUtil.checkArgument(z, "inputWidth must be positive");
        if (i2 <= 0) {
            z2 = false;
        }
        AssertUtil.checkArgument(z2, "inputHeight must be positive");
        Matrix matrix = new Matrix();
        this.mTransformationMatrix = matrix;
        float f = this.mLeft;
        if (f == -1.0f && this.mRight == 1.0f && this.mBottom == -1.0f && this.mTop == 1.0f) {
            return new com.oplus.tbl.exoplayer2.util.Size(i, i2);
        }
        float f2 = this.mRight;
        float f3 = (f2 - f) / 2.0f;
        float f4 = this.mTop;
        float f5 = this.mBottom;
        float f6 = (f4 - f5) / 2.0f;
        float f7 = (f + f2) / 2.0f;
        float f8 = (f5 + f4) / 2.0f;
        int i3 = this.mRotationDegrees;
        if (i3 == 90 || i3 == 270) {
            matrix.postRotate((float) i3);
        }
        this.mTransformationMatrix.postTranslate(-f7, -f8);
        this.mTransformationMatrix.postScale(1.0f / f3, 1.0f / f6);
        int i4 = this.mRotationDegrees;
        if (i4 == 90 || i4 == 270) {
            this.mTransformationMatrix.postRotate((float) (-i4));
        }
        return new com.oplus.tbl.exoplayer2.util.Size(Math.round(((float) i) * f3), Math.round(((float) i2) * f6));
    }

    @Override // com.oplus.tbl.exoplayer2.effect.MatrixTransformation
    public Matrix getMatrix(long j) {
        return (Matrix) AssertUtil.checkStateNotNull(this.mTransformationMatrix, "configure must be called first");
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlEffect
    public boolean isNoOp(int i, int i2) {
        com.oplus.tbl.exoplayer2.util.Size configure = configure(i, i2);
        if (((Matrix) AssertUtil.checkStateNotNull(this.mTransformationMatrix)).isIdentity() && i == configure.getWidth() && i2 == configure.getHeight()) {
            return true;
        }
        return false;
    }

    @RequiresApi(api = 21)
    public static CropEffect createCropEffectFromRect(@NonNull Size size, @NonNull Rect rect) {
        return createCropEffectFromRectF(size, new RectF(rect));
    }

    @RequiresApi(api = 21)
    public static CropEffect createCropEffectFromRectF(@NonNull Size size, @NonNull RectF rectF, int i) {
        boolean z = true;
        AssertUtil.checkArgument(size.getWidth() > 0 && size.getHeight() > 0, "Input size must be positive.");
        AssertUtil.checkArgument(rectF.left >= 0.0f && rectF.right <= ((float) size.getWidth()), "Crop rect horizontal coordinates must be within image width.");
        AssertUtil.checkArgument(rectF.top >= 0.0f && rectF.bottom <= ((float) size.getHeight()), "Crop rect vertical coordinates must be within image height.");
        AssertUtil.checkArgument(rectF.right > rectF.left, "Crop rect right coordinate must be greater than left coordinate.");
        if (rectF.bottom <= rectF.top) {
            z = false;
        }
        AssertUtil.checkArgument(z, "Crop rect bottom coordinate must be greater than bottom top.");
        float width = (float) size.getWidth();
        float height = (float) size.getHeight();
        return new CropEffect(((rectF.left / width) * 2.0f) - 1.0f, ((rectF.right / width) * 2.0f) - 1.0f, 1.0f - ((rectF.bottom / height) * 2.0f), 1.0f - ((rectF.top / height) * 2.0f), i);
    }

    public CropEffect(float f, float f2, float f3, float f4) {
        this(f, f2, f3, f4, 0);
    }
}
