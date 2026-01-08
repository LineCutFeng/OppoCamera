package com.oplus.gallery.foundation.opengl.transform;

import android.graphics.Matrix;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l38;
import com.oplus.aiunit.vision.xan;
import com.oplus.gallery.foundation.opengl.transform.AxisAngleTransform;
import com.oplus.gallery.foundation.opengl.transform.TiltTransform;
import java.util.Locale;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public class Pose {
    public static final int ANIMATION_ALPHA = 8;
    public static final int ANIMATION_COMPOSITE_ROTATE = 16;
    public static final int ANIMATION_IDLE = 64;
    public static final int ANIMATION_NONE = 0;
    public static final int ANIMATION_ROTATE = 2;
    public static final int ANIMATION_SCALE = 4;
    public static final int ANIMATION_TILT = 32;
    public static final int ANIMATION_TRANSLATE = 1;
    private static final float DIFF_ERROR = 0.001f;
    private static final float DIFF_FACTOR = 0.2f;
    private static final int FT_INDEX = 3;
    private static final int OG_INDEX = 0;
    private static final int OG_X = 0;
    private static final int OG_Y = 1;
    private static final int OG_Z = 2;
    private static final int POINT_ELEM_COUNT = 2;
    private static final int RT_INDEX = 2;
    private static final int RT_X = 6;
    private static final int RT_Y = 7;
    private static final int RT_Z = 8;
    private static final String TAG = "Pose";
    private static final int UP_INDEX = 1;
    private static final int UP_X = 3;
    private static final int UP_Y = 4;
    private static final int UP_Z = 5;
    private l38 mMirrorAnimator;
    private Vector mOriginPolyFt;
    private Vector mOriginPolyOg;
    private Vector mOriginPolyRt;
    private Vector mOriginPolyUp;
    private xan mRotateAnimator;
    private l38 mTiltAnimator;
    private Vector mPolyOg = new Vector(0.0f, 0.0f, 0.0f, 1);
    private Vector mPolyUp = new Vector(0.0f, 1.0f, 0.0f, 1);
    private Vector mPolyRt = new Vector(1.0f, 0.0f, 0.0f, 1);
    private Vector mPolyFt = new Vector(0.0f, 0.0f, 1.0f, 1);
    private Vector mScale = new Vector(1);
    private Vector mTranslate = new Vector(1);
    private float mAngle = 0.0f;
    private AxisAngleTransform mAxisAngleTransform = AxisAngleTransform.Empty.INSTANCE;
    private TiltTransform mTiltTransform = TiltTransform.InitTransform.INSTANCE;
    private Pose mTmpPose = null;
    private Object mTmpLock = new Object();

    private float calcRotate(Vector vector, Vector vector2, Vector vector3, Vector vector4) {
        float y = vector3.getY() - vector.getY();
        float x = vector3.getX() - vector.getX();
        if (((vector.getY() - vector3.getY()) * (vector2.getX() - vector3.getX())) - ((vector.getX() - vector3.getX()) * (vector2.getY() - vector3.getY())) < 0.0f) {
            x = -x;
        }
        return (float) Math.toDegrees(Math.atan2((double) y, (double) x));
    }

    private float calcScaleX(Vector vector, Vector vector2, Vector vector3, Vector vector4) {
        float y = vector3.getY() - vector.getY();
        float x = vector3.getX() - vector.getX();
        return ((float) Math.sqrt((double) ((x * x) + (y * y)))) * (((vector.getY() - vector3.getY()) * (vector2.getX() - vector3.getX())) - ((vector.getX() - vector3.getX()) * (vector2.getY() - vector3.getY())) < 0.0f ? -1.0f : 1.0f);
    }

    private float calcScaleY(Vector vector, Vector vector2, Vector vector3, Vector vector4) {
        float y = vector2.getY() - vector.getY();
        float x = vector2.getX() - vector.getX();
        return (float) Math.sqrt((double) ((x * x) + (y * y)));
    }

    private float calcScaleZ(Vector vector, Vector vector2, Vector vector3, Vector vector4) {
        float x = vector4.getX() - vector.getX();
        float y = vector4.getY() - vector.getY();
        float z = vector4.getZ() - vector.getZ();
        return (float) Math.sqrt((double) ((z * z) + (y * y) + (x * x)));
    }

    private void interpolatePolygon(Pose pose) {
        xan xan = this.mRotateAnimator;
        if (xan != null) {
            xan.g = System.currentTimeMillis();
            xan.f = true;
            xan.k = null;
            this.mPolyOg = this.mRotateAnimator.b(0);
            this.mPolyUp = this.mRotateAnimator.b(1);
            this.mPolyRt = this.mRotateAnimator.b(2);
            this.mPolyFt = this.mRotateAnimator.b(3);
            xan xan2 = this.mRotateAnimator;
            xan2.f = false;
            xan2.k = null;
        } else {
            Vector vector = this.mPolyOg;
            this.mPolyOg = Vector.diffSmooth(vector, pose.mPolyOg, vector);
            Vector vector2 = this.mPolyUp;
            this.mPolyUp = Vector.diffSmooth(vector2, pose.mPolyUp, vector2);
            Vector vector3 = this.mPolyRt;
            this.mPolyRt = Vector.diffSmooth(vector3, pose.mPolyRt, vector3);
            Vector vector4 = this.mPolyFt;
            this.mPolyFt = Vector.diffSmooth(vector4, pose.mPolyFt, vector4);
        }
        AxisAngleTransform clone = pose.mAxisAngleTransform.clone();
        TiltTransform clone2 = pose.mTiltTransform.clone();
        l38 l38 = this.mMirrorAnimator;
        if (l38 != null) {
            float f = l38.h;
            float a2 = l38.a();
            clone.apply(new AxisAngleTransform(clone.getAxis(), ((a2 * (l38.i - f)) + f) - clone.getAngle()));
        }
        l38 l382 = this.mTiltAnimator;
        if (l382 != null) {
            float a3 = l382.a();
            clone2.apply(new TiltTransform(this.mTiltTransform.getRotateX() + ((pose.mTiltTransform.getRotateX() - this.mTiltTransform.getRotateX()) * a3), this.mTiltTransform.getRotateY() + ((pose.mTiltTransform.getRotateY() - this.mTiltTransform.getRotateY()) * a3), pose.mTiltTransform.getImageWidth(), pose.mTiltTransform.getImageHeight(), false));
        }
        float calcRotate = calcRotate();
        float calcScaleX = calcScaleX();
        float calcScaleY = calcScaleY();
        float calcScaleZ = calcScaleZ();
        float translateX = this.mPolyOg.getTranslateX();
        float translateY = this.mPolyOg.getTranslateY();
        float translateZ = this.mPolyOg.getTranslateZ();
        this.mAngle = calcRotate;
        this.mAxisAngleTransform = clone;
        this.mTiltTransform = clone2;
        this.mScale.set(calcScaleX, calcScaleY, calcScaleZ);
        this.mTranslate.set(translateX, translateY, translateZ);
    }

    private void interpolatePolygonFromOrigin(Pose pose) {
        Vector vector = new Vector(this.mOriginPolyOg.getX(), this.mOriginPolyOg.getY(), this.mOriginPolyOg.getZ(), 1);
        Vector vector2 = new Vector(this.mOriginPolyUp.getX(), this.mOriginPolyUp.getY(), this.mOriginPolyUp.getZ(), 1);
        Vector vector3 = new Vector(this.mOriginPolyRt.getX(), this.mOriginPolyRt.getY(), this.mOriginPolyRt.getZ(), 1);
        Vector vector4 = new Vector(this.mOriginPolyFt.getX(), this.mOriginPolyFt.getY(), this.mOriginPolyFt.getZ(), 1);
        Vector diffSmooth = Vector.diffSmooth(vector, pose.mPolyOg, vector, false);
        Vector diffSmooth2 = Vector.diffSmooth(vector2, pose.mPolyUp, vector2, false);
        Vector diffSmooth3 = Vector.diffSmooth(vector3, pose.mPolyRt, vector3, false);
        Vector diffSmooth4 = Vector.diffSmooth(vector4, pose.mPolyFt, vector4, false);
        if (diffSmooth != null && diffSmooth2 != null && diffSmooth3 != null && diffSmooth4 != null) {
            float calcRotate = calcRotate(diffSmooth, diffSmooth2, diffSmooth3, diffSmooth4);
            float calcScaleX = calcScaleX(diffSmooth, diffSmooth2, diffSmooth3, diffSmooth4);
            float calcScaleY = calcScaleY(diffSmooth, diffSmooth2, diffSmooth3, diffSmooth4);
            float calcScaleZ = calcScaleZ(diffSmooth, diffSmooth2, diffSmooth3, diffSmooth4);
            float translateX = diffSmooth.getTranslateX();
            float translateY = diffSmooth.getTranslateY();
            float translateZ = diffSmooth.getTranslateZ();
            this.mAngle = calcRotate;
            this.mScale.set(calcScaleX, calcScaleY, calcScaleZ);
            this.mTranslate.set(translateX, translateY, translateZ);
        }
    }

    private void resetPolygon() {
        this.mPolyOg.set(0.0f, 0.0f, 0.0f);
        this.mPolyUp.set(0.0f, 1.0f, 0.0f);
        this.mPolyRt.set(1.0f, 0.0f, 0.0f);
        this.mPolyFt.set(0.0f, 0.0f, 1.0f);
    }

    public Matrix affine(Matrix matrix) {
        matrix.reset();
        matrix.translate(this.mTranslate.getX(), this.mTranslate.getY());
        matrix.scale(this.mScale.getX(), this.mScale.getY(), this.mScale.getZ());
        matrix.rotate(this.mAngle, 0.0f, 0.0f);
        return matrix;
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
        if (!(obj instanceof Pose)) {
            return super.equals(obj);
        }
        Pose pose = (Pose) obj;
        if (!equalsRzTSTransform(pose) || !equalsAxisAngleTransform(pose) || !equalsTiltTransform(pose)) {
            return false;
        }
        return true;
    }

    public boolean equalsAxisAngleTransform(Pose pose) {
        return this.mAxisAngleTransform.equals(pose.mAxisAngleTransform);
    }

    public boolean equalsRzTSTransform(Pose pose) {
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
        if (abs3 > 0.001f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (abs > 0.01f) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z || z2 || z3) {
            return false;
        }
        return true;
    }

    public boolean equalsTiltTransform(Pose pose) {
        return this.mTiltTransform.equals(pose.mTiltTransform);
    }

    public int forward(Pose pose, boolean z) {
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3;
        float f = this.mAngle;
        float x = this.mScale.getX();
        float y = this.mScale.getY();
        float z4 = this.mScale.getZ();
        float x2 = this.mTranslate.getX();
        float y2 = this.mTranslate.getY();
        float z5 = this.mTranslate.getZ();
        if (z) {
            interpolatePolygonFromOrigin(pose);
        } else {
            interpolatePolygon(pose);
        }
        correctPolygon(x2, y2, z5, x, y, z4, f, pose);
        l38 l38 = this.mMirrorAnimator;
        int i4 = 1;
        int i5 = 0;
        if (l38 == null || l38.e) {
            z2 = false;
        } else {
            z2 = true;
        }
        l38 l382 = this.mTiltAnimator;
        if (l382 == null || l382.e) {
            z3 = false;
        } else {
            z3 = true;
        }
        xan xan = this.mRotateAnimator;
        if (xan == null || xan.e) {
            i4 = 0;
        }
        if (i4 != 0) {
            i = 4;
        } else {
            i = 0;
        }
        if (i4 != 0) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        int i6 = i | i2 | i4;
        if (z3) {
            i3 = 32;
        } else {
            i3 = 0;
        }
        int i7 = i6 | i3;
        if (z2) {
            i5 = 16;
        }
        int i8 = i7 | i5;
        if (i8 != 0) {
            kg8.c(TAG, 3, new Function0(i8) { // from class: com.oplus.aiunit.vision.gkh

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f4619a;

                {
                    this.f4619a = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return bic.a("forward animationType ", this.f4619a);
                }
            });
        }
        return i8;
    }

    public boolean forwardEquals(Pose pose) {
        boolean z;
        synchronized (this.mTmpLock) {
            if (this.mTmpPose == null) {
                this.mTmpPose = new Pose();
            }
            this.mTmpPose.clone(this);
            z = false;
            if (this.mTmpPose.forward(pose, false) == 0) {
                z = true;
            }
        }
        return z;
    }

    public AxisAngleTransform getCompositeRotate() {
        return this.mAxisAngleTransform;
    }

    public final float getDegree() {
        return this.mAngle;
    }

    public Vector getPolyFt() {
        return this.mPolyFt;
    }

    public Vector getPolyOg() {
        return this.mPolyOg;
    }

    public Vector getPolyRt() {
        return this.mPolyRt;
    }

    public Vector getPolyUp() {
        return this.mPolyUp;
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

    public TiltTransform getTiltTransform() {
        return this.mTiltTransform;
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
        this.mAxisAngleTransform = AxisAngleTransform.Empty.INSTANCE;
        this.mScale.set(1.0f, 1.0f, 1.0f);
    }

    public final void set(float f, float f2, int i, float f3, float f4, float f5, float f6) {
        this.mTranslate.set(f, f2, (float) i);
        this.mScale.set(f3, f4, f5);
        this.mAngle = f6;
    }

    public void setCompositeRotate(AxisAngleTransform axisAngleTransform) {
        this.mAxisAngleTransform = axisAngleTransform.clone();
    }

    public void setMirrorAnimator(l38 l38) {
        this.mMirrorAnimator = l38;
    }

    public void setRotateAnimator(xan xan) {
        this.mRotateAnimator = xan;
    }

    public void setTiltAnimator(l38 l38) {
        this.mTiltAnimator = l38;
    }

    public void setTiltTransform(TiltTransform tiltTransform) {
        this.mTiltTransform = tiltTransform;
    }

    public void storeOriginVector() {
        this.mOriginPolyOg = new Vector(this.mPolyOg.getX(), this.mPolyOg.getY(), this.mPolyOg.getZ(), 1);
        this.mOriginPolyUp = new Vector(this.mPolyUp.getX(), this.mPolyUp.getY(), this.mPolyUp.getZ(), 1);
        this.mOriginPolyRt = new Vector(this.mPolyRt.getX(), this.mPolyRt.getY(), this.mPolyRt.getZ(), 1);
        this.mOriginPolyFt = new Vector(this.mPolyFt.getX(), this.mPolyFt.getY(), this.mPolyFt.getZ(), 1);
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "Pose[T(%f, %f, %f), S[%f](%f, %f, %f), R(%f) ]", Float.valueOf(getX()), Float.valueOf(getY()), Float.valueOf(getZ()), Float.valueOf(getScale()), Float.valueOf(getScaleX()), Float.valueOf(getScaleY()), Float.valueOf(getScaleZ()), Float.valueOf(getDegree()));
    }

    private float calcScaleY() {
        float y = this.mPolyUp.getY() - this.mPolyOg.getY();
        float x = this.mPolyUp.getX() - this.mPolyOg.getX();
        return (float) Math.sqrt((double) ((x * x) + (y * y)));
    }

    public void set(Pose pose) {
        this.mTranslate.set(pose.mTranslate);
        this.mScale.set(pose.mScale);
        this.mAngle = pose.mAngle;
        this.mAxisAngleTransform = pose.mAxisAngleTransform.clone();
        this.mTiltTransform = pose.mTiltTransform.clone();
    }

    private float calcScaleZ() {
        float x = this.mPolyFt.getX() - this.mPolyOg.getX();
        float y = this.mPolyFt.getY() - this.mPolyOg.getY();
        float z = this.mPolyFt.getZ() - this.mPolyOg.getZ();
        return (float) Math.sqrt((double) ((z * z) + (y * y) + (x * x)));
    }

    public Matrix affine() {
        Matrix matrix = new Matrix();
        matrix.postRotate(this.mAngle, 0.0f, 0.0f);
        matrix.postScale(this.mScale.getX(), this.mScale.getY());
        matrix.postTranslate(this.mTranslate.getX(), this.mTranslate.getY());
        return matrix;
    }

    private float calcRotate() {
        float y = this.mPolyRt.getY() - this.mPolyOg.getY();
        float x = this.mPolyRt.getX() - this.mPolyOg.getX();
        if (((this.mPolyOg.getY() - this.mPolyRt.getY()) * (this.mPolyUp.getX() - this.mPolyRt.getX())) - ((this.mPolyOg.getX() - this.mPolyRt.getX()) * (this.mPolyUp.getY() - this.mPolyRt.getY())) < 0.0f) {
            x = -x;
        }
        return (float) Math.toDegrees(Math.atan2((double) y, (double) x));
    }

    private float calcScaleX() {
        float y = this.mPolyRt.getY() - this.mPolyOg.getY();
        float x = this.mPolyRt.getX() - this.mPolyOg.getX();
        return ((float) Math.sqrt((double) ((x * x) + (y * y)))) * (((this.mPolyOg.getY() - this.mPolyRt.getY()) * (this.mPolyUp.getX() - this.mPolyRt.getX())) - ((this.mPolyOg.getX() - this.mPolyRt.getX()) * (this.mPolyUp.getY() - this.mPolyRt.getY())) < 0.0f ? -1.0f : 1.0f);
    }

    public CompoundMatrixProxy affine(CompoundMatrixProxy compoundMatrixProxy, float f, float f2) {
        affine(compoundMatrixProxy);
        compoundMatrixProxy.setAxisAngleTransform(this.mAxisAngleTransform.clone());
        compoundMatrixProxy.setTiltTransform(this.mTiltTransform.clone());
        compoundMatrixProxy.makeFinalMatrix(f, f2);
        return compoundMatrixProxy;
    }

    public void apply(CompoundMatrixProxy compoundMatrixProxy) {
        apply((Matrix) compoundMatrixProxy);
        this.mAxisAngleTransform = compoundMatrixProxy.getAxisAngleTransform().clone();
        this.mTiltTransform = compoundMatrixProxy.getTiltTransform().clone();
    }

    private void correctPolygon(float f, float f2, float f3, float f4, float f5, float f6, float f7, Pose pose) {
    }
}
