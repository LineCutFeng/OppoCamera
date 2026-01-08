package com.coui.appcompat.pressfeedback;

import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.annotation.NonNull;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.aiunit.vision.f8d;
import com.oplus.aiunit.vision.xj2;
import com.support.appcompat.R$dimen;

/* loaded from: classes5.dex */
public class COUIPressFeedbackHelper {
    public static final int BORDERLESS_BUTTON_PRESS_FEEDBACK = 1;
    public static final int CARD_PRESS_FEEDBACK = 0;
    private static final float DEFAULT_SCALE_END_RATIO = 0.92f;
    private static final float DEFAULT_SCALE_FACTOR = 10000.0f;
    private static final float DEFAULT_SCALE_START_RATIO = 1.0f;
    public static final float DEFAULT_SPRING_BOUNCE = 0.0f;
    public static final float DEFAULT_SPRING_RESPONSE = 0.3f;
    public static final int FILL_BUTTON_PRESS_FEEDBACK = 2;
    private static final float MAX_SCALE_END_RATIO = 0.98f;
    private static final float MIN_SCALE_END_RATIO = 0.92f;
    private static final String TAG = "COUIPressFeedbackHelper";
    public static final int UNJUMPABLE_CARD_PRESS_FEEDBACK = 0;
    private COUIPressFeedbackHelperCallback mCallback;
    private float mCurrentScaleValue;
    private float mMaxCardViewSize;
    private float mMinCardViewSize;
    private boolean mScaleEnable;
    private COUISpringAnimation mSpringAnimation;
    private View mTarget;
    private float mUserViewHeight;
    private float mUserViewWidth;
    private int mViewType;
    private static final PathInterpolator DEFAULT_SCALE_MAPPING_INTERPOLATOR = new COUIInEaseInterpolator();
    private static final FloatPropertyCompat<COUIPressFeedbackHelper> SCALE_TRANSITION = new FloatPropertyCompat<COUIPressFeedbackHelper>("viewScaleTransition") { // from class: com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper.1
        public float getValue(COUIPressFeedbackHelper cOUIPressFeedbackHelper) {
            return cOUIPressFeedbackHelper.getProgress();
        }

        public void setValue(COUIPressFeedbackHelper cOUIPressFeedbackHelper, float f) {
            cOUIPressFeedbackHelper.setProgress(f);
        }
    };

    public COUIPressFeedbackHelper(@NonNull View view) {
        this(view, 0);
    }

    private void ensureSpringAnimation() {
        if (this.mSpringAnimation == null) {
            COUISpringForce a2 = xj2.a(0.0f, 0.3f);
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(this, SCALE_TRANSITION);
            this.mSpringAnimation = cOUISpringAnimation;
            cOUISpringAnimation.setSpring(a2);
            this.mSpringAnimation.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.oplus.aiunit.vision.xk2
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
                public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                    COUIPressFeedbackHelper.this.lambda$ensureSpringAnimation$0(cOUIDynamicAnimation, f, f2);
                }
            });
        }
    }

    private float getCardScaleRatio() {
        int i;
        int i2;
        View view = this.mTarget;
        if (view != null) {
            i2 = view.getWidth();
            i = this.mTarget.getHeight();
        } else {
            COUIPressFeedbackHelperCallback cOUIPressFeedbackHelperCallback = this.mCallback;
            if (cOUIPressFeedbackHelperCallback == null) {
                return 1.0f;
            }
            i2 = cOUIPressFeedbackHelperCallback.getTargetWidth();
            i = this.mCallback.getTargetHeight();
        }
        float f = this.mUserViewWidth * this.mUserViewHeight;
        if (f <= 0.0f) {
            f = (float) (i2 * i);
        }
        float f2 = this.mMinCardViewSize;
        if (f <= f2) {
            return 0.92f;
        }
        float f3 = this.mMaxCardViewSize;
        if (f >= f3) {
            return MAX_SCALE_END_RATIO;
        }
        return (DEFAULT_SCALE_MAPPING_INTERPOLATOR.getInterpolation((f - f2) / (f3 - f2)) * 0.060000002f) + 0.92f;
    }

    /* access modifiers changed from: private */
    public float getProgress() {
        return this.mCurrentScaleValue;
    }

    private float getScaledRatioByAnimatedValue() {
        return f8d.a(1.0f, getCardScaleRatio(), this.mCurrentScaleValue / 10000.0f, 1.0f);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureSpringAnimation$0(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        setProgress(f);
    }

    /* access modifiers changed from: private */
    public void setProgress(float f) {
        if (this.mTarget == null && this.mCallback == null) {
            COUILog.w(TAG, "press effect target is null!");
            return;
        }
        float scaledRatioByAnimatedValue = getScaledRatioByAnimatedValue();
        this.mCurrentScaleValue = f;
        View view = this.mTarget;
        if (view != null) {
            view.setPivotX(((float) view.getWidth()) / 2.0f);
            View view2 = this.mTarget;
            view2.setPivotY(((float) view2.getHeight()) / 2.0f);
            this.mTarget.setScaleX(scaledRatioByAnimatedValue);
            this.mTarget.setScaleY(scaledRatioByAnimatedValue);
            return;
        }
        COUIPressFeedbackHelperCallback cOUIPressFeedbackHelperCallback = this.mCallback;
        if (cOUIPressFeedbackHelperCallback != null) {
            cOUIPressFeedbackHelperCallback.onScaleUpdate(scaledRatioByAnimatedValue);
        }
    }

    private void updateConfig(Context context) {
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.coui_min_end_value_size);
        this.mMinCardViewSize = (float) (dimensionPixelOffset * dimensionPixelOffset);
        this.mMaxCardViewSize = (float) (context.getResources().getDimensionPixelOffset(R$dimen.coui_max_end_value_height) * context.getResources().getDimensionPixelOffset(R$dimen.coui_max_end_value_width));
    }

    public void executeFeedbackAnimator(boolean z) {
        float f;
        if (this.mScaleEnable) {
            ensureSpringAnimation();
            COUISpringAnimation cOUISpringAnimation = this.mSpringAnimation;
            if (z) {
                f = 10000.0f;
            } else {
                f = 0.0f;
            }
            cOUISpringAnimation.animateToFinalPosition(f);
        }
    }

    public COUISpringAnimation getSpringAnimation() {
        return this.mSpringAnimation;
    }

    public void setCallback(COUIPressFeedbackHelperCallback cOUIPressFeedbackHelperCallback) {
        this.mCallback = cOUIPressFeedbackHelperCallback;
    }

    public void setScaleEnable(boolean z) {
        this.mScaleEnable = z;
    }

    public void setTargetView(View view) {
        this.mTarget = view;
    }

    public void setUserViewHeight(int i) {
        this.mUserViewHeight = (float) i;
    }

    public void setUserViewWidth(int i) {
        this.mUserViewWidth = (float) i;
    }

    public void setViewType(int i) {
        this.mViewType = i;
    }

    public COUIPressFeedbackHelper(View view, int i) {
        this.mScaleEnable = true;
        this.mUserViewWidth = 0.0f;
        this.mUserViewHeight = 0.0f;
        this.mMinCardViewSize = 0.0f;
        this.mMaxCardViewSize = 0.0f;
        this.mViewType = i;
        setTargetView(view);
        updateConfig(view.getContext());
    }

    public COUIPressFeedbackHelper(Context context) {
        this(context, 0);
    }

    public COUIPressFeedbackHelper(Context context, int i) {
        this.mScaleEnable = true;
        this.mUserViewWidth = 0.0f;
        this.mUserViewHeight = 0.0f;
        this.mMinCardViewSize = 0.0f;
        this.mMaxCardViewSize = 0.0f;
        this.mViewType = i;
        updateConfig(context);
    }

    /* loaded from: classes5.dex */
    public interface COUIPressFeedbackHelperCallback {
        default int getTargetHeight() {
            return 0;
        }

        default int getTargetWidth() {
            return 0;
        }

        default void onScaleUpdate(float f) {
        }
    }
}
