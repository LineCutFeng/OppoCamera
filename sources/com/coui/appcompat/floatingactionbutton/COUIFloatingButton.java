package com.coui.appcompat.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.PathInterpolator;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.floatingactionbutton.COUIFloatingButton;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.coui.appcompat.state.COUIStrokeDrawable;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.coui.appcompat.version.COUIVersionUtil;
import com.google.android.material.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.oplus.aiunit.vision.kw5;
import com.support.appcompat.R$attr;
import com.support.floatingactionbutton.R$color;
import com.support.floatingactionbutton.R$dimen;
import com.support.floatingactionbutton.R$id;
import com.support.floatingactionbutton.R$styleable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public class COUIFloatingButton extends LinearLayout {
    private static final int ACTION_ANIM_DELAY = 50;
    private static final String ANIMATION_TYPE_ALPHA = "alpha";
    private static final String ANIMATION_TYPE_ROTATION = "rotation";
    private static final String ANIMATION_TYPE_SCALE_X = "scaleX";
    private static final String ANIMATION_TYPE_SCALE_Y = "scaleY";
    private static final String ANIMATION_TYPE_TRANSLATION_Y = "translationY";
    private static final float DEFAULT_ALPHA_ANIMATION_MAX_VALUE = 1.0f;
    private static final float DEFAULT_ALPHA_ANIMATION_MIN_VALUE = 0.0f;
    private static final float DEFAULT_ANIMATION_EXPAND_END_VALUE = 1.1f;
    private static final float DEFAULT_ANIMATION_EXPAND_START_VALUE = 1.0f;
    private static final float DEFAULT_ANIMATION_NARROW_END_VALUE = 1.0f;
    private static final float DEFAULT_ANIMATION_NARROW_START_VALUE = 1.1f;
    private static final int DEFAULT_BUTTON_EXPAND_ANIMATION_DURATION = 66;
    private static final int DEFAULT_BUTTON_LABEL_CLOSE_ALPHA_ANIMATION_DURATION = 350;
    private static final float DEFAULT_CLOSE_MENU_ALPHA_ANIMATION_END_VALUE = 0.0f;
    private static final float DEFAULT_CLOSE_MENU_ALPHA_ANIMATION_START_VALUE = 1.0f;
    private static final int DEFAULT_CLOSE_MENU_ANIMATION_DURATION_WITH_SLIDE_OUT = 150;
    private static final float DEFAULT_CLOSE_MENU_NARROW_ANIMATION_END_VALUE = 0.6f;
    private static final float DEFAULT_CLOSE_MENU_NARROW_ANIMATION_START_VALUE = 1.0f;
    private static final int DEFAULT_COUI_FLOATING_BUTTON_SIZE = 56;
    private static final float DEFAULT_DISABLE_ALPHA = 0.3f;
    private static final int DEFAULT_ELEVATION_FLOATING_BUTTON = 24;
    private static final float DEFAULT_ENABLE_ALPHA = 1.0f;
    private static final long DEFAULT_ENLARGE_ANIMATION_DURATION = 350;
    private static final float DEFAULT_EXPAND_MENU_ALPHA_ANIMATION_END_VALUE = 1.0f;
    private static final float DEFAULT_EXPAND_MENU_ALPHA_ANIMATION_START_VALUE = 0.0f;
    private static final float DEFAULT_EXPAND_MENU_EXPAND_ANIMATION_END_VALUE = 1.0f;
    private static final float DEFAULT_EXPAND_MENU_EXPAND_ANIMATION_START_VALUE = 0.6f;
    private static final int DEFAULT_EXPAND_WAY = 0;
    private static final int DEFAULT_LABEL_ALPHA_ANIMATION_DURATION = 200;
    private static final int DEFAULT_MAIN_FLOATING_BUTTON_ANIMATION_DURATION = 300;
    private static final int DEFAULT_MARGIN_BOTTOM_FIRST_CHILD = 32;
    private static final int DEFAULT_MARGIN_BOTTOM_NOT_FIRST_CHILD = 16;
    private static final int DEFAULT_PRESS_FEEDBACK_ANIMATION_DURATION = 200;
    private static final float DEFAULT_PRESS_FEEDBACK_BRIGHTNESS_MAX_VALUE = 1.0f;
    private static final float DEFAULT_PRESS_FEEDBACK_BRIGHTNESS_MIN_VALUE = 0.88f;
    private static final float DEFAULT_PRESS_FEEDBACK_SCALE_MAX_VALUE = 1.0f;
    private static final float DEFAULT_PRESS_FEEDBACK_SCALE_MIN_VALUE = 0.9f;
    private static final float DEFAULT_PRESS_GUARANTEED_ANIMATION_VALUE = 0.98f;
    private static final int DEFAULT_ROTATE_ANGLE = 45;
    private static final int DEFAULT_ROTATE_ANIMATION_DURATION = 250;
    private static final int DEFAULT_ROTATE_ANIMATION_DURATION_NO_ITEM = 300;
    private static final float DEFAULT_SCALE_ANIMATION_MAX_VALUE = 1.0f;
    private static final float DEFAULT_SCALE_ANIMATION_MIN_VALUE = 0.6f;
    private static final float DEFAULT_SCALE_PERCENT = 0.4f;
    private static final int DEFAULT_SLIDE_IN_ANIMATION_DURATION = 200;
    private static final int DEFAULT_SLIDE_OUT_ANIMATION_DURATION = 250;
    private static final int DEFAULT_SLIDE_OUT_TRANSITION_ANIMATION_DURATION = 140;
    private static final int DEFAULT_SLIDING_THRESHOLD = 10;
    private static final float DEFAULT_SPRING_ANIMATION_DAMPING_RATIO = 0.8f;
    private static final int DEFAULT_SPRING_ANIMATION_START_VELOCITY = 0;
    private static final int DEFAULT_SPRING_ANIMATION_STIFFNESS = 500;
    private static final int DELAY_TIME_NO_ACTION_SLIDE_OUT = 5000;
    private static final int MAIN_FAB_HORIZONTAL_MARGIN_IN_DP = 12;
    private static final int MAIN_FAB_VERTICAL_MARGIN_IN_DP = 8;
    private static final int MAX_COLOR_FLOATING_BUTTON_SIZE = 6;
    private static final int MESSAGE_PAUSE_TIME_SLIDE_OUT = 1;
    private static final int SDK_SUB_VERSION_2 = 2;
    private static final int SDK_VERSION_37 = 37;
    private static final int STATE_COLLAPSED = 1;
    private static final int STATE_COLLAPSING = 4;
    private static final int STATE_DISABLED = -1;
    private static final int STATE_EXPANDED = 2;
    private static final int STATE_EXPANDING = 3;
    private static final String STATE_KEY_EXPANSION_MODE = "expansionMode";
    private static final String STATE_KEY_IS_OPEN = "isOpen";
    private static final String STATE_KEY_SUPER = "superState";
    private static final int STATE_NORMAL = 0;
    private static final String TAG = "COUIFloatingButton";
    private static final float TWO = 2.0f;
    private Runnable mAutoDismissRunnable;
    private int mButtonSize;
    private int mCurrentWindowHeight;
    private int mCurrentWindowHeightOffset;
    private int mDisabledColor;
    private OnFloatingButtonClickListener mFloatingButtonClickListener;
    private int mFloatingButtonPixel;
    private ValueAnimator mHideAnimator;
    private boolean mIsAnimationInStart;
    private boolean mIsAnimationOutStart;
    private boolean mIsFloatingButtonExpandEnable;
    private boolean mIsNeedToDelayCancelScaleAnim;
    private ShapeDrawable mMainButtonShapeDrawable;
    @Nullable
    private Drawable mMainFabCloseOriginalDrawable;
    private AppCompatImageView mMainFloatingButton;
    private float mMainFloatingButtonX;
    private float mMainFloatingButtonY;
    private COUIMaskEffectDrawable mMaskDrawable;
    @Nullable
    private OnActionSelectedListener mOnActionSelectedListener;
    @Nullable
    private OnChangeListener mOnChangeListener;
    private ValueAnimator mPressAnimationRecorder;
    private float mPressValue;
    private float mRotateAngle;
    private Bundle mSeamlessViewBundle;
    private COUIStateEffectDrawable mStateEffectBackground;
    private COUIStrokeDrawable mStrokeEffectDrawable;
    private OnActionSelectedListener mTempOnActionSelectedListener;
    private float mTranslateEnhancementRatio;
    private static final int[] DISABLED_STATE = {-16842910};
    private static final PathInterpolator DEFAULT_ENLARGE_ANIMATION_INTERPOLATOR = new COUIMoveEaseInterpolator();
    private static final PathInterpolator PRESS_FEEDBACK_INTERPOLATOR = new COUIMoveEaseInterpolator();
    private final RectF mMainButtonRect = new RectF();
    private final Rect mMainButtonGlobalRect = new Rect();
    private final COUIFloatingButtonSeamlessImpl mSeamlessImpl = new COUIFloatingButtonSeamlessImpl();
    private int mState = 0;
    private int mStateBeforeDisable = 0;
    private float mCurrentProgress = 1.0f;
    private final InstanceState mInstanceState = new InstanceState();
    private List<COUIFloatingButtonLabel> mFloatingButtonLabelList = new ArrayList();
    @Nullable
    private Drawable mMainFabClosedDrawable = null;
    private PathInterpolator mExpandMenuAnimationInterpolator = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
    private PathInterpolator mCloseMenuPathInterpolator = new COUIMoveEaseInterpolator();
    private PathInterpolator mLabelPathInterpolator = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
    private PathInterpolator mCloseMenuLabelPathInterpolator = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
    private PathInterpolator mRotateForwardInterpolator = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
    private PathInterpolator mRotateBackwardInterpolator = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
    private boolean mIsNeedElevation = true;
    private boolean mIsNeedVibrate = true;
    private boolean mIsScaleAnimation = true;
    private ValueAnimator mProgressAnimator = null;
    private OnActionSelectedListener mOnActionSelectedProxyListener = new OnActionSelectedListener() { // from class: com.coui.appcompat.floatingactionbutton.COUIFloatingButton.1
        @Override // com.coui.appcompat.floatingactionbutton.COUIFloatingButton.OnActionSelectedListener
        public boolean onActionSelected(COUIFloatingButtonItem cOUIFloatingButtonItem) {
            if (COUIFloatingButton.this.mOnActionSelectedListener == null) {
                return false;
            }
            boolean onActionSelected = COUIFloatingButton.this.mOnActionSelectedListener.onActionSelected(cOUIFloatingButtonItem);
            if (!onActionSelected) {
                COUIFloatingButton.this.closeFloatingButtonMenu(false, 300);
            }
            return onActionSelected;
        }
    };

    /* loaded from: classes5.dex */
    public class AutoDismissRunnable implements Runnable {
        private AutoDismissRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            COUIFloatingButton.this.animationFloatingButtonEnlarge();
        }
    }

    /* loaded from: classes5.dex */
    public interface OnActionSelectedListener {
        boolean onActionSelected(COUIFloatingButtonItem cOUIFloatingButtonItem);
    }

    /* loaded from: classes5.dex */
    public interface OnChangeListener {
        boolean onMainActionSelected();

        void onToggleChanged(boolean z);
    }

    /* loaded from: classes5.dex */
    public interface OnFloatingButtonClickListener {
        void onClick();
    }

    public COUIFloatingButton(Context context) {
        super(context);
        init(context, null);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void animateNormal(android.view.MotionEvent r5) {
        /*
            r4 = this;
            android.animation.ValueAnimator r0 = r4.mProgressAnimator
            if (r0 == 0) goto L_0x000f
            boolean r0 = r0.isRunning()
            if (r0 == 0) goto L_0x000f
            android.animation.ValueAnimator r0 = r4.mProgressAnimator
            r0.cancel()
        L_0x000f:
            int r0 = r4.mState
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0037
            if (r0 == r1) goto L_0x0037
            r3 = 2
            if (r0 == r3) goto L_0x001e
            r3 = 4
            if (r0 == r3) goto L_0x0037
            return
        L_0x001e:
            float r0 = r5.getRawX()
            int r0 = (int) r0
            float r5 = r5.getRawY()
            int r5 = (int) r5
            boolean r5 = r4.isEventInsideView(r0, r5)
            if (r5 == 0) goto L_0x004c
            r4.closeFloatingButtonMenu()
            com.coui.appcompat.state.COUIMaskEffectDrawable r5 = r4.mMaskDrawable
            r5.setTouchEnterStateLocked(r2, r2, r1)
            goto L_0x004c
        L_0x0037:
            float r0 = r5.getRawX()
            int r0 = (int) r0
            float r5 = r5.getRawY()
            int r5 = (int) r5
            boolean r5 = r4.isEventInsideView(r0, r5)
            if (r5 != 0) goto L_0x004c
            com.coui.appcompat.state.COUIMaskEffectDrawable r5 = r4.mMaskDrawable
            r5.setTouchEnterStateLocked(r2, r2, r1)
        L_0x004c:
            android.animation.ValueAnimator r4 = r4.mProgressAnimator
            if (r4 == 0) goto L_0x0053
            r4.start()
        L_0x0053:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.floatingactionbutton.COUIFloatingButton.animateNormal(android.view.MotionEvent):void");
    }

    /* access modifiers changed from: private */
    public void animatePress() {
        performHapticFeedback();
        ValueAnimator valueAnimator = this.mProgressAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mProgressAnimator.cancel();
        }
        int i = this.mState;
        if (i == 0 || i == 1) {
            if (hasFloatingButtonLabel()) {
                this.mMaskDrawable.setTouchEnterStateLocked(true, true, true);
            }
        } else if (!(i == 2 || i == 3 || i == 4)) {
            return;
        }
        ValueAnimator valueAnimator2 = this.mProgressAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.start();
        }
    }

    private void animationFloatingButtonMenuClose(final COUIFloatingButtonLabel cOUIFloatingButtonLabel, int i, final int i2, final int i3, final boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        int totalLabelHeight = getTotalLabelHeight(i2);
        if (z) {
            totalLabelHeight += this.mMainFloatingButton.getHeight() + marginLayoutParams.bottomMargin;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel, "translationY", (float) totalLabelHeight);
        ofFloat.setStartDelay((long) i);
        ofFloat.setDuration((long) i3);
        ofFloat.setInterpolator(this.mCloseMenuPathInterpolator);
        if (cOUIFloatingButtonLabel.getFloatingButtonLabelText().getText() != "") {
            if (isRtlMode()) {
                cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().setPivotX(0.0f);
                cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().setPivotY((float) cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().getHeight());
            } else {
                cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().setPivotX((float) cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().getWidth());
                cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().setPivotY((float) cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().getHeight());
            }
        }
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.floatingactionbutton.COUIFloatingButton.10
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                cOUIFloatingButtonLabel.setTranslationY((float) COUIFloatingButton.this.getTotalLabelHeight(i2));
                cOUIFloatingButtonLabel.getChildFloatingButton().setPivotX(((float) cOUIFloatingButtonLabel.getChildFloatingButton().getWidth()) / 2.0f);
                cOUIFloatingButtonLabel.getChildFloatingButton().setPivotY(((float) cOUIFloatingButtonLabel.getChildFloatingButton().getHeight()) / 2.0f);
                COUIFloatingButtonLabel cOUIFloatingButtonLabel2 = cOUIFloatingButtonLabel;
                cOUIFloatingButtonLabel2.setPivotX((float) cOUIFloatingButtonLabel2.getWidth());
                COUIFloatingButtonLabel cOUIFloatingButtonLabel3 = cOUIFloatingButtonLabel;
                cOUIFloatingButtonLabel3.setPivotY((float) cOUIFloatingButtonLabel3.getHeight());
                if (COUIFloatingButton.this.isLastFloatingButtonLabel(i2)) {
                    COUIFloatingButton.this.mInstanceState.mCOUIFloatingButtonAnimationIsRun = false;
                }
                COUIFloatingButton.this.setState(1);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (COUIFloatingButton.this.isFirstFloatingButtonLabel(i2)) {
                    COUIFloatingButton.this.mInstanceState.mCOUIFloatingButtonAnimationIsRun = true;
                    COUIFloatingButton.this.setOnActionSelectedListener(null);
                }
                if (z) {
                    COUIFloatingButton.this.narrowFloatingButton(cOUIFloatingButtonLabel, i2, i3, true);
                } else {
                    COUIFloatingButton.this.narrowFloatingButton(cOUIFloatingButtonLabel, i2, i3, false);
                }
                COUIFloatingButton.this.setState(4);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
        ofFloat.start();
    }

    private void animationFloatingButtonMenuExpand(final COUIFloatingButtonLabel cOUIFloatingButtonLabel, int i, final int i2, final int i3) {
        AnimatorSet animatorSet = new AnimatorSet();
        final SpringAnimation springAnimation = new SpringAnimation(cOUIFloatingButtonLabel, DynamicAnimation.TRANSLATION_Y, 0.0f);
        springAnimation.getSpring().setStiffness(500.0f);
        springAnimation.getSpring().setDampingRatio(0.8f);
        springAnimation.setStartVelocity(0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getChildFloatingButton(), "scaleX", 0.6f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getChildFloatingButton(), "scaleY", 0.6f, 1.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getFloatingButtonLabelBackground(), "scaleX", 0.6f, 1.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getFloatingButtonLabelBackground(), "scaleY", 0.6f, 1.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getChildFloatingButton(), "alpha", 0.0f, 1.0f);
        final ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getFloatingButtonLabelBackground(), "alpha", 0.0f, 1.0f);
        ofFloat6.setInterpolator(this.mExpandMenuAnimationInterpolator);
        ofFloat6.setDuration(DEFAULT_ENLARGE_ANIMATION_DURATION);
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat5, ofFloat3, ofFloat4);
        animatorSet.setInterpolator(this.mExpandMenuAnimationInterpolator);
        animatorSet.setDuration(300L);
        animatorSet.setStartDelay((long) i);
        if (cOUIFloatingButtonLabel.getFloatingButtonLabelText().getText() != "") {
            if (isRtlMode()) {
                cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().setPivotX(0.0f);
                cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().setPivotY(0.0f);
            } else {
                cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().setPivotX((float) cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().getWidth());
                cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().setPivotY(0.0f);
            }
        }
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.floatingactionbutton.COUIFloatingButton.9
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (COUIFloatingButton.this.isFirstFloatingButtonLabel(i2)) {
                    COUIFloatingButton.this.mInstanceState.mCOUIFloatingButtonAnimationIsRun = false;
                    COUIFloatingButton cOUIFloatingButton = COUIFloatingButton.this;
                    cOUIFloatingButton.setOnActionSelectedListener(cOUIFloatingButton.mTempOnActionSelectedListener);
                }
                COUIFloatingButton.this.setState(2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (COUIFloatingButton.this.isLastFloatingButtonLabel(i2)) {
                    COUIFloatingButton.this.mInstanceState.mCOUIFloatingButtonAnimationIsRun = true;
                    COUIFloatingButton.this.setOnActionSelectedListener(null);
                }
                ofFloat6.start();
                springAnimation.animateToFinalPosition(0.0f);
                cOUIFloatingButtonLabel.setVisibility(i3);
                COUIFloatingButton.this.setState(3);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
        animatorSet.start();
    }

    private void cancelHideAnimator() {
        ValueAnimator valueAnimator = this.mHideAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mHideAnimator.cancel();
        }
    }

    private AppCompatImageView createMainFab() {
        AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_floating_button_item_stroke_width);
        int i = this.mButtonSize;
        if (i > 0) {
            this.mFloatingButtonPixel = i;
        } else {
            this.mFloatingButtonPixel = getResources().getDimensionPixelSize(R$dimen.coui_floating_button_size);
        }
        int i2 = this.mFloatingButtonPixel;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i2);
        RectF rectF = this.mMainButtonRect;
        int i3 = this.mFloatingButtonPixel;
        rectF.set(0.0f, 0.0f, (float) i3, (float) i3);
        layoutParams.gravity = GravityCompat.END;
        int dpToPx = dpToPx(getContext(), 0.0f);
        dpToPx(getContext(), 8.0f);
        layoutParams.setMargins(dpToPx, 0, dpToPx, 0);
        appCompatImageView.setId(R$id.coui_floating_button_main_fab);
        appCompatImageView.setLayoutParams(layoutParams);
        appCompatImageView.setPaddingRelative(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        appCompatImageView.setScaleType(ImageView.ScaleType.CENTER);
        appCompatImageView.setClickable(true);
        appCompatImageView.setFocusable(true);
        return appCompatImageView;
    }

    private static int dpToPx(Context context, float f) {
        return Math.round(TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics()));
    }

    private COUIFloatingButtonLabel findFloatingButtonItemByIndex(int i) {
        if (i < this.mFloatingButtonLabelList.size()) {
            return this.mFloatingButtonLabelList.get(i);
        }
        return null;
    }

    @Nullable
    private COUIFloatingButtonLabel findFloatingButtonItemByPosition(int i) {
        for (COUIFloatingButtonLabel cOUIFloatingButtonLabel : this.mFloatingButtonLabelList) {
            if (cOUIFloatingButtonLabel.getId() == i) {
                return cOUIFloatingButtonLabel;
            }
        }
        return null;
    }

    private int getBrightnessColor(int i, float f) {
        float[] fArr = new float[3];
        ColorUtils.colorToHSL(i, fArr);
        if (this.mTranslateEnhancementRatio == 0.0f) {
            fArr[2] = fArr[2] * f;
            int HSLToColor = ColorUtils.HSLToColor(fArr);
            return Color.argb(Color.alpha(HSLToColor), Math.min(255, Color.red(HSLToColor)), Math.min(255, Color.green(HSLToColor)), Math.min(255, Color.blue(HSLToColor)));
        }
        int HSLToColor2 = ColorUtils.HSLToColor(fArr);
        return Color.argb((int) (((float) Color.alpha(i)) / f), Math.min(255, Color.red(HSLToColor2)), Math.min(255, Color.green(HSLToColor2)), Math.min(255, Color.blue(HSLToColor2)));
    }

    private float getBrightnessValue(float f) {
        float f2;
        float f3 = this.mTranslateEnhancementRatio;
        if (f3 != 0.0f) {
            f2 = 1.0f / f3;
        } else {
            f2 = DEFAULT_PRESS_FEEDBACK_BRIGHTNESS_MIN_VALUE;
        }
        return kw5.a(1.0f, f2, f, f2);
    }

    private void getGlobalVisibleRectWithoutTransformation(View view) {
        view.getGlobalVisibleRect(this.mMainButtonGlobalRect);
        float width = ((float) this.mMainButtonGlobalRect.width()) / view.getScaleX();
        int pivotX = (int) ((view.getPivotX() / width) * (width - ((float) this.mMainButtonGlobalRect.width())));
        float height = ((float) this.mMainButtonGlobalRect.height()) / view.getScaleY();
        int pivotY = (int) ((view.getPivotY() / height) * (height - ((float) this.mMainButtonGlobalRect.height())));
        Rect rect = this.mMainButtonGlobalRect;
        rect.set(rect.left - pivotX, rect.top - pivotY, rect.right + pivotX, rect.bottom + pivotY);
    }

    private int getLayoutPosition(int i) {
        return this.mFloatingButtonLabelList.size() - i;
    }

    private float getScaleValue(float f) {
        return (f * 0.100000024f) + 0.9f;
    }

    /* access modifiers changed from: private */
    public int getTotalLabelHeight(int i) {
        if (i < 0 || i >= this.mFloatingButtonLabelList.size()) {
            return 0;
        }
        return dpToPx(getContext(), (float) ((i * 72) + 88));
    }

    /* access modifiers changed from: private */
    public void handleOnClickFloatingButton() {
        if (isOpen()) {
            OnChangeListener onChangeListener = this.mOnChangeListener;
            if (onChangeListener == null || !onChangeListener.onMainActionSelected()) {
                closeFloatingButtonMenu();
                return;
            }
            return;
        }
        openFloatingButtonMenu();
    }

    /* access modifiers changed from: private */
    public void hide(@Nullable FloatingActionButton.OnVisibilityChangedListener onVisibilityChangedListener) {
        if (isOpen()) {
            closeFloatingButtonMenu();
            ViewCompat.animate(this.mMainFloatingButton).rotation(0.0f).setDuration(0).start();
        }
    }

    private void init(Context context, @Nullable AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIFloatingButton, 0, 0);
        this.mIsNeedElevation = obtainStyledAttributes.getBoolean(R$styleable.COUIFloatingButton_fabNeedElevation, true);
        this.mIsNeedVibrate = obtainStyledAttributes.getBoolean(R$styleable.COUIFloatingButton_fabNeedVibrate, true);
        this.mButtonSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIFloatingButton_fabButtonSize, 0);
        this.mIsScaleAnimation = obtainStyledAttributes.getBoolean(R$styleable.COUIFloatingButton_fabScaleAnimation, true);
        this.mTranslateEnhancementRatio = obtainStyledAttributes.getFloat(R$styleable.COUIFloatingButton_fabTranslateEnhancementRatio, 0.0f);
        this.mMainFloatingButton = createMainFab();
        AnonymousClass4 r1 = new ViewOutlineProvider() { // from class: com.coui.appcompat.floatingactionbutton.COUIFloatingButton.4
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                outline.setOval(0, 0, view.getWidth(), view.getHeight());
            }
        };
        if (this.mIsNeedElevation) {
            ShadowUtils.setElevationToFloatingActionButton(this.mMainFloatingButton, getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.support_shadow_size_level_three), getResources().getColor(R$color.coui_floating_button_elevation_color));
        }
        this.mMainFloatingButton.setOutlineProvider(r1);
        this.mMainFloatingButton.setClipToOutline(true);
        this.mMainFloatingButton.setDefaultFocusHighlightEnabled(false);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        this.mMainButtonShapeDrawable = shapeDrawable;
        shapeDrawable.getPaint().setColor(COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorPrimary, 0));
        this.mMainButtonShapeDrawable.setBounds(0, 0, (int) this.mMainButtonRect.width(), (int) this.mMainButtonRect.height());
        COUIMaskEffectDrawable cOUIMaskEffectDrawable = new COUIMaskEffectDrawable(context, 0);
        this.mMaskDrawable = cOUIMaskEffectDrawable;
        RectF rectF = this.mMainButtonRect;
        cOUIMaskEffectDrawable.setMaskRect(rectF, rectF.width() / 2.0f, this.mMainButtonRect.height() / 2.0f);
        COUIStrokeDrawable cOUIStrokeDrawable = new COUIStrokeDrawable(context);
        this.mStrokeEffectDrawable = cOUIStrokeDrawable;
        RectF rectF2 = this.mMainButtonRect;
        cOUIStrokeDrawable.setStrokeRect(rectF2, rectF2.width() / 2.0f, this.mMainButtonRect.height() / 2.0f);
        View view = new View(getContext());
        int i = this.mFloatingButtonPixel;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i);
        view.setBackground(this.mStrokeEffectDrawable);
        view.setFocusable(false);
        COUIStateEffectDrawable cOUIStateEffectDrawable = new COUIStateEffectDrawable(new Drawable[]{this.mMainButtonShapeDrawable, this.mMaskDrawable});
        this.mStateEffectBackground = cOUIStateEffectDrawable;
        cOUIStateEffectDrawable.enableScaleEffect(this.mMainFloatingButton, 2);
        this.mMainFloatingButton.setBackground(this.mStateEffectBackground);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = GravityCompat.END;
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setClipChildren(false);
        frameLayout.addView(this.mMainFloatingButton);
        frameLayout.addView(view, layoutParams);
        addView(frameLayout, layoutParams2);
        setClipChildren(false);
        setClipToPadding(false);
        setFocusable(false);
        this.mMainFloatingButton.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.oplus.aiunit.vision.lk2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                COUIFloatingButton.this.lambda$init$0(view2, z);
            }
        });
        this.mAutoDismissRunnable = new AutoDismissRunnable();
        this.mDisabledColor = ResourcesCompat.getColor(context.getResources(), R$color.coui_floating_button_disabled_color, context.getTheme());
        try {
            try {
                this.mIsFloatingButtonExpandEnable = obtainStyledAttributes.getBoolean(R$styleable.COUIFloatingButton_fabExpandAnimationEnable, true);
                int resourceId = obtainStyledAttributes.getResourceId(R$styleable.COUIFloatingButton_mainFloatingButtonSrc, Integer.MIN_VALUE);
                if (resourceId != Integer.MIN_VALUE) {
                    setMainFabDrawable(AppCompatResources.getDrawable(getContext(), resourceId));
                }
                setExpansionMode();
                setMainFloatingButtonBackgroundColor(obtainStyledAttributes.getColorStateList(R$styleable.COUIFloatingButton_mainFloatingButtonBackgroundColor));
                setFloatingButtonExpandEnable(this.mIsFloatingButtonExpandEnable);
                setEnabled(obtainStyledAttributes.getBoolean(R$styleable.COUIFloatingButton_android_enabled, isEnabled()));
            } catch (Exception e) {
                Log.e(TAG, "Failure setting FabWithLabelView icon" + e.getMessage());
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    private boolean isEventInsideView(int i, int i2) {
        getGlobalVisibleRectWithoutTransformation(this.mMainFloatingButton);
        return this.mMainButtonGlobalRect.contains(i, i2);
    }

    /* access modifiers changed from: private */
    public boolean isFirstFloatingButtonLabel(int i) {
        COUIFloatingButtonLabel findFloatingButtonItemByIndex = findFloatingButtonItemByIndex(i);
        if (findFloatingButtonItemByIndex == null || indexOfChild(findFloatingButtonItemByIndex) != this.mFloatingButtonLabelList.size() - 1) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public boolean isLastFloatingButtonLabel(int i) {
        COUIFloatingButtonLabel findFloatingButtonItemByIndex = findFloatingButtonItemByIndex(i);
        if (findFloatingButtonItemByIndex == null || indexOfChild(findFloatingButtonItemByIndex) != 0) {
            return false;
        }
        return true;
    }

    private boolean isRtlMode() {
        if (getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0(View view, boolean z) {
        if (z) {
            this.mStrokeEffectDrawable.setFocusEntered();
        } else {
            this.mStrokeEffectDrawable.setFocusExited();
        }
    }

    /* access modifiers changed from: private */
    public void narrowFloatingButton(COUIFloatingButtonLabel cOUIFloatingButtonLabel, int i, int i2, boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getChildFloatingButton(), "scaleX", 1.0f, 0.6f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getChildFloatingButton(), "scaleY", 1.0f, 0.6f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getFloatingButtonLabelBackground(), "scaleX", 1.0f, 0.6f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getFloatingButtonLabelBackground(), "scaleY", 1.0f, 0.6f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getChildFloatingButton(), "alpha", 1.0f, 0.0f);
        final ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getFloatingButtonLabelBackground(), "alpha", 1.0f, 0.0f);
        ofFloat6.setInterpolator(this.mCloseMenuLabelPathInterpolator);
        ofFloat6.setDuration(200L);
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat5, ofFloat4, ofFloat3);
        animatorSet.setInterpolator(this.mCloseMenuPathInterpolator);
        animatorSet.setDuration((long) i2);
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.floatingactionbutton.COUIFloatingButton.11
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ofFloat6.start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
        animatorSet.start();
    }

    private void performHapticFeedback() {
        if (this.mIsNeedVibrate) {
            performHapticFeedback(302);
        }
    }

    private void setExpansionMode() {
        setOrientation(1);
        for (COUIFloatingButtonLabel cOUIFloatingButtonLabel : this.mFloatingButtonLabelList) {
            cOUIFloatingButtonLabel.setOrientation(0);
        }
        closeFloatingButtonMenu(false, 300);
        ArrayList<COUIFloatingButtonItem> actionItems = getActionItems();
        removeAllActionItems();
        addAllActionItems(actionItems);
    }

    private void setFloatingButtonPosition(COUIFloatingButtonLabel cOUIFloatingButtonLabel, int i) {
        cOUIFloatingButtonLabel.setVisibility(0);
        cOUIFloatingButtonLabel.getChildFloatingButton().setAlpha(0.0f);
    }

    /* access modifiers changed from: private */
    public boolean setState(int i) {
        int i2 = this.mState;
        if (i2 != -1) {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 == 4 && i == 1) {
                                this.mState = i;
                            }
                        } else if (i == 2) {
                            this.mState = i;
                        }
                    } else if (i == 4 || i == -1) {
                        this.mState = i;
                    }
                } else if (i == 3 || i == -1 || i == 0) {
                    this.mState = i;
                }
            } else if (i == -1 || i == 1) {
                this.mState = i;
            }
        } else if (i == 0 || i == 1) {
            this.mState = i;
        }
        if (i == this.mState) {
            return true;
        }
        return false;
    }

    public static boolean supportSeamlessAnimation() {
        return COUIVersionUtil.checkOPlusViewSubSDK(37, 2);
    }

    private void toggle(boolean z, boolean z2, int i, boolean z3) {
        if (this.mIsNeedElevation) {
            if (z && this.mFloatingButtonLabelList.isEmpty()) {
                OnChangeListener onChangeListener = this.mOnChangeListener;
                if (onChangeListener != null) {
                    onChangeListener.onMainActionSelected();
                }
                z = false;
            }
            if (isOpen() != z) {
                if (!isAnimationRunning()) {
                    visibilitySetup(z, z2, i, z3);
                    updateMainFabDrawable(z2, z3);
                }
                OnChangeListener onChangeListener2 = this.mOnChangeListener;
                if (onChangeListener2 != null) {
                    onChangeListener2.onToggleChanged(z);
                }
            }
        }
    }

    private void updateMainFabDrawable(boolean z, boolean z2) {
        if (isOpen()) {
            rotateForward(this.mMainFloatingButton, 45.0f, z2);
            return;
        }
        rotateBackward(z2).start();
        Drawable drawable = this.mMainFabClosedDrawable;
        if (drawable != null) {
            this.mMainFloatingButton.setImageDrawable(drawable);
        }
    }

    private void updateMainFloatingButtonBackgroundColor() {
        int i;
        int i2;
        ColorStateList mainFloatingButtonBackgroundColor = getMainFloatingButtonBackgroundColor();
        if (mainFloatingButtonBackgroundColor == null || mainFloatingButtonBackgroundColor == ColorStateList.valueOf(Integer.MIN_VALUE)) {
            Paint paint = this.mMainButtonShapeDrawable.getPaint();
            if (isEnabled()) {
                i = COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorPrimary, 0);
            } else {
                i = this.mDisabledColor;
            }
            paint.setColor(i);
            return;
        }
        Paint paint2 = this.mMainButtonShapeDrawable.getPaint();
        if (isEnabled()) {
            i2 = mainFloatingButtonBackgroundColor.getDefaultColor();
        } else {
            i2 = mainFloatingButtonBackgroundColor.getColorForState(DISABLED_STATE, this.mDisabledColor);
        }
        paint2.setColor(i2);
    }

    private void visibilitySetup(boolean z, boolean z2, int i, boolean z3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        int size = this.mFloatingButtonLabelList.size();
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                int i3 = (size - 1) - i2;
                COUIFloatingButtonLabel cOUIFloatingButtonLabel = this.mFloatingButtonLabelList.get(i3);
                if (this.mCurrentWindowHeight != 0) {
                    if (!isAllowLabelDisplay(i3)) {
                        cOUIFloatingButtonLabel.setVisibility(8);
                        if (z2) {
                            animationFloatingButtonMenuExpand(cOUIFloatingButtonLabel, i2 * 50, i3, 8);
                        }
                    } else {
                        cOUIFloatingButtonLabel.setVisibility(0);
                        if (z2) {
                            animationFloatingButtonMenuExpand(cOUIFloatingButtonLabel, i2 * 50, i3, 0);
                        }
                    }
                } else if (z2) {
                    animationFloatingButtonMenuExpand(cOUIFloatingButtonLabel, i2 * 50, i3, 0);
                }
            }
            this.mInstanceState.mCOUIFloatingButtonMenuIsOpen = true;
            return;
        }
        for (int i4 = 0; i4 < size; i4++) {
            COUIFloatingButtonLabel cOUIFloatingButtonLabel2 = this.mFloatingButtonLabelList.get(i4);
            if (z2) {
                animationFloatingButtonMenuClose(cOUIFloatingButtonLabel2, i4 * 50, i4, i, z3);
            }
        }
        this.mMaskDrawable.setTouchEnterStateLocked(false, false, true);
        this.mInstanceState.mCOUIFloatingButtonMenuIsOpen = false;
    }

    @Nullable
    public COUIFloatingButtonLabel addActionItem(COUIFloatingButtonItem cOUIFloatingButtonItem) {
        return addActionItem(cOUIFloatingButtonItem, this.mFloatingButtonLabelList.size());
    }

    public Collection<COUIFloatingButtonLabel> addAllActionItems(Collection<COUIFloatingButtonItem> collection) {
        ArrayList arrayList = new ArrayList();
        for (COUIFloatingButtonItem cOUIFloatingButtonItem : collection) {
            arrayList.add(addActionItem(cOUIFloatingButtonItem));
        }
        return arrayList;
    }

    public void animationFloatingButtonEnlarge() {
        ViewCompat.animate(this.mMainFloatingButton).cancel();
        cancelHideAnimator();
        this.mMainFloatingButton.setVisibility(0);
        this.mMainFloatingButton.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setInterpolator(DEFAULT_ENLARGE_ANIMATION_INTERPOLATOR).setDuration(DEFAULT_ENLARGE_ANIMATION_DURATION).setListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.floatingactionbutton.COUIFloatingButton.6
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                COUIFloatingButton cOUIFloatingButton = COUIFloatingButton.this;
                cOUIFloatingButton.removeCallbacks(cOUIFloatingButton.mAutoDismissRunnable);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUIFloatingButton.this.mInstanceState.mCOUIFloatingButtonAnimationIsRun = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUIFloatingButton.this.mInstanceState.mCOUIFloatingButtonAnimationIsRun = true;
                COUIFloatingButton cOUIFloatingButton = COUIFloatingButton.this;
                cOUIFloatingButton.removeCallbacks(cOUIFloatingButton.mAutoDismissRunnable);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
    }

    public ValueAnimator animationFloatingButtonShrink(Animator.AnimatorListener animatorListener) {
        ViewCompat.animate(this.mMainFloatingButton).cancel();
        ValueAnimator ofPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("alpha", this.mMainFloatingButton.getAlpha(), 0.0f), PropertyValuesHolder.ofFloat("scaleX", this.mMainFloatingButton.getScaleX(), 0.6f), PropertyValuesHolder.ofFloat("scaleY", this.mMainFloatingButton.getScaleY(), 0.6f));
        this.mHideAnimator = ofPropertyValuesHolder;
        ofPropertyValuesHolder.setInterpolator(DEFAULT_ENLARGE_ANIMATION_INTERPOLATOR);
        this.mHideAnimator.setDuration(DEFAULT_ENLARGE_ANIMATION_DURATION);
        this.mHideAnimator.addListener(animatorListener);
        this.mHideAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.floatingactionbutton.COUIFloatingButton.7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue("alpha")).floatValue();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue("scaleX")).floatValue();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue("scaleY")).floatValue();
                COUIFloatingButton.this.mMainFloatingButton.setAlpha(floatValue);
                COUIFloatingButton.this.mMainFloatingButton.setScaleX(floatValue2);
                COUIFloatingButton.this.mMainFloatingButton.setScaleY(floatValue3);
            }
        });
        return this.mHideAnimator;
    }

    @Deprecated
    public void animationFloatingButtonSlideIn(int i) {
        animationFloatingButtonEnlarge();
    }

    @Deprecated
    public ValueAnimator animationFloatingButtonSlideOut() {
        return animationFloatingButtonShrink(new Animator.AnimatorListener() { // from class: com.coui.appcompat.floatingactionbutton.COUIFloatingButton.8
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                COUIFloatingButton cOUIFloatingButton = COUIFloatingButton.this;
                cOUIFloatingButton.removeCallbacks(cOUIFloatingButton.mAutoDismissRunnable);
                COUIFloatingButton.this.mMainFloatingButton.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUIFloatingButton.this.mMainFloatingButton.setVisibility(0);
                COUIFloatingButton.this.mInstanceState.mCOUIFloatingButtonAnimationIsRun = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUIFloatingButton.this.mInstanceState.mCOUIFloatingButtonAnimationIsRun = true;
                COUIFloatingButton cOUIFloatingButton = COUIFloatingButton.this;
                cOUIFloatingButton.postDelayed(cOUIFloatingButton.mAutoDismissRunnable, 5000);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
    }

    public void closeFloatingButtonMenu() {
        toggle(false, true, 300, false);
    }

    @NonNull
    public ArrayList<COUIFloatingButtonItem> getActionItems() {
        ArrayList<COUIFloatingButtonItem> arrayList = new ArrayList<>(this.mFloatingButtonLabelList.size());
        for (COUIFloatingButtonLabel cOUIFloatingButtonLabel : this.mFloatingButtonLabelList) {
            arrayList.add(cOUIFloatingButtonLabel.getFloatingButtonItem());
        }
        return arrayList;
    }

    public COUIFloatingButtonLabel getChildFloatingButtonWithPosition(int i) {
        return findFloatingButtonItemByPosition(i);
    }

    public AppCompatImageView getMainFloatingButton() {
        return this.mMainFloatingButton;
    }

    public ColorStateList getMainFloatingButtonBackgroundColor() {
        return this.mInstanceState.mMainCOUIFloatingButtonBackgroundColor;
    }

    public Bundle getSeamlessViewBundle() {
        return this.mSeamlessImpl.getSeamlessViewBundle();
    }

    public boolean hasFloatingButtonLabel() {
        if (this.mFloatingButtonLabelList.size() > 0) {
            return true;
        }
        return false;
    }

    public boolean isAllowLabelDisplay(int i) {
        if (i < 0 || i >= this.mFloatingButtonLabelList.size() || ((float) getTotalLabelHeight(i)) + ((float) ((ViewGroup.MarginLayoutParams) getLayoutParams()).bottomMargin) + ((float) this.mMainFloatingButton.getHeight()) > ((float) (this.mCurrentWindowHeight + this.mCurrentWindowHeightOffset))) {
            return false;
        }
        return true;
    }

    public boolean isAnimationRunning() {
        return this.mInstanceState.mCOUIFloatingButtonAnimationIsRun;
    }

    public boolean isFloatingButtonHasChildItem() {
        if (this.mFloatingButtonLabelList.size() != 0) {
            return true;
        }
        return false;
    }

    public boolean isOpen() {
        return this.mInstanceState.mCOUIFloatingButtonMenuIsOpen;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.mButtonSize <= 0) {
            Context createConfigurationContext = getContext().createConfigurationContext(configuration);
            if (COUIResponsiveUtils.isSmallScreenDp(configuration.screenWidthDp)) {
                this.mFloatingButtonPixel = createConfigurationContext.getResources().getDimensionPixelOffset(R$dimen.coui_floating_button_normal_size);
            } else {
                this.mFloatingButtonPixel = createConfigurationContext.getResources().getDimensionPixelOffset(R$dimen.coui_floating_button_large_size);
            }
            ViewGroup.LayoutParams layoutParams = this.mMainFloatingButton.getLayoutParams();
            int i = this.mFloatingButtonPixel;
            layoutParams.width = i;
            layoutParams.height = i;
            this.mMainFloatingButton.setLayoutParams(layoutParams);
            RectF rectF = this.mMainButtonRect;
            int i2 = this.mFloatingButtonPixel;
            rectF.set(0.0f, 0.0f, (float) i2, (float) i2);
            COUIMaskEffectDrawable cOUIMaskEffectDrawable = this.mMaskDrawable;
            RectF rectF2 = this.mMainButtonRect;
            cOUIMaskEffectDrawable.setMaskRect(rectF2, rectF2.width() / 2.0f, this.mMainButtonRect.height() / 2.0f);
            COUIStrokeDrawable cOUIStrokeDrawable = this.mStrokeEffectDrawable;
            RectF rectF3 = this.mMainButtonRect;
            cOUIStrokeDrawable.setStrokeRect(rectF3, rectF3.width() / 2.0f, this.mMainButtonRect.height() / 2.0f);
        }
    }

    public void openFloatingButtonMenu() {
        toggle(true, true, 300, false);
    }

    @Nullable
    public COUIFloatingButtonItem removeActionItem(int i) {
        if (this.mFloatingButtonLabelList.size() <= i) {
            COUILog.e(TAG, "The position cannot be greater than or equal to mFloatingButtonLabelList.size");
            return null;
        }
        COUIFloatingButtonItem floatingButtonItem = this.mFloatingButtonLabelList.get(i).getFloatingButtonItem();
        removeActionItem(floatingButtonItem);
        return floatingButtonItem;
    }

    @Nullable
    public COUIFloatingButtonItem removeActionItemByPosition(int i) {
        return removeActionItem(findFloatingButtonItemByPosition(i));
    }

    public void removeAllActionItems() {
        Iterator<COUIFloatingButtonLabel> it = this.mFloatingButtonLabelList.iterator();
        while (it.hasNext()) {
            removeActionItem(it.next(), it, true);
        }
    }

    public void removeFloatingButtonItemWithWindowHeight(int i) {
        removeFloatingButtonItemWithWindowHeight(i, 0);
    }

    @Nullable
    public COUIFloatingButtonLabel replaceActionItem(COUIFloatingButtonItem cOUIFloatingButtonItem, int i) {
        if (!this.mFloatingButtonLabelList.isEmpty()) {
            return replaceActionItem(this.mFloatingButtonLabelList.get(i).getFloatingButtonItem(), cOUIFloatingButtonItem);
        }
        return null;
    }

    public ObjectAnimator rotateBackward(boolean z) {
        long j;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.mMainFloatingButton, "rotation", this.mRotateAngle, 0.0f);
        ofFloat.setInterpolator(this.mRotateBackwardInterpolator);
        if (z) {
            j = 250;
        } else {
            j = 300;
        }
        ofFloat.setDuration(j);
        return ofFloat;
    }

    public void rotateForward(View view, float f, boolean z) {
        long j;
        this.mRotateAngle = f;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.mMainFloatingButton, "rotation", 0.0f, f);
        ofFloat.setInterpolator(this.mRotateForwardInterpolator);
        if (z) {
            j = 250;
        } else {
            j = 300;
        }
        ofFloat.setDuration(j);
        ofFloat.start();
    }

    public void setAutoSlideInDisable() {
        Runnable runnable = this.mAutoDismissRunnable;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        getMainFloatingButton().setEnabled(z);
        if (!z) {
            this.mMainFloatingButton.setAlpha(0.3f);
            this.mStateBeforeDisable = this.mState;
            setState(-1);
            return;
        }
        this.mMainFloatingButton.setAlpha(1.0f);
        setState(this.mStateBeforeDisable);
    }

    public void setFloatingButtonClickListener(OnFloatingButtonClickListener onFloatingButtonClickListener) {
        this.mFloatingButtonClickListener = onFloatingButtonClickListener;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void setFloatingButtonExpandEnable(boolean z) {
        if (z) {
            this.mMainFloatingButton.setOnTouchListener(new View.OnTouchListener() { // from class: com.coui.appcompat.floatingactionbutton.COUIFloatingButton.2
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (COUIFloatingButton.this.isEnabled()) {
                        int action = motionEvent.getAction();
                        if (action == 0) {
                            COUIFloatingButton.this.mSeamlessImpl.setSeamlessBundle(COUIFloatingButton.this.mMainFloatingButton);
                            COUIFloatingButton.this.animatePress();
                            COUIFloatingButton.this.mStateEffectBackground.setTouched(true);
                        } else if (action == 1 || action == 3) {
                            COUIFloatingButton.this.animateNormal(motionEvent);
                            COUIFloatingButton.this.mStateEffectBackground.setTouched(false);
                        }
                    }
                    return false;
                }
            });
        }
        this.mMainFloatingButton.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.floatingactionbutton.COUIFloatingButton.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (COUIFloatingButton.this.mFloatingButtonClickListener != null) {
                    COUIFloatingButton.this.mFloatingButtonClickListener.onClick();
                }
                COUIFloatingButton.this.handleOnClickFloatingButton();
            }
        });
    }

    public void setIsFloatingButtonExpandEnable(boolean z) {
        this.mIsFloatingButtonExpandEnable = z;
        if (z) {
            setState(1);
        } else {
            setState(0);
        }
    }

    public void setMainFabDrawable(@Nullable Drawable drawable) {
        this.mMainFabClosedDrawable = drawable;
        updateMainFabDrawable(false, false);
    }

    public void setMainFloatingButtonBackgroundColor(ColorStateList colorStateList) {
        this.mInstanceState.mMainCOUIFloatingButtonBackgroundColor = colorStateList;
        if (colorStateList != null) {
            this.mInstanceState.mShadowColor = colorStateList.getDefaultColor();
            if (this.mIsNeedElevation) {
                ShadowUtils.setElevationToFloatingActionButton(this.mMainFloatingButton, getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.support_shadow_size_level_three), getResources().getColor(R$color.coui_floating_button_elevation_color), this.mInstanceState.mShadowColor);
            }
        }
        updateMainFloatingButtonBackgroundColor();
    }

    public void setOnActionSelectedListener(@Nullable OnActionSelectedListener onActionSelectedListener) {
        this.mOnActionSelectedListener = onActionSelectedListener;
        if (onActionSelectedListener != null) {
            this.mTempOnActionSelectedListener = onActionSelectedListener;
        }
        for (int i = 0; i < this.mFloatingButtonLabelList.size(); i++) {
            this.mFloatingButtonLabelList.get(i).setOnActionSelectedListener(this.mOnActionSelectedProxyListener);
        }
    }

    public void setOnChangeListener(@Nullable OnChangeListener onChangeListener) {
        this.mOnChangeListener = onChangeListener;
    }

    public void setScaleAnimation(boolean z) {
        this.mIsScaleAnimation = z;
    }

    public void show() {
        animationFloatingButtonEnlarge();
    }

    /* loaded from: classes5.dex */
    public static class COUIFloatingButtonBehavior extends CoordinatorLayout.Behavior<View> {
        private static final boolean AUTO_HIDE_DEFAULT = true;
        private boolean mAutoHideEnabled;
        @Nullable
        private FloatingActionButton.OnVisibilityChangedListener mInternalAutoHideListener;
        @Nullable
        private Rect mTmpRect;

        public COUIFloatingButtonBehavior() {
            this.mAutoHideEnabled = true;
        }

        private int getMinimumHeightForVisibleOverlappingContent(AppBarLayout appBarLayout) {
            int minimumHeight = ViewCompat.getMinimumHeight(appBarLayout);
            if (minimumHeight != 0) {
                return minimumHeight * 2;
            }
            int childCount = appBarLayout.getChildCount();
            if (childCount >= 1) {
                return ViewCompat.getMinimumHeight(appBarLayout.getChildAt(childCount - 1)) * 2;
            }
            return 0;
        }

        private static boolean isBottomSheet(@NonNull View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                return ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior() instanceof BottomSheetBehavior;
            }
            return false;
        }

        private boolean shouldUpdateVisibility(View view, View view2) {
            CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) view2.getLayoutParams();
            if (this.mAutoHideEnabled && layoutParams.getAnchorId() == view.getId() && view2.getVisibility() == 0) {
                return true;
            }
            return false;
        }

        private boolean updateFabVisibilityForAppBarLayout(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view) {
            if (!shouldUpdateVisibility(appBarLayout, view)) {
                return false;
            }
            if (this.mTmpRect == null) {
                this.mTmpRect = new Rect();
            }
            Rect rect = this.mTmpRect;
            ViewGroupUtils.getDescendantRect(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= getMinimumHeightForVisibleOverlappingContent(appBarLayout)) {
                view.setVisibility(8);
                return true;
            }
            view.setVisibility(0);
            return true;
        }

        private boolean updateFabVisibilityForBottomSheet(View view, View view2) {
            if (!shouldUpdateVisibility(view, view2)) {
                return false;
            }
            if (view.getTop() < (view2.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.LayoutParams) view2.getLayoutParams())).topMargin) {
                hide(view2);
                return true;
            }
            show(view2);
            return true;
        }

        public void hide(View view) {
            if (view instanceof FloatingActionButton) {
                ((FloatingActionButton) view).hide(this.mInternalAutoHideListener);
            } else if (view instanceof COUIFloatingButton) {
                ((COUIFloatingButton) view).hide(this.mInternalAutoHideListener);
            } else {
                view.setVisibility(4);
            }
        }

        public boolean isAutoHideEnabled() {
            return this.mAutoHideEnabled;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void onAttachedToLayoutParams(@NonNull CoordinatorLayout.LayoutParams layoutParams) {
            if (layoutParams.dodgeInsetEdges == 0) {
                layoutParams.dodgeInsetEdges = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                updateFabVisibilityForAppBarLayout(coordinatorLayout, (AppBarLayout) view2, view);
                return false;
            } else if (!isBottomSheet(view2)) {
                return false;
            } else {
                updateFabVisibilityForBottomSheet(view2, view);
                return false;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i) {
            List<View> dependencies = coordinatorLayout.getDependencies(view);
            int size = dependencies.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view2 = dependencies.get(i2);
                if (!(view2 instanceof AppBarLayout)) {
                    if (isBottomSheet(view2) && updateFabVisibilityForBottomSheet(view2, view)) {
                        break;
                    }
                } else if (updateFabVisibilityForAppBarLayout(coordinatorLayout, (AppBarLayout) view2, view)) {
                    break;
                }
            }
            coordinatorLayout.onLayoutChild(view, i);
            return true;
        }

        public void setAutoHideEnabled(boolean z) {
            this.mAutoHideEnabled = z;
        }

        @VisibleForTesting
        public void setInternalAutoHideListener(@Nullable FloatingActionButton.OnVisibilityChangedListener onVisibilityChangedListener) {
            this.mInternalAutoHideListener = onVisibilityChangedListener;
        }

        public void show(View view) {
            if (view instanceof FloatingActionButton) {
                ((FloatingActionButton) view).show(this.mInternalAutoHideListener);
            } else if (view instanceof COUIFloatingButton) {
                view.setVisibility(0);
            } else {
                view.setVisibility(0);
            }
        }

        public COUIFloatingButtonBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.FloatingActionButton_Behavior_Layout);
            this.mAutoHideEnabled = obtainStyledAttributes.getBoolean(R.styleable.FloatingActionButton_Behavior_Layout_behavior_autoHide, true);
            obtainStyledAttributes.recycle();
        }
    }

    @Nullable
    public COUIFloatingButtonLabel addActionItem(COUIFloatingButtonItem cOUIFloatingButtonItem, int i) {
        return addActionItem(cOUIFloatingButtonItem, i, true);
    }

    public void closeFloatingButtonMenu(boolean z) {
        toggle(false, true, 300, false);
    }

    public void openFloatingButtonMenu(boolean z) {
        toggle(true, z, 300, false);
    }

    public void removeFloatingButtonItemWithWindowHeight(int i, int i2) {
        this.mCurrentWindowHeight = i;
        this.mCurrentWindowHeightOffset = i2;
        int size = this.mFloatingButtonLabelList.size();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        for (int i3 = 0; i3 < size; i3++) {
            if (isAllowLabelDisplay(i3)) {
                this.mFloatingButtonLabelList.get(i3).setVisibility(0);
            } else {
                this.mFloatingButtonLabelList.get(i3).setVisibility(8);
            }
        }
    }

    /* loaded from: classes5.dex */
    public static class ScrollViewBehavior extends COUIFloatingButtonBehavior {
        ValueAnimator mObjectAnimator = new ObjectAnimator();
        private boolean mOnScrollListenerIsAdd = false;

        public ScrollViewBehavior() {
        }

        /* access modifiers changed from: private */
        public void behaviorAnimate(COUIFloatingButton cOUIFloatingButton, int i) {
            if (i <= 10 || cOUIFloatingButton.getVisibility() != 0) {
                if (i < -10) {
                    cOUIFloatingButton.animationFloatingButtonEnlarge();
                }
            } else if (cOUIFloatingButton.isOpen() && !this.mObjectAnimator.isRunning()) {
                AnimatorSet animatorSet = new AnimatorSet();
                ValueAnimator animationFloatingButtonSlideOut = cOUIFloatingButton.animationFloatingButtonSlideOut();
                this.mObjectAnimator = animationFloatingButtonSlideOut;
                animatorSet.playTogether(animationFloatingButtonSlideOut, cOUIFloatingButton.rotateBackward(true));
                animatorSet.setDuration(150L);
                cOUIFloatingButton.closeFloatingButtonMenu(true, 250, true);
                animatorSet.start();
            } else if (!this.mObjectAnimator.isRunning()) {
                ValueAnimator animationFloatingButtonSlideOut2 = cOUIFloatingButton.animationFloatingButtonSlideOut();
                this.mObjectAnimator = animationFloatingButtonSlideOut2;
                animationFloatingButtonSlideOut2.start();
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void onNestedPreScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2, int i, int i2, @NonNull int[] iArr, int i3) {
            super.onNestedPreScroll(coordinatorLayout, view, view2, i, i2, iArr, i3);
            if (view instanceof COUIFloatingButton) {
                behaviorAnimate((COUIFloatingButton) view, i2);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean onStartNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull final View view, @NonNull View view2, @NonNull View view3, int i, int i2) {
            if (view3 instanceof RecyclerView) {
                RecyclerView recyclerView = (RecyclerView) view3;
                int itemCount = recyclerView.getAdapter().getItemCount();
                if (!(recyclerView.getChildCount() == 0 || itemCount == 0 || this.mOnScrollListenerIsAdd)) {
                    recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.coui.appcompat.floatingactionbutton.COUIFloatingButton.ScrollViewBehavior.1
                        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                        public void onScrollStateChanged(@NonNull RecyclerView recyclerView2, int i3) {
                            super.onScrollStateChanged(recyclerView2, i3);
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                        public void onScrolled(@NonNull RecyclerView recyclerView2, int i3, int i4) {
                            super.onScrolled(recyclerView2, i3, i4);
                            View view4 = view;
                            if (view4 instanceof COUIFloatingButton) {
                                ScrollViewBehavior.this.behaviorAnimate((COUIFloatingButton) view4, i4);
                            }
                        }
                    });
                    this.mOnScrollListenerIsAdd = true;
                }
                return false;
            }
            if (view3 instanceof AbsListView) {
                AbsListView absListView = (AbsListView) view3;
                int count = absListView.getCount();
                int childCount = absListView.getChildCount();
                View childAt = absListView.getChildAt(0);
                int top = view3.getTop() - view3.getPaddingTop();
                int bottom = view3.getBottom() - view3.getPaddingBottom();
                AbsListView absListView2 = (AbsListView) view3;
                View childAt2 = absListView2.getChildAt(childCount - 1);
                if (childCount > 0 && count > 0) {
                    if (absListView2.getFirstVisiblePosition() == 0 && childAt.getTop() >= (-top)) {
                        return false;
                    }
                    if (childAt2 != null && absListView2.getLastVisiblePosition() == count - 1 && childAt2.getBottom() <= bottom) {
                        return false;
                    }
                }
            }
            return true;
        }

        public ScrollViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public COUIFloatingButtonLabel addActionItem(COUIFloatingButtonItem cOUIFloatingButtonItem, int i, boolean z) {
        return addActionItem(cOUIFloatingButtonItem, i, z, 0);
    }

    public void closeFloatingButtonMenu(boolean z, int i) {
        toggle(false, z, i, false);
    }

    public void openFloatingButtonMenu(boolean z, int i) {
        toggle(true, z, i, false);
    }

    @Nullable
    public COUIFloatingButtonLabel replaceActionItem(@Nullable COUIFloatingButtonItem cOUIFloatingButtonItem, COUIFloatingButtonItem cOUIFloatingButtonItem2) {
        COUIFloatingButtonLabel findFloatingButtonItemByPosition;
        int indexOf;
        if (cOUIFloatingButtonItem == null || (findFloatingButtonItemByPosition = findFloatingButtonItemByPosition(cOUIFloatingButtonItem.getFloatingButtonItemLocation())) == null || (indexOf = this.mFloatingButtonLabelList.indexOf(findFloatingButtonItemByPosition)) < 0) {
            return null;
        }
        int visibility = findFloatingButtonItemByPosition.getVisibility();
        removeActionItem(findFloatingButtonItemByPosition(cOUIFloatingButtonItem2.getFloatingButtonItemLocation()), null, false);
        removeActionItem(findFloatingButtonItemByPosition(cOUIFloatingButtonItem.getFloatingButtonItemLocation()), null, false);
        return addActionItem(cOUIFloatingButtonItem2, indexOf, false, visibility);
    }

    @Nullable
    public COUIFloatingButtonLabel addActionItem(COUIFloatingButtonItem cOUIFloatingButtonItem, int i, boolean z, int i2) {
        COUIFloatingButtonLabel findFloatingButtonItemByPosition = findFloatingButtonItemByPosition(cOUIFloatingButtonItem.getFloatingButtonItemLocation());
        if (findFloatingButtonItemByPosition != null) {
            return replaceActionItem(findFloatingButtonItemByPosition.getFloatingButtonItem(), cOUIFloatingButtonItem);
        }
        COUIFloatingButtonLabel createFabWithLabelView = cOUIFloatingButtonItem.createFabWithLabelView(getContext());
        createFabWithLabelView.setMainButtonSize(this.mButtonSize);
        int i3 = 1;
        if (getOrientation() == 1) {
            i3 = 0;
        }
        createFabWithLabelView.setOrientation(i3);
        createFabWithLabelView.setOnActionSelectedListener(this.mOnActionSelectedProxyListener);
        createFabWithLabelView.setVisibility(i2);
        int layoutPosition = getLayoutPosition(i);
        if (i == 0) {
            createFabWithLabelView.setPaddingRelative(getPaddingStart(), getPaddingTop(), getPaddingEnd(), getResources().getDimensionPixelSize(R$dimen.coui_floating_button_item_first_bottom_margin));
            addView(createFabWithLabelView, layoutPosition);
        } else {
            createFabWithLabelView.setPaddingRelative(getPaddingStart(), getPaddingTop(), getPaddingEnd(), getResources().getDimensionPixelSize(R$dimen.coui_floating_button_item_normal_bottom_margin));
            addView(createFabWithLabelView, layoutPosition);
        }
        this.mFloatingButtonLabelList.add(i, createFabWithLabelView);
        animationFloatingButtonMenuClose(createFabWithLabelView, 0, i, 300, false);
        return createFabWithLabelView;
    }

    public void closeFloatingButtonMenu(boolean z, int i, boolean z2) {
        toggle(false, z, i, z2);
    }

    public void hide() {
        animationFloatingButtonShrink(new Animator.AnimatorListener() { // from class: com.coui.appcompat.floatingactionbutton.COUIFloatingButton.5
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                COUIFloatingButton.this.mMainFloatingButton.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUIFloatingButton.this.mMainFloatingButton.setVisibility(8);
                COUIFloatingButton.this.mInstanceState.mCOUIFloatingButtonAnimationIsRun = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUIFloatingButton.this.mInstanceState.mCOUIFloatingButtonAnimationIsRun = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        }).start();
    }

    public boolean removeActionItem(@Nullable COUIFloatingButtonItem cOUIFloatingButtonItem) {
        return (cOUIFloatingButtonItem == null || removeActionItemByPosition(cOUIFloatingButtonItem.getFloatingButtonItemLocation()) == null) ? false : true;
    }

    @Nullable
    private COUIFloatingButtonItem removeActionItem(@Nullable COUIFloatingButtonLabel cOUIFloatingButtonLabel, @Nullable Iterator<COUIFloatingButtonLabel> it, boolean z) {
        if (cOUIFloatingButtonLabel == null) {
            return null;
        }
        COUIFloatingButtonItem floatingButtonItem = cOUIFloatingButtonLabel.getFloatingButtonItem();
        if (it != null) {
            it.remove();
        } else {
            this.mFloatingButtonLabelList.remove(cOUIFloatingButtonLabel);
        }
        removeView(cOUIFloatingButtonLabel);
        return floatingButtonItem;
    }

    /* loaded from: classes5.dex */
    public static class InstanceState implements Parcelable {
        public static final Parcelable.Creator<InstanceState> CREATOR = new Parcelable.Creator<InstanceState>() { // from class: com.coui.appcompat.floatingactionbutton.COUIFloatingButton.InstanceState.1
            @Override // android.os.Parcelable.Creator
            public InstanceState createFromParcel(Parcel parcel) {
                return new InstanceState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public InstanceState[] newArray(int i) {
                return new InstanceState[i];
            }
        };
        private boolean mCOUIFloatingButtonAnimationIsRun;
        private ArrayList<COUIFloatingButtonItem> mCOUIFloatingButtonItems;
        private boolean mCOUIFloatingButtonMenuIsOpen;
        private ColorStateList mMainCOUIFloatingButtonBackgroundColor;
        private int mShadowColor;
        private boolean mUseReverseAnimationOnClose;

        public InstanceState() {
            this.mCOUIFloatingButtonMenuIsOpen = false;
            this.mCOUIFloatingButtonAnimationIsRun = false;
            this.mMainCOUIFloatingButtonBackgroundColor = ColorStateList.valueOf(Integer.MIN_VALUE);
            this.mUseReverseAnimationOnClose = false;
            this.mCOUIFloatingButtonItems = new ArrayList<>();
            this.mShadowColor = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeByte(this.mCOUIFloatingButtonMenuIsOpen ? (byte) 1 : 0);
            parcel.writeByte(this.mCOUIFloatingButtonAnimationIsRun ? (byte) 1 : 0);
            parcel.writeByte(this.mUseReverseAnimationOnClose ? (byte) 1 : 0);
            parcel.writeInt(this.mShadowColor);
            parcel.writeTypedList(this.mCOUIFloatingButtonItems);
        }

        public InstanceState(Parcel parcel) {
            boolean z = false;
            this.mCOUIFloatingButtonMenuIsOpen = false;
            this.mCOUIFloatingButtonAnimationIsRun = false;
            this.mMainCOUIFloatingButtonBackgroundColor = ColorStateList.valueOf(Integer.MIN_VALUE);
            this.mUseReverseAnimationOnClose = false;
            this.mCOUIFloatingButtonItems = new ArrayList<>();
            this.mShadowColor = -1;
            this.mCOUIFloatingButtonMenuIsOpen = parcel.readByte() != 0;
            this.mCOUIFloatingButtonAnimationIsRun = parcel.readByte() != 0;
            this.mUseReverseAnimationOnClose = parcel.readByte() != 0 ? true : z;
            this.mShadowColor = parcel.readInt();
            this.mCOUIFloatingButtonItems = parcel.createTypedArrayList(COUIFloatingButtonItem.CREATOR);
        }
    }

    @Nullable
    private COUIFloatingButtonItem removeActionItem(@Nullable COUIFloatingButtonLabel cOUIFloatingButtonLabel) {
        return removeActionItem(cOUIFloatingButtonLabel, null, true);
    }

    public COUIFloatingButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public COUIFloatingButton(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet);
    }
}
