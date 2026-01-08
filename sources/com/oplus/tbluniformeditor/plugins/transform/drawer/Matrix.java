package com.oplus.tbluniformeditor.plugins.transform.drawer;

import androidx.annotation.NonNull;
import java.util.Locale;

/* loaded from: classes4.dex */
public final class Matrix {
    private static final int MATRIX_COUNT_WITH_TEMP = 32;
    private static final int MATRIX_ELEM_COUNT = 16;
    private static final int VALUE_INT_FOUR = 4;
    private static final int VALUE_INT_THREE = 3;
    private static final int VECTOR_ELEM_COUNT = 4;
    private final float[] mMatrix;
    private final float[] mTempPoints;
    private final float[] mTempVector;

    public Matrix() {
        this.mTempVector = new float[4];
        this.mTempPoints = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.mMatrix = new float[32];
        unitization();
    }

    public static boolean invert(float[] fArr, float[] fArr2) {
        return android.opengl.Matrix.invertM(fArr, 0, fArr2, 0);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r28v0, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    private void mapPoly(float[] fArr, int i, float[] fArr2, int i2, int i3, int i4, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        if (i4 == 2) {
            int i5 = 0;
            while (i5 < i3) {
                float[] fArr3 = this.mTempPoints;
                fArr3[0] = fArr[i5 + i];
                int i6 = i5 + 1;
                fArr3[1] = fArr[i6 + i];
                fArr3[2] = 0.0f;
                fArr3[3] = z ? 1.0f : 0.0f;
                android.opengl.Matrix.multiplyMV(fArr3, 4, this.mMatrix, 0, fArr3, 0);
                int i7 = i5 + i2;
                float[] fArr4 = this.mTempPoints;
                if (z != 0) {
                    f4 = fArr4[4] / fArr4[7];
                } else {
                    f4 = fArr4[4];
                }
                fArr2[i7] = f4;
                int i8 = i6 + i2;
                float[] fArr5 = this.mTempPoints;
                if (z != 0) {
                    f5 = fArr5[5] / fArr5[7];
                } else {
                    f5 = fArr5[5];
                }
                fArr2[i8] = f5;
                i5 += i4;
            }
        } else if (i4 == 3) {
            int i9 = 0;
            while (i9 < i3) {
                float[] fArr6 = this.mTempPoints;
                fArr6[0] = fArr[i9 + i];
                int i10 = i9 + 1;
                fArr6[1] = fArr[i10 + i];
                int i11 = i9 + 2;
                fArr6[2] = fArr[i11 + i];
                fArr6[3] = z ? 1.0f : 0.0f;
                android.opengl.Matrix.multiplyMV(fArr6, 4, this.mMatrix, 0, fArr6, 0);
                int i12 = i9 + i2;
                float[] fArr7 = this.mTempPoints;
                if (z != 0) {
                    f = fArr7[4] / fArr7[7];
                } else {
                    f = fArr7[4];
                }
                fArr2[i12] = f;
                int i13 = i10 + i2;
                float[] fArr8 = this.mTempPoints;
                if (z != 0) {
                    f2 = fArr8[5] / fArr8[7];
                } else {
                    f2 = fArr8[5];
                }
                fArr2[i13] = f2;
                int i14 = i11 + i2;
                float[] fArr9 = this.mTempPoints;
                if (z != 0) {
                    f3 = fArr9[6] / fArr9[7];
                } else {
                    f3 = fArr9[6];
                }
                fArr2[i14] = f3;
                i9 += i4;
            }
        }
    }

    public float[] getMatrix() {
        return this.mMatrix;
    }

    public void map3DPoints(float[] fArr) {
        if (fArr != null) {
            if (fArr.length % 3 == 0) {
                mapPoly(fArr, 0, fArr, 0, fArr.length, 3, true);
                return;
            }
            throw new IllegalArgumentException("Points size must be the times of 3");
        }
    }

    public Vector mapVector(Vector vector) {
        android.opengl.Matrix.multiplyMV(this.mTempVector, 0, this.mMatrix, 0, vector.getValue(), 0);
        vector.setValue(this.mTempVector);
        return vector;
    }

    public void postConcat(Matrix matrix) {
        float[] fArr = this.mMatrix;
        android.opengl.Matrix.multiplyMM(fArr, 16, matrix.mMatrix, 0, fArr, 0);
        int i = 16;
        int i2 = 0;
        while (i < 32) {
            float[] fArr2 = this.mMatrix;
            fArr2[i2] = fArr2[i];
            i++;
            i2++;
        }
    }

    public void preConcat(Matrix matrix) {
        float[] fArr = this.mMatrix;
        android.opengl.Matrix.multiplyMM(fArr, 16, fArr, 0, matrix.mMatrix, 0);
        int i = 16;
        int i2 = 0;
        while (i < 32) {
            float[] fArr2 = this.mMatrix;
            fArr2[i2] = fArr2[i];
            i++;
            i2++;
        }
    }

    public void reset() {
        unitization();
    }

    public void rotate(float f, float f2, float f3) {
        android.opengl.Matrix.translateM(this.mMatrix, 0, f2, f3, 0.0f);
        android.opengl.Matrix.rotateM(this.mMatrix, 0, f, 0.0f, 0.0f, 1.0f);
        android.opengl.Matrix.translateM(this.mMatrix, 0, -f2, -f3, 0.0f);
    }

    public void scale(float f, float f2, float f3) {
        android.opengl.Matrix.scaleM(this.mMatrix, 0, f, f2, f3);
    }

    public void set(Matrix matrix) {
        System.arraycopy(matrix.mMatrix, 0, this.mMatrix, 0, 16);
    }

    public void setRotate(float f, float f2, float f3) {
        android.opengl.Matrix.translateM(this.mMatrix, 0, f2, f3, 0.0f);
        android.opengl.Matrix.setRotateM(this.mMatrix, 0, f, 0.0f, 0.0f, 1.0f);
        android.opengl.Matrix.translateM(this.mMatrix, 0, -f2, -f3, 0.0f);
    }

    @NonNull
    public String toString() {
        return String.format(Locale.ENGLISH, "Matrix[%n       %f %f %f %f%n       %f %f %f %f%n       %f %f %f %f%n       %f %f %f %f];", Float.valueOf(this.mMatrix[0]), Float.valueOf(this.mMatrix[1]), Float.valueOf(this.mMatrix[2]), Float.valueOf(this.mMatrix[3]), Float.valueOf(this.mMatrix[4]), Float.valueOf(this.mMatrix[5]), Float.valueOf(this.mMatrix[6]), Float.valueOf(this.mMatrix[7]), Float.valueOf(this.mMatrix[8]), Float.valueOf(this.mMatrix[9]), Float.valueOf(this.mMatrix[10]), Float.valueOf(this.mMatrix[11]), Float.valueOf(this.mMatrix[12]), Float.valueOf(this.mMatrix[13]), Float.valueOf(this.mMatrix[14]), Float.valueOf(this.mMatrix[15]));
    }

    public void translate(float f, float f2) {
        android.opengl.Matrix.translateM(this.mMatrix, 0, f, f2, 0.0f);
    }

    public void unitization() {
        android.opengl.Matrix.setIdentityM(this.mMatrix, 0);
    }

    public void scale(float f, float f2, float f3, float f4, float f5) {
        android.opengl.Matrix.translateM(this.mMatrix, 0, f4, f5, 0.0f);
        android.opengl.Matrix.scaleM(this.mMatrix, 0, f, f2, f3);
        android.opengl.Matrix.translateM(this.mMatrix, 0, -f4, -f5, 0.0f);
    }

    public void translate(float f, float f2, float f3) {
        android.opengl.Matrix.translateM(this.mMatrix, 0, f, f2, f3);
    }

    public void rotate(float f, float f2, float f3, float f4) {
        android.opengl.Matrix.rotateM(this.mMatrix, 0, f, f2, f3, f4);
    }

    public Matrix(float[] fArr) {
        this();
        System.arraycopy(fArr, 0, this.mMatrix, 0, 16);
    }
}
