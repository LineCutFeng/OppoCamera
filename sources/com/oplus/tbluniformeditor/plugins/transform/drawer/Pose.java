package com.oplus.tbluniformeditor.plugins.transform.drawer;

import java.util.Locale;

/* loaded from: classes4.dex */
public class Pose {
    private static final float POSE_ANGLE_EQUAL_ERROR = 0.01f;
    private static final float POSE_SCALE_EQUAL_ERROR = 0.001f;
    private static final float POSE_TRANSLATE_EQUAL_ERROR = 0.001f;
    private Vector mPolyOg = new Vector(0.0f, 0.0f, 0.0f, 1);
    private Vector mPolyUp = new Vector(0.0f, 1.0f, 0.0f, 1);
    private Vector mPolyRt = new Vector(1.0f, 0.0f, 0.0f, 1);
    private Vector mPolyFt = new Vector(0.0f, 0.0f, 1.0f, 1);
    private Vector mScale = new Vector(1);
    private Vector mTranslate = new Vector(1);
    private float mAngle = 0.0f;

    private float calcRotate() {
        float y = this.mPolyRt.getY() - this.mPolyOg.getY();
        float x = this.mPolyRt.getX() - this.mPolyOg.getX();
        if (((this.mPolyOg.getY() - this.mPolyRt.getY()) * (this.mPolyUp.getX() - this.mPolyRt.getX())) - ((this.mPolyOg.getX() - this.mPolyRt.getX()) * (this.mPolyUp.getY() - this.mPolyRt.getY())) < 0.0f) {
            x = -x;
        }
        return (float) Math.toDegrees(Math.atan2((double) y, (double) x));
    }

    private float calcScaleX() {
        float f;
        float y = this.mPolyRt.getY() - this.mPolyOg.getY();
        float x = this.mPolyRt.getX() - this.mPolyOg.getX();
        if (((this.mPolyOg.getY() - this.mPolyRt.getY()) * (this.mPolyUp.getX() - this.mPolyRt.getX())) - ((this.mPolyOg.getX() - this.mPolyRt.getX()) * (this.mPolyUp.getY() - this.mPolyRt.getY())) < 0.0f) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        return ((float) Math.sqrt((double) ((x * x) + (y * y)))) * f;
    }

    private float calcScaleY() {
        float y = this.mPolyUp.getY() - this.mPolyOg.getY();
        float x = this.mPolyUp.getX() - this.mPolyOg.getX();
        return (float) Math.sqrt((double) ((x * x) + (y * y)));
    }

    private float calcScaleZ() {
        float x = this.mPolyFt.getX() - this.mPolyOg.getX();
        float y = this.mPolyFt.getY() - this.mPolyOg.getY();
        float z = this.mPolyFt.getZ() - this.mPolyOg.getZ();
        return (float) Math.sqrt((double) ((z * z) + (y * y) + (x * x)));
    }

    private boolean equalsRzTSTransform(Pose pose) {
        boolean z;
        boolean z2;
        boolean z3;
        float abs = Vector.abs(this.mTranslate, pose.mTranslate);
        float abs2 = Vector.abs(this.mScale, pose.mScale);
        float abs3 = Math.abs(this.mAngle - pose.mAngle);
        if (abs2 > 0.001f) {
            z = true;
        } else {
            z = false;
        }
        if (abs3 > 0.01f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (abs > 0.001f) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z || z2 || z3) {
            return false;
        }
        return true;
    }

    private void resetPolygon() {
        this.mPolyOg.set(0.0f, 0.0f, 0.0f);
        this.mPolyUp.set(0.0f, 1.0f, 0.0f);
        this.mPolyRt.set(1.0f, 0.0f, 0.0f);
        this.mPolyFt.set(0.0f, 0.0f, 1.0f);
    }

    public void apply(Matrix matrix) {
        resetPolygon();
        this.mPolyOg = matrix.mapVector(this.mPolyOg);
        this.mPolyUp = matrix.mapVector(this.mPolyUp);
        this.mPolyRt = matrix.mapVector(this.mPolyRt);
        this.mPolyFt = matrix.mapVector(this.mPolyFt);
        float calcRotate = calcRotate();
        float calcScaleX = calcScaleX();
        float calcScaleY = calcScaleY();
        float calcScaleZ = calcScaleZ();
        float translateX = this.mPolyOg.getTranslateX();
        float translateY = this.mPolyOg.getTranslateY();
        float translateZ = this.mPolyOg.getTranslateZ();
        this.mAngle = calcRotate;
        this.mScale.set(calcScaleX, calcScaleY, calcScaleZ);
        this.mTranslate.set(translateX, translateY, translateZ);
    }

    public void clone(Pose pose) {
        set(pose);
        this.mPolyOg.setValue(pose.mPolyOg.getValue());
        this.mPolyRt.setValue(pose.mPolyRt.getValue());
        this.mPolyUp.setValue(pose.mPolyUp.getValue());
        this.mPolyFt.setValue(pose.mPolyFt.getValue());
    }

    public boolean equals(Object obj) {
        if (obj instanceof Pose) {
            return equalsRzTSTransform((Pose) obj);
        }
        return super.equals(obj);
    }

    public final float getDegree() {
        return this.mAngle;
    }

    public final float getRotate() {
        return (float) Math.toRadians((double) this.mAngle);
    }

    public final float getScale() {
        return this.mScale.getZ();
    }

    public final float getScaleX() {
        return this.mScale.getX();
    }

    public final float getScaleY() {
        return this.mScale.getY();
    }

    public final float getScaleZ() {
        return this.mScale.getZ();
    }

    public final float getX() {
        return this.mTranslate.getTranslateX();
    }

    public final float getY() {
        return this.mTranslate.getTranslateY();
    }

    public final float getZ() {
        return this.mTranslate.getTranslateZ();
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        Vector vector = this.mPolyOg;
        int i6 = 0;
        if (vector == null) {
            i = 0;
        } else {
            i = vector.hashCode();
        }
        int i7 = (i + 31) * 31;
        Vector vector2 = this.mPolyUp;
        if (vector2 == null) {
            i2 = 0;
        } else {
            i2 = vector2.hashCode();
        }
        int i8 = (i7 + i2) * 31;
        Vector vector3 = this.mPolyRt;
        if (vector3 == null) {
            i3 = 0;
        } else {
            i3 = vector3.hashCode();
        }
        int i9 = (i8 + i3) * 31;
        Vector vector4 = this.mPolyFt;
        if (vector4 == null) {
            i4 = 0;
        } else {
            i4 = vector4.hashCode();
        }
        int i10 = (i9 + i4) * 31;
        Vector vector5 = this.mScale;
        if (vector5 == null) {
            i5 = 0;
        } else {
            i5 = vector5.hashCode();
        }
        int i11 = (i10 + i5) * 31;
        Vector vector6 = this.mTranslate;
        if (vector6 != null) {
            i6 = vector6.hashCode();
        }
        return Float.floatToIntBits(this.mAngle) + ((i11 + i6) * 31);
    }

    public void reset() {
        resetPolygon();
        this.mTranslate.set(0.0f, 0.0f, 0.0f);
        this.mAngle = 0.0f;
        this.mScale.set(1.0f, 1.0f, 1.0f);
    }

    public void set(Pose pose) {
        this.mTranslate.set(pose.mTranslate);
        this.mScale.set(pose.mScale);
        this.mAngle = pose.mAngle;
    }

    public void setRotate(float f) {
        this.mAngle = f;
    }

    public void setScale(float f, float f2, float f3) {
        this.mScale.set(f, f2, f3);
    }

    public void setTranslate(float f, float f2, int i) {
        this.mTranslate.set(f, f2, (float) i);
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "Pose[T(%f, %f, %f), S[%f](%f, %f, %f), R(%f) ]", Float.valueOf(getX()), Float.valueOf(getY()), Float.valueOf(getZ()), Float.valueOf(getScale()), Float.valueOf(getScaleX()), Float.valueOf(getScaleY()), Float.valueOf(getScaleZ()), Float.valueOf(getDegree()));
    }
}
