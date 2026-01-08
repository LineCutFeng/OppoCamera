package com.coui.appcompat.chip;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.chip.COUICheckable;
import com.coui.appcompat.chip.COUIChip;
import com.coui.appcompat.chip.COUIChipDrawable;
import com.coui.appcompat.chip.COUIChipGroup;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.coui.appcompat.state.DrawableStateProxy;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.google.android.material.R;
import com.google.android.material.resources.TextAppearance;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.MeicamBackgroundStoryboard;
import com.support.appcompat.R$string;
import com.support.chip.R$attr;
import com.support.chip.R$style;
import java.util.List;

/* loaded from: classes5.dex */
public class COUIChip extends AppCompatCheckBox implements COUIChipDrawable.COUIChipDrawableDelegate, COUICheckable<COUIChip>, COUIChipGroup.IChipGroupAnimator {
    private static final String BUTTON_ACCESSIBILITY_CLASS_NAME = "android.widget.Button";
    private static final int[] CHECKABLE_STATE_SET;
    private static final int CHIP_BODY_VIRTUAL_ID = 0;
    private static final int CLOSE_ICON_VIRTUAL_ID = 1;
    private static final String COMPOUND_BUTTON_ACCESSIBILITY_CLASS_NAME = "android.widget.CompoundButton";
    private static final boolean DEBUG;
    private static final int DEF_STYLE_RES;
    private static final Rect EMPTY_BOUNDS;
    private static final String GENERIC_VIEW_ACCESSIBILITY_CLASS_NAME = "android.view.View";
    private static final String NAMESPACE_ANDROID = "http://schemas.android.com/apk/res/android";
    private static final String RADIO_BUTTON_ACCESSIBILITY_CLASS_NAME = "android.widget.RadioButton";
    private static final int[] SELECTED_STATE;
    private static final String TAG = "COUIChip";
    @Nullable
    private CharSequence mAccessibilityClassName;
    @Nullable
    private COUIChipDrawable mChipDrawable;
    private COUIChipGroup.IChipGroupAnimator mChipGroupAnimator;
    private final ChipTouchHelper mChipTouchHelper;
    private boolean mCloseIconFocused;
    private boolean mCloseIconHovered;
    private boolean mCloseIconPressed;
    private final RectF mCloseIconTouchBounds;
    private final Rect mCloseIconTouchBoundsInt;
    private boolean mDeferredCheckedValue;
    private boolean mIsAttachedToChipGroup;
    private int mLastLayoutDirection;
    @Nullable
    private CompoundButton.OnCheckedChangeListener mOnCheckedChangeListener;
    @Nullable
    private COUICheckable.OnCheckedChangeListener<COUIChip> mOnCheckedChangeListenerInternal;
    @Nullable
    private View.OnClickListener mOnCloseIconClickListener;
    private final COUIPressFeedbackHelper mPressFeedbackHelper;
    private float mTextTranslationX;
    private float mTextTranslationY;
    private boolean mTouchHelperEnabled;

    /* loaded from: classes5.dex */
    public class ChipGroupAnimatorImpl implements COUIChipGroup.IChipGroupAnimator {
        private COUISpringAnimation mAlphaAnimation;
        private COUIChipGroup mController;
        private COUISpringAnimation mHorizontalAnimation;
        private final COUIChip mHost;
        private COUISpringAnimation mScaleAnimation;
        private COUISpringAnimation mVerticalAnimation;
        private final RectF mDrawingBounds = new RectF();
        private final RectF mRealBounds = new RectF();
        private float mScale = 0.8f;

        public ChipGroupAnimatorImpl(COUIChip cOUIChip) {
            this.mHost = cOUIChip;
            initAnimation();
        }

        private void initAnimation() {
            AnonymousClass1 r0 = new FloatPropertyCompat<ChipGroupAnimatorImpl>("ChipGroupAnimatorImpl") { // from class: com.coui.appcompat.chip.COUIChip.ChipGroupAnimatorImpl.1
                public float getValue(ChipGroupAnimatorImpl chipGroupAnimatorImpl) {
                    return chipGroupAnimatorImpl.getX();
                }

                public void setValue(ChipGroupAnimatorImpl chipGroupAnimatorImpl, float f) {
                    chipGroupAnimatorImpl.setX(f);
                }
            };
            COUISpringForce cOUISpringForce = new COUISpringForce();
            cOUISpringForce.setResponse(0.3f);
            cOUISpringForce.setBounce(0.0f);
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(this, r0);
            this.mHorizontalAnimation = cOUISpringAnimation;
            cOUISpringAnimation.setSpring(cOUISpringForce);
            AnonymousClass2 r02 = new FloatPropertyCompat<ChipGroupAnimatorImpl>("ChipGroupAnimatorImpl") { // from class: com.coui.appcompat.chip.COUIChip.ChipGroupAnimatorImpl.2
                public float getValue(ChipGroupAnimatorImpl chipGroupAnimatorImpl) {
                    return chipGroupAnimatorImpl.getY();
                }

                public void setValue(ChipGroupAnimatorImpl chipGroupAnimatorImpl, float f) {
                    chipGroupAnimatorImpl.setY(f);
                }
            };
            COUISpringForce cOUISpringForce2 = new COUISpringForce();
            cOUISpringForce2.setResponse(0.3f);
            cOUISpringForce2.setBounce(0.0f);
            COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(this, r02);
            this.mVerticalAnimation = cOUISpringAnimation2;
            cOUISpringAnimation2.setSpring(cOUISpringForce2);
            AnonymousClass3 r03 = new FloatPropertyCompat<ChipGroupAnimatorImpl>("ChipGroupAnimatorImpl") { // from class: com.coui.appcompat.chip.COUIChip.ChipGroupAnimatorImpl.3
                public float getValue(ChipGroupAnimatorImpl chipGroupAnimatorImpl) {
                    return chipGroupAnimatorImpl.getAlpha();
                }

                public void setValue(ChipGroupAnimatorImpl chipGroupAnimatorImpl, float f) {
                    chipGroupAnimatorImpl.setAlpha(f);
                }
            };
            COUISpringForce cOUISpringForce3 = new COUISpringForce();
            cOUISpringForce3.setResponse(0.2f);
            cOUISpringForce3.setBounce(0.0f);
            COUISpringAnimation cOUISpringAnimation3 = new COUISpringAnimation(this, r03);
            this.mAlphaAnimation = cOUISpringAnimation3;
            cOUISpringAnimation3.setSpring(cOUISpringForce3);
            this.mAlphaAnimation.addEndListener(new a(this));
            AnonymousClass4 r04 = new FloatPropertyCompat<ChipGroupAnimatorImpl>("ChipGroupAnimatorImpl") { // from class: com.coui.appcompat.chip.COUIChip.ChipGroupAnimatorImpl.4
                public float getValue(ChipGroupAnimatorImpl chipGroupAnimatorImpl) {
                    return chipGroupAnimatorImpl.getScale();
                }

                public void setValue(ChipGroupAnimatorImpl chipGroupAnimatorImpl, float f) {
                    chipGroupAnimatorImpl.setScale(f);
                }
            };
            COUISpringForce cOUISpringForce4 = new COUISpringForce();
            cOUISpringForce4.setResponse(0.2f);
            cOUISpringForce4.setBounce(0.0f);
            COUISpringAnimation cOUISpringAnimation4 = new COUISpringAnimation(this, r04);
            this.mScaleAnimation = cOUISpringAnimation4;
            cOUISpringAnimation4.setSpring(cOUISpringForce4);
        }

        private boolean isRTL() {
            if (ViewCompat.getLayoutDirection(this.mHost) == 1) {
                return true;
            }
            return false;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$initAnimation$0(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
            COUIChipGroup cOUIChipGroup;
            if (f == 0.0f) {
                COUIChipGroup cOUIChipGroup2 = this.mController;
                if (cOUIChipGroup2 != null) {
                    cOUIChipGroup2.onChipHideAnimationEnd(this.mHost);
                }
            } else if (f == 10000.0f && (cOUIChipGroup = this.mController) != null) {
                cOUIChipGroup.onChipShowAnimationEnd(this.mHost);
            }
        }

        private void updateRealBounds(int i, int i2, int i3, int i4) {
            float f;
            RectF rectF = this.mRealBounds;
            float f2 = (float) i;
            if (rectF.left != f2 || rectF.top != ((float) i2) || rectF.right != ((float) i3) || rectF.bottom != ((float) i4)) {
                if (rectF.isEmpty() || !COUIChip.this.mIsAttachedToChipGroup) {
                    this.mDrawingBounds.set(f2, (float) i2, (float) i3, (float) i4);
                    this.mHost.setX(this.mDrawingBounds.left);
                    this.mHost.setY(this.mDrawingBounds.top);
                } else {
                    if (!isRTL() && this.mRealBounds.left != f2) {
                        float f3 = this.mDrawingBounds.left;
                        if (f3 != f2) {
                            this.mHost.setX(f3);
                            this.mHorizontalAnimation.animateToFinalPosition(f2);
                            f = (float) i2;
                            if (!(this.mRealBounds.top == f || this.mDrawingBounds.top == f)) {
                                this.mVerticalAnimation.animateToFinalPosition(f);
                                this.mHost.setY(this.mDrawingBounds.top);
                            }
                        }
                    }
                    if (isRTL()) {
                        float f4 = (float) i3;
                        if (this.mRealBounds.right != f4) {
                            float f5 = this.mDrawingBounds.right;
                            if (f5 != f4) {
                                float f6 = (float) (i3 - i);
                                this.mHorizontalAnimation.setStartValue(f5 - f6);
                                this.mHost.setX(this.mDrawingBounds.right - f6);
                                this.mHorizontalAnimation.animateToFinalPosition(f2);
                            }
                        }
                    }
                    f = (float) i2;
                    if (this.mRealBounds.top == f) {
                        this.mVerticalAnimation.animateToFinalPosition(f);
                        this.mHost.setY(this.mDrawingBounds.top);
                    }
                }
                if (isRTL()) {
                    RectF rectF2 = this.mDrawingBounds;
                    rectF2.left = rectF2.right - ((float) (i3 - i));
                } else {
                    RectF rectF3 = this.mDrawingBounds;
                    rectF3.right = rectF3.left + ((float) (i3 - i));
                }
                this.mRealBounds.set(f2, (float) i2, (float) i3, (float) i4);
            }
        }

        @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
        public void bindController(COUIChipGroup cOUIChipGroup) {
            if (this.mController == null) {
                this.mController = cOUIChipGroup;
            }
        }

        @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
        public void forceFinishAllAnimation() {
            if (this.mVerticalAnimation.canSkipToEnd()) {
                this.mVerticalAnimation.skipToEnd();
            }
            if (this.mHorizontalAnimation.canSkipToEnd()) {
                this.mHorizontalAnimation.skipToEnd();
            }
            if (this.mAlphaAnimation.canSkipToEnd()) {
                this.mAlphaAnimation.skipToEnd();
            }
        }

        public float getAlpha() {
            return this.mHost.getAlpha() * 10000.0f;
        }

        @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
        public void getDrawingBounds(RectF rectF) {
            rectF.set(this.mDrawingBounds);
        }

        public float getScale() {
            return this.mScale * 10000.0f;
        }

        public float getX() {
            return this.mDrawingBounds.left;
        }

        public float getY() {
            return this.mDrawingBounds.top;
        }

        @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
        public boolean isChipAnimationRunning() {
            if (this.mHorizontalAnimation.isRunning() || this.mVerticalAnimation.isRunning() || this.mAlphaAnimation.isRunning()) {
                return true;
            }
            return false;
        }

        @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
        public void resetChipGroupAnimations() {
            this.mHorizontalAnimation.cancel();
            this.mVerticalAnimation.cancel();
            this.mAlphaAnimation.cancel();
            this.mHost.setTranslationX(0.0f);
            this.mHost.setTranslationY(0.0f);
            this.mHost.setAlpha(1.0f);
        }

        public void setAlpha(float f) {
            this.mHost.setAlpha(f / 10000.0f);
            if (this.mHost.getParent() == null) {
                this.mController.invalidate();
            }
        }

        public void setScale(float f) {
            this.mScale = f / 10000.0f;
            COUIChip cOUIChip = this.mHost;
            cOUIChip.setPivotX(((float) cOUIChip.getWidth()) / 2.0f);
            COUIChip cOUIChip2 = this.mHost;
            cOUIChip2.setPivotY(((float) cOUIChip2.getHeight()) / 2.0f);
            this.mHost.setScaleX(this.mScale);
            this.mHost.setScaleY(this.mScale);
            if (this.mHost.getParent() == null) {
                this.mController.invalidate();
            }
        }

        public void setX(float f) {
            RectF rectF = this.mDrawingBounds;
            rectF.offsetTo(f, rectF.top);
            this.mHost.setX(this.mDrawingBounds.left);
        }

        public void setY(float f) {
            RectF rectF = this.mDrawingBounds;
            rectF.offsetTo(rectF.left, f);
            this.mHost.setY(this.mDrawingBounds.top);
        }

        @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
        public void unbindController() {
            this.mHorizontalAnimation.cancel();
            this.mVerticalAnimation.cancel();
            this.mAlphaAnimation.cancel();
            this.mHost.setTranslationX(0.0f);
            this.mHost.setTranslationY(0.0f);
            this.mHost.setAlpha(1.0f);
            this.mScale = 0.8f;
            this.mRealBounds.setEmpty();
            this.mDrawingBounds.setEmpty();
            this.mController = null;
        }

        @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
        public void updateAttachState(boolean z, boolean z2) {
            if (COUIChip.this.mIsAttachedToChipGroup != z) {
                COUIChip.this.mIsAttachedToChipGroup = z;
                float f = 0.0f;
                float f2 = 1.0f;
                if (z2) {
                    COUIChip cOUIChip = this.mHost;
                    if (COUIChip.this.mIsAttachedToChipGroup) {
                        f2 = 0.0f;
                    }
                    cOUIChip.setAlpha(f2);
                    COUISpringAnimation cOUISpringAnimation = this.mAlphaAnimation;
                    if (COUIChip.this.mIsAttachedToChipGroup) {
                        f = 10000.0f;
                    }
                    cOUISpringAnimation.animateToFinalPosition(f);
                    if (COUIChip.this.mIsAttachedToChipGroup && this.mRealBounds.isEmpty()) {
                        COUIChip cOUIChip2 = this.mHost;
                        cOUIChip2.setPivotX(((float) cOUIChip2.getWidth()) / 2.0f);
                        COUIChip cOUIChip3 = this.mHost;
                        cOUIChip3.setPivotY(((float) cOUIChip3.getHeight()) / 2.0f);
                        this.mHost.setScaleX(0.8f);
                        this.mHost.setScaleY(0.8f);
                        this.mScaleAnimation.animateToFinalPosition(10000.0f);
                        return;
                    }
                    return;
                }
                COUIChip cOUIChip4 = this.mHost;
                if (COUIChip.this.mIsAttachedToChipGroup) {
                    f = 1.0f;
                }
                cOUIChip4.setAlpha(f);
                this.mHost.setScaleX(1.0f);
                this.mHost.setScaleY(1.0f);
            }
        }

        @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
        public void updateChipRealBounds(int i, int i2, int i3, int i4) {
            updateRealBounds(i, i2, i3, i4);
        }
    }

    /* loaded from: classes5.dex */
    public class ChipTouchHelper extends ExploreByTouchHelper {
        public ChipTouchHelper(COUIChip cOUIChip) {
            super(cOUIChip);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public int getVirtualViewAt(float f, float f2) {
            if (!COUIChip.this.hasCloseIcon() || !COUIChip.this.getCloseIconTouchBounds().contains(f, f2)) {
                return 0;
            }
            return 1;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void getVisibleVirtualViews(@NonNull List<Integer> list) {
            list.add(0);
            if (COUIChip.this.hasCloseIcon() && COUIChip.this.isCloseIconVisible() && COUIChip.this.mOnCloseIconClickListener != null) {
                list.add(1);
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            if (i2 != 16) {
                return false;
            }
            if (i == 0) {
                return COUIChip.this.performClick();
            }
            if (i == 1) {
                return COUIChip.this.performCloseIconClick();
            }
            return false;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateNodeForHost(@NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.setCheckable(COUIChip.this.isCheckable());
            accessibilityNodeInfoCompat.setClickable(COUIChip.this.isClickable());
            CharSequence text = COUIChip.this.getText();
            accessibilityNodeInfoCompat.setClassName(COUIChip.this.getAccessibilityClassName());
            accessibilityNodeInfoCompat.setText(text);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        @SuppressLint({"PrivateResource"})
        public void onPopulateNodeForVirtualView(int i, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            CharSequence charSequence = "";
            if (i == 1) {
                CharSequence closeIconContentDescription = COUIChip.this.getCloseIconContentDescription();
                if (closeIconContentDescription != null) {
                    accessibilityNodeInfoCompat.setContentDescription(closeIconContentDescription);
                } else {
                    CharSequence text = COUIChip.this.getText();
                    Context context = COUIChip.this.getContext();
                    int i2 = R.string.mtrl_chip_close_icon_content_description;
                    Object[] objArr = new Object[1];
                    if (!TextUtils.isEmpty(text)) {
                        charSequence = text;
                    }
                    objArr[0] = charSequence;
                    accessibilityNodeInfoCompat.setContentDescription(context.getString(i2, objArr).trim());
                }
                accessibilityNodeInfoCompat.setBoundsInParent(COUIChip.this.getCloseIconTouchBoundsInt());
                accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
                accessibilityNodeInfoCompat.setEnabled(COUIChip.this.isEnabled());
                return;
            }
            accessibilityNodeInfoCompat.setContentDescription(charSequence);
            accessibilityNodeInfoCompat.setBoundsInParent(COUIChip.EMPTY_BOUNDS);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onVirtualViewKeyboardFocusChanged(int i, boolean z) {
            if (i == 1) {
                COUIChip.this.mCloseIconFocused = z;
                COUIChip.this.refreshDrawableState();
            }
        }
    }

    static {
        boolean z;
        if (COUILog.LOG_DEBUG || COUILog.isLoggable(TAG, 3)) {
            z = true;
        } else {
            z = false;
        }
        DEBUG = z;
        DEF_STYLE_RES = R$style.Widget_COUI_Chip;
        EMPTY_BOUNDS = new Rect();
        SELECTED_STATE = new int[]{DrawableStateProxy.STATE_SELECTED};
        CHECKABLE_STATE_SET = new int[]{16842911};
    }

    public COUIChip(@NonNull Context context) {
        this(context, null);
    }

    private void applyChipDrawable(@NonNull COUIChipDrawable cOUIChipDrawable) {
        cOUIChipDrawable.setDelegate(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [int, boolean] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int[] createCloseIconDrawableState() {
        /*
            r3 = this;
            boolean r0 = r3.isEnabled()
            boolean r1 = r3.mCloseIconFocused
            if (r1 == 0) goto L_0x000a
            int r0 = r0 + 1
        L_0x000a:
            boolean r1 = r3.mCloseIconHovered
            if (r1 == 0) goto L_0x0010
            int r0 = r0 + 1
        L_0x0010:
            boolean r1 = r3.mCloseIconPressed
            if (r1 == 0) goto L_0x0016
            int r0 = r0 + 1
        L_0x0016:
            boolean r1 = r3.isChecked()
            if (r1 == 0) goto L_0x001e
            int r0 = r0 + 1
        L_0x001e:
            int[] r0 = new int[r0]
            boolean r1 = r3.isEnabled()
            r2 = 0
            if (r1 == 0) goto L_0x002d
            r1 = 16842910(0x101009e, float:2.3694E-38)
            r0[r2] = r1
            r2 = 1
        L_0x002d:
            boolean r1 = r3.mCloseIconFocused
            if (r1 == 0) goto L_0x0038
            r1 = 16842908(0x101009c, float:2.3693995E-38)
            r0[r2] = r1
            int r2 = r2 + 1
        L_0x0038:
            boolean r1 = r3.mCloseIconHovered
            if (r1 == 0) goto L_0x0043
            r1 = 16843623(0x1010367, float:2.3696E-38)
            r0[r2] = r1
            int r2 = r2 + 1
        L_0x0043:
            boolean r1 = r3.mCloseIconPressed
            if (r1 == 0) goto L_0x004e
            r1 = 16842919(0x10100a7, float:2.3694026E-38)
            r0[r2] = r1
            int r2 = r2 + 1
        L_0x004e:
            boolean r3 = r3.isChecked()
            if (r3 == 0) goto L_0x0059
            r3 = 16842913(0x10100a1, float:2.369401E-38)
            r0[r2] = r3
        L_0x0059:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.chip.COUIChip.createCloseIconDrawableState():int[]");
    }

    /* access modifiers changed from: private */
    @NonNull
    public RectF getCloseIconTouchBounds() {
        COUIChipDrawable cOUIChipDrawable;
        this.mCloseIconTouchBounds.setEmpty();
        if (!(!hasCloseIcon() || this.mOnCloseIconClickListener == null || (cOUIChipDrawable = this.mChipDrawable) == null)) {
            cOUIChipDrawable.getCloseIconTouchBounds(this.mCloseIconTouchBounds);
        }
        return this.mCloseIconTouchBounds;
    }

    /* access modifiers changed from: private */
    @NonNull
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.mCloseIconTouchBoundsInt.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.mCloseIconTouchBoundsInt;
    }

    private void handleActionCancel() {
        if (this.mCloseIconPressed) {
            setCloseIconPressed(false);
            COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
            if (cOUIChipDrawable != null) {
                cOUIChipDrawable.setCloseIconTouched(false);
                return;
            }
            return;
        }
        this.mPressFeedbackHelper.executeFeedbackAnimator(false);
        COUIChipDrawable cOUIChipDrawable2 = this.mChipDrawable;
        if (cOUIChipDrawable2 != null) {
            cOUIChipDrawable2.setTouched(false);
        }
    }

    private boolean handleActionDown(boolean z) {
        if (z) {
            setCloseIconPressed(true);
            COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
            if (cOUIChipDrawable != null) {
                cOUIChipDrawable.setCloseIconTouched(true);
            }
            return true;
        }
        this.mPressFeedbackHelper.executeFeedbackAnimator(true);
        COUIChipDrawable cOUIChipDrawable2 = this.mChipDrawable;
        if (cOUIChipDrawable2 == null) {
            return false;
        }
        cOUIChipDrawable2.setTouched(true);
        return false;
    }

    private boolean handleActionMove(boolean z) {
        if (!this.mCloseIconPressed) {
            return false;
        }
        if (z) {
            return true;
        }
        setCloseIconPressed(false);
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable == null) {
            return true;
        }
        cOUIChipDrawable.setCloseIconTouched(false);
        return true;
    }

    private boolean handleActionUp() {
        if (this.mCloseIconPressed) {
            performCloseIconClick();
            setCloseIconPressed(false);
            COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
            if (cOUIChipDrawable == null) {
                return true;
            }
            cOUIChipDrawable.setCloseIconTouched(false);
            return true;
        }
        this.mPressFeedbackHelper.executeFeedbackAnimator(false);
        COUIChipDrawable cOUIChipDrawable2 = this.mChipDrawable;
        if (cOUIChipDrawable2 != null) {
            cOUIChipDrawable2.setTouched(false);
        }
        return false;
    }

    /* access modifiers changed from: private */
    public boolean hasCloseIcon() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable == null || cOUIChipDrawable.getCloseIcon() == null) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(CompoundButton compoundButton, boolean z) {
        COUICheckable.OnCheckedChangeListener<COUIChip> onCheckedChangeListener = this.mOnCheckedChangeListenerInternal;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(this, z);
        }
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener2 = this.mOnCheckedChangeListener;
        if (onCheckedChangeListener2 != null) {
            onCheckedChangeListener2.onCheckedChanged(compoundButton, z);
        }
    }

    private void setCloseIconHovered(boolean z) {
        if (this.mCloseIconHovered != z) {
            this.mCloseIconHovered = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.mCloseIconPressed != z) {
            this.mCloseIconPressed = z;
            refreshDrawableState();
        }
    }

    private void unapplyChipDrawable(@Nullable COUIChipDrawable cOUIChipDrawable) {
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setDelegate(null);
        }
    }

    private void updateAccessibilityDelegate() {
        if (!hasCloseIcon() || !isCloseIconVisible() || this.mOnCloseIconClickListener == null) {
            ViewCompat.setAccessibilityDelegate(this, null);
            this.mTouchHelperEnabled = false;
            return;
        }
        ViewCompat.setAccessibilityDelegate(this, this.mChipTouchHelper);
        this.mTouchHelperEnabled = true;
    }

    private void updateBackgroundDrawable() {
        ViewCompat.setBackground(this, getBackgroundDrawable());
        updatePaddingInternal();
    }

    private void updatePaddingInternal() {
        int i;
        int i2;
        float f;
        float f2;
        if (this.mChipDrawable != null) {
            if (!TextUtils.isEmpty(getText()) || this.mChipDrawable.showsCloseIcon()) {
                this.mChipDrawable.getIntrinsicWidth();
                if (this.mChipDrawable.showsCloseIcon() || this.mChipDrawable.closeIconIsVisibleAndAnimating()) {
                    f = this.mChipDrawable.getStartPaddingForTextCloseIconVisible();
                } else {
                    f = this.mChipDrawable.getStartPaddingForTextCloseIconInvisible();
                }
                i2 = (int) f;
                if (this.mChipDrawable.showsCloseIcon() || this.mChipDrawable.closeIconIsVisibleAndAnimating()) {
                    f2 = this.mChipDrawable.getEndPaddingForTextCloseIconVisible();
                } else {
                    f2 = this.mChipDrawable.getEndPaddingForTextCloseIconInvisible();
                }
                i = (int) f2;
            } else {
                i2 = 0;
                i = 0;
            }
            ViewCompat.setPaddingRelative(this, i2, getPaddingTop(), i, getPaddingBottom());
        }
    }

    private void validateAttributes(@Nullable AttributeSet attributeSet) {
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue(NAMESPACE_ANDROID, MeicamBackgroundStoryboard.JSON_TYPE_NAME) != null) {
                Log.w(TAG, "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue(NAMESPACE_ANDROID, "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            } else if (attributeSet.getAttributeValue(NAMESPACE_ANDROID, "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            } else if (attributeSet.getAttributeValue(NAMESPACE_ANDROID, "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            } else if (attributeSet.getAttributeValue(NAMESPACE_ANDROID, "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            } else if (!attributeSet.getAttributeBooleanValue(NAMESPACE_ANDROID, "singleLine", true) || attributeSet.getAttributeIntValue(NAMESPACE_ANDROID, "lines", 1) != 1 || attributeSet.getAttributeIntValue(NAMESPACE_ANDROID, "minLines", 1) != 1 || attributeSet.getAttributeIntValue(NAMESPACE_ANDROID, "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            } else if (attributeSet.getAttributeIntValue(NAMESPACE_ANDROID, "gravity", 8388627) != 8388627) {
                Log.w(TAG, "Chip text must be vertically center and start aligned");
            }
        }
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void bindController(COUIChipGroup cOUIChipGroup) {
        if (this.mChipGroupAnimator == null) {
            this.mChipGroupAnimator = new ChipGroupAnimatorImpl(this);
        }
        this.mChipGroupAnimator.bindController(cOUIChipGroup);
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(@NonNull MotionEvent motionEvent) {
        if (!this.mTouchHelperEnabled) {
            return super.dispatchHoverEvent(motionEvent);
        }
        if (this.mChipTouchHelper.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.mTouchHelperEnabled) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!this.mChipTouchHelper.dispatchKeyEvent(keyEvent) || this.mChipTouchHelper.getKeyboardFocusedVirtualViewId() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView, android.widget.CompoundButton, android.view.View
    public void drawableStateChanged() {
        boolean z;
        super.drawableStateChanged();
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable == null || !cOUIChipDrawable.isCloseIconStateful()) {
            z = false;
        } else {
            z = this.mChipDrawable.setCloseIconState(createCloseIconDrawableState());
        }
        if (z) {
            invalidate();
        }
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void forceFinishAllAnimation() {
        COUIChipGroup.IChipGroupAnimator iChipGroupAnimator = this.mChipGroupAnimator;
        if (iChipGroupAnimator != null) {
            iChipGroupAnimator.forceFinishAllAnimation();
        }
    }

    @Override // android.widget.CheckBox, android.widget.TextView, android.widget.CompoundButton, android.widget.Button, android.view.View
    @NonNull
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.mAccessibilityClassName)) {
            return this.mAccessibilityClassName;
        }
        if (!isCheckable() && !isClickable()) {
            return "android.view.View";
        }
        return "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        return this.mChipDrawable;
    }

    @ColorInt
    public int getCheckedBackgroundColor() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getCheckedBackgroundColor();
        }
        return 0;
    }

    @ColorInt
    public int getCheckedChipIconTint() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getCheckedChipIconTint();
        }
        return 0;
    }

    @ColorInt
    public int getCheckedDisabledBackgroundColor() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getCheckedDisabledBackgroundColor();
        }
        return 0;
    }

    @ColorInt
    public int getCheckedDisabledChipIconTint() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getCheckedDisabledChipIconTint();
        }
        return 0;
    }

    @ColorInt
    public int getCheckedDisabledTextColor() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getCheckedDisabledTextColor();
        }
        return 0;
    }

    @Nullable
    @SuppressLint({"RestrictedApi"})
    public TextAppearance getCheckedTextAppearance() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getCheckedTextAppearance();
        }
        return null;
    }

    @ColorInt
    public int getCheckedTextColor() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getCheckedTextColor();
        }
        return 0;
    }

    public float getChipCornerRadius() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getChipCornerRadius();
        }
        return -1.0f;
    }

    public COUIChipDrawable getChipDrawable() {
        return this.mChipDrawable;
    }

    public float getChipEndPadding() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getChipStartPadding();
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getChipIcon();
        }
        return null;
    }

    public float getChipIconEndPadding() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getChipIconEndPadding();
        }
        return 0.0f;
    }

    public float getChipIconSize() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getChipIconSize();
        }
        return 0.0f;
    }

    public float getChipIconStartPadding() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getChipIconStartPadding();
        }
        return 0.0f;
    }

    public float getChipMinHeight() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getChipMinHeight();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getChipStartPadding();
        }
        return 0.0f;
    }

    public Drawable getCloseIcon() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getCloseIcon();
        }
        return null;
    }

    @Nullable
    public CharSequence getCloseIconContentDescription() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getCloseIconContentDescription();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getCloseIconEndPadding();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getCloseIconSize();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getCloseIconStartPadding();
        }
        return 0.0f;
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void getDrawingBounds(RectF rectF) {
        COUIChipGroup.IChipGroupAnimator iChipGroupAnimator = this.mChipGroupAnimator;
        if (iChipGroupAnimator != null) {
            iChipGroupAnimator.getDrawingBounds(rectF);
        }
    }

    @Override // android.widget.TextView
    @Nullable
    public TextUtils.TruncateAt getEllipsize() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getEllipsize();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(@NonNull Rect rect) {
        if (!this.mTouchHelperEnabled || !(this.mChipTouchHelper.getKeyboardFocusedVirtualViewId() == 1 || this.mChipTouchHelper.getAccessibilityFocusedVirtualViewId() == 1)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(getCloseIconTouchBoundsInt());
        }
    }

    @Nullable
    @SuppressLint({"RestrictedApi"})
    public TextAppearance getTextAppearance() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getTextAppearance();
        }
        return null;
    }

    public float getTextEndPadding() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getTextEndPadding();
        }
        return 0.0f;
    }

    @Px
    public int getTextMaxWidth() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getTextMaxWidth();
        }
        Log.w(TAG, "Chip drawable not set!");
        return 0;
    }

    public float getTextStartPadding() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getTextStartPadding();
        }
        return 0.0f;
    }

    @ColorInt
    public int getUncheckedBackgroundColor() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getUncheckedBackgroundColor();
        }
        return 0;
    }

    @ColorInt
    public int getUncheckedChipIconTint() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getUncheckedChipIconTint();
        }
        return 0;
    }

    @ColorInt
    public int getUncheckedDisabledBackgroundColor() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getUncheckedDisabledBackgroundColor();
        }
        return 0;
    }

    @ColorInt
    public int getUncheckedDisabledChipIconTint() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getUncheckedDisabledChipIconTint();
        }
        return 0;
    }

    @ColorInt
    public int getUncheckedDisabledTextColor() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getUncheckedDisabledTextColor();
        }
        return 0;
    }

    @ColorInt
    public int getUncheckedTextColor() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            return cOUIChipDrawable.getUncheckedTextColor();
        }
        return 0;
    }

    public boolean isCheckable() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable == null || !cOUIChipDrawable.isCheckable()) {
            return false;
        }
        return true;
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean isChipAnimationRunning() {
        COUIChipGroup.IChipGroupAnimator iChipGroupAnimator = this.mChipGroupAnimator;
        if (iChipGroupAnimator != null) {
            return iChipGroupAnimator.isChipAnimationRunning();
        }
        return false;
    }

    public boolean isChipIconVisible() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable == null || !cOUIChipDrawable.isChipIconVisible()) {
            return false;
        }
        return true;
    }

    public boolean isCloseIconVisible() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable == null || !cOUIChipDrawable.isCloseIconVisible()) {
            return false;
        }
        return true;
    }

    public boolean isShowRedDot() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable == null || !cOUIChipDrawable.isShowRedDot()) {
            return false;
        }
        return true;
    }

    @Override // com.coui.appcompat.chip.COUIChipDrawable.COUIChipDrawableDelegate
    public void onChipDrawableSizeChange() {
        updatePaddingInternal();
        requestLayout();
    }

    @Override // com.coui.appcompat.chip.COUIChipDrawable.COUIChipDrawableDelegate
    public void onChipTextColorChange(int i) {
        setTextColor(i);
    }

    @Override // com.coui.appcompat.chip.COUIChipDrawable.COUIChipDrawableDelegate
    public void onChipTextFontChanged(Typeface typeface) {
        setTypeface(typeface);
    }

    @Override // com.coui.appcompat.chip.COUIChipDrawable.COUIChipDrawableDelegate
    public void onChipTextOffsetChanged(float f, float f2) {
        this.mTextTranslationX = f;
        this.mTextTranslationY = f2;
    }

    @Override // android.widget.TextView, android.widget.CompoundButton, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, SELECTED_STATE);
        }
        if (isCheckable()) {
            View.mergeDrawableStates(onCreateDrawableState, CHECKABLE_STATE_SET);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.widget.CompoundButton, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.translate(this.mTextTranslationX, this.mTextTranslationY);
        super.onDraw(canvas);
        canvas.translate(-this.mTextTranslationX, -this.mTextTranslationY);
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (this.mTouchHelperEnabled) {
            this.mChipTouchHelper.onFocusChanged(z, i, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(@NonNull MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        String str;
        String str2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(isCheckable());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof COUIChipGroup) {
            COUIChipGroup cOUIChipGroup = (COUIChipGroup) getParent();
            AccessibilityNodeInfoCompat wrap = AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo);
            if (cOUIChipGroup.isSingleLine()) {
                i = cOUIChipGroup.indexOfChips(this);
            } else {
                i = -1;
            }
            wrap.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(cOUIChipGroup.getRowIndex(this), 1, i, 1, false, isChecked()));
            if (cOUIChipGroup.isSingleSelection() && isChecked()) {
                accessibilityNodeInfo.setClickable(false);
                accessibilityNodeInfo.removeAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
            }
            if (cOUIChipGroup.isSingleSelection()) {
                if (isChecked()) {
                    str2 = getContext().getResources().getString(R$string.coui_accessibility_chosen);
                } else {
                    str2 = getContext().getResources().getString(R$string.coui_accessibility_unchosen);
                }
                accessibilityNodeInfo.setStateDescription(str2);
                return;
            }
            if (isChecked()) {
                str = getContext().getResources().getString(R$string.coui_accessibility_selected);
            } else {
                str = getContext().getResources().getString(R$string.coui_accessibility_unselected);
            }
            accessibilityNodeInfo.setStateDescription(str);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            i = View.MeasureSpec.makeMeasureSpec(cOUIChipDrawable.getIntrinsicWidth(), 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView, android.widget.Button, android.view.View
    @Nullable
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(@NonNull MotionEvent motionEvent, int i) {
        if (!getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) || !isEnabled()) {
            return null;
        }
        return PointerIcon.getSystemIcon(getContext(), 1002);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.mLastLayoutDirection != i) {
            this.mLastLayoutDirection = i;
            updatePaddingInternal();
        }
    }

    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (!isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        boolean contains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        if (action == 0) {
            z = handleActionDown(contains);
        } else if (action == 1) {
            z = handleActionUp();
        } else if (action != 2) {
            if (action == 3) {
                handleActionCancel();
            }
            z = false;
        } else {
            z = handleActionMove(contains);
        }
        if (z || super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @CallSuper
    public boolean performCloseIconClick() {
        boolean z = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.mOnCloseIconClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z = true;
        }
        if (this.mTouchHelperEnabled) {
            this.mChipTouchHelper.sendEventForVirtualView(1, 1);
        }
        return z;
    }

    public void refresh() {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.refresh(getContext());
        }
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void resetChipGroupAnimations() {
        COUIChipGroup.IChipGroupAnimator iChipGroupAnimator = this.mChipGroupAnimator;
        if (iChipGroupAnimator != null) {
            iChipGroupAnimator.resetChipGroupAnimations();
        }
    }

    public void setAccessibilityClassName(@Nullable CharSequence charSequence) {
        this.mAccessibilityClassName = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable != getBackgroundDrawable()) {
            Log.w(TAG, "Do not set the background; COUIChip manages its own background drawable.");
        } else {
            super.setBackground(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.w(TAG, "Do not set the background color; COUIChip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != getBackgroundDrawable()) {
            Log.w(TAG, "Do not set the background drawable; COUIChip manages its own background drawable.");
        } else {
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i) {
        Log.w(TAG, "Do not set the background resource; COUIChip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        Log.w(TAG, "Do not set the background tint list; COUIChip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        Log.w(TAG, "Do not set the background tint mode; COUIChip manages its own background drawable.");
    }

    public void setCheckable(boolean z) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setCheckable(z);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void setChecked(boolean z) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable == null) {
            this.mDeferredCheckedValue = z;
        } else if (cOUIChipDrawable.isCheckable()) {
            super.setChecked(z);
        }
    }

    public void setCheckedBackgroundColor(@ColorInt int i) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setCheckedBackgroundColor(i);
        }
    }

    public void setCheckedChipIconTint(@ColorInt int i) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setCheckedChipIconTint(i);
        }
    }

    public void setCheckedDisabledBackgroundColor(@ColorInt int i) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setCheckedDisabledBackgroundColor(i);
        }
    }

    public void setCheckedDisabledChipIconTint(@ColorInt int i) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setCheckedDisabledChipIconTint(i);
        }
    }

    public void setCheckedDisabledTextColor(@ColorInt int i) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setCheckedDisabledTextColor(i);
        }
    }

    @SuppressLint({"RestrictedApi"})
    public void setCheckedTextAppearance(@Nullable TextAppearance textAppearance) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setCheckedTextAppearance(textAppearance);
        }
    }

    public void setCheckedTextColor(@ColorInt int i) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setCheckedTextColor(i);
        }
    }

    public void setChipCornerRadius(float f) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setChipCornerRadius(f);
        }
    }

    public final void setChipDrawable(@NonNull COUIChipDrawable cOUIChipDrawable) {
        COUIChipDrawable cOUIChipDrawable2 = this.mChipDrawable;
        if (cOUIChipDrawable2 != cOUIChipDrawable) {
            unapplyChipDrawable(cOUIChipDrawable2);
            this.mChipDrawable = cOUIChipDrawable;
            cOUIChipDrawable.setShouldDrawText(false);
            applyChipDrawable(this.mChipDrawable);
            updateBackgroundDrawable();
        }
    }

    public void setChipEndPadding(float f) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setChipEndPadding(f);
        }
    }

    public void setChipIcon(@Nullable Drawable drawable) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setChipIcon(drawable);
        }
    }

    public void setChipIconEndPadding(float f) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setChipIconEndPadding(f);
        }
    }

    public void setChipIconSize(float f) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setChipIconSize(f);
        }
    }

    public void setChipIconStartPadding(float f) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setChipIconStartPadding(f);
        }
    }

    public void setChipIconVisible(boolean z) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setChipIconVisible(z);
        }
    }

    public void setChipMinHeight(float f) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setChipMinHeight(f);
        }
        setMinimumHeight((int) f);
    }

    public void setChipStartPadding(float f) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setChipStartPadding(f);
        }
    }

    public void setCloseIcon(@Nullable Drawable drawable) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setCloseIcon(drawable);
        }
        updateAccessibilityDelegate();
    }

    public void setCloseIconContentDescription(@Nullable CharSequence charSequence) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setCloseIconContentDescription(charSequence);
        }
    }

    public void setCloseIconEndPadding(float f) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setCloseIconEndPadding(f);
        }
    }

    public void setCloseIconSize(float f) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setCloseIconSize(f);
        }
    }

    public void setCloseIconStartPadding(float f) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setCloseIconStartPadding(f);
        }
    }

    public void setCloseIconVisible(boolean z) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setCloseIconVisible(z);
        }
        updateAccessibilityDelegate();
        requestLayout();
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawables(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawablesRelative(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.mChipDrawable != null) {
            if (truncateAt != TextUtils.TruncateAt.MARQUEE) {
                super.setEllipsize(truncateAt);
                COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
                if (cOUIChipDrawable != null) {
                    cOUIChipDrawable.setEllipsize(truncateAt);
                    return;
                }
                return;
            }
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
    }

    @Override // android.widget.TextView
    public final void setGravity(int i) {
        if (i != 8388627) {
            Log.w(TAG, "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    @Override // com.coui.appcompat.chip.COUICheckable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setInternalOnCheckedChangeListener(@Nullable COUICheckable.OnCheckedChangeListener<COUIChip> onCheckedChangeListener) {
        this.mOnCheckedChangeListenerInternal = onCheckedChangeListener;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.mChipDrawable != null) {
            super.setLayoutDirection(i);
        }
    }

    @Override // android.widget.TextView
    public final void setLines(int i) {
        if (i <= 1) {
            super.setLines(i);
            return;
        }
        throw new UnsupportedOperationException("COUIChip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i <= 1) {
            super.setMaxLines(i);
            return;
        }
        throw new UnsupportedOperationException("COUIChip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setMaxWidth(@Px int i) {
        super.setMaxWidth(i);
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setMaxWidth(i);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i <= 1) {
            super.setMinLines(i);
            return;
        }
        throw new UnsupportedOperationException("COUIChip does not support multi-line text");
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(@Nullable CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.mOnCheckedChangeListener = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.mOnCloseIconClickListener = onClickListener;
        updateAccessibilityDelegate();
    }

    public void setShowRedDot(boolean z) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setShowRedDot(z);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        if (z) {
            super.setSingleLine(z);
            return;
        }
        throw new UnsupportedOperationException("COUIChip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        CharSequence charSequence2;
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            if (charSequence == null) {
                charSequence = "";
            }
            if (cOUIChipDrawable.shouldDrawText()) {
                charSequence2 = null;
            } else {
                charSequence2 = charSequence;
            }
            super.setText(charSequence2, bufferType);
            COUIChipDrawable cOUIChipDrawable2 = this.mChipDrawable;
            if (cOUIChipDrawable2 != null) {
                cOUIChipDrawable2.setText(charSequence);
            }
        }
    }

    @SuppressLint({"RestrictedApi"})
    public void setTextAppearance(@Nullable TextAppearance textAppearance) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setTextAppearance(textAppearance);
        }
    }

    public void setTextEndPadding(float f) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setTextEndPadding(f);
        }
    }

    public void setTextMaxWidth(@Px int i) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setTextMaxWidth(i);
        } else {
            Log.w(TAG, "Chip drawable not set!");
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setTextSize(getTextSize());
        }
    }

    public void setTextStartPadding(float f) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setTextStartPadding(f);
        }
    }

    public void setUncheckedBackgroundColor(@ColorInt int i) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setUncheckedBackgroundColor(i);
        }
    }

    public void setUncheckedChipIconTint(@ColorInt int i) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setUncheckedChipIconTint(i);
        }
    }

    public void setUncheckedDisabledBackgroundColor(@ColorInt int i) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setUncheckedDisabledBackgroundColor(i);
        }
    }

    public void setUncheckedDisabledChipIconTint(@ColorInt int i) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setUncheckedDisabledChipIconTint(i);
        }
    }

    public void setUncheckedDisabledTextColor(@ColorInt int i) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setUncheckedDisabledTextColor(i);
        }
    }

    public void setUncheckedTextColor(@ColorInt int i) {
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setUncheckedTextColor(i);
        }
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void unbindController() {
        COUIChipGroup.IChipGroupAnimator iChipGroupAnimator = this.mChipGroupAnimator;
        if (iChipGroupAnimator != null) {
            iChipGroupAnimator.unbindController();
        }
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void updateAttachState(boolean z, boolean z2) {
        COUIChipGroup.IChipGroupAnimator iChipGroupAnimator = this.mChipGroupAnimator;
        if (iChipGroupAnimator != null) {
            iChipGroupAnimator.updateAttachState(z, z2);
        } else {
            this.mIsAttachedToChipGroup = z;
        }
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.IChipGroupAnimator
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void updateChipRealBounds(int i, int i2, int i3, int i4) {
        COUIChipGroup.IChipGroupAnimator iChipGroupAnimator = this.mChipGroupAnimator;
        if (iChipGroupAnimator != null) {
            iChipGroupAnimator.updateChipRealBounds(i, i2, i3, i4);
        }
    }

    public COUIChip(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiChipStyle);
    }

    public COUIChip(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, DEF_STYLE_RES);
    }

    public COUIChip(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.mCloseIconTouchBounds = new RectF();
        this.mCloseIconTouchBoundsInt = new Rect();
        this.mTextTranslationX = 0.0f;
        this.mTextTranslationY = 0.0f;
        this.mIsAttachedToChipGroup = false;
        this.mTouchHelperEnabled = true;
        this.mChipGroupAnimator = null;
        validateAttributes(attributeSet);
        COUIChipDrawable createFromAttributes = COUIChipDrawable.createFromAttributes(context, attributeSet, i, i2);
        setChipDrawable(createFromAttributes);
        this.mChipTouchHelper = new ChipTouchHelper(this);
        updateAccessibilityDelegate();
        this.mPressFeedbackHelper = new COUIPressFeedbackHelper(this);
        setDefaultFocusHighlightEnabled(false);
        COUIDarkModeUtil.setForceDarkAllow(this, false);
        setChecked(this.mDeferredCheckedValue);
        setText(createFromAttributes.getText());
        setEllipsize(createFromAttributes.getEllipsize());
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null && !cOUIChipDrawable.shouldDrawText()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        updatePaddingInternal();
        this.mLastLayoutDirection = ViewCompat.getLayoutDirection(this);
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.oplus.aiunit.vision.wj2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                COUIChip.this.lambda$new$0(compoundButton, z);
            }
        });
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        super.setTextSize(f);
        COUIChangeTextUtil.adaptFontSize(this, 4);
        COUIChipDrawable cOUIChipDrawable = this.mChipDrawable;
        if (cOUIChipDrawable != null) {
            cOUIChipDrawable.setTextSize(getTextSize());
        }
    }
}
