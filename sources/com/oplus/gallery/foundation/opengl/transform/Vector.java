package com.oplus.gallery.foundation.opengl.transform;

import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.w90;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;

/* loaded from: classes9.dex */
public class Vector implements Cloneable {
    public static final float DEFAULT_FACTOR = 0.7f;
    private static final float DIFF_ERROR = 0.01f;
    public static final int DIRECTION = 0;
    public static final int ELEM_COUNT = 4;
    public static final float EQUAL_ERROR = 1.0E-6f;
    public static final float FACTOR_INVALID = 0.0f;
    public static final int POINT = 1;
    public static final float SLOW_ANIMATION_FACTOR = 0.15f;
    private static final String TAG = "Vector";
    public static final int W = 3;
    public static final int X = 0;
    public static final int Y = 1;
    public static final int Z = 2;
    private int mType;
    private float[] mValue;
    private static final Vector UP_UNIT = new Vector(0.0f, 1.0f, 0.0f, 0);
    private static float sDiffFactors = 0.7f;

    public Vector() {
        this.mType = 1;
        this.mValue = new float[4];
        reset();
    }

    public static float abs(Vector vector, Vector vector2) {
        if (vector.mType != vector2.mType) {
            return -1.0f;
        }
        return (float) Math.sqrt(Math.pow((double) (vector2.mValue[0] - vector.mValue[0]), 2.0d) + Math.pow((double) (vector2.mValue[1] - vector.mValue[1]), 2.0d) + Math.pow((double) (vector2.mValue[2] - vector.mValue[2]), 2.0d));
    }

    public static Vector diffSmooth(Vector vector, Vector vector2, Vector vector3) {
        return diffSmooth(vector, vector2, vector3, true);
    }

    private final float magnitude() {
        float[] fArr = this.mValue;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = f2 * f2;
        float f4 = fArr[2];
        return (float) Math.sqrt((double) ((f4 * f4) + f3 + (f * f)));
    }

    public static float projectionLength(Vector vector, Vector vector2) {
        if (vector.mType == 0) {
            return 0.0f;
        }
        float[] fArr = vector.mValue;
        float f = fArr[0];
        float[] fArr2 = vector2.mValue;
        float f2 = fArr2[0];
        float f3 = f * f2;
        float f4 = fArr[1];
        float f5 = fArr2[1];
        float f6 = f4 * f5;
        float f7 = fArr[2];
        float f8 = fArr2[2];
        return (float) (((double) ((f3 + f6) + (f7 * f8))) / Math.sqrt((double) (((f2 * f2) + (f5 * f5)) + (f8 * f8))));
    }

    public static void setDiffFactor(float f) {
        sDiffFactors = f;
    }

    public final float dot(Vector vector) {
        float[] fArr = this.mValue;
        float f = fArr[0];
        float[] fArr2 = vector.mValue;
        float f2 = f * fArr2[0];
        return (fArr[2] * fArr2[2]) + (fArr[1] * fArr2[1]) + f2;
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof Vector)) {
            return super.equals(obj);
        }
        float[] fArr = ((Vector) obj).mValue;
        int length = this.mValue.length;
        boolean z2 = true;
        for (int i = 0; i < length; i++) {
            if (Math.abs(this.mValue[i] - fArr[i]) < 1.0E-6f) {
                z = true;
            } else {
                z = false;
            }
            z2 &= z;
        }
        return z2;
    }

    public final float getDegree() {
        return (float) Math.toDegrees((double) getRotate());
    }

    public final float getRotate() {
        if (this.mType == 1) {
            return 0.0f;
        }
        return (float) Math.acos((double) w90.b(dot(UP_UNIT) / length(), -1.0f, 1.0f));
    }

    public final float getScale() {
        return length();
    }

    public final float getTranslateX() {
        return this.mValue[0];
    }

    public final float getTranslateY() {
        return this.mValue[1];
    }

    public final float getTranslateZ() {
        return this.mValue[2];
    }

    public final float[] getValue() {
        return this.mValue;
    }

    public final float getW() {
        return this.mValue[3];
    }

    public final float getX() {
        return this.mValue[0];
    }

    public final float getY() {
        return this.mValue[1];
    }

    public final float getZ() {
        return this.mValue[2];
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i = this.mType + 31;
        float[] fArr = this.mValue;
        if (fArr == null || fArr.length <= 0) {
            return i * 31;
        }
        for (float f : fArr) {
            i = (i * 31) + Float.floatToIntBits(Float.valueOf(f).floatValue());
        }
        return i;
    }

    public boolean isPoint() {
        if (this.mType == 1) {
            return true;
        }
        return false;
    }

    public final float length() {
        if (this.mType == 0) {
            return 1.0f;
        }
        return magnitude();
    }

    public final float normalise() {
        float magnitude = magnitude();
        if (magnitude > 0.0f) {
            float f = 1.0f / magnitude;
            float[] fArr = this.mValue;
            fArr[0] = fArr[0] * f;
            fArr[1] = fArr[1] * f;
            fArr[2] = fArr[2] * f;
            fArr[3] = (float) this.mType;
        }
        return magnitude;
    }

    public void reset() {
        float[] fArr = this.mValue;
        fArr[0] = 0.0f;
        int i = this.mType;
        fArr[1] = (float) i;
        fArr[2] = 0.0f;
        fArr[3] = (float) i;
    }

    public final void set(Vector vector) {
        for (int i = 0; i < 4; i++) {
            this.mValue[i] = vector.mValue[i];
        }
        unitization();
    }

    public final void setValue(float[] fArr) {
        for (int i = 0; i < 4; i++) {
            this.mValue[i] = fArr[i];
        }
        unitization();
    }

    public final void setW(float f) {
        this.mValue[3] = f;
        unitization();
    }

    public final void setX(float f) {
        this.mValue[0] = f;
        unitization();
    }

    public final void setY(float f) {
        this.mValue[1] = f;
        unitization();
    }

    public final void setZ(float f) {
        this.mValue[2] = f;
        unitization();
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("Vector[");
        float[] fArr = this.mValue;
        for (float f : fArr) {
            stringBuffer.append(f + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        }
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public final float unitization() {
        if (this.mType == 0) {
            return normalise();
        }
        return 0.0f;
    }

    public static Vector diffSmooth(Vector vector, Vector vector2, Vector vector3, boolean z) {
        return diffSmooth(vector, vector2, vector3, z, sDiffFactors);
    }

    @Override // java.lang.Object
    public Vector clone() {
        Vector vector = new Vector();
        vector.set(this);
        return vector;
    }

    public static Vector diffSmooth(Vector vector, Vector vector2, Vector vector3, Float f) {
        return diffSmooth(vector, vector2, vector3, true, f.floatValue());
    }

    public final void set(float f, float f2, float f3) {
        float[] fArr = this.mValue;
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        unitization();
    }

    public static Vector diffSmooth(Vector vector, Vector vector2, Vector vector3, boolean z, float f) {
        int i = vector.mType;
        if (i != vector2.mType) {
            return null;
        }
        if (vector3 == null) {
            vector3 = new Vector(i);
        }
        float f2 = (float) vector.mType;
        float[] fArr = vector.mValue;
        float f3 = fArr[0];
        float[] fArr2 = vector2.mValue;
        float a2 = kw5.a(fArr2[0], f3, f, f3);
        float f4 = fArr[1];
        float a3 = kw5.a(fArr2[1], f4, f, f4);
        float f5 = fArr[2];
        float a4 = kw5.a(fArr2[2], f5, f, f5);
        if (z) {
            if (Float.compare(a2, f3) == 0) {
                a2 = vector2.mValue[0];
            }
            if (Float.compare(a3, vector.mValue[1]) == 0) {
                a3 = vector2.mValue[1];
            }
            if (Float.compare(a4, vector.mValue[2]) == 0) {
                a4 = vector2.mValue[2];
            }
        }
        vector3.set(a2, a3, a4);
        vector3.mType = (int) f2;
        return vector3;
    }

    public Vector(int i) {
        this.mValue = new float[4];
        this.mType = i;
        reset();
    }

    public Vector(float f, float f2, float f3, int i) {
        int i2 = 1;
        this.mType = 1;
        this.mValue = r1;
        float[] fArr = {f, f2, f3, (float) i};
        this.mType = i == 0 ? 0 : i2;
        unitization();
    }

    private Vector(float f, float f2, float f3, float f4) {
        this.mType = 1;
        this.mValue = r1;
        float[] fArr = {f, f2, f3, f4};
    }
}
