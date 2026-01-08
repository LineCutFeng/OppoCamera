package com.oplus.tbluniformeditor.plugins.transform.drawer;

import androidx.annotation.NonNull;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;

/* loaded from: classes4.dex */
public class Vector implements Cloneable {
    public static final int DIRECTION = 0;
    private static final int ELEM_COUNT = 4;
    public static final float EQUAL_ERROR = 1.0E-6f;
    public static final int HASH_CODE_MAGIC = 31;
    public static final int POINT = 1;
    private static final Vector UP_UNIT = new Vector(0.0f, 1.0f, 0.0f, 0);
    public static final int W = 3;
    public static final int X = 0;
    public static final int Y = 1;
    public static final int Z = 2;
    private int mType;
    private float[] mValue;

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

    private float dot(Vector vector) {
        float[] fArr = this.mValue;
        float f = fArr[0];
        float[] fArr2 = vector.mValue;
        float f2 = f * fArr2[0];
        return (fArr[2] * fArr2[2]) + (fArr[1] * fArr2[1]) + f2;
    }

    private float magnitude() {
        float[] fArr = this.mValue;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = f2 * f2;
        float f4 = fArr[2];
        return (float) Math.sqrt((double) ((f4 * f4) + f3 + (f * f)));
    }

    private float normalise() {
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

    private float unitization() {
        if (this.mType == 0) {
            return normalise();
        }
        return 0.0f;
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

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001e, code lost:
        if (r0 > 1.0f) goto L_0x0018;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final float getRotate() {
        /*
            r2 = this;
            int r0 = r2.mType
            r1 = 1
            if (r0 != r1) goto L_0x0007
            r2 = 0
            return r2
        L_0x0007:
            com.oplus.tbluniformeditor.plugins.transform.drawer.Vector r0 = com.oplus.tbluniformeditor.plugins.transform.drawer.Vector.UP_UNIT
            float r0 = r2.dot(r0)
            float r2 = r2.length()
            float r0 = r0 / r2
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r1 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r1 >= 0) goto L_0x001a
        L_0x0018:
            r0 = r2
            goto L_0x0021
        L_0x001a:
            r2 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r1 <= 0) goto L_0x0021
            goto L_0x0018
        L_0x0021:
            double r0 = (double) r0
            double r0 = java.lang.Math.acos(r0)
            float r2 = (float) r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.transform.drawer.Vector.getRotate():float");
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

    public final float length() {
        if (this.mType == 0) {
            return 1.0f;
        }
        return magnitude();
    }

    public final void reset() {
        float[] fArr = this.mValue;
        fArr[0] = 0.0f;
        int i = this.mType;
        fArr[1] = (float) i;
        fArr[2] = 0.0f;
        fArr[3] = (float) i;
    }

    public final void set(Vector vector) {
        System.arraycopy(vector.mValue, 0, this.mValue, 0, 4);
        unitization();
    }

    public final void setValue(float[] fArr) {
        System.arraycopy(fArr, 0, this.mValue, 0, 4);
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
    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("Vector[");
        for (float f : this.mValue) {
            sb.append(f);
            sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.lang.Object
    @NonNull
    public Vector clone() {
        Vector vector = new Vector();
        vector.set(this);
        return vector;
    }

    public final void set(float f, float f2, float f3) {
        float[] fArr = this.mValue;
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        unitization();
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
