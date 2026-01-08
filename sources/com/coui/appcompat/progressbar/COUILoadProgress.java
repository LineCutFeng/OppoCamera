package com.coui.appcompat.progressbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityManagerCompat;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.xj2;
import com.support.progressbar.R$attr;
import com.support.progressbar.R$style;
import com.support.progressbar.R$styleable;

/* loaded from: classes5.dex */
public class COUILoadProgress extends AppCompatButton {
    public static final int DEFAULT_UP_OR_DOWN = 0;
    public static final int INSTALL_HAVE_GIFT = 4;
    private static final float ONE = 1.0f;
    private static final float ONE_MILLION = 1.0E-7f;
    private static final float PROGRESS_ANIM_DURATION = 1.0f;
    private static final int TIMEOUT_SEND_ACCESSIBILITY_EVENT = 10;
    public static final int UPING_OR_DOWNING = 1;
    public static final int UP_OR_DOWN_FAIL = 3;
    public static final int UP_OR_DOWN_WAIT = 2;
    private final boolean DEBUG;
    private final String TAG;
    private AccessibilityEventSender mAccessibilityEventSender;
    private boolean mBroadcasting;
    protected Drawable mButtonDrawable;
    protected Drawable mButtonDrawableReverseColor;
    private int mButtonResource;
    private Context mContext;
    protected boolean mIsUpdateWithAnimation;
    private final AccessibilityManager mManager;
    public int mMax;
    private OnStateChangeListener mOnStateChangeListener;
    private OnStateChangeListener mOnStateChangeWidgetListener;
    public int mProgress;
    public int mState;
    protected float mVisualProgress;
    private OnProgressAnimationUpdateListener mVisualProgressAnimationListener;
    private final FloatPropertyCompat<Float> mVisualProgressProperty;
    private COUISpringAnimation mVisualProgressSpringAnimation;
    private static final int[] DEFAULT_SET = {R$attr.coui_state_default};
    private static final int[] WAIT_SET = {R$attr.coui_state_wait};
    private static final int[] FAIL_SET = {R$attr.coui_state_fail};
    private static final int[] ING_SET = {R$attr.coui_state_ing};

    /* loaded from: classes5.dex */
    public class AccessibilityEventSender implements Runnable {
        private AccessibilityEventSender() {
        }

        @Override // java.lang.Runnable
        public void run() {
            COUILoadProgress.this.sendAccessibilityEvent(4);
        }
    }

    /* loaded from: classes5.dex */
    public interface OnProgressAnimationUpdateListener {
        void onAnimationUpdate(float f, int i);
    }

    /* loaded from: classes5.dex */
    public interface OnStateChangeListener {
        void onStateChanged(COUILoadProgress cOUILoadProgress, int i);
    }

    /* loaded from: classes5.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.coui.appcompat.progressbar.COUILoadProgress.SavedState.1
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        int mProgress;
        int mState;

        @Override // java.lang.Object
        public String toString() {
            StringBuilder sb = new StringBuilder("CompoundButton.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" mState = ");
            sb.append(this.mState);
            sb.append(" mProgress = ");
            return cic.a(sb, this.mProgress, "}");
        }

        @Override // android.view.View.BaseSavedState, android.os.Parcelable, android.view.AbsSavedState
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Integer.valueOf(this.mState));
            parcel.writeValue(Integer.valueOf(this.mProgress));
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.mState = ((Integer) parcel.readValue(null)).intValue();
            this.mProgress = ((Integer) parcel.readValue(null)).intValue();
        }
    }

    public COUILoadProgress(Context context) {
        this(context, null);
    }

    private void init() {
        this.mProgress = 0;
        this.mMax = 100;
    }

    private void refreshProgressWithAnim(int i) {
        if (this.mVisualProgressSpringAnimation == null) {
            this.mVisualProgressSpringAnimation = new COUISpringAnimation(Float.valueOf(this.mVisualProgress), this.mVisualProgressProperty);
            this.mVisualProgressSpringAnimation.setSpring(xj2.a(0.0f, 1.0f));
            this.mVisualProgressSpringAnimation.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.progressbar.COUILoadProgress.2
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
                public void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                    COUILoadProgress.this.mIsUpdateWithAnimation = false;
                }
            });
        }
        if (this.mVisualProgressSpringAnimation.isRunning()) {
            this.mIsUpdateWithAnimation = true;
            this.mVisualProgressSpringAnimation.animateToFinalPosition(((float) this.mProgress) * 1.0f);
            return;
        }
        float f = ((float) i) * 1.0f;
        this.mVisualProgress = f;
        if (Math.abs(f - ((float) this.mProgress)) > ONE_MILLION) {
            this.mVisualProgressSpringAnimation.setStartValue(this.mVisualProgress);
            this.mVisualProgressSpringAnimation.animateToFinalPosition(((float) this.mProgress) * 1.0f);
            this.mVisualProgressSpringAnimation.setStartVelocity(0.0f);
            this.mVisualProgressSpringAnimation.start();
            this.mIsUpdateWithAnimation = true;
            return;
        }
        this.mIsUpdateWithAnimation = false;
        invalidate();
    }

    private void scheduleAccessibilityEventSender() {
        AccessibilityEventSender accessibilityEventSender = this.mAccessibilityEventSender;
        if (accessibilityEventSender == null) {
            this.mAccessibilityEventSender = new AccessibilityEventSender();
        } else {
            removeCallbacks(accessibilityEventSender);
        }
        postDelayed(this.mAccessibilityEventSender, 10);
    }

    private void skipAnimation() {
        COUISpringAnimation cOUISpringAnimation = this.mVisualProgressSpringAnimation;
        if (cOUISpringAnimation != null && cOUISpringAnimation.isRunning()) {
            this.mIsUpdateWithAnimation = false;
            if (this.mVisualProgressSpringAnimation.canSkipToEnd()) {
                this.mVisualProgressSpringAnimation.skipToEnd();
            } else {
                this.mVisualProgressSpringAnimation.cancel();
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.mButtonDrawable != null) {
            this.mButtonDrawable.setState(getDrawableState());
            invalidate();
        }
    }

    public int getMax(int i) {
        return this.mMax;
    }

    public int getProgress() {
        return this.mProgress;
    }

    public int getState() {
        return this.mState;
    }

    @Override // android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.mButtonDrawable;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (getState() == 0) {
            View.mergeDrawableStates(onCreateDrawableState, DEFAULT_SET);
        }
        if (getState() == 1) {
            View.mergeDrawableStates(onCreateDrawableState, ING_SET);
        }
        if (getState() == 2) {
            View.mergeDrawableStates(onCreateDrawableState, WAIT_SET);
        }
        if (getState() == 3) {
            View.mergeDrawableStates(onCreateDrawableState, FAIL_SET);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        AccessibilityEventSender accessibilityEventSender = this.mAccessibilityEventSender;
        if (accessibilityEventSender != null) {
            removeCallbacks(accessibilityEventSender);
        }
        skipAnimation();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public void onProgressRefresh(int i) {
        AccessibilityManager accessibilityManager = this.mManager;
        if (accessibilityManager != null && accessibilityManager.isEnabled() && AccessibilityManagerCompat.isTouchExplorationEnabled(this.mManager)) {
            scheduleAccessibilityEventSender();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setState(savedState.mState);
        setProgress(savedState.mProgress);
        requestLayout();
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        setFreezesText(true);
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.mState = getState();
        savedState.mProgress = this.mProgress;
        return savedState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 8 || i == 4) {
            skipAnimation();
            invalidate();
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        toggle();
        return super.performClick();
    }

    public void setButtonDrawable(int i) {
        if (i == 0 || i != this.mButtonResource) {
            this.mButtonResource = i;
            setButtonDrawable(i != 0 ? getResources().getDrawable(this.mButtonResource) : null);
        }
    }

    public void setMax(int i) {
        if (i < 0) {
            i = 0;
        }
        if (i != this.mMax) {
            this.mMax = i;
            if (this.mProgress > i) {
                this.mProgress = i;
            }
            invalidate();
        }
    }

    public void setOnStateChangeListener(OnStateChangeListener onStateChangeListener) {
        this.mOnStateChangeListener = onStateChangeListener;
    }

    public void setOnStateChangeWidgetListener(OnStateChangeListener onStateChangeListener) {
        this.mOnStateChangeWidgetListener = onStateChangeListener;
    }

    public void setProgress(int i) {
        setProgress(i, true);
    }

    public void setState(int i) {
        if (this.mState != i) {
            this.mState = i;
            refreshDrawableState();
            if (!this.mBroadcasting) {
                this.mBroadcasting = true;
                OnStateChangeListener onStateChangeListener = this.mOnStateChangeListener;
                if (onStateChangeListener != null) {
                    onStateChangeListener.onStateChanged(this, this.mState);
                }
                OnStateChangeListener onStateChangeListener2 = this.mOnStateChangeWidgetListener;
                if (onStateChangeListener2 != null) {
                    onStateChangeListener2.onStateChanged(this, this.mState);
                }
                this.mBroadcasting = false;
            }
        }
    }

    public void setVisualProgressAnimationListener(OnProgressAnimationUpdateListener onProgressAnimationUpdateListener) {
        this.mVisualProgressAnimationListener = onProgressAnimationUpdateListener;
    }

    public void toggle() {
        int i = this.mState;
        if (i == 0) {
            setState(1);
        } else if (i == 1) {
            setState(2);
        } else if (i == 2) {
            setState(1);
        } else if (i == 3) {
            setState(1);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable) || drawable == this.mButtonDrawable) {
            return true;
        }
        return false;
    }

    public COUILoadProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiLoadProgressStyle);
    }

    public int getMax() {
        return this.mMax;
    }

    public void setProgress(int i, boolean z) {
        if (i < 0) {
            i = 0;
        }
        int i2 = this.mMax;
        if (i > i2) {
            i = i2;
        }
        if (!z) {
            if (i != this.mProgress) {
                this.mProgress = i;
            }
            if (this.mIsUpdateWithAnimation) {
                this.mIsUpdateWithAnimation = false;
            }
            invalidate();
            onProgressRefresh(i);
            return;
        }
        int i3 = this.mProgress;
        if (i != i3) {
            this.mProgress = i;
        }
        refreshProgressWithAnim(i3);
    }

    public COUILoadProgress(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.Widget_COUI_COUILoadProgress);
    }

    public COUILoadProgress(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.TAG = "COUILoadProgress";
        this.DEBUG = false;
        this.mVisualProgressProperty = new FloatPropertyCompat<Float>("VisualProgressProperty") { // from class: com.coui.appcompat.progressbar.COUILoadProgress.1
            public float getValue(Float f) {
                return 0.0f;
            }

            public void setValue(Float f, float f2) {
                COUILoadProgress cOUILoadProgress = COUILoadProgress.this;
                cOUILoadProgress.mVisualProgress = f2;
                if (cOUILoadProgress.mVisualProgressAnimationListener != null) {
                    OnProgressAnimationUpdateListener onProgressAnimationUpdateListener = COUILoadProgress.this.mVisualProgressAnimationListener;
                    COUILoadProgress cOUILoadProgress2 = COUILoadProgress.this;
                    onProgressAnimationUpdateListener.onAnimationUpdate(cOUILoadProgress2.mVisualProgress, cOUILoadProgress2.mState);
                }
                COUILoadProgress.this.invalidate();
            }
        };
        this.mIsUpdateWithAnimation = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILoadProgress, i, i2);
        int integer = obtainStyledAttributes.getInteger(R$styleable.COUILoadProgress_couiState, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(R$styleable.COUILoadProgress_couiDefaultDrawable);
        if (drawable != null) {
            setButtonDrawable(drawable);
        }
        setProgress(obtainStyledAttributes.getInt(R$styleable.COUILoadProgress_couiProgress, this.mProgress));
        setState(integer);
        obtainStyledAttributes.recycle();
        init();
        if (ViewCompat.getImportantForAccessibility(this) == 0) {
            ViewCompat.setImportantForAccessibility(this, 1);
        }
        this.mManager = (AccessibilityManager) context.getSystemService("accessibility");
    }

    public void setButtonDrawable(Drawable drawable) {
        if (drawable != null) {
            Drawable drawable2 = this.mButtonDrawable;
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.mButtonDrawable);
            }
            drawable.setCallback(this);
            drawable.setState(getDrawableState());
            drawable.setVisible(getVisibility() == 0, false);
            this.mButtonDrawable = drawable;
            this.mButtonDrawableReverseColor = drawable.getConstantState().newDrawable();
            this.mButtonDrawable.setState(null);
            setMinHeight(this.mButtonDrawable.getIntrinsicHeight());
            refreshDrawableState();
            return;
        }
        this.mButtonDrawable = null;
        this.mButtonDrawableReverseColor = null;
        this.mButtonResource = 0;
    }
}
