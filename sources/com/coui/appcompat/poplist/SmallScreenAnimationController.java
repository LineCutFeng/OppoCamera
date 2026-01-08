package com.coui.appcompat.poplist;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.poplist.BasePopupMenuAnimationController;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.aiunit.vision.xj2;
import com.support.poplist.R$dimen;

/* access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class SmallScreenAnimationController extends BasePopupMenuAnimationController {
    private static final float DEFAULT_MAIN_MENU_ALPHA_PERCENT = 0.3f;
    private static final float DEFAULT_TRANSLATE = 0.0f;
    private static final String TAG = "PopupMenuAnimCtrl-S";
    private COUISpringAnimation mMainMenuAlphaAnimation;
    private float mMainMenuAlphaPercent;
    private COUISpringAnimation mMainMenuScaleAnimation;
    private float mMainMenuScalePercentX;
    private float mMainMenuScalePercentY;
    private final int mMenuInnerPaddingVertical;
    private final int mMinGapBetweenMainAndSubMenu;
    private COUISpringAnimation mSubMenuAnimation;
    private int mSubMenuClippedBottomEnd;
    private int mSubMenuClippedBottomStart;
    private int mSubMenuClippedTopEnd;
    private int mSubMenuClippedTopStart;
    private int mSubMenuTranslateEnd;
    private int mSubMenuTranslateStart;
    private static final FloatPropertyCompat<SmallScreenAnimationController> SUB_MENU_TRANSITION = new FloatPropertyCompat<SmallScreenAnimationController>("subMenuTransition") { // from class: com.coui.appcompat.poplist.SmallScreenAnimationController.1
        public float getValue(SmallScreenAnimationController smallScreenAnimationController) {
            return smallScreenAnimationController.getSubMenuTransitionProgress();
        }

        public void setValue(SmallScreenAnimationController smallScreenAnimationController, float f) {
            smallScreenAnimationController.setSubMenuTransitionProgress(f);
        }
    };
    private static final FloatPropertyCompat<SmallScreenAnimationController> MAIN_MENU_SCALE_TRANSITION = new FloatPropertyCompat<SmallScreenAnimationController>("mainMenuTScaletransition") { // from class: com.coui.appcompat.poplist.SmallScreenAnimationController.2
        public float getValue(SmallScreenAnimationController smallScreenAnimationController) {
            return smallScreenAnimationController.getMainMenuScaleTransitionProgress();
        }

        public void setValue(SmallScreenAnimationController smallScreenAnimationController, float f) {
            smallScreenAnimationController.setMainMenuScaleTransitionProgress(f);
        }
    };
    private static final FloatPropertyCompat<SmallScreenAnimationController> MAIN_MENU_ALPHA_TRANSITION = new FloatPropertyCompat<SmallScreenAnimationController>("mainMenuAlphaTransition") { // from class: com.coui.appcompat.poplist.SmallScreenAnimationController.3
        public float getValue(SmallScreenAnimationController smallScreenAnimationController) {
            return smallScreenAnimationController.getMainMenuAlphaTransitionProgress();
        }

        public void setValue(SmallScreenAnimationController smallScreenAnimationController, float f) {
            smallScreenAnimationController.setMainMenuAlphaTransitionProgress(f);
        }
    };
    private final COUIDynamicAnimation.OnAnimationEndListener mMainMenuAnimationEndListener = new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.poplist.h
        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
            SmallScreenAnimationController.this.lambda$new$0(cOUIDynamicAnimation, z, f, f2);
        }
    };
    private final COUIDynamicAnimation.OnAnimationEndListener mSubMenuAnimationEndListener = new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.poplist.i
        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
            SmallScreenAnimationController.this.lambda$new$1(cOUIDynamicAnimation, z, f, f2);
        }
    };
    private float mMainMenuScaleTransitionProgress = 0.0f;
    private float mMainMenuAlphaTransitionProgress = 0.0f;
    private float mSubMenuTransitionProgress = 0.0f;

    public SmallScreenAnimationController(Context context) {
        this.mMinGapBetweenMainAndSubMenu = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_min_gap_to_top);
        this.mMenuInnerPaddingVertical = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_padding_vertical);
    }

    private void configMainMenuAnimationPropertiesForSubMenuEnter() {
        this.mMainMenuAlphaPercent = 0.3f;
        float width = ((float) this.mDomain.mMainMenuRelocated.width()) / ((float) this.mDomain.mMainMenu.width());
        this.mMainMenuScalePercentX = width;
        this.mMainMenuScalePercentY = width;
        PopupMenuDomain popupMenuDomain = this.mDomain;
        Rect rect = popupMenuDomain.mMainMenu;
        int i = rect.left;
        Rect rect2 = popupMenuDomain.mMainMenuRelocated;
        if (i == rect2.left) {
            this.mMainMenuRoot.setPivotX(0.0f);
        } else if (rect.right == rect2.right) {
            View view = this.mMainMenuRoot;
            view.setPivotX((float) view.getWidth());
        } else {
            View view2 = this.mMainMenuRoot;
            view2.setPivotX(((float) view2.getWidth()) / 2.0f);
        }
        this.mMainMenuRoot.setPivotY(0.0f);
    }

    private void configSubMenuAnimationPropertiesForSubMenuEnter() {
        BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener = this.mMenuStateChangedListener;
        if (onMenuStateChangedListener != null) {
            onMenuStateChangedListener.onSubMenuStartToEnter();
        }
        this.mSubMenuClippedTopStart = this.mMenuInnerPaddingVertical * 2;
        this.mSubMenuClippedTopEnd = 0;
        this.mSubMenuClippedBottomStart = this.mDomain.mSubMenuAnchor.height() - this.mSubMenuClippedTopStart;
        this.mSubMenuClippedBottomEnd = this.mDomain.mSubMenu.height();
        View view = this.mSubMenuRoot;
        if (view instanceof RoundFrameLayout) {
            ((RoundFrameLayout) view).setOverrideOutline(0, this.mSubMenuClippedTopStart, this.mDomain.mSubMenu.width(), this.mSubMenuClippedBottomStart, 1.0f);
        }
    }

    private void ensureMainMenuEnterAnimator() {
        if (this.mMainMenuScaleAnimation == null || this.mMainMenuAlphaAnimation == null) {
            COUISpringForce a2 = xj2.a(0.2f, 0.35f);
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(this, MAIN_MENU_SCALE_TRANSITION);
            this.mMainMenuScaleAnimation = cOUISpringAnimation;
            cOUISpringAnimation.setSpring(a2);
            COUISpringForce cOUISpringForce = new COUISpringForce();
            cOUISpringForce.setBounce(0.2f);
            cOUISpringForce.setResponse(0.35f);
            COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(this, MAIN_MENU_ALPHA_TRANSITION);
            this.mMainMenuAlphaAnimation = cOUISpringAnimation2;
            cOUISpringAnimation2.setSpring(cOUISpringForce);
            this.mMainMenuAlphaAnimation.addEndListener(this.mMainMenuAnimationEndListener);
        }
    }

    private void ensureSubMenuAnimator() {
        if (this.mSubMenuAnimation == null) {
            COUISpringForce a2 = xj2.a(0.0f, 0.35f);
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(this, SUB_MENU_TRANSITION);
            this.mSubMenuAnimation = cOUISpringAnimation;
            cOUISpringAnimation.setSpring(a2);
            this.mSubMenuAnimation.addEndListener(this.mSubMenuAnimationEndListener);
        }
    }

    /* access modifiers changed from: private */
    public float getMainMenuAlphaTransitionProgress() {
        return this.mMainMenuAlphaTransitionProgress;
    }

    /* access modifiers changed from: private */
    public float getMainMenuScaleTransitionProgress() {
        return this.mMainMenuScaleTransitionProgress;
    }

    /* access modifiers changed from: private */
    public float getSubMenuTransitionProgress() {
        return this.mSubMenuTransitionProgress;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        if (z) {
            BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener = this.mMenuStateChangedListener;
            if (onMenuStateChangedListener != null) {
                onMenuStateChangedListener.onMainMenuAnimationCanceled();
            }
        } else if (f == 0.0f) {
            BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener2 = this.mMenuStateChangedListener;
            if (onMenuStateChangedListener2 != null) {
                onMenuStateChangedListener2.onMainMenuExited();
            }
        } else {
            BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener3 = this.mMenuStateChangedListener;
            if (onMenuStateChangedListener3 != null) {
                onMenuStateChangedListener3.onMainMenuEntered();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        if (z) {
            BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener = this.mMenuStateChangedListener;
            if (onMenuStateChangedListener != null) {
                onMenuStateChangedListener.onSubMenuAnimationCanceled();
            }
        } else if (f == 0.0f) {
            BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener2 = this.mMenuStateChangedListener;
            if (onMenuStateChangedListener2 != null) {
                onMenuStateChangedListener2.onSubMenuExited();
            }
        } else {
            BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener3 = this.mMenuStateChangedListener;
            if (onMenuStateChangedListener3 != null) {
                onMenuStateChangedListener3.onSubMenuEntered();
            }
        }
    }

    /* access modifiers changed from: private */
    public void setMainMenuAlphaTransitionProgress(float f) {
        this.mMainMenuAlphaTransitionProgress = f;
        float f2 = f / 10000.0f;
        View view = this.mMainMenuRoot;
        if (view != null) {
            if (view.getVisibility() != 0) {
                this.mMainMenuRoot.setVisibility(0);
            }
            this.mRootView.setAlpha(UIUtil.getConvertedFraction(0.0f, 1.0f, f2));
            return;
        }
        Log.w(TAG, "No main menu root view! Skip animation update");
    }

    /* access modifiers changed from: private */
    public void setMainMenuScaleTransitionProgress(float f) {
        if (this.mMainMenuScaleTransitionProgress != 0.0f && this.mMainMenuAlphaTransitionProgress == 0.0f && this.mMainMenuScaleAnimation.canSkipToEnd()) {
            this.mMainMenuScaleAnimation.skipToEnd();
        }
        this.mMainMenuScaleTransitionProgress = f;
        float f2 = f / 10000.0f;
        View view = this.mMainMenuRoot;
        if (view != null) {
            if (view.getVisibility() != 0) {
                this.mMainMenuRoot.setVisibility(0);
            }
            this.mRootView.setScaleX(UIUtil.getConvertedFraction(0.0f, 1.0f, f2));
            this.mRootView.setScaleY(UIUtil.getConvertedFraction(0.0f, 1.0f, f2));
            return;
        }
        Log.w(TAG, "No main menu root view! Skip animation update");
    }

    /* access modifiers changed from: private */
    public void setSubMenuTransitionProgress(float f) {
        this.mSubMenuTransitionProgress = f;
        float f2 = f / 10000.0f;
        int round = Math.round(UIUtil.getConvertedFraction((float) this.mSubMenuTranslateStart, (float) this.mSubMenuTranslateEnd, f2));
        View view = this.mSubMenuRoot;
        if (view instanceof RoundFrameLayout) {
            if (view.getVisibility() != 0) {
                this.mSubMenuRoot.setVisibility(0);
            }
            this.mSubMenuRoot.setTranslationY((float) round);
            int convertedFraction = (int) UIUtil.getConvertedFraction((float) this.mSubMenuClippedTopStart, (float) this.mSubMenuClippedTopEnd, f2);
            ((RoundFrameLayout) this.mSubMenuRoot).setOverrideOutline(0, convertedFraction, this.mDomain.mSubMenu.width(), convertedFraction + ((int) UIUtil.getConvertedFraction((float) this.mSubMenuClippedBottomStart, (float) this.mSubMenuClippedBottomEnd, f2)), f2);
            View childAt = ((RoundFrameLayout) this.mSubMenuRoot).getChildAt(0);
            if (childAt instanceof ListView) {
                int i = 1;
                while (true) {
                    ListView listView = (ListView) childAt;
                    if (i > listView.getChildCount()) {
                        break;
                    }
                    View childAt2 = listView.getChildAt(i);
                    if (childAt2 != null) {
                        childAt2.setAlpha(f2);
                    }
                    i++;
                }
            }
        }
        View view2 = this.mMainMenuRoot;
        if (view2 instanceof ViewGroup) {
            ((ViewGroup) view2).getChildAt(0).setAlpha(UIUtil.getConvertedFraction(1.0f, this.mMainMenuAlphaPercent, f2));
        }
        this.mMainMenuRoot.setScaleX(UIUtil.getConvertedFraction(1.0f, this.mMainMenuScalePercentX, f2));
        this.mMainMenuRoot.setScaleY(UIUtil.getConvertedFraction(1.0f, this.mMainMenuScalePercentY, f2));
        translateMainMenu(f2, round);
    }

    private void translateMainMenu(float f, int i) {
        if (!this.mDomain.mSubMenu.isEmpty()) {
            PopupMenuDomain popupMenuDomain = this.mDomain;
            int i2 = popupMenuDomain.mMainMenu.top;
            int i3 = this.mMinGapBetweenMainAndSubMenu;
            int i4 = i2 + i3;
            int i5 = popupMenuDomain.mSubMenu.top;
            if (i4 > i5) {
                this.mMainMenuRoot.setTranslationY((float) ((int) UIUtil.getConvertedFraction(0.0f, (float) ((i5 - i3) - i2), f)));
            } else if (i2 + i3 > i5 + i) {
                this.mMainMenuRoot.setTranslationY((float) ((i5 + i) - (i2 + i3)));
            } else {
                this.mMainMenuRoot.setTranslationY(0.0f);
            }
        } else {
            this.mMainMenuRoot.setTranslationY(0.0f);
        }
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public void detach() {
        View view = this.mSubMenuRoot;
        if (view instanceof RoundFrameLayout) {
            view.setTranslationY(0.0f);
            ((RoundFrameLayout) this.mSubMenuRoot).clearOverrideOutline();
        }
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public void setMainMenuView(View view) {
        ensureMainMenuEnterAnimator();
        this.mMainMenuScaleTransitionProgress = 0.0f;
        this.mMainMenuAlphaTransitionProgress = 0.0f;
        super.setMainMenuView(view);
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public void setSubMenuView(View view) {
        ensureSubMenuAnimator();
        if (this.mSubMenuAnimation.isRunning() && this.mSubMenuAnimation.canSkipToEnd()) {
            if (view == this.mSubMenuRoot) {
                this.mSubMenuAnimation.cancel();
            } else {
                this.mSubMenuAnimation.skipToEnd();
            }
        }
        PopupMenuDomain popupMenuDomain = this.mDomain;
        int i = popupMenuDomain.mSubMenuAnchor.top - popupMenuDomain.mSubMenu.top;
        this.mSubMenuTranslateStart = i;
        if (!popupMenuDomain.mSubMenuAnchorIsFirstItem) {
            this.mSubMenuTranslateStart = i - this.mMenuInnerPaddingVertical;
        }
        this.mSubMenuTranslateEnd = 0;
        super.setSubMenuView(view);
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public void startMainMenuEnter(boolean z) {
        if (this.mMainMenuRoot != null) {
            this.mRootView.setTranslationY(0.0f);
            this.mRootView.setPivotX((float) this.mDomain.getMainMenuEnterPivotX());
            this.mRootView.setPivotY((float) this.mDomain.getMainMenuEnterPivotY());
            BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener = this.mMenuStateChangedListener;
            if (onMenuStateChangedListener != null) {
                onMenuStateChangedListener.onMainMenuStartToEnter();
            }
            this.mMainMenuScaleAnimation.getSpring().setResponse(0.35f);
            this.mMainMenuScaleAnimation.getSpring().setBounce(0.2f);
            this.mMainMenuScaleAnimation.setStartValue(this.mMainMenuScaleTransitionProgress);
            this.mMainMenuScaleAnimation.animateToFinalPosition(10000.0f);
            if (!z && this.mMainMenuScaleAnimation.canSkipToEnd()) {
                this.mMainMenuScaleAnimation.skipToEnd();
            }
            this.mMainMenuAlphaAnimation.getSpring().setResponse(0.35f);
            this.mMainMenuAlphaAnimation.getSpring().setBounce(0.2f);
            this.mMainMenuAlphaAnimation.setStartValue(this.mMainMenuAlphaTransitionProgress);
            this.mMainMenuAlphaAnimation.animateToFinalPosition(10000.0f);
            if (!z && this.mMainMenuAlphaAnimation.canSkipToEnd()) {
                this.mMainMenuAlphaAnimation.skipToEnd();
                return;
            }
            return;
        }
        Log.w(TAG, "No main menu root view! Set a main menu view before starting animation!");
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public void startMainMenuExit(boolean z) {
        if (this.mMainMenuRoot != null) {
            BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener = this.mMenuStateChangedListener;
            if (onMenuStateChangedListener != null) {
                onMenuStateChangedListener.onMainMenuStartToExit();
            }
            this.mMainMenuScaleAnimation.getSpring().setResponse(0.3f);
            this.mMainMenuScaleAnimation.getSpring().setBounce(0.0f);
            this.mMainMenuScaleAnimation.setStartValue(this.mMainMenuScaleTransitionProgress);
            this.mMainMenuScaleAnimation.animateToFinalPosition(0.0f);
            if (!z && this.mMainMenuScaleAnimation.canSkipToEnd()) {
                this.mMainMenuScaleAnimation.skipToEnd();
            }
            this.mMainMenuAlphaAnimation.getSpring().setResponse(0.25f);
            this.mMainMenuAlphaAnimation.getSpring().setBounce(0.0f);
            this.mMainMenuAlphaAnimation.setStartValue(this.mMainMenuAlphaTransitionProgress);
            this.mMainMenuAlphaAnimation.animateToFinalPosition(0.0f);
            if (!z && this.mMainMenuAlphaAnimation.canSkipToEnd()) {
                this.mMainMenuAlphaAnimation.skipToEnd();
                return;
            }
            return;
        }
        Log.w(TAG, "No main menu root view! Set a main menu view before starting animation!");
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public void startSubMenuEnter(boolean z) {
        if (this.mMainMenuRoot == null) {
            Log.e(TAG, "No main menu view! Add a main menu view before showing sub menu!");
        } else if (this.mSubMenuRoot != null) {
            configMainMenuAnimationPropertiesForSubMenuEnter();
            configSubMenuAnimationPropertiesForSubMenuEnter();
            this.mSubMenuAnimation.setStartValue(this.mSubMenuTransitionProgress);
            this.mSubMenuAnimation.animateToFinalPosition(10000.0f);
            if (!z && this.mSubMenuAnimation.canSkipToEnd()) {
                this.mSubMenuAnimation.skipToEnd();
            }
        } else {
            Log.w(TAG, "No sub menu root view! Set a sub menu view before starting animation!");
        }
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public void startSubMenuExit(boolean z) {
        ensureSubMenuAnimator();
        if (this.mSubMenuAnimation.isRunning()) {
            Log.w(TAG, "Sub menu is exiting!");
        }
        if (this.mSubMenuRoot != null) {
            BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener = this.mMenuStateChangedListener;
            if (onMenuStateChangedListener != null) {
                onMenuStateChangedListener.onSubMenuStartToExit();
            }
            this.mSubMenuAnimation.setStartValue(this.mSubMenuTransitionProgress);
            this.mSubMenuAnimation.animateToFinalPosition(0.0f);
            if (!z && this.mSubMenuAnimation.canSkipToEnd()) {
                this.mSubMenuAnimation.skipToEnd();
                return;
            }
            return;
        }
        Log.w(TAG, "No sub menu root view! Set a sub menu view before starting animation!");
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public void stopAllAnimation() {
        COUISpringAnimation cOUISpringAnimation = this.mMainMenuScaleAnimation;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
            setMainMenuScaleTransitionProgress(0.0f);
            setMainMenuAlphaTransitionProgress(0.0f);
        }
        COUISpringAnimation cOUISpringAnimation2 = this.mSubMenuAnimation;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.cancel();
            setSubMenuTransitionProgress(0.0f);
        }
    }
}
