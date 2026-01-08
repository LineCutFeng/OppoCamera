package com.coui.appcompat.poplist;

import android.util.Log;
import android.view.View;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.poplist.BasePopupMenuAnimationController;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.aiunit.vision.xj2;

/* access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class DefaultScreenAnimationController extends BasePopupMenuAnimationController {
    private static final float DEFAULT_ALPHA = 1.0f;
    private static final float DEFAULT_SCALE = 1.0f;
    private static final float MIN_ALPHA = 0.1f;
    private static final String TAG = "PopupMenuAnimCtrl-D";
    private COUISpringAnimation mMainMenuAlphaAnimation;
    private COUISpringAnimation mMainMenuScaleAnimation;
    private COUISpringAnimation mSubMenuAnimation;
    private static final FloatPropertyCompat<DefaultScreenAnimationController> SUB_MENU_TRANSITION = new FloatPropertyCompat<DefaultScreenAnimationController>("subMenuTransition") { // from class: com.coui.appcompat.poplist.DefaultScreenAnimationController.1
        public float getValue(DefaultScreenAnimationController defaultScreenAnimationController) {
            return defaultScreenAnimationController.getSubMenuTransitionProgress();
        }

        public void setValue(DefaultScreenAnimationController defaultScreenAnimationController, float f) {
            defaultScreenAnimationController.setSubMenuTransitionProgress(f);
        }
    };
    private static final FloatPropertyCompat<DefaultScreenAnimationController> MAIN_MENU_SCALE_TRANSITION = new FloatPropertyCompat<DefaultScreenAnimationController>("mainMenuScaleTransition") { // from class: com.coui.appcompat.poplist.DefaultScreenAnimationController.2
        public float getValue(DefaultScreenAnimationController defaultScreenAnimationController) {
            return defaultScreenAnimationController.getMainMenuScaleTransitionProgress();
        }

        public void setValue(DefaultScreenAnimationController defaultScreenAnimationController, float f) {
            defaultScreenAnimationController.setMainMenuScaleTransitionProgress(f);
        }
    };
    private static final FloatPropertyCompat<DefaultScreenAnimationController> MAIN_MENU_ALPHA_TRANSITION = new FloatPropertyCompat<DefaultScreenAnimationController>("mainMenuAlphaTransition") { // from class: com.coui.appcompat.poplist.DefaultScreenAnimationController.3
        public float getValue(DefaultScreenAnimationController defaultScreenAnimationController) {
            return defaultScreenAnimationController.getMainMenuAlphaTransitionProgress();
        }

        public void setValue(DefaultScreenAnimationController defaultScreenAnimationController, float f) {
            defaultScreenAnimationController.setMainMenuAlphaTransitionProgress(f);
        }
    };
    private final COUIDynamicAnimation.OnAnimationEndListener mMainMenuAnimationEndListener = new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.poplist.e
        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
            DefaultScreenAnimationController.this.lambda$new$0(cOUIDynamicAnimation, z, f, f2);
        }
    };
    private final COUIDynamicAnimation.OnAnimationEndListener mSubMenuAnimationEndListener = new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.poplist.f
        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
            DefaultScreenAnimationController.this.lambda$new$1(cOUIDynamicAnimation, z, f, f2);
        }
    };
    private float mMainMenuScaleTransitionProgress = 0.0f;
    private float mMainMenuAlphaTransitionProgress = 0.0f;
    private float mSubMenuTransitionProgress = 0.0f;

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
        View view = this.mSubMenuRoot;
        if (view != null) {
            int i = 0;
            if (view.getVisibility() != 0) {
                this.mSubMenuRoot.setVisibility(0);
            }
            float convertedFraction = UIUtil.getConvertedFraction(0.0f, 1.0f, f2);
            View view2 = this.mSubMenuRoot;
            if ((view2 instanceof RoundFrameLayout) && ((RoundFrameLayout) view2).getUseBackgroundBlur()) {
                View view3 = this.mSubMenuRoot;
                if (convertedFraction <= 0.1f) {
                    i = 8;
                }
                view3.setVisibility(i);
            }
            this.mSubMenuRoot.setAlpha(convertedFraction);
            this.mSubMenuRoot.setScaleX(UIUtil.getConvertedFraction(0.0f, 1.0f, f2));
            this.mSubMenuRoot.setScaleY(UIUtil.getConvertedFraction(0.0f, 1.0f, f2));
        }
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public void detach() {
        View view = this.mSubMenuRoot;
        if (view instanceof RoundFrameLayout) {
            view.setAlpha(1.0f);
            this.mSubMenuRoot.setScaleX(1.0f);
            this.mSubMenuRoot.setScaleY(1.0f);
        }
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public void setMainMenuView(View view) {
        this.mMainMenuScaleTransitionProgress = 0.0f;
        this.mMainMenuAlphaTransitionProgress = 0.0f;
        super.setMainMenuView(view);
        ensureMainMenuEnterAnimator();
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public void setSubMenuView(View view) {
        ensureSubMenuAnimator();
        if (this.mSubMenuAnimation.isRunning() && this.mSubMenuAnimation.canSkipToEnd()) {
            this.mSubMenuAnimation.cancel();
        }
        super.setSubMenuView(view);
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public void startMainMenuEnter(boolean z) {
        if (this.mMainMenuRoot != null) {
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
            this.mRootView.setPivotX((float) this.mDomain.getMainMenuEnterPivotX());
            this.mRootView.setPivotY((float) this.mDomain.getMainMenuEnterPivotY());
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
            BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener = this.mMenuStateChangedListener;
            if (onMenuStateChangedListener != null) {
                onMenuStateChangedListener.onSubMenuStartToEnter();
            }
            this.mSubMenuRoot.setPivotX((float) this.mDomain.getSubMenuEnterPivotX());
            this.mSubMenuRoot.setPivotY((float) this.mDomain.getSubMenuEnterPivotY());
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
        if (this.mMainMenuRoot == null) {
            Log.e(TAG, "No main menu view! Add a main menu view before showing sub menu!");
        } else if (this.mSubMenuRoot != null) {
            BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener = this.mMenuStateChangedListener;
            if (onMenuStateChangedListener != null) {
                onMenuStateChangedListener.onSubMenuStartToExit();
            }
            ensureSubMenuAnimator();
            this.mSubMenuAnimation.setStartValue(this.mSubMenuTransitionProgress);
            this.mSubMenuAnimation.animateToFinalPosition(0.0f);
            if (!z && this.mSubMenuAnimation.canSkipToEnd()) {
                this.mSubMenuAnimation.skipToEnd();
            }
        } else {
            Log.w(TAG, "No sub menu root view! Set a sub menu view before starting animation!");
        }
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
