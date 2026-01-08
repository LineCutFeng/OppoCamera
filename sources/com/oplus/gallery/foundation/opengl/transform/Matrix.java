package com.oplus.gallery.foundation.opengl.transform;

import com.oplus.aiunit.vision.kg8;
import java.util.ArrayDeque;
import java.util.Locale;
import java.util.Queue;

/* loaded from: classes9.dex */
public class Matrix {
    public static final int M00 = 0;
    public static final int M01 = 4;
    public static final int M02 = 8;
    public static final int M03 = 12;
    public static final int M10 = 1;
    public static final int M11 = 5;
    public static final int M12 = 9;
    public static final int M13 = 13;
    public static final int M20 = 2;
    public static final int M21 = 6;
    public static final int M22 = 10;
    public static final int M23 = 14;
    public static final int M30 = 3;
    public static final int M31 = 7;
    public static final int M32 = 11;
    public static final int M33 = 15;
    public static final int MATRIX_COUNT_WITH_TEMP = 32;
    public static final int MATRIX_ELEM_COUNT = 16;
    private static final Queue<Matrix> MATRIX_POOL = new ArrayDeque();
    private static final int PJW = 15;
    private static final int PJX = 12;
    private static final int PJY = 13;
    private static final int PJZ = 14;
    private static final int RECT_ELEM_COUNT = 4;
    private static final int SKX = 1;
    private static final int SKY = 4;
    private static final int SX = 0;
    private static final int SY = 5;
    private static final int SZ = 10;
    private static final String TAG = "Matrix";
    private static final int TX = 3;
    private static final int TY = 7;
    private static final int TZ = 11;
    private static final int VALUE_INT_FOUR = 4;
    private static final int VALUE_INT_THREE = 3;
    private static final int VECTOR_ELEM_COUNT = 4;
    private boolean mIsRecycled;
    protected float[] mMatrix;
    private final float[] mTempPoints;
    private final float[] mTempVector;

    public Matrix() {
        this.mTempVector = new float[4];
        this.mTempPoints = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.mMatrix = new float[32];
        this.mIsRecycled = false;
        unitization();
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

    private static void mapToMatrice(float[] fArr, int i, float[] fArr2, float f, float f2, float f3) {
        if (f3 == 2.0f) {
            int i2 = i + 4;
            int i3 = i + 1;
            fArr2[0] = (fArr[i2] - fArr[i3]) / f2;
            int i4 = i + 0;
            fArr2[4] = (fArr[i4] - fArr[i + 3]) / f2;
            fArr2[1] = (fArr[i3] - fArr[i4]) / f2;
            fArr2[5] = (fArr[i2] - fArr[i3]) / f2;
            fArr2[3] = fArr[i4];
            fArr2[7] = fArr[i3];
            fArr2[11] = 0.0f;
            return;
        }
        int i5 = i + 0;
        fArr2[0] = (fArr[i + 6] - fArr[i5]) / f2;
        int i6 = i + 1;
        fArr2[4] = (fArr[i + 7] - fArr[i6]) / f2;
        fArr2[1] = (fArr[i6] - fArr[i5]) / f2;
        fArr2[5] = (fArr[i + 4] - fArr[i6]) / f2;
        fArr2[3] = fArr[i5];
        fArr2[7] = fArr[i6];
        fArr2[11] = 0.0f;
    }

    public static Matrix obtain() {
        Matrix poll;
        Queue<Matrix> queue = MATRIX_POOL;
        synchronized (queue) {
            poll = queue.poll();
            if (poll == null) {
                poll = new Matrix();
            }
            poll.mIsRecycled = false;
            poll.reset();
        }
        return poll;
    }

    public boolean equalsTransform(Matrix matrix) {
        Vector vector = new Vector(0.0f, 1.0f, 0.0f, 1);
        Vector vector2 = new Vector(1.0f, 0.0f, 0.0f, 1);
        Vector vector3 = new Vector(0.0f, 0.0f, 1.0f, 1);
        Vector vector4 = new Vector(0.0f, 1.0f, 0.0f, 1);
        Vector vector5 = new Vector(1.0f, 0.0f, 0.0f, 1);
        Vector vector6 = new Vector(0.0f, 0.0f, 1.0f, 1);
        mapVector(vector);
        mapVector(vector2);
        mapVector(vector3);
        matrix.mapVector(vector4);
        matrix.mapVector(vector5);
        matrix.mapVector(vector6);
        if (!vector.equals(vector4) || !vector2.equals(vector5) || !vector3.equals(vector6)) {
            return false;
        }
        return true;
    }

    public float[] getMatrix() {
        return this.mMatrix;
    }

    public boolean invert(Matrix matrix) {
        return android.opengl.Matrix.invertM(matrix.mMatrix, 0, this.mMatrix, 0);
    }

    public boolean isAffine() {
        float[] fArr = this.mMatrix;
        if (fArr[12] == 0.0f && fArr[13] == 0.0f && fArr[14] == 0.0f && fArr[15] == 1.0f) {
            return true;
        }
        return false;
    }

    public void lookAt(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        android.opengl.Matrix.setLookAtM(this.mMatrix, 0, f, f2, f3, f4, f5, f6, f7, f8, f9);
    }

    public void map2DPoints(float[] fArr) {
        if (fArr != null) {
            if (fArr.length % 2 == 0) {
                mapPoly(fArr, 0, fArr, 0, fArr.length, 2, true);
                return;
            }
            throw new IllegalArgumentException("Points size must be the times of 2");
        }
    }

    public void map2DVectors(float[] fArr) {
        if (fArr != null) {
            if (fArr.length % 2 == 0) {
                mapPoly(fArr, 0, fArr, 0, fArr.length, 2, false);
                return;
            }
            throw new IllegalArgumentException("Points size must be the times of 2");
        }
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

    public void map3DVectors(float[] fArr) {
        if (fArr == null) {
            kg8.I(TAG, "map3DVectors, vectors is null!");
        } else if (fArr.length % 3 == 0) {
            mapPoly(fArr, 0, fArr, 0, fArr.length, 3, false);
        } else {
            throw new IllegalArgumentException("Points size must be the times of 2");
        }
    }

    public Vector mapVector(Vector vector) {
        boolean isPoint = vector.isPoint();
        android.opengl.Matrix.multiplyMV(this.mTempVector, 0, this.mMatrix, 0, vector.getValue(), 0);
        vector.setValue(this.mTempVector);
        if (isPoint && vector.getW() != 0.0f) {
            vector.set(vector.getX() / vector.getW(), vector.getY() / vector.getW(), vector.getZ() / vector.getW());
            vector.setW(1.0f);
        }
        return vector;
    }

    public void perspectiveM(float f, float f2, float f3, float f4) {
        android.opengl.Matrix.perspectiveM(this.mMatrix, 0, f, f2, f3, f4);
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

    public void recycle() {
        if (!this.mIsRecycled) {
            this.mIsRecycled = true;
            reset();
            Queue<Matrix> queue = MATRIX_POOL;
            synchronized (queue) {
                queue.offer(this);
            }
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

    public boolean setPolyToPoly2D(float[] fArr, int i, float[] fArr2, int i2, int i3) {
        if (fArr == null || fArr2 == null) {
            return false;
        }
        mapPoly(fArr, i, fArr2, i2, i3, 2, true);
        return true;
    }

    public boolean setPolyToPoly3D(float[] fArr, int i, float[] fArr2, int i2, int i3) {
        float f;
        if (fArr == null || fArr2 == null) {
            return false;
        }
        if (i3 == 0) {
            reset();
            return true;
        } else if (i3 == 1) {
            reset();
            translate(fArr2[0] - fArr[0], fArr2[1] - fArr[1]);
            return true;
        } else {
            float[] fArr3 = new float[16];
            float[] fArr4 = new float[32];
            android.opengl.Matrix.setIdentityM(fArr3, 0);
            android.opengl.Matrix.setIdentityM(fArr4, 0);
            float f2 = fArr[i + 3];
            float f3 = fArr[i + 0];
            float f4 = f2 - f3;
            float f5 = fArr[i + 4];
            float f6 = fArr[i + 1];
            float f7 = f5 - f6;
            if (i3 == 2) {
                f = 0.0f;
            } else {
                float f8 = f6 - fArr[i + 7];
                f = (float) Math.round(((f7 * (fArr[i + 6] - f3)) + (f4 * f8)) / 2.0f);
            }
            float f9 = (float) i3;
            mapToMatrice(fArr, i, fArr3, f, 2.0f, f9);
            android.opengl.Matrix.invertM(fArr4, 0, fArr3, 0);
            mapToMatrice(fArr2, i2, fArr3, f, 2.0f, f9);
            android.opengl.Matrix.multiplyMM(fArr4, 16, fArr3, 0, fArr4, 0);
            for (int i4 = 0; i4 < 16; i4++) {
                this.mMatrix[i4] = fArr4[i4 + 16];
            }
            return true;
        }
    }

    public void setRotate(float f, float f2, float f3) {
        android.opengl.Matrix.translateM(this.mMatrix, 0, f2, f3, 0.0f);
        android.opengl.Matrix.setRotateM(this.mMatrix, 0, f, 0.0f, 0.0f, 1.0f);
        android.opengl.Matrix.translateM(this.mMatrix, 0, -f2, -f3, 0.0f);
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "Matrix[%n       %f %f %f %f%n       %f %f %f %f%n       %f %f %f %f%n       %f %f %f %f];", Float.valueOf(this.mMatrix[0]), Float.valueOf(this.mMatrix[1]), Float.valueOf(this.mMatrix[2]), Float.valueOf(this.mMatrix[3]), Float.valueOf(this.mMatrix[4]), Float.valueOf(this.mMatrix[5]), Float.valueOf(this.mMatrix[6]), Float.valueOf(this.mMatrix[7]), Float.valueOf(this.mMatrix[8]), Float.valueOf(this.mMatrix[9]), Float.valueOf(this.mMatrix[10]), Float.valueOf(this.mMatrix[11]), Float.valueOf(this.mMatrix[12]), Float.valueOf(this.mMatrix[13]), Float.valueOf(this.mMatrix[14]), Float.valueOf(this.mMatrix[15]));
    }

    public void translate(float f, float f2) {
        android.opengl.Matrix.translateM(this.mMatrix, 0, f, f2, 0.0f);
    }

    public void unitization() {
        android.opengl.Matrix.setIdentityM(this.mMatrix, 0);
    }

    public void getMatrix(float[] fArr) {
        if (fArr.length >= 16) {
            System.arraycopy(this.mMatrix, 0, fArr, 0, 16);
        }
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
        this.mTempVector = new float[4];
        this.mTempPoints = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        float[] fArr2 = new float[32];
        this.mMatrix = fArr2;
        this.mIsRecycled = false;
        System.arraycopy(fArr, 0, fArr2, 0, 32);
    }
}
