package com.coui.appcompat.state;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.ColorUtils;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.log.COUILog;
import com.support.appcompat.R$attr;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes5.dex */
public class COUIMaskEffectDrawable extends StatefulDrawable {
    private static final float DEFAULT_MIN_PROGRESS_FOR_TOUCH_ENTER_ANIMATION = 0.7f;
    public static final float DEFAULT_SPRING_BOUNCE = 0.0f;
    public static final float DEFAULT_SPRING_RESPONSE = 0.3f;
    public static final int MASK_EFFECT_TYPE_CONTAINER_WIDGET = 1;
    public static final int MASK_EFFECT_TYPE_WIDGET_WITH_BACKGROUND = 0;
    private static final String TAG = "COUIMaskEffectDrawable";
    private final StateEffectAnimator mFocusAnimator;
    private final StateEffectAnimator mHoverAnimator;
    private Path mMaskPath;
    private RectF mMaskRect;
    private int mMaskType;
    private final StateEffectAnimator mPressAnimator;
    private final Paint mPaint = new Paint(1);
    private boolean mAnimateEnabled = true;
    private boolean mEnableSelectedState = true;
    private boolean mEnableFocusedState = true;
    private boolean mRoundStyle = true;
    private float mMaskRadiusX = 0.0f;
    private float mMaskRadiusY = 0.0f;
    private float mMinProgressForTouchEnterAnimation = 0.7f;
    private StatefulDrawableListener mListener = null;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes5.dex */
    public @interface MaskEffectType {
    }

    public COUIMaskEffectDrawable(Context context, int i) {
        super(TAG);
        this.mMaskType = i;
        StateEffectAnimator stateEffectAnimator = new StateEffectAnimator(this, "hover", 0, COUIContextUtil.getAttrColor(context, R$attr.couiColorHover));
        this.mHoverAnimator = stateEffectAnimator;
        StateEffectAnimator stateEffectAnimator2 = new StateEffectAnimator(this, "focus", 0, COUIContextUtil.getAttrColor(context, R$attr.couiColorFocus));
        this.mFocusAnimator = stateEffectAnimator2;
        StateEffectAnimator stateEffectAnimator3 = new StateEffectAnimator(this, "press", 0, COUIContextUtil.getAttrColor(context, R$attr.couiColorPress));
        this.mPressAnimator = stateEffectAnimator3;
        stateEffectAnimator.setSpringResponse(0.3f);
        stateEffectAnimator.setSpringBounce(0.0f);
        stateEffectAnimator2.setSpringResponse(0.3f);
        stateEffectAnimator2.setSpringBounce(0.0f);
        stateEffectAnimator3.setSpringResponse(0.3f);
        stateEffectAnimator3.setSpringBounce(0.0f);
    }

    private void drawContainerWidgetType(Canvas canvas) {
        if (this.mHoverAnimator.getCurrentMaskColor() != 0) {
            this.mPaint.setColor(this.mHoverAnimator.getCurrentMaskColor());
            drawPathOrRect(canvas);
        }
        if (this.mFocusAnimator.getCurrentMaskColor() != 0) {
            this.mPaint.setColor(this.mFocusAnimator.getCurrentMaskColor());
            drawPathOrRect(canvas);
        }
        if (this.mPressAnimator.getCurrentMaskColor() != 0) {
            this.mPaint.setColor(this.mPressAnimator.getCurrentMaskColor());
            drawPathOrRect(canvas);
        }
    }

    private void drawPathOrRect(Canvas canvas) {
        float f;
        Path path = this.mMaskPath;
        if (path != null) {
            canvas.drawPath(path, this.mPaint);
            return;
        }
        RectF rectF = this.mMaskRect;
        if (rectF != null) {
            canvas.drawRoundRect(rectF, this.mMaskRadiusX, this.mMaskRadiusY, this.mPaint);
            return;
        }
        Rect bounds = getBounds();
        if (this.mRoundStyle) {
            f = ((float) Math.max(0, Math.min(bounds.width(), bounds.height()))) / 2.0f;
        } else {
            f = 0.0f;
        }
        canvas.drawRoundRect((float) bounds.left, (float) bounds.top, (float) bounds.right, (float) bounds.bottom, f, f, this.mPaint);
    }

    private void drawWidgetWithBackgroundType(Canvas canvas) {
        if (this.mHoverAnimator.getCurrentMaskColor() != 0) {
            this.mPaint.setColor(this.mHoverAnimator.getCurrentMaskColor());
            drawPathOrRect(canvas);
        }
        if (this.mPressAnimator.getCurrentMaskColor() != 0) {
            this.mPaint.setColor(this.mPressAnimator.getCurrentMaskColor());
            drawPathOrRect(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (isDrawableEnabled()) {
            int i = this.mMaskType;
            if (i == 0) {
                drawWidgetWithBackgroundType(canvas);
            } else if (i == 1) {
                drawContainerWidgetType(canvas);
            }
        }
    }

    public void enableFocusedState(boolean z) {
        this.mEnableFocusedState = z;
    }

    public void enableSelectedState(boolean z) {
        this.mEnableSelectedState = z;
    }

    public int getCompositeMaskColor() {
        return ColorUtils.compositeColors(this.mPressAnimator.getCurrentMaskColor(), ColorUtils.compositeColors(this.mFocusAnimator.getCurrentMaskColor(), this.mHoverAnimator.getCurrentMaskColor()));
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        StatefulDrawableListener statefulDrawableListener = this.mListener;
        if (statefulDrawableListener != null) {
            statefulDrawableListener.onDrawableUpdate();
        }
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public void onViewStateChanged(int i) {
        float f = 0.0f;
        if (i == 16842910 && !isEnabled()) {
            this.mPressAnimator.animateToProgress(0.0f, false);
            this.mHoverAnimator.animateToProgress(0.0f, false);
            this.mFocusAnimator.animateToProgress(0.0f, false);
        } else if (isEnabled()) {
            if (i == 1 && !isStateLocked(1)) {
                int touchType = getTouchType();
                if (touchType != 0) {
                    if (touchType == 1) {
                        StateEffectAnimator stateEffectAnimator = this.mPressAnimator;
                        if (isTouchEntered()) {
                            f = 10000.0f;
                        }
                        stateEffectAnimator.animateToProgress(f, false);
                    }
                } else if (isTouchEntered()) {
                    this.mPressAnimator.animateToProgress(10000.0f, true);
                } else {
                    this.mPressAnimator.animateToProgressUntil(0.0f, this.mMinProgressForTouchEnterAnimation * 10000.0f);
                }
            } else if (i == 16843623 && !isStateLocked(DrawableStateProxy.STATE_HOVERED)) {
                StateEffectAnimator stateEffectAnimator2 = this.mHoverAnimator;
                if (isHovered()) {
                    f = 10000.0f;
                }
                stateEffectAnimator2.animateToProgress(f, this.mAnimateEnabled);
            } else if (!this.mEnableFocusedState || i != 16842908 || isStateLocked(DrawableStateProxy.STATE_FOCUSED)) {
                if (this.mEnableSelectedState && i == 16842913 && !isStateLocked(DrawableStateProxy.STATE_SELECTED) && this.mMaskType == 1) {
                    StateEffectAnimator stateEffectAnimator3 = this.mFocusAnimator;
                    if (isSelected()) {
                        f = 10000.0f;
                    }
                    stateEffectAnimator3.animateToProgress(f, this.mAnimateEnabled);
                }
            } else if (this.mMaskType == 1) {
                StateEffectAnimator stateEffectAnimator4 = this.mFocusAnimator;
                if (isFocused()) {
                    f = 10000.0f;
                }
                stateEffectAnimator4.animateToProgress(f, this.mAnimateEnabled);
            }
        }
    }

    @Override // com.coui.appcompat.state.IStateEffect
    public void refresh(Context context) {
        this.mHoverAnimator.setEndMaskColor(COUIContextUtil.getAttrColor(context, R$attr.couiColorHover));
        this.mFocusAnimator.setEndMaskColor(COUIContextUtil.getAttrColor(context, R$attr.couiColorFocus));
        this.mPressAnimator.setEndMaskColor(COUIContextUtil.getAttrColor(context, R$attr.couiColorPress));
    }

    @Override // com.coui.appcompat.state.IStateEffect
    public void reset() {
        this.mHoverAnimator.animateToProgress(0.0f, false);
        this.mFocusAnimator.animateToProgress(0.0f, false);
        this.mPressAnimator.animateToProgress(0.0f, false);
    }

    @Override // com.coui.appcompat.state.IStateEffect
    public void setAnimateEnabled(boolean z) {
        this.mAnimateEnabled = z;
    }

    @Override // com.coui.appcompat.state.StatefulDrawable, com.coui.appcompat.state.DrawableStateProxy
    public void setDrawableEnabled(boolean z) {
        super.setDrawableEnabled(z);
        if (!z) {
            this.mPressAnimator.animateToProgress(0.0f, false);
            this.mHoverAnimator.animateToProgress(0.0f, false);
            this.mFocusAnimator.animateToProgress(0.0f, false);
        }
    }

    public void setFocusStateLocked(boolean z, boolean z2, boolean z3) {
        setStateLocked(DrawableStateProxy.STATE_FOCUSED, z, z2, z3);
    }

    public void setHoverStateLocked(boolean z, boolean z2, boolean z3) {
        setStateLocked(DrawableStateProxy.STATE_HOVERED, z, z2, z3);
    }

    public void setIsRoundStyle(boolean z) {
        this.mRoundStyle = z;
    }

    public void setMaskPath(Path path) {
        this.mMaskPath = path;
    }

    public void setMaskRect(RectF rectF, float f, float f2) {
        this.mMaskRect = rectF;
        this.mMaskRadiusX = f;
        this.mMaskRadiusY = f2;
    }

    public void setMaskType(int i) {
        this.mMaskType = i;
    }

    public void setMinProgressForTouchEnterAnimation(float f) {
        if (f < 0.0f || f > 1.0f) {
            COUILog.e(TAG, "Touch enter min progress should be within range [0, 1]");
        } else {
            this.mMinProgressForTouchEnterAnimation = f;
        }
    }

    @Override // com.coui.appcompat.state.StatefulDrawable, com.coui.appcompat.state.DrawableStateProxy
    public void setStateLocked(int i, boolean z, boolean z2, boolean z3) {
        float f;
        float f2;
        super.setStateLocked(i, z, z2, z3);
        float f3 = 10000.0f;
        if (i == 1) {
            StateEffectAnimator stateEffectAnimator = this.mPressAnimator;
            if (z2) {
                f2 = 10000.0f;
            } else {
                f2 = 0.0f;
            }
            stateEffectAnimator.animateToProgress(f2, z3);
        }
        if (i == 16843623) {
            StateEffectAnimator stateEffectAnimator2 = this.mHoverAnimator;
            if (z2) {
                f = 10000.0f;
            } else {
                f = 0.0f;
            }
            stateEffectAnimator2.animateToProgress(f, z3);
        }
        if (i == 16842908) {
            StateEffectAnimator stateEffectAnimator3 = this.mFocusAnimator;
            if (!z2) {
                f3 = 0.0f;
            }
            stateEffectAnimator3.animateToProgress(f3, z3);
        }
    }

    public void setStatefulDrawableListener(StatefulDrawableListener statefulDrawableListener) {
        this.mListener = statefulDrawableListener;
    }

    public void setTouchEnterStateLocked(boolean z, boolean z2, boolean z3) {
        setStateLocked(1, z, z2, z3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
    }
}
