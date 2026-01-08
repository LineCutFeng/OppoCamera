package com.coui.appcompat.preference;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.Nullable;
import com.coui.appcompat.animation.COUILinearInterpolator;
import com.coui.appcompat.list.ConfigurationChangedListener;
import com.coui.appcompat.list.ICardListSelectedItem;
import com.coui.appcompat.list.IListSelectedItem;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.coui.appcompat.state.COUIStateEffectDrawable;

/* loaded from: classes5.dex */
public class ListSelectedItemLayout extends COUICheckedLinearLayout implements IListSelectedItem, ICardListSelectedItem {
    @Deprecated
    protected static final int APPEAR_DURATION = 150;
    @Deprecated
    protected static final int DISAPPEAR_DURATION = 367;
    @Deprecated
    protected static final int STATE_BACKGROUND_APPEAR = 1;
    @Deprecated
    protected static final int STATE_BACKGROUND_DISAPPEAR = 2;
    @Deprecated
    protected Interpolator mAppearInterpolator;
    private boolean mBackgroundAnimationEnabled;
    @Deprecated
    protected ValueAnimator mBackgroundAppearAnimator;
    @Deprecated
    protected ValueAnimator mBackgroundDisappearAnimator;
    private boolean mConsumeDispatchingEventForState;
    @Deprecated
    protected Interpolator mDisappearInterpolator;
    private final RectF mLayoutRect;
    private COUIMaskEffectDrawable mMaskDrawable;
    @Deprecated
    protected boolean mNeedAutoStartDisAppear;
    @Deprecated
    protected int mState;
    private COUIStateEffectDrawable mStateEffectBackground;

    public ListSelectedItemLayout(Context context) {
        this(context, null);
    }

    private void handlePressAnimationInternal(MotionEvent motionEvent) {
        if (isEnabled() && isClickable() && this.mBackgroundAnimationEnabled) {
            int action = motionEvent.getAction();
            if (action == 0) {
                startAppearAnimation();
            } else if (action == 1 || action == 3) {
                startDisAppearAnimationOrNot();
            }
        }
    }

    private void initStateEffectBackground() {
        Drawable drawable;
        this.mMaskDrawable = new COUIMaskEffectDrawable(getContext(), 1);
        Path layoutPath = getLayoutPath();
        if (layoutPath != null) {
            this.mMaskDrawable.setMaskPath(layoutPath);
        } else {
            this.mMaskDrawable.setMaskRect(this.mLayoutRect, 0.0f, 0.0f);
        }
        Drawable[] drawableArr = new Drawable[2];
        if (getBackground() == null) {
            drawable = new ColorDrawable(0);
        } else {
            drawable = getBackground();
        }
        drawableArr[0] = drawable;
        drawableArr[1] = this.mMaskDrawable;
        COUIStateEffectDrawable cOUIStateEffectDrawable = new COUIStateEffectDrawable(drawableArr);
        this.mStateEffectBackground = cOUIStateEffectDrawable;
        cOUIStateEffectDrawable.setAnimateEnabled(this.mBackgroundAnimationEnabled);
        super.setBackground(this.mStateEffectBackground);
    }

    public void consumeDispatchingEventForState(boolean z) {
        this.mConsumeDispatchingEventForState = z;
    }

    @Override // android.view.View, android.view.ViewGroup
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.mConsumeDispatchingEventForState) {
            if (isEnabled() && motionEvent.getActionMasked() == 9) {
                this.mMaskDrawable.setHoverStateLocked(true, true, true);
            }
            if (motionEvent.getActionMasked() == 10) {
                this.mMaskDrawable.setHoverStateLocked(false, false, true);
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewGroup
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.mConsumeDispatchingEventForState) {
            handlePressAnimationInternal(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public Path getLayoutPath() {
        return null;
    }

    @Override // com.coui.appcompat.list.ICardListSelectedItem
    public boolean isCardType() {
        return false;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mLayoutRect.set(0.0f, 0.0f, (float) i, (float) i2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.mConsumeDispatchingEventForState) {
            handlePressAnimationInternal(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void refresh() {
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable != null) {
            cOUIStateEffectDrawable.refresh(getContext());
        }
        COUIMaskEffectDrawable cOUIMaskEffectDrawable = this.mMaskDrawable;
        if (cOUIMaskEffectDrawable != null) {
            cOUIMaskEffectDrawable.refresh(getContext());
        }
    }

    public void resetBackgroundAnimation() {
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable != null) {
            cOUIStateEffectDrawable.reset();
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable == null) {
            super.setBackground(drawable);
        } else if (drawable == null) {
            cOUIStateEffectDrawable.setViewBackground(new ColorDrawable(0));
        } else {
            cOUIStateEffectDrawable.setViewBackground(drawable);
        }
    }

    public void setBackgroundAnimationEnabled(boolean z) {
        this.mBackgroundAnimationEnabled = z;
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable != null) {
            cOUIStateEffectDrawable.setAnimateEnabled(z);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (!z && isEnabled()) {
            startDisAppearAnimationOrNot();
        }
        super.setEnabled(z);
    }

    public void setPressScaleEffectEnable(boolean z) {
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable != null) {
            if (z) {
                cOUIStateEffectDrawable.enableScaleEffect(this);
            } else {
                cOUIStateEffectDrawable.disableScaleEffect();
            }
        }
    }

    public void startAppearAnimation(boolean z) {
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable != null) {
            if (!z) {
                cOUIStateEffectDrawable.setAnimateEnabled(false);
            }
            this.mStateEffectBackground.setTouched(true);
            if (!z) {
                this.mStateEffectBackground.setAnimateEnabled(true);
            }
        }
    }

    public void startDisAppearAnimationOrNot(boolean z) {
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable != null) {
            if (!z) {
                cOUIStateEffectDrawable.setAnimateEnabled(false);
            }
            this.mStateEffectBackground.setTouched(false);
            if (!z) {
                this.mStateEffectBackground.setAnimateEnabled(true);
            }
        }
    }

    public ListSelectedItemLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ListSelectedItemLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ListSelectedItemLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mLayoutRect = new RectF();
        this.mBackgroundAnimationEnabled = true;
        this.mConsumeDispatchingEventForState = false;
        this.mNeedAutoStartDisAppear = false;
        this.mState = 2;
        this.mDisappearInterpolator = new PathInterpolator(0.17f, 0.17f, 0.67f, 1.0f);
        this.mAppearInterpolator = new COUILinearInterpolator();
        initStateEffectBackground();
        setDefaultFocusHighlightEnabled(false);
    }

    public void startAppearAnimation() {
        startAppearAnimation(true);
    }

    public void startDisAppearAnimationOrNot() {
        startDisAppearAnimationOrNot(true);
    }

    @Deprecated
    public void initAnimation(Context context) {
    }

    @Override // com.coui.appcompat.list.ICardListSelectedItem
    public void refreshCardBg(int i) {
    }

    @Deprecated
    public void setBackgroundAnimationDrawable(Drawable drawable) {
    }

    @Override // com.coui.appcompat.list.ICardListSelectedItem
    public void setConfigurationChangeListener(ConfigurationChangedListener configurationChangedListener) {
    }

    @Override // com.coui.appcompat.list.ICardListSelectedItem
    public void setPositionInGroup(int i) {
    }
}
