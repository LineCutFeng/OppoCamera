package com.coui.appcompat.checkbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewDebug;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.ViewUtils;
import androidx.core.content.res.ResourcesCompat;
import com.coui.appcompat.accessibilityutil.COUIAccessibilityUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.state.COUIMaskRippleDrawable;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.coui.appcompat.uiutil.COUIWorkHandler;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.ddo;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$drawable;
import com.support.appcompat.R$string;
import com.support.appcompat.R$styleable;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes5.dex */
public class COUICheckBox extends AppCompatButton implements Checkable {
    private static final int[] ALLSELECT_SET;
    private static final Rect BUTTON_DRAWABLE_BOUNDS;
    private static final boolean COUI_DEBUG;
    private static final boolean DEBUG = false;
    private static final long DEFAULT_LOAD_DRAWABLE_DELAY = 100;
    private static final int MAX_INDEX = 2;
    private static final int[] PARTSELECT_SET;
    public static final int SELECT_ALL = 2;
    public static final int SELECT_NONE = 0;
    public static final int SELECT_PART = 1;
    public static final int SELECT_UNSPECIFIC = -1;
    private static final String TAG = "COUICheckBox";
    private AccessibilityManager mAccessibilityManager;
    private final AtomicBoolean mAsyncLock;
    private boolean mBroadcasting;
    private Drawable mButtonDrawable;
    private int mButtonResource;
    private int mDrawableTextMargin;
    private COUIMaskRippleDrawable mMaskRippleDrawable;
    private OnStateChangeListener mOnStateChangeListener;
    private int mPendingState;
    private int mState;
    private COUIStateEffectDrawable mStateEffectBackground;
    private int mStyle;

    /* loaded from: classes5.dex */
    public static class LoadDrawableRunnable implements Runnable {
        private final AttributeSet mAttrs;
        private final int mDefStyle;
        private final WeakReference<COUICheckBox> mWeakCheckbox;

        public LoadDrawableRunnable(COUICheckBox cOUICheckBox, AttributeSet attributeSet, int i) {
            this.mWeakCheckbox = new WeakReference<>(cOUICheckBox);
            this.mAttrs = attributeSet;
            this.mDefStyle = i;
        }

        private void configAnimatedVectorDrawableAndSetState(COUICheckBox cOUICheckBox, Drawable drawable) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                cOUICheckBox.configAnimatedVectorDrawableAndSetState(drawable);
            } else {
                cOUICheckBox.postOnAnimation(new a(cOUICheckBox, drawable));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            COUICheckBox cOUICheckBox = this.mWeakCheckbox.get();
            if (cOUICheckBox != null && cOUICheckBox.requestLock()) {
                long currentTimeMillis = System.currentTimeMillis();
                if (COUICheckBox.COUI_DEBUG) {
                    Log.d(COUICheckBox.TAG, "runnable run, current thread = " + Thread.currentThread() + " start time = " + currentTimeMillis);
                }
                TypedArray obtainStyledAttributes = cOUICheckBox.getContext().obtainStyledAttributes(this.mAttrs, R$styleable.COUICheckBox, this.mDefStyle, 0);
                Drawable drawable = obtainStyledAttributes.getDrawable(R$styleable.COUICheckBox_couiButton);
                if (drawable != null) {
                    configAnimatedVectorDrawableAndSetState(cOUICheckBox, drawable);
                }
                if (COUICheckBox.COUI_DEBUG) {
                    Log.d(COUICheckBox.TAG, "end time = " + (System.currentTimeMillis() - currentTimeMillis));
                }
                obtainStyledAttributes.recycle();
            }
        }
    }

    /* loaded from: classes5.dex */
    public interface OnStateChangeListener {
        void onStateChanged(COUICheckBox cOUICheckBox, int i);
    }

    /* loaded from: classes5.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.coui.appcompat.checkbox.COUICheckBox.SavedState.1
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        int mState;

        @Override // java.lang.Object
        public String toString() {
            StringBuilder sb = new StringBuilder("CompoundButton.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" state=");
            return cic.a(sb, this.mState, "}");
        }

        @Override // android.view.View.BaseSavedState, android.os.Parcelable, android.view.AbsSavedState
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Integer.valueOf(this.mState));
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.mState = 0;
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.mState = 0;
            this.mState = ((Integer) parcel.readValue(null)).intValue();
        }
    }

    static {
        boolean z;
        if (COUILog.LOG_DEBUG || COUILog.isLoggable(TAG, 3)) {
            z = true;
        } else {
            z = false;
        }
        COUI_DEBUG = z;
        ALLSELECT_SET = new int[]{R$attr.coui_state_allSelect};
        PARTSELECT_SET = new int[]{R$attr.coui_state_partSelect};
        BUTTON_DRAWABLE_BOUNDS = new Rect();
    }

    public COUICheckBox(Context context) {
        this(context, null);
    }

    private void asyncLoadAnimatedVectorDrawable(Runnable runnable) {
        COUIWorkHandler.getInstance().start(runnable);
        postDelayed(runnable, 100);
        configDefaultDrawable(this.mPendingState);
    }

    private void checkDrawableEnableState() {
        if (isFocusable() || isClickable()) {
            this.mMaskRippleDrawable.setDrawableEnabled(true);
        } else {
            this.mMaskRippleDrawable.setDrawableEnabled(false);
        }
    }

    /* access modifiers changed from: private */
    public void configAnimatedVectorDrawableAndSetState(@NonNull Drawable drawable) {
        setButtonDrawable(drawable);
        jumpToCurrentState(drawable, this.mPendingState);
        int i = this.mPendingState;
        this.mPendingState = -1;
        setState(i);
    }

    private void configDefaultDrawable(int i) {
        int i2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    i2 = -1;
                } else if (isEnabled()) {
                    i2 = R$drawable.coui_btn_check_on_normal;
                } else {
                    i2 = R$drawable.coui_btn_check_on_disabled;
                }
            } else if (isEnabled()) {
                i2 = R$drawable.coui_btn_part_check_on_normal;
            } else {
                i2 = R$drawable.coui_btn_part_check_on_disabled;
            }
        } else if (isEnabled()) {
            i2 = R$drawable.coui_btn_check_off_normal;
        } else {
            i2 = R$drawable.coui_btn_check_off_disabled;
        }
        if (i2 != -1) {
            setButtonDrawable(i2);
        }
    }

    private void configStateDrawable() {
        this.mStateEffectBackground.setBounds(BUTTON_DRAWABLE_BOUNDS);
    }

    private void configStateEffectBackground() {
        Drawable drawable;
        COUIMaskRippleDrawable cOUIMaskRippleDrawable = new COUIMaskRippleDrawable(getContext());
        this.mMaskRippleDrawable = cOUIMaskRippleDrawable;
        cOUIMaskRippleDrawable.setCircleRippleMask(COUIMaskRippleDrawable.getMaskRippleRadiusByType(getContext(), 1));
        Drawable[] drawableArr = new Drawable[2];
        if (getBackground() == null) {
            drawable = new ColorDrawable(0);
        } else {
            drawable = getBackground();
        }
        drawableArr[0] = drawable;
        drawableArr[1] = this.mMaskRippleDrawable;
        COUIStateEffectDrawable cOUIStateEffectDrawable = new COUIStateEffectDrawable(drawableArr);
        this.mStateEffectBackground = cOUIStateEffectDrawable;
        super.setBackground(cOUIStateEffectDrawable);
        COUIDarkModeUtil.setForceDarkAllow(this, false);
    }

    private CharSequence getButtonStateDescription() {
        int i = this.mState;
        if (i == 2) {
            return getContext().getResources().getString(R$string.coui_accessibility_checked);
        }
        if (i == 0) {
            return getContext().getResources().getString(R$string.coui_accessibility_unchecked);
        }
        return getContext().getResources().getString(R$string.coui_accessibility_partchecked);
    }

    private void jumpToCurrentState(Drawable drawable, int i) {
        if (i == 1) {
            drawable.setState(PARTSELECT_SET);
        } else if (i == 2) {
            drawable.setState(ALLSELECT_SET);
        }
        drawable.jumpToCurrentState();
    }

    /* access modifiers changed from: private */
    public boolean requestLock() {
        return this.mAsyncLock.compareAndSet(false, true);
    }

    private void updateButtonDrawableBounds() {
        int i;
        int i2;
        int i3;
        Drawable drawable = this.mButtonDrawable;
        if (drawable != null) {
            int gravity = getGravity() & 112;
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (gravity == 16) {
                i = (getHeight() - intrinsicHeight) / 2;
            } else if (gravity != 80) {
                i = 0;
            } else {
                i = getHeight() - intrinsicHeight;
            }
            int i4 = intrinsicHeight + i;
            if (ViewUtils.isLayoutRtl(this)) {
                i2 = (getWidth() - intrinsicWidth) - getPaddingRight();
            } else {
                i2 = getPaddingLeft();
            }
            if (ViewUtils.isLayoutRtl(this)) {
                i3 = getWidth() - getPaddingRight();
            } else {
                i3 = intrinsicWidth + getPaddingLeft();
            }
            BUTTON_DRAWABLE_BOUNDS.set(i2, i, i3, i4);
        }
    }

    private void updateStateDescription() {
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        if (this.mAccessibilityManager == null) {
            this.mAccessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        }
        if (this.mAccessibilityManager.isEnabled()) {
            AccessibilityEvent obtain = AccessibilityEvent.obtain();
            obtain.setEventType(2048);
            obtain.setContentChangeTypes(64);
            sendAccessibilityEventUnchecked(obtain);
        }
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (isEnabled() && motionEvent.getActionMasked() == 9) {
            setHovered(true);
        }
        if (motionEvent.getActionMasked() == 10 && isHovered()) {
            setHovered(false);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        updateButtonDrawableBounds();
        checkDrawableEnableState();
        configStateDrawable();
        super.draw(canvas);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.mButtonDrawable != null) {
            this.mButtonDrawable.setState(getDrawableState());
            invalidate();
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return COUIAccessibilityUtil.COMPOUND_BUTTON_CLASS_NAME;
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingLeft() {
        Drawable drawable;
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        if (ViewUtils.isLayoutRtl(this) || (drawable = this.mButtonDrawable) == null) {
            return compoundPaddingLeft;
        }
        int intrinsicWidth = compoundPaddingLeft + drawable.getIntrinsicWidth();
        if (!TextUtils.isEmpty(getText())) {
            return intrinsicWidth + this.mDrawableTextMargin;
        }
        return intrinsicWidth;
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        Drawable drawable;
        int compoundPaddingRight = super.getCompoundPaddingRight();
        if (!ViewUtils.isLayoutRtl(this) || (drawable = this.mButtonDrawable) == null) {
            return compoundPaddingRight;
        }
        int intrinsicWidth = compoundPaddingRight + drawable.getIntrinsicWidth();
        if (!TextUtils.isEmpty(getText())) {
            return intrinsicWidth + this.mDrawableTextMargin;
        }
        return intrinsicWidth;
    }

    @ViewDebug.ExportedProperty
    public int getState() {
        return this.mState;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        if (getState() == 2) {
            return true;
        }
        return false;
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
        if (getState() == 1) {
            View.mergeDrawableStates(onCreateDrawableState, PARTSELECT_SET);
        }
        if (getState() == 2) {
            View.mergeDrawableStates(onCreateDrawableState, ALLSELECT_SET);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Drawable drawable = this.mButtonDrawable;
        if (drawable != null) {
            Rect rect = BUTTON_DRAWABLE_BOUNDS;
            drawable.setBounds(rect);
            drawable.draw(canvas);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (this.mState == 2) {
            accessibilityEvent.setChecked(true);
        } else {
            accessibilityEvent.setChecked(false);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCheckable(true);
        if (this.mState == 2) {
            accessibilityNodeInfo.setChecked(true);
        } else {
            accessibilityNodeInfo.setChecked(false);
        }
        accessibilityNodeInfo.setClassName(COUIAccessibilityUtil.COMPOUND_BUTTON_CLASS_NAME);
        accessibilityNodeInfo.setStateDescription(getButtonStateDescription());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setState(savedState.mState);
        requestLayout();
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.mState = getState();
        return savedState;
    }

    @Override // android.view.View
    public boolean performClick() {
        toggle();
        return super.performClick();
    }

    public void refresh() {
        String resourceTypeName = getResources().getResourceTypeName(this.mStyle);
        TypedArray typedArray = null;
        if ("attr".equals(resourceTypeName)) {
            typedArray = getContext().obtainStyledAttributes(null, R$styleable.COUICheckBox, this.mStyle, 0);
        } else if (TtmlNode.TAG_STYLE.equals(resourceTypeName)) {
            typedArray = getContext().obtainStyledAttributes(null, R$styleable.COUICheckBox, 0, this.mStyle);
        }
        if (typedArray != null) {
            Drawable drawable = typedArray.getDrawable(R$styleable.COUICheckBox_couiButton);
            if (drawable != null) {
                setButtonDrawable(drawable);
            }
            typedArray.recycle();
        }
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable != null) {
            cOUIStateEffectDrawable.refresh(getContext());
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

    public void setButtonDrawable(int i) {
        if (i == 0 || i != this.mButtonResource) {
            this.mButtonResource = i;
            setButtonDrawable(i != 0 ? ResourcesCompat.getDrawable(getResources(), this.mButtonResource, getContext().getTheme()) : null);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (z) {
            setState(2);
        } else {
            setState(0);
        }
    }

    public void setOnStateChangeListener(OnStateChangeListener onStateChangeListener) {
        this.mOnStateChangeListener = onStateChangeListener;
    }

    public void setState(int i) {
        if (this.mPendingState != -1) {
            this.mPendingState = i;
            configDefaultDrawable(i);
        } else if (this.mState != i) {
            this.mState = i;
            refreshDrawableState();
            if (!this.mBroadcasting) {
                this.mBroadcasting = true;
                OnStateChangeListener onStateChangeListener = this.mOnStateChangeListener;
                if (onStateChangeListener != null) {
                    onStateChangeListener.onStateChanged(this, this.mState);
                }
                this.mBroadcasting = false;
                updateStateDescription();
            }
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        int i = 2;
        if (this.mState >= 2) {
            i = 0;
        }
        setState(i);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable) || drawable == this.mButtonDrawable) {
            return true;
        }
        return false;
    }

    public COUICheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiCheckBoxStyle);
    }

    public COUICheckBox(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        boolean z = false;
        this.mAsyncLock = new AtomicBoolean(false);
        if (attributeSet == null || attributeSet.getStyleAttribute() == 0) {
            this.mStyle = i;
        } else {
            this.mStyle = attributeSet.getStyleAttribute();
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICheckBox, i, 0);
        boolean z2 = obtainStyledAttributes.getBoolean(R$styleable.COUICheckBox_couiAsyncLoad, false);
        int i2 = R$styleable.COUICheckBox_couiButton;
        int resourceId = obtainStyledAttributes.getResourceId(i2, -1);
        int integer = obtainStyledAttributes.getInteger(R$styleable.COUICheckBox_couiCheckBoxState, 0);
        this.mPendingState = integer;
        if (COUI_DEBUG) {
            StringBuilder a2 = ddo.a("asyncLoad = ", z2, " drawable check = ");
            a2.append(resourceId == R$drawable.coui_checkbox_state);
            a2.append(" thread check = ");
            al2.a(a2, Looper.getMainLooper() == Looper.myLooper(), TAG);
        }
        if (z2 && resourceId == R$drawable.coui_checkbox_state && Looper.getMainLooper() == Looper.myLooper()) {
            z = true;
        }
        if (!z) {
            Drawable drawable = obtainStyledAttributes.getDrawable(i2);
            if (drawable != null) {
                setButtonDrawable(drawable);
                this.mPendingState = -1;
                setState(integer);
            }
        } else {
            asyncLoadAnimatedVectorDrawable(new LoadDrawableRunnable(this, attributeSet, i));
        }
        obtainStyledAttributes.recycle();
        if (attributeSet != null) {
            int styleAttribute = attributeSet.getStyleAttribute();
            this.mStyle = styleAttribute;
            if (styleAttribute == 0) {
                this.mStyle = i;
            }
        } else {
            this.mStyle = i;
        }
        configStateEffectBackground();
        this.mDrawableTextMargin = getContext().getResources().getDimensionPixelSize(R$dimen.coui_checkbox_margin_between_text_drawable);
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
            drawable.setState(null);
            setMinHeight(this.mButtonDrawable.getIntrinsicHeight());
        }
        refreshDrawableState();
    }
}
