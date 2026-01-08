package com.coui.appcompat.rotateview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.coui.appcompat.log.COUILog;
import com.support.rotateview.R$attr;
import com.support.rotateview.R$string;
import com.support.rotateview.R$styleable;

/* loaded from: classes5.dex */
public class COUIRotateView extends AppCompatImageView {
    private static final int ROTATE_ALONG_X = 0;
    private static final int ROTATE_ALONG_Z = 1;
    private static final int ROTATION_ANGLE = 180;
    private static final String TAG = "COUIRotateView";
    private String mCloseContentDescription;
    private long mDuration;
    private String mExpandContentDescription;
    private Interpolator mInterpolator;
    private boolean mIsExpanded;
    private boolean mIsRotating;
    private OnRotateStateChangeListener mOnRotateStateChangeListener;
    private int mRotateType;
    private static final int[] STATE_CONTENT_EXPANDED = {R$attr.supportExpanded};
    private static final int[] STATE_CONTENT_COLLAPSED = {R$attr.supportCollapsed};
    private static final int[] STATE_CONTENT_EXPANDED_ANIM = {R$attr.supportExpandedAnimate};
    private static final int[] STATE_CONTENT_COLLAPSED_ANIM = {R$attr.supportCollapsedAnimate};

    /* loaded from: classes5.dex */
    public interface OnRotateStateChangeListener {
        void onRotateStateChange(boolean z);
    }

    public COUIRotateView(Context context) {
        this(context, null);
    }

    private void setState(boolean z) {
        if (this.mIsExpanded) {
            if (z) {
                setImageState(STATE_CONTENT_EXPANDED_ANIM, true);
            } else {
                setImageState(STATE_CONTENT_EXPANDED, true);
            }
        } else if (z) {
            setImageState(STATE_CONTENT_COLLAPSED_ANIM, true);
        } else {
            setImageState(STATE_CONTENT_COLLAPSED, true);
        }
    }

    private void updateContentDescription() {
        String str;
        CharSequence contentDescription = super.getContentDescription();
        if (TextUtils.isEmpty(contentDescription) || TextUtils.equals(contentDescription, this.mExpandContentDescription) || TextUtils.equals(contentDescription, this.mCloseContentDescription)) {
            if (this.mIsExpanded) {
                str = this.mExpandContentDescription;
            } else {
                str = this.mCloseContentDescription;
            }
            setContentDescription(str);
            return;
        }
        COUILog.e(TAG, "The user has set the content description, so the default description does not take effect.");
    }

    public boolean isExpanded() {
        return this.mIsExpanded;
    }

    public void setExpanded(boolean z) {
        setExpanded(z, true);
    }

    public void setOnRotateStateChangeListener(OnRotateStateChangeListener onRotateStateChangeListener) {
        this.mOnRotateStateChangeListener = onRotateStateChangeListener;
    }

    @Deprecated
    public void startCollapseAnimation() {
        int i = this.mRotateType;
        if (i == 1) {
            animate().rotation(0.0f);
            this.mIsExpanded = false;
            updateContentDescription();
        } else if (i == 0) {
            setExpanded(false);
        }
    }

    @Deprecated
    public void startExpandAnimation() {
        int i = this.mRotateType;
        if (i == 1) {
            animate().rotation(180.0f);
            this.mIsExpanded = true;
            updateContentDescription();
        } else if (i == 0) {
            setExpanded(true);
        }
    }

    @Deprecated
    public void startRotateAnimation() {
        int i = this.mRotateType;
        if (i == 1) {
            if (!this.mIsExpanded) {
                startExpandAnimation();
            } else {
                startCollapseAnimation();
            }
        } else if (i == 0) {
            setExpanded(!this.mIsExpanded);
        }
    }

    public COUIRotateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setExpanded(boolean z, boolean z2) {
        if (this.mIsExpanded != z) {
            int i = this.mRotateType;
            if (i == 1) {
                if (!this.mIsRotating) {
                    this.mIsExpanded = z;
                    float f = 180.0f;
                    if (z2) {
                        ViewPropertyAnimator animate = animate();
                        if (!z) {
                            f = 0.0f;
                        }
                        animate.rotation(f);
                    } else {
                        if (!z) {
                            f = 0.0f;
                        }
                        setRotation(f);
                    }
                } else {
                    return;
                }
            } else if (i == 0) {
                this.mIsExpanded = z;
                setState(z2);
            }
            OnRotateStateChangeListener onRotateStateChangeListener = this.mOnRotateStateChangeListener;
            if (onRotateStateChangeListener != null) {
                onRotateStateChangeListener.onRotateStateChange(this.mIsExpanded);
            }
            updateContentDescription();
        }
    }

    public COUIRotateView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.mInterpolator = PathInterpolatorCompat.create(0.133f, 0.0f, 0.3f, 1.0f);
        this.mDuration = 400;
        this.mIsExpanded = false;
        this.mIsRotating = false;
        this.mOnRotateStateChangeListener = null;
        if (getContext() != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIRotateView);
            this.mRotateType = obtainStyledAttributes.getInteger(R$styleable.COUIRotateView_supportRotateType, 0);
            this.mIsExpanded = obtainStyledAttributes.getBoolean(R$styleable.COUIRotateView_supportExpanded, false);
            obtainStyledAttributes.recycle();
        }
        int i2 = this.mRotateType;
        if (i2 == 1) {
            animate().setDuration(this.mDuration).setInterpolator(this.mInterpolator).setListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.rotateview.COUIRotateView.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    COUIRotateView.this.mIsRotating = false;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    COUIRotateView.this.mIsRotating = false;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    COUIRotateView.this.mIsRotating = true;
                }
            });
        } else if (i2 == 0) {
            setState(true);
        }
        this.mExpandContentDescription = getContext().getString(R$string.coui_toolar_expand_button_description);
        this.mCloseContentDescription = getContext().getString(R$string.coui_toolar_close_button_description);
        updateContentDescription();
    }
}
