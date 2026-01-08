package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.MotionWidget;
import androidx.constraintlayout.core.motion.key.MotionKeyPosition;
import androidx.constraintlayout.core.motion.utils.Easing;
import com.oplus.aiunit.vision.jfg;
import com.oplus.aiunit.vision.kk;
import com.oplus.aiunit.vision.kw5;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public class MotionPaths implements Comparable<MotionPaths> {
    public static final int CARTESIAN = 0;
    public static final boolean DEBUG = false;
    static final int OFF_HEIGHT = 4;
    static final int OFF_PATH_ROTATE = 5;
    static final int OFF_POSITION = 0;
    static final int OFF_WIDTH = 3;
    static final int OFF_X = 1;
    static final int OFF_Y = 2;
    public static final boolean OLD_WAY = false;
    public static final int PERPENDICULAR = 1;
    public static final int SCREEN = 2;
    public static final String TAG = "MotionPaths";
    static String[] names = {"position", "x", "y", "width", "height", "pathRotate"};
    HashMap<String, CustomVariable> customAttributes;
    float height;
    int mAnimateCircleAngleTo;
    int mAnimateRelativeTo;
    int mDrawPath;
    Easing mKeyFrameEasing;
    int mMode;
    int mPathMotionArc;
    float mPathRotate;
    float mProgress;
    float mRelativeAngle;
    Motion mRelativeToController;
    double[] mTempDelta;
    double[] mTempValue;
    float position;
    float time;
    float width;
    float x;
    float y;

    public MotionPaths() {
        this.mDrawPath = 0;
        this.mPathRotate = Float.NaN;
        this.mProgress = Float.NaN;
        this.mPathMotionArc = -1;
        this.mAnimateRelativeTo = -1;
        this.mRelativeAngle = Float.NaN;
        this.mRelativeToController = null;
        this.customAttributes = new HashMap<>();
        this.mMode = 0;
        this.mTempValue = new double[18];
        this.mTempDelta = new double[18];
    }

    private boolean diff(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            if (Float.isNaN(f) != Float.isNaN(f2)) {
                return true;
            }
            return false;
        } else if (Math.abs(f - f2) > 1.0E-6f) {
            return true;
        } else {
            return false;
        }
    }

    private static final float xRotate(float f, float f2, float f3, float f4, float f5, float f6) {
        return (((f5 - f3) * f2) - ((f6 - f4) * f)) + f3;
    }

    private static final float yRotate(float f, float f2, float f3, float f4, float f5, float f6) {
        return kk.a(f6 - f4, f2, (f5 - f3) * f, f4);
    }

    public void applyParameters(MotionWidget motionWidget) {
        this.mKeyFrameEasing = Easing.getInterpolator(motionWidget.motion.mTransitionEasing);
        MotionWidget.Motion motion = motionWidget.motion;
        this.mPathMotionArc = motion.mPathMotionArc;
        this.mAnimateRelativeTo = motion.mAnimateRelativeTo;
        this.mPathRotate = motion.mPathRotate;
        this.mDrawPath = motion.mDrawPath;
        this.mAnimateCircleAngleTo = motion.mAnimateCircleAngleTo;
        this.mProgress = motionWidget.propertySet.mProgress;
        this.mRelativeAngle = 0.0f;
        for (String str : motionWidget.getCustomAttributeNames()) {
            CustomVariable customAttribute = motionWidget.getCustomAttribute(str);
            if (customAttribute != null && customAttribute.isContinuous()) {
                this.customAttributes.put(str, customAttribute);
            }
        }
    }

    public void configureRelativeTo(Motion motion) {
        motion.getPos((double) this.mProgress);
    }

    public void different(MotionPaths motionPaths, boolean[] zArr, String[] strArr, boolean z) {
        boolean diff = diff(this.x, motionPaths.x);
        boolean diff2 = diff(this.y, motionPaths.y);
        zArr[0] = zArr[0] | diff(this.position, motionPaths.position);
        boolean z2 = diff | diff2 | z;
        zArr[1] = zArr[1] | z2;
        zArr[2] = z2 | zArr[2];
        zArr[3] = zArr[3] | diff(this.width, motionPaths.width);
        zArr[4] = diff(this.height, motionPaths.height) | zArr[4];
    }

    public void fillStandard(double[] dArr, int[] iArr) {
        float[] fArr = {this.position, this.x, this.y, this.width, this.height, this.mPathRotate};
        int i = 0;
        for (int i2 : iArr) {
            if (i2 < 6) {
                dArr[i] = (double) fArr[i2];
                i++;
            }
        }
    }

    public void getBounds(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.width;
        float f2 = this.height;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f3 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 3) {
                f = f3;
            } else if (i3 == 4) {
                f2 = f3;
            }
        }
        fArr[i] = f;
        fArr[i + 1] = f2;
    }

    public void getCenter(double d, int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.x;
        float f2 = this.y;
        float f3 = this.width;
        float f4 = this.height;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f5 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f = f5;
            } else if (i3 == 2) {
                f2 = f5;
            } else if (i3 == 3) {
                f3 = f5;
            } else if (i3 == 4) {
                f4 = f5;
            }
        }
        Motion motion = this.mRelativeToController;
        if (motion != null) {
            float[] fArr2 = new float[2];
            motion.getCenter(d, fArr2, new float[2]);
            float f6 = fArr2[0];
            double d2 = (double) f;
            double d3 = (double) f2;
            f2 = (float) ((((double) fArr2[1]) - (Math.cos(d3) * d2)) - ((double) (f4 / 2.0f)));
            f = (float) (jfg.b(d3, d2, (double) f6) - ((double) (f3 / 2.0f)));
        }
        fArr[i] = (f3 / 2.0f) + f + 0.0f;
        fArr[i + 1] = (f4 / 2.0f) + f2 + 0.0f;
    }

    public void getCenterVelocity(double d, int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.x;
        float f2 = this.y;
        float f3 = this.width;
        float f4 = this.height;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f5 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f = f5;
            } else if (i3 == 2) {
                f2 = f5;
            } else if (i3 == 3) {
                f3 = f5;
            } else if (i3 == 4) {
                f4 = f5;
            }
        }
        Motion motion = this.mRelativeToController;
        if (motion != null) {
            float[] fArr2 = new float[2];
            motion.getCenter(d, fArr2, new float[2]);
            float f6 = fArr2[0];
            double d2 = (double) f;
            double d3 = (double) f2;
            f2 = (float) ((((double) fArr2[1]) - (Math.cos(d3) * d2)) - ((double) (f4 / 2.0f)));
            f = (float) (jfg.b(d3, d2, (double) f6) - ((double) (f3 / 2.0f)));
        }
        fArr[i] = (f3 / 2.0f) + f + 0.0f;
        fArr[i + 1] = (f4 / 2.0f) + f2 + 0.0f;
    }

    public int getCustomData(String str, double[] dArr, int i) {
        CustomVariable customVariable = this.customAttributes.get(str);
        int i2 = 0;
        if (customVariable == null) {
            return 0;
        }
        if (customVariable.numberOfInterpolatedValues() == 1) {
            dArr[i] = (double) customVariable.getValueToInterpolate();
            return 1;
        }
        int numberOfInterpolatedValues = customVariable.numberOfInterpolatedValues();
        float[] fArr = new float[numberOfInterpolatedValues];
        customVariable.getValuesToInterpolate(fArr);
        while (i2 < numberOfInterpolatedValues) {
            dArr[i] = (double) fArr[i2];
            i2++;
            i++;
        }
        return numberOfInterpolatedValues;
    }

    public int getCustomDataCount(String str) {
        CustomVariable customVariable = this.customAttributes.get(str);
        if (customVariable == null) {
            return 0;
        }
        return customVariable.numberOfInterpolatedValues();
    }

    public void getRect(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.x;
        float f2 = this.y;
        float f3 = this.width;
        float f4 = this.height;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f5 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f = f5;
            } else if (i3 == 2) {
                f2 = f5;
            } else if (i3 == 3) {
                f3 = f5;
            } else if (i3 == 4) {
                f4 = f5;
            }
        }
        Motion motion = this.mRelativeToController;
        if (motion != null) {
            float centerX = motion.getCenterX();
            double d = (double) centerX;
            double d2 = (double) f;
            double d3 = (double) f2;
            f2 = (float) ((((double) this.mRelativeToController.getCenterY()) - (Math.cos(d3) * d2)) - ((double) (f4 / 2.0f)));
            f = (float) (jfg.b(d3, d2, d) - ((double) (f3 / 2.0f)));
        }
        float f6 = f3 + f;
        float f7 = f4 + f2;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        int i4 = i + 1;
        fArr[i] = f + 0.0f;
        int i5 = i4 + 1;
        fArr[i4] = f2 + 0.0f;
        int i6 = i5 + 1;
        fArr[i5] = f6 + 0.0f;
        int i7 = i6 + 1;
        fArr[i6] = f2 + 0.0f;
        int i8 = i7 + 1;
        fArr[i7] = f6 + 0.0f;
        int i9 = i8 + 1;
        fArr[i8] = f7 + 0.0f;
        fArr[i9] = f + 0.0f;
        fArr[i9 + 1] = f7 + 0.0f;
    }

    public boolean hasCustomData(String str) {
        return this.customAttributes.containsKey(str);
    }

    public void initCartesian(MotionKeyPosition motionKeyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5 = ((float) motionKeyPosition.mFramePosition) / 100.0f;
        this.time = f5;
        this.mDrawPath = motionKeyPosition.mDrawPath;
        if (Float.isNaN(motionKeyPosition.mPercentWidth)) {
            f = f5;
        } else {
            f = motionKeyPosition.mPercentWidth;
        }
        if (Float.isNaN(motionKeyPosition.mPercentHeight)) {
            f2 = f5;
        } else {
            f2 = motionKeyPosition.mPercentHeight;
        }
        float f6 = motionPaths2.width;
        float f7 = motionPaths.width;
        float f8 = f6 - f7;
        float f9 = motionPaths2.height;
        float f10 = motionPaths.height;
        float f11 = f9 - f10;
        this.position = this.time;
        float f12 = motionPaths.x;
        float f13 = motionPaths.y;
        float f14 = ((f6 / 2.0f) + motionPaths2.x) - ((f7 / 2.0f) + f12);
        float f15 = ((f9 / 2.0f) + motionPaths2.y) - ((f10 / 2.0f) + f13);
        float f16 = f8 * f;
        float f17 = f16 / 2.0f;
        this.x = (float) ((int) (((f14 * f5) + f12) - f17));
        float f18 = (f15 * f5) + f13;
        float f19 = f11 * f2;
        float f20 = f19 / 2.0f;
        this.y = (float) ((int) (f18 - f20));
        this.width = (float) ((int) (f7 + f16));
        this.height = (float) ((int) (f10 + f19));
        if (Float.isNaN(motionKeyPosition.mPercentX)) {
            f3 = f5;
        } else {
            f3 = motionKeyPosition.mPercentX;
        }
        float f21 = 0.0f;
        if (Float.isNaN(motionKeyPosition.mAltPercentY)) {
            f4 = 0.0f;
        } else {
            f4 = motionKeyPosition.mAltPercentY;
        }
        if (!Float.isNaN(motionKeyPosition.mPercentY)) {
            f5 = motionKeyPosition.mPercentY;
        }
        if (!Float.isNaN(motionKeyPosition.mAltPercentX)) {
            f21 = motionKeyPosition.mAltPercentX;
        }
        this.mMode = 0;
        this.x = (float) ((int) (((f21 * f15) + ((f3 * f14) + motionPaths.x)) - f17));
        this.y = (float) ((int) (((f15 * f5) + ((f14 * f4) + motionPaths.y)) - f20));
        this.mKeyFrameEasing = Easing.getInterpolator(motionKeyPosition.mTransitionEasing);
        this.mPathMotionArc = motionKeyPosition.mPathMotionArc;
    }

    public void initPath(MotionKeyPosition motionKeyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f;
        float f2;
        float f3;
        float f4 = ((float) motionKeyPosition.mFramePosition) / 100.0f;
        this.time = f4;
        this.mDrawPath = motionKeyPosition.mDrawPath;
        if (Float.isNaN(motionKeyPosition.mPercentWidth)) {
            f = f4;
        } else {
            f = motionKeyPosition.mPercentWidth;
        }
        if (Float.isNaN(motionKeyPosition.mPercentHeight)) {
            f2 = f4;
        } else {
            f2 = motionKeyPosition.mPercentHeight;
        }
        float f5 = motionPaths2.width - motionPaths.width;
        float f6 = motionPaths2.height - motionPaths.height;
        this.position = this.time;
        if (!Float.isNaN(motionKeyPosition.mPercentX)) {
            f4 = motionKeyPosition.mPercentX;
        }
        float f7 = motionPaths.x;
        float f8 = motionPaths.width;
        float f9 = motionPaths.y;
        float f10 = motionPaths.height;
        float f11 = (motionPaths2.width / 2.0f) + motionPaths2.x;
        float f12 = f11 - ((f8 / 2.0f) + f7);
        float f13 = ((motionPaths2.height / 2.0f) + motionPaths2.y) - ((f10 / 2.0f) + f9);
        float f14 = f12 * f4;
        float f15 = f5 * f;
        float f16 = f15 / 2.0f;
        this.x = (float) ((int) ((f7 + f14) - f16));
        float f17 = f4 * f13;
        float f18 = f6 * f2;
        float f19 = f18 / 2.0f;
        this.y = (float) ((int) ((f9 + f17) - f19));
        this.width = (float) ((int) (f8 + f15));
        this.height = (float) ((int) (f10 + f18));
        if (Float.isNaN(motionKeyPosition.mPercentY)) {
            f3 = 0.0f;
        } else {
            f3 = motionKeyPosition.mPercentY;
        }
        this.mMode = 1;
        float f20 = (float) ((int) ((motionPaths.x + f14) - f16));
        float f21 = (float) ((int) ((motionPaths.y + f17) - f19));
        this.x = f20 + ((-f13) * f3);
        this.y = f21 + (f12 * f3);
        this.mAnimateRelativeTo = this.mAnimateRelativeTo;
        this.mKeyFrameEasing = Easing.getInterpolator(motionKeyPosition.mTransitionEasing);
        this.mPathMotionArc = motionKeyPosition.mPathMotionArc;
    }

    public void initPolar(int i, int i2, MotionKeyPosition motionKeyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7 = ((float) motionKeyPosition.mFramePosition) / 100.0f;
        this.time = f7;
        this.mDrawPath = motionKeyPosition.mDrawPath;
        this.mMode = motionKeyPosition.mPositionType;
        if (Float.isNaN(motionKeyPosition.mPercentWidth)) {
            f = f7;
        } else {
            f = motionKeyPosition.mPercentWidth;
        }
        if (Float.isNaN(motionKeyPosition.mPercentHeight)) {
            f2 = f7;
        } else {
            f2 = motionKeyPosition.mPercentHeight;
        }
        float f8 = motionPaths2.width;
        float f9 = motionPaths.width;
        float f10 = motionPaths2.height;
        float f11 = motionPaths.height;
        this.position = this.time;
        this.width = (float) ((int) (((f8 - f9) * f) + f9));
        this.height = (float) ((int) (((f10 - f11) * f2) + f11));
        int i3 = motionKeyPosition.mPositionType;
        if (i3 == 1) {
            if (Float.isNaN(motionKeyPosition.mPercentX)) {
                f3 = f7;
            } else {
                f3 = motionKeyPosition.mPercentX;
            }
            float f12 = motionPaths2.x;
            float f13 = motionPaths.x;
            this.x = kw5.a(f12, f13, f3, f13);
            if (!Float.isNaN(motionKeyPosition.mPercentY)) {
                f7 = motionKeyPosition.mPercentY;
            }
            float f14 = motionPaths2.y;
            float f15 = motionPaths.y;
            this.y = kw5.a(f14, f15, f7, f15);
        } else if (i3 != 2) {
            if (Float.isNaN(motionKeyPosition.mPercentX)) {
                f6 = f7;
            } else {
                f6 = motionKeyPosition.mPercentX;
            }
            float f16 = motionPaths2.x;
            float f17 = motionPaths.x;
            this.x = kw5.a(f16, f17, f6, f17);
            if (!Float.isNaN(motionKeyPosition.mPercentY)) {
                f7 = motionKeyPosition.mPercentY;
            }
            float f18 = motionPaths2.y;
            float f19 = motionPaths.y;
            this.y = kw5.a(f18, f19, f7, f19);
        } else {
            if (Float.isNaN(motionKeyPosition.mPercentX)) {
                float f20 = motionPaths2.x;
                float f21 = motionPaths.x;
                f4 = kw5.a(f20, f21, f7, f21);
            } else {
                f4 = Math.min(f2, f) * motionKeyPosition.mPercentX;
            }
            this.x = f4;
            if (Float.isNaN(motionKeyPosition.mPercentY)) {
                float f22 = motionPaths2.y;
                float f23 = motionPaths.y;
                f5 = kw5.a(f22, f23, f7, f23);
            } else {
                f5 = motionKeyPosition.mPercentY;
            }
            this.y = f5;
        }
        this.mAnimateRelativeTo = motionPaths.mAnimateRelativeTo;
        this.mKeyFrameEasing = Easing.getInterpolator(motionKeyPosition.mTransitionEasing);
        this.mPathMotionArc = motionKeyPosition.mPathMotionArc;
    }

    public void initScreen(int i, int i2, MotionKeyPosition motionKeyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f;
        float f2;
        float f3 = ((float) motionKeyPosition.mFramePosition) / 100.0f;
        this.time = f3;
        this.mDrawPath = motionKeyPosition.mDrawPath;
        if (Float.isNaN(motionKeyPosition.mPercentWidth)) {
            f = f3;
        } else {
            f = motionKeyPosition.mPercentWidth;
        }
        if (Float.isNaN(motionKeyPosition.mPercentHeight)) {
            f2 = f3;
        } else {
            f2 = motionKeyPosition.mPercentHeight;
        }
        float f4 = motionPaths2.width;
        float f5 = motionPaths.width;
        float f6 = f4 - f5;
        float f7 = motionPaths2.height;
        float f8 = motionPaths.height;
        float f9 = f7 - f8;
        this.position = this.time;
        float f10 = motionPaths.x;
        float f11 = motionPaths.y;
        float f12 = (f4 / 2.0f) + motionPaths2.x;
        float f13 = (f7 / 2.0f) + motionPaths2.y;
        float f14 = f6 * f;
        this.x = (float) ((int) ((((f12 - ((f5 / 2.0f) + f10)) * f3) + f10) - (f14 / 2.0f)));
        float f15 = f9 * f2;
        this.y = (float) ((int) ((((f13 - ((f8 / 2.0f) + f11)) * f3) + f11) - (f15 / 2.0f)));
        this.width = (float) ((int) (f5 + f14));
        this.height = (float) ((int) (f8 + f15));
        this.mMode = 2;
        if (!Float.isNaN(motionKeyPosition.mPercentX)) {
            this.x = (float) ((int) (motionKeyPosition.mPercentX * ((float) ((int) (((float) i) - this.width)))));
        }
        if (!Float.isNaN(motionKeyPosition.mPercentY)) {
            this.y = (float) ((int) (motionKeyPosition.mPercentY * ((float) ((int) (((float) i2) - this.height)))));
        }
        this.mAnimateRelativeTo = this.mAnimateRelativeTo;
        this.mKeyFrameEasing = Easing.getInterpolator(motionKeyPosition.mTransitionEasing);
        this.mPathMotionArc = motionKeyPosition.mPathMotionArc;
    }

    public void setBounds(float f, float f2, float f3, float f4) {
        this.x = f;
        this.y = f2;
        this.width = f3;
        this.height = f4;
    }

    public void setDpDt(float f, float f2, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i = 0; i < iArr.length; i++) {
            float f7 = (float) dArr[i];
            double d = dArr2[i];
            int i2 = iArr[i];
            if (i2 == 1) {
                f4 = f7;
            } else if (i2 == 2) {
                f6 = f7;
            } else if (i2 == 3) {
                f3 = f7;
            } else if (i2 == 4) {
                f5 = f7;
            }
        }
        float f8 = f4 - ((0.0f * f3) / 2.0f);
        float f9 = f6 - ((0.0f * f5) / 2.0f);
        fArr[0] = kk.a((f3 * 1.0f) + f8, f, (1.0f - f) * f8, 0.0f);
        fArr[1] = kk.a((f5 * 1.0f) + f9, f2, (1.0f - f2) * f9, 0.0f);
    }

    public void setView(float f, MotionWidget motionWidget, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3) {
        MotionWidget motionWidget2;
        float f2 = this.x;
        float f3 = this.y;
        float f4 = this.width;
        float f5 = this.height;
        if (iArr.length != 0 && this.mTempValue.length <= iArr[iArr.length - 1]) {
            int i = iArr[iArr.length - 1] + 1;
            this.mTempValue = new double[i];
            this.mTempDelta = new double[i];
        }
        Arrays.fill(this.mTempValue, Double.NaN);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            double[] dArr4 = this.mTempValue;
            int i3 = iArr[i2];
            dArr4[i3] = dArr[i2];
            this.mTempDelta[i3] = dArr2[i2];
        }
        float f6 = Float.NaN;
        int i4 = 0;
        float f7 = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        while (true) {
            double[] dArr5 = this.mTempValue;
            if (i4 >= dArr5.length) {
                break;
            }
            double d = 0.0d;
            if (!Double.isNaN(dArr5[i4]) || !(dArr3 == null || dArr3[i4] == 0.0d)) {
                if (dArr3 != null) {
                    d = dArr3[i4];
                }
                if (!Double.isNaN(this.mTempValue[i4])) {
                    d = this.mTempValue[i4] + d;
                }
                float f11 = (float) d;
                float f12 = (float) this.mTempDelta[i4];
                if (i4 == 1) {
                    f2 = f11;
                    f7 = f12;
                } else if (i4 == 2) {
                    f3 = f11;
                    f8 = f12;
                } else if (i4 == 3) {
                    f4 = f11;
                    f9 = f12;
                } else if (i4 == 4) {
                    f5 = f11;
                    f10 = f12;
                } else if (i4 == 5) {
                    f6 = f11;
                }
            }
            i4++;
        }
        Motion motion = this.mRelativeToController;
        if (motion != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            motion.getCenter((double) f, fArr, fArr2);
            float f13 = fArr[0];
            float f14 = fArr[1];
            float f15 = fArr2[0];
            float f16 = fArr2[1];
            double d2 = (double) f2;
            double d3 = (double) f3;
            float b = (float) (jfg.b(d3, d2, (double) f13) - ((double) (f4 / 2.0f)));
            float cos = (float) ((((double) f14) - (Math.cos(d3) * d2)) - ((double) (f5 / 2.0f)));
            double d4 = (double) f7;
            double b2 = jfg.b(d3, d4, (double) f15);
            double d5 = (double) f8;
            float cos2 = (float) ((Math.cos(d3) * d2 * d5) + b2);
            float sin = (float) ((Math.sin(d3) * d2 * d5) + (((double) f16) - (Math.cos(d3) * d4)));
            if (dArr2.length >= 2) {
                dArr2[0] = (double) cos2;
                dArr2[1] = (double) sin;
            }
            if (!Float.isNaN(f6)) {
                motionWidget2 = motionWidget;
                motionWidget2.setRotationZ((float) (Math.toDegrees(Math.atan2((double) sin, (double) cos2)) + ((double) f6)));
            } else {
                motionWidget2 = motionWidget;
            }
            f3 = cos;
            f2 = b;
        } else {
            motionWidget2 = motionWidget;
            if (!Float.isNaN(f6)) {
                motionWidget2.setRotationZ((float) (Math.toDegrees(Math.atan2((double) ((f10 / 2.0f) + f8), (double) ((f9 / 2.0f) + f7))) + ((double) f6) + ((double) 0.0f)));
            }
        }
        float f17 = f2 + 0.5f;
        float f18 = f3 + 0.5f;
        motionWidget2.layout((int) f17, (int) f18, (int) (f17 + f4), (int) (f18 + f5));
    }

    public void setupRelative(Motion motion, MotionPaths motionPaths) {
        double d = (double) ((((this.width / 2.0f) + this.x) - motionPaths.x) - (motionPaths.width / 2.0f));
        double d2 = (double) ((((this.height / 2.0f) + this.y) - motionPaths.y) - (motionPaths.height / 2.0f));
        this.mRelativeToController = motion;
        this.x = (float) Math.hypot(d2, d);
        if (Float.isNaN(this.mRelativeAngle)) {
            this.y = (float) (Math.atan2(d2, d) + 1.5707963267948966d);
        } else {
            this.y = (float) Math.toRadians((double) this.mRelativeAngle);
        }
    }

    public int compareTo(MotionPaths motionPaths) {
        return Float.compare(this.position, motionPaths.position);
    }

    public MotionPaths(int i, int i2, MotionKeyPosition motionKeyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        this.mDrawPath = 0;
        this.mPathRotate = Float.NaN;
        this.mProgress = Float.NaN;
        this.mPathMotionArc = -1;
        this.mAnimateRelativeTo = -1;
        this.mRelativeAngle = Float.NaN;
        this.mRelativeToController = null;
        this.customAttributes = new HashMap<>();
        this.mMode = 0;
        this.mTempValue = new double[18];
        this.mTempDelta = new double[18];
        if (motionPaths.mAnimateRelativeTo != -1) {
            initPolar(i, i2, motionKeyPosition, motionPaths, motionPaths2);
            return;
        }
        int i3 = motionKeyPosition.mPositionType;
        if (i3 == 1) {
            initPath(motionKeyPosition, motionPaths, motionPaths2);
        } else if (i3 != 2) {
            initCartesian(motionKeyPosition, motionPaths, motionPaths2);
        } else {
            initScreen(i, i2, motionKeyPosition, motionPaths, motionPaths2);
        }
    }

    public void getCenter(double d, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f = this.x;
        float f2 = this.y;
        float f3 = this.width;
        float f4 = this.height;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        for (int i = 0; i < iArr.length; i++) {
            float f9 = (float) dArr[i];
            float f10 = (float) dArr2[i];
            int i2 = iArr[i];
            if (i2 == 1) {
                f = f9;
                f5 = f10;
            } else if (i2 == 2) {
                f2 = f9;
                f7 = f10;
            } else if (i2 == 3) {
                f3 = f9;
                f6 = f10;
            } else if (i2 == 4) {
                f4 = f9;
                f8 = f10;
            }
        }
        float f11 = 2.0f;
        float f12 = (f6 / 2.0f) + f5;
        float f13 = (f8 / 2.0f) + f7;
        Motion motion = this.mRelativeToController;
        if (motion != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            motion.getCenter(d, fArr3, fArr4);
            float f14 = fArr3[0];
            float f15 = fArr3[1];
            float f16 = fArr4[0];
            float f17 = fArr4[1];
            double d2 = (double) f;
            double d3 = (double) f2;
            float b = (float) (jfg.b(d3, d2, (double) f14) - ((double) (f3 / 2.0f)));
            float cos = (float) ((((double) f15) - (Math.cos(d3) * d2)) - ((double) (f4 / 2.0f)));
            double d4 = (double) f5;
            double b2 = jfg.b(d3, d4, (double) f16);
            double d5 = (double) f7;
            f13 = (float) jfg.b(d3, d5, ((double) f17) - (Math.cos(d3) * d4));
            f11 = 2.0f;
            f = b;
            f2 = cos;
            f12 = (float) ((Math.cos(d3) * d5) + b2);
        }
        fArr[0] = (f3 / f11) + f + 0.0f;
        fArr[1] = (f4 / f11) + f2 + 0.0f;
        fArr2[0] = f12;
        fArr2[1] = f13;
    }
}
