package com.coui.appcompat.animation;

import android.annotation.SuppressLint;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.annotation.NonNull;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.COUISpringDragHelper;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.j61;
import com.oplus.aiunit.vision.q93;
import com.oplus.aiunit.vision.zl2;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class COUISpringDragHelper {
    private static final int ANIM_X_RUNNING = 1;
    private static final int ANIM_Y_RUNNING = 2;
    private static final int ATTACH_FLAG_UNSET = 0;
    private static final int ATTACH_FLAG_X = 1;
    private static final int ATTACH_FLAG_XY = 3;
    private static final int ATTACH_FLAG_Y = 2;
    public static final int CHANGING = 1;
    private static final float DEFAULT_BOUNCE_ATTACH = 0.2f;
    private static final float DEFAULT_BOUNCE_DRAG = 0.15f;
    private static final float DEFAULT_CURVE_RATIO = 0.55f;
    private static final float DEFAULT_MAX_SIZE = 800.0f;
    private static final float DEFAULT_MIN_SIZE = 100.0f;
    private static final float DEFAULT_OVER_DISTANCE = 20.0f;
    private static final float DEFAULT_RESPONSE_ATTACH = 0.4f;
    private static final float DEFAULT_RESPONSE_DRAG = 0.15f;
    private static final int DRAGGING = 4;
    public static final int IDLE = 0;
    private static final int MAX_VELOCITY = 12000;
    private static final int MILLISECOND_VELOCITY_UNIT = 1000;
    private static final float MINCHANGE = 0.01f;
    private static final int MOVE_DISTANCE_MIN = 1;
    public static final String TAG = "COUISpringDragHelper";
    private static final int TRANSFORM_DISTANCE = 8;
    private static final int TRANSFORM_VELOCITY = 2000;
    private static final float UNSET = Float.MIN_VALUE;
    private final COUISpringAnimation mAnimX;
    private final COUISpringAnimation mAnimY;
    private float mBounceAttach;
    private float mBounceDrag;
    private float mCurX;
    private float mCurY;
    private float mCurveRatio;
    private final Vec2 mCustomMax;
    private final Vec2 mCustomMin;
    private boolean mDebug;
    private boolean mDeltaSatisfy;
    private float mDeltaX;
    private float mDeltaY;
    private float mDownX;
    private float mDownY;
    private final FloatValueHolder mFloatValueHolderX;
    private final FloatValueHolder mFloatValueHolderY;
    private float mMaxOverDistanceX;
    private float mMaxOverDistanceY;
    private Vec2 mMaxPosition;
    private Vec2 mMinPosition;
    private float mResponseAttach;
    private float mResponseDrag;
    private final SpringChangeObserver mSpringChangeObserver;
    private final COUISpringForce mSpringX;
    private final COUISpringForce mSpringY;
    private ArrayList<Vec2> mStableList;
    private float mStartX;
    private float mStartY;
    private int mStatus;
    private float mTransformDistance;
    private float mTransformVelocity;
    private VelocityTracker mVelocityTracker;

    /* loaded from: classes5.dex */
    public interface SpringChangeObserver {
        void onSizeChange(float f, float f2);

        void onStateChange(int i);
    }

    public COUISpringDragHelper(SpringChangeObserver springChangeObserver, ArrayList<Vec2> arrayList) {
        this(springChangeObserver, arrayList, DEFAULT_CURVE_RATIO, 20.0f, 20.0f, 2000.0f, 8.0f);
    }

    private void beginDrag(float f, float f2) {
        if (this.mStartX == Float.MIN_VALUE || this.mStartY == Float.MIN_VALUE) {
            this.mStartX = 0.0f;
            this.mStartY = 0.0f;
            Log.d(TAG, "beginDrag : startValue is Unset");
        }
        this.mDownX = f;
        this.mDownY = f2;
        int i = this.mStatus;
        if ((i & 4) == 0) {
            onStateChange(i | 4);
        }
        this.mDeltaSatisfy = false;
        float f3 = this.mStartX - f;
        this.mDeltaX = f3;
        this.mDeltaY = this.mStartY - f2;
        this.mAnimX.setStartValue(f3 + f);
        this.mAnimY.setStartValue(this.mDeltaY + f2);
        this.mSpringX.setResponse(this.mResponseDrag).setBounce(this.mBounceDrag);
        this.mSpringY.setResponse(this.mResponseDrag).setBounce(this.mBounceDrag);
        Log.d(TAG, "beginDrag : startSize:" + this.mStartX + "," + this.mStartY + ",startValue:" + (f + this.mDeltaX) + "," + (f2 + this.mDeltaY));
    }

    private void dragTo(float f, float f2) {
        dragTo(f, f2, false);
    }

    @SuppressLint({"NewApi"})
    private Vec2 findNeighborWithX(float f, float f2, float f3, ArrayList<Vec2> arrayList) {
        boolean z;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList2.sort(new Comparator(f3) { // from class: com.oplus.aiunit.vision.tl2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ float f10398a;

            {
                this.f10398a = r1;
            }

            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return COUISpringDragHelper.d(this.f10398a, (COUISpringDragHelper.Vec2) obj, (COUISpringDragHelper.Vec2) obj2);
            }
        });
        Iterator it = arrayList2.iterator();
        Vec2 vec2 = null;
        Vec2 vec22 = null;
        while (true) {
            boolean z2 = true;
            if (!it.hasNext()) {
                break;
            }
            Vec2 vec23 = (Vec2) it.next();
            if ((f3 >= 0.0f || vec23.mX >= f) && (f3 <= 0.0f || vec23.mX <= f)) {
                z = false;
            } else {
                z = true;
            }
            if (vec23.mY != f2) {
                z2 = false;
            }
            if (!z || !z2) {
                if (z && vec22 == null) {
                    vec22 = vec23;
                }
            } else if (vec2 == null) {
                vec2 = vec23;
            }
        }
        if (vec2 == null) {
            if (vec22 != null) {
                vec2 = vec22;
            } else {
                vec2 = (Vec2) q93.a(arrayList2, 1);
            }
        }
        Log.d(TAG, "getAttachPosition : attachFlag-1: xOrderPosition:" + arrayList2 + ",result:" + vec2);
        return vec2;
    }

    @SuppressLint({"NewApi"})
    private Vec2 findNeighborWithXY(float f, float f2, float f3, float f4, ArrayList<Vec2> arrayList) {
        Vec2 vec2;
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList2.sort(new Comparator(f4, f3) { // from class: com.oplus.aiunit.vision.sl2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ float f9973a;
            public final /* synthetic */ float b;

            {
                this.f9973a = r1;
                this.b = r2;
            }

            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return COUISpringDragHelper.a(this.f9973a, this.b, (COUISpringDragHelper.Vec2) obj, (COUISpringDragHelper.Vec2) obj2);
            }
        });
        Iterator it = arrayList2.iterator();
        Vec2 vec22 = null;
        Vec2 vec23 = null;
        Vec2 vec24 = null;
        Vec2 vec25 = null;
        Vec2 vec26 = null;
        while (true) {
            boolean z4 = true;
            if (!it.hasNext()) {
                break;
            }
            Vec2 vec27 = (Vec2) it.next();
            if ((f4 >= 0.0f || vec27.mY >= f2) && (f4 <= 0.0f || vec27.mY <= f2)) {
                z = false;
            } else {
                z = true;
            }
            if ((f3 >= 0.0f || vec27.mX >= f) && (f3 <= 0.0f || vec27.mX <= f)) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (vec27.mY == f2) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (vec27.mX != f) {
                z4 = false;
            }
            if (!z2 || !z) {
                if (!z || !z4) {
                    if (!z2 || !z3) {
                        if (z) {
                            if (vec25 == null) {
                                vec25 = vec27;
                            }
                        } else if (z2 && vec26 == null) {
                            vec26 = vec27;
                        }
                    } else if (vec24 == null) {
                        vec24 = vec27;
                    }
                } else if (vec23 == null) {
                    vec23 = vec27;
                }
            } else if (vec22 == null) {
                vec22 = vec27;
            }
        }
        if (vec22 != null) {
            vec2 = vec22;
        } else if (vec23 != null) {
            vec2 = vec23;
        } else if (vec24 != null) {
            vec2 = vec24;
        } else if (vec25 != null) {
            vec2 = vec25;
        } else if (vec26 != null) {
            vec2 = vec26;
        } else {
            vec2 = (Vec2) q93.a(arrayList2, 1);
        }
        Log.d(TAG, "getAttachPosition : attachFlag-3: orderPosition:" + arrayList2 + ",yChangedXEqual:" + vec23 + ",xChangedYEqual:" + vec24 + ",allChanged:" + vec22 + ",yChangedOnly:" + vec25 + ",xChangedOnly:" + vec26 + ",result:" + vec2);
        return vec2;
    }

    @SuppressLint({"NewApi"})
    private Vec2 findNeighborWithY(float f, float f2, float f3, ArrayList<Vec2> arrayList) {
        boolean z;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList2.sort(new Comparator(f3) { // from class: com.oplus.aiunit.vision.ul2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ float f10845a;

            {
                this.f10845a = r1;
            }

            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return COUISpringDragHelper.f(this.f10845a, (COUISpringDragHelper.Vec2) obj, (COUISpringDragHelper.Vec2) obj2);
            }
        });
        Iterator it = arrayList2.iterator();
        Vec2 vec2 = null;
        Vec2 vec22 = null;
        while (true) {
            boolean z2 = true;
            if (!it.hasNext()) {
                break;
            }
            Vec2 vec23 = (Vec2) it.next();
            if ((f3 >= 0.0f || vec23.mY >= f2) && (f3 <= 0.0f || vec23.mY <= f2)) {
                z = false;
            } else {
                z = true;
            }
            if (vec23.mX != f) {
                z2 = false;
            }
            if (!z || !z2) {
                if (z && vec22 == null) {
                    vec22 = vec23;
                }
            } else if (vec2 == null) {
                vec2 = vec23;
            }
        }
        if (vec2 == null) {
            if (vec22 != null) {
                vec2 = vec22;
            } else {
                vec2 = (Vec2) q93.a(arrayList2, 1);
            }
        }
        Log.d(TAG, "getAttachPosition : attachFlag-2: yOrderPosition:" + arrayList2 + ",result:" + vec2);
        return vec2;
    }

    private float getSpringApproximateOffset(float f, float f2) {
        if (f == 0.0f || f2 == 0.0f) {
            return 0.0f;
        }
        float f3 = ((this.mCurveRatio * f) / f2) + 1.0f;
        if (f3 == 0.0f) {
            return 0.0f;
        }
        return (1.0f - (1.0f / f3)) * f2;
    }

    private void initOrResetVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    private void initVelocityTrackerIfNotExists() {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int lambda$findNeighborWithX$4(float f, Vec2 vec2, Vec2 vec22) {
        int i = (int) (vec2.mX - vec22.mX);
        if (i == 0) {
            int i2 = (int) (vec2.mY - vec22.mY);
            if (f > 0.0f) {
                return i2;
            }
            return -i2;
        } else if (f > 0.0f) {
            return i;
        } else {
            return -i;
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int lambda$findNeighborWithXY$6(float f, float f2, Vec2 vec2, Vec2 vec22) {
        int i = (int) (vec2.mY - vec22.mY);
        if (i == 0) {
            int i2 = (int) (vec2.mX - vec22.mX);
            if (f2 > 0.0f) {
                return i2;
            }
            return -i2;
        } else if (f > 0.0f) {
            return i;
        } else {
            return -i;
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int lambda$findNeighborWithY$5(float f, Vec2 vec2, Vec2 vec22) {
        int i = (int) (vec2.mY - vec22.mY);
        if (i == 0) {
            int i2 = (int) (vec2.mX - vec22.mX);
            if (f > 0.0f) {
                return i2;
            }
            return -i2;
        } else if (f > 0.0f) {
            return i;
        } else {
            return -i;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        if (f != this.mCurX) {
            this.mCurX = f;
            this.mSpringChangeObserver.onSizeChange(f, this.mCurY);
        }
        int i = this.mStatus;
        if ((i & 1) == 0) {
            onStateChange(i | 1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        int i = this.mStatus;
        if ((i & 1) != 0) {
            onStateChange(i & -2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        if (f != this.mCurY) {
            this.mCurY = f;
            this.mSpringChangeObserver.onSizeChange(this.mCurX, f);
        }
        int i = this.mStatus;
        if ((i & 2) == 0) {
            onStateChange(i | 2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$3(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        int i = this.mStatus;
        if ((i & 2) != 0) {
            onStateChange(i & -3);
        }
    }

    private void loadStableList(ArrayList<Vec2> arrayList) {
        this.mStableList = arrayList;
        if (arrayList == null || arrayList.size() < 1) {
            this.mMinPosition.set(this.mCustomMin);
            this.mMaxPosition.set(this.mCustomMax);
            Log.d(TAG, "COUISpringDragHelper : stableList is empty");
            return;
        }
        Iterator<Vec2> it = arrayList.iterator();
        float f = Float.MIN_VALUE;
        float f2 = Float.MAX_VALUE;
        float f3 = Float.MAX_VALUE;
        float f4 = Float.MIN_VALUE;
        while (it.hasNext()) {
            Vec2 next = it.next();
            f2 = Math.min(f2, next.mX);
            f3 = Math.min(f3, next.mY);
            f = Math.max(f, next.mX);
            f4 = Math.max(f4, next.mY);
        }
        this.mMinPosition.set(f2, f3);
        this.mMaxPosition.set(f, f4);
        Log.d(TAG, "COUISpringDragHelper : stableList:" + arrayList);
    }

    private void onStateChange(int i) {
        int i2;
        int i3 = this.mStatus;
        if (i != i3) {
            int i4 = 0;
            if ((i3 & 1) == 0 && (i3 & 2) == 0 && (i3 & 4) == 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if ((i & 1) == 0 && (i & 2) == 0 && (i & 4) == 0) {
                i4 = 1;
            }
            if (i2 != i4) {
                this.mSpringChangeObserver.onStateChange(i4 ^ 1);
            }
            this.mStatus = i;
        }
    }

    private void recycleVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    private void resetDrag() {
        int i = this.mStatus;
        if ((i & 4) != 0) {
            onStateChange(i & -5);
        }
        this.mDeltaSatisfy = false;
        this.mDownX = Float.MIN_VALUE;
        this.mDownY = Float.MIN_VALUE;
        this.mStartX = Float.MIN_VALUE;
        this.mStartY = Float.MIN_VALUE;
        this.mDeltaX = Float.MIN_VALUE;
        this.mDeltaY = Float.MIN_VALUE;
    }

    public void cancelDrag() {
        this.mAnimX.cancelComplete();
        this.mAnimY.cancelComplete();
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00db  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.coui.appcompat.animation.COUISpringDragHelper.Vec2 getAttachPosition() {
        /*
        // Method dump skipped, instructions count: 366
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.animation.COUISpringDragHelper.getAttachPosition():com.coui.appcompat.animation.COUISpringDragHelper$Vec2");
    }

    public void setAttachBounce(float f) {
        this.mBounceAttach = f;
    }

    public void setAttachProp(float f, float f2) {
        this.mResponseAttach = f;
        this.mBounceAttach = f2;
    }

    public void setAttachResponse(float f) {
        this.mResponseAttach = f;
    }

    public void setCurveRatio(float f) {
        this.mCurveRatio = f;
    }

    public void setDebug() {
        this.mDebug = true;
    }

    public void setDragBounce(float f) {
        this.mBounceDrag = f;
    }

    public void setDragProp(float f, float f2) {
        this.mResponseDrag = f;
        this.mBounceDrag = f2;
    }

    public void setDragResponse(float f) {
        this.mResponseDrag = f;
    }

    public void setMax(Vec2 vec2) {
        this.mCustomMax.set(vec2);
        ArrayList<Vec2> arrayList = this.mStableList;
        if (arrayList == null || arrayList.size() < 1) {
            this.mMinPosition.set(this.mCustomMin);
            this.mMaxPosition.set(this.mCustomMax);
        }
    }

    public void setMin(Vec2 vec2) {
        this.mCustomMin.set(vec2);
        ArrayList<Vec2> arrayList = this.mStableList;
        if (arrayList == null || arrayList.size() < 1) {
            this.mMinPosition.set(this.mCustomMin);
            this.mMaxPosition.set(this.mCustomMax);
        }
    }

    public void setOverDistance(float f, float f2) {
        this.mMaxOverDistanceX = f;
        this.mMaxOverDistanceY = f2;
    }

    public void setOverProp(float f, float f2, float f3) {
        this.mCurveRatio = f;
        this.mMaxOverDistanceX = f2;
        this.mMaxOverDistanceY = f3;
    }

    public void setStableList(ArrayList<Vec2> arrayList) {
        loadStableList(arrayList);
    }

    public void setStartValue(float f, float f2) {
        this.mStartX = f;
        this.mStartY = f2;
        this.mCurX = f;
        this.mCurY = f2;
    }

    public void setTransformDistance(float f) {
        this.mTransformDistance = f;
    }

    public void setTransformProp(float f, float f2) {
        this.mTransformVelocity = f;
        this.mTransformDistance = f2;
    }

    public void setTransformVelocity(float f) {
        this.mTransformVelocity = f;
    }

    public void springDrag(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    initVelocityTrackerIfNotExists();
                    this.mVelocityTracker.addMovement(motionEvent);
                    if ((this.mStatus & 4) == 0) {
                        beginDrag(rawX, rawY);
                    }
                    dragTo(rawX, rawY);
                    return;
                } else if (actionMasked != 3) {
                    return;
                }
            }
            Vec2 attachPosition = getAttachPosition();
            if (attachPosition != null) {
                cancelDrag();
                dragTo(attachPosition.mX - this.mDeltaX, attachPosition.mY - this.mDeltaY, true);
            } else {
                dragTo(rawX, rawY);
            }
            recycleVelocityTracker();
            resetDrag();
            return;
        }
        initOrResetVelocityTracker();
        this.mVelocityTracker.addMovement(motionEvent);
        beginDrag(rawX, rawY);
    }

    /* loaded from: classes5.dex */
    public static class Vec2 {
        float mX;
        float mY;

        public Vec2(Vec2 vec2) {
            this.mX = vec2.getX();
            this.mY = vec2.getY();
        }

        public float getX() {
            return this.mX;
        }

        public float getY() {
            return this.mY;
        }

        public void set(Vec2 vec2) {
            this.mX = vec2.getX();
            this.mY = vec2.getY();
        }

        public void setX(float f) {
            this.mX = f;
        }

        public void setY(float f) {
            this.mY = f;
        }

        @NonNull
        public String toString() {
            StringBuilder sb = new StringBuilder("[");
            sb.append(this.mX);
            sb.append(",");
            return j61.a(sb, this.mY, "]");
        }

        public void set(float f, float f2) {
            this.mX = f;
            this.mY = f2;
        }

        public Vec2(float f, float f2) {
            this.mX = f;
            this.mY = f2;
        }
    }

    public COUISpringDragHelper(SpringChangeObserver springChangeObserver, ArrayList<Vec2> arrayList, float f, float f2, float f3, float f4, float f5) {
        this(springChangeObserver, arrayList, 0.15f, 0.15f, DEFAULT_RESPONSE_ATTACH, 0.2f, f, f2, f3, f4, f5);
    }

    private void dragTo(float f, float f2, boolean z) {
        VelocityTracker velocityTracker;
        if (z) {
            this.mSpringX.setResponse(this.mResponseAttach).setBounce(this.mBounceAttach);
            this.mSpringY.setResponse(this.mResponseAttach).setBounce(this.mBounceAttach);
        }
        if (!this.mDeltaSatisfy) {
            this.mDeltaSatisfy = Math.abs(f - this.mDownX) >= this.mTransformDistance || Math.abs(f2 - this.mDownY) >= this.mTransformDistance;
        }
        float f3 = this.mDeltaX + f;
        float f4 = this.mDeltaY + f2;
        float f5 = this.mMinPosition.mX;
        if (f3 < f5) {
            f3 = this.mMinPosition.mX - getSpringApproximateOffset(f5 - f3, this.mMaxOverDistanceX);
        } else {
            float f6 = this.mMaxPosition.mX;
            if (f3 > f6) {
                f3 = getSpringApproximateOffset(f3 - f6, this.mMaxOverDistanceX) + this.mMaxPosition.mX;
            }
        }
        float f7 = this.mMinPosition.mY;
        if (f4 < f7) {
            f4 = this.mMinPosition.mY - getSpringApproximateOffset(f7 - f4, this.mMaxOverDistanceY);
        } else {
            float f8 = this.mMaxPosition.mY;
            if (f4 > f8) {
                f4 = getSpringApproximateOffset(f4 - f8, this.mMaxOverDistanceY) + this.mMaxPosition.mY;
            }
        }
        if (this.mDebug) {
            StringBuilder a2 = ddo.a("dragTo : isAttach:", z, " ,down:");
            a2.append(this.mDownX);
            a2.append(",");
            zl2.a(a2, this.mDownY, " ,x:", f, ",y:");
            a2.append(f2);
            a2.append(" ,mTransformDistance:");
            a2.append(this.mTransformDistance);
            a2.append(" ,mDeltaSatisfy:");
            a2.append(this.mDeltaSatisfy);
            a2.append(" ,target:");
            a2.append(f + this.mDeltaX);
            a2.append(",");
            a2.append(f2 + this.mDeltaY);
            a2.append(" ,minPosition:");
            a2.append(this.mMinPosition.mX);
            a2.append(",");
            a2.append(this.mMinPosition.mY);
            a2.append(" ,maxPosition:");
            a2.append(this.mMaxPosition.mX);
            a2.append(",");
            zl2.a(a2, this.mMaxPosition.mY, " ,limitTarget:", f3, ",");
            a2.append(f4);
            a2.append(" ,curValue:");
            a2.append(this.mFloatValueHolderX.getValue());
            a2.append(",");
            a2.append(this.mFloatValueHolderY.getValue());
            Log.d(TAG, a2.toString());
        }
        if (Math.abs(f3 - this.mFloatValueHolderX.getValue()) < 0.01f && Math.abs(f4 - this.mFloatValueHolderY.getValue()) < 0.01f) {
            return;
        }
        if (this.mAnimX.isRunning() || this.mAnimY.isRunning() || Math.abs(f3 - this.mFloatValueHolderX.getValue()) >= 1.0f || Math.abs(f4 - this.mFloatValueHolderY.getValue()) >= 1.0f) {
            if (z && (velocityTracker = this.mVelocityTracker) != null) {
                velocityTracker.computeCurrentVelocity(1000, 12000.0f);
                this.mAnimX.setStartVelocity(Math.min(this.mVelocityTracker.getXVelocity(), this.mTransformVelocity));
                this.mAnimY.setStartVelocity(Math.min(this.mVelocityTracker.getYVelocity(), this.mTransformVelocity));
            }
            this.mAnimX.animateToFinalPosition(f3);
            this.mAnimY.animateToFinalPosition(f4);
            int i = this.mStatus;
            if ((i & 1) == 0) {
                onStateChange(i | 1);
            }
            int i2 = this.mStatus;
            if ((i2 & 2) == 0) {
                onStateChange(i2 | 2);
            }
        }
    }

    public COUISpringDragHelper(SpringChangeObserver springChangeObserver, ArrayList<Vec2> arrayList, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.mCustomMin = new Vec2(100.0f, 100.0f);
        this.mCustomMax = new Vec2(DEFAULT_MAX_SIZE, DEFAULT_MAX_SIZE);
        this.mMinPosition = new Vec2(100.0f, 100.0f);
        this.mMaxPosition = new Vec2(DEFAULT_MAX_SIZE, DEFAULT_MAX_SIZE);
        FloatValueHolder floatValueHolder = new FloatValueHolder();
        this.mFloatValueHolderX = floatValueHolder;
        FloatValueHolder floatValueHolder2 = new FloatValueHolder();
        this.mFloatValueHolderY = floatValueHolder2;
        this.mDownX = Float.MIN_VALUE;
        this.mDownY = Float.MIN_VALUE;
        this.mStartX = Float.MIN_VALUE;
        this.mStartY = Float.MIN_VALUE;
        this.mDeltaX = Float.MIN_VALUE;
        this.mDeltaY = Float.MIN_VALUE;
        this.mDeltaSatisfy = false;
        this.mStatus = 0;
        this.mDebug = false;
        this.mResponseDrag = f;
        this.mBounceDrag = f2;
        this.mResponseAttach = f3;
        this.mBounceAttach = f4;
        this.mCurveRatio = f5;
        this.mMaxOverDistanceX = f6;
        this.mMaxOverDistanceY = f7;
        this.mTransformVelocity = f8;
        this.mTransformDistance = f9;
        this.mSpringChangeObserver = springChangeObserver;
        loadStableList(arrayList);
        COUISpringForce bounce = new COUISpringForce(0.0f).setResponse(this.mResponseDrag).setBounce(this.mBounceDrag);
        this.mSpringX = bounce;
        COUISpringForce bounce2 = new COUISpringForce(0.0f).setResponse(this.mResponseDrag).setBounce(this.mBounceDrag);
        this.mSpringY = bounce2;
        COUISpringAnimation spring = new COUISpringAnimation(floatValueHolder).setSpring(bounce);
        this.mAnimX = spring;
        COUISpringAnimation spring2 = new COUISpringAnimation(floatValueHolder2).setSpring(bounce2);
        this.mAnimY = spring2;
        spring.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.oplus.aiunit.vision.vl2
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
            public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f10, float f11) {
                COUISpringDragHelper.e(COUISpringDragHelper.this, cOUIDynamicAnimation, f10, f11);
            }
        });
        spring.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.oplus.aiunit.vision.wl2
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f10, float f11) {
                COUISpringDragHelper.c(COUISpringDragHelper.this, cOUIDynamicAnimation, z, f10, f11);
            }
        });
        spring2.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.oplus.aiunit.vision.xl2
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
            public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f10, float f11) {
                COUISpringDragHelper.g(COUISpringDragHelper.this, cOUIDynamicAnimation, f10, f11);
            }
        });
        spring2.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.oplus.aiunit.vision.yl2
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f10, float f11) {
                COUISpringDragHelper.b(COUISpringDragHelper.this, cOUIDynamicAnimation, z, f10, f11);
            }
        });
    }
}
