package com.coui.appcompat.bottomfloatingtoolbar;

import android.graphics.RectF;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.bottomfloatingtoolbar.COUIBottomFloatingToolbar;
import com.coui.appcompat.bottomfloatingtoolbar.MenuViewAnimatorImpl;
import com.oplus.aiunit.vision.cyc;

/* loaded from: classes5.dex */
public class MenuViewAnimatorImpl implements IBottomFloatingToolbarMenuViewAnimator {
    private static final float DEFAULT_HORIZONTAL_SPRING_BOUNCE = 0.4f;
    private static final float DEFAULT_HORIZONTAL_SPRING_RESPONSE = 0.5f;
    private static final float DEFAULT_SCALE_SPRING_BOUNCE = 0.4f;
    private static final float DEFAULT_SCALE_SPRING_RESPONSE = 0.5f;
    private static final float DEFAULT_SPRING_ANIMATION_RANGE = 10000.0f;
    private static final float HIDE_SCALE_SPRING_BOUNCE = 0.0f;
    private static final float HIDE_SCALE_SPRING_RESPONSE = 0.25f;
    private static final String TAG = "MenuViewAnimatorImpl";
    private boolean mAttached;
    private COUIBottomFloatingToolbar.InternalActionAnimationCounter mCounter;
    private COUISpringAnimation mHorizontalAnimation;
    private final COUIBottomFloatingToolbarMenuView mHost;
    private COUISpringAnimation mScaleAnimation;
    private final RectF mDrawingBounds = new RectF();
    private final RectF mRealBounds = new RectF();
    private boolean mNotHorizontalAnim = true;
    private float mScale = 0.0f;

    /* loaded from: classes5.dex */
    public interface GetPropertyCall<T extends MenuViewAnimatorImpl> {
        float get(T t);
    }

    /* loaded from: classes5.dex */
    public interface SetPropertyCall<T extends MenuViewAnimatorImpl> {
        void set(T t, float f);
    }

    public MenuViewAnimatorImpl(COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView) {
        this.mHost = cOUIBottomFloatingToolbarMenuView;
        initAnimation();
    }

    private COUISpringAnimation createSpringAnimation(@NonNull String str, @NonNull COUISpringForce cOUISpringForce, @NonNull final GetPropertyCall<MenuViewAnimatorImpl> getPropertyCall, @NonNull final SetPropertyCall<MenuViewAnimatorImpl> setPropertyCall, COUIDynamicAnimation.OnAnimationUpdateListener onAnimationUpdateListener, COUIDynamicAnimation.OnAnimationEndListener onAnimationEndListener) {
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(this, new FloatPropertyCompat<MenuViewAnimatorImpl>(str) { // from class: com.coui.appcompat.bottomfloatingtoolbar.MenuViewAnimatorImpl.1
            public float getValue(MenuViewAnimatorImpl menuViewAnimatorImpl) {
                return getPropertyCall.get(menuViewAnimatorImpl);
            }

            public void setValue(MenuViewAnimatorImpl menuViewAnimatorImpl, float f) {
                setPropertyCall.set(menuViewAnimatorImpl, f);
            }
        });
        cOUISpringAnimation.setSpring(cOUISpringForce);
        if (onAnimationUpdateListener != null) {
            cOUISpringAnimation.addUpdateListener(onAnimationUpdateListener);
        }
        if (onAnimationEndListener != null) {
            cOUISpringAnimation.addEndListener(onAnimationEndListener);
        }
        return cOUISpringAnimation;
    }

    private void doHorizontalAnim(final int i) {
        this.mHost.setX(this.mDrawingBounds.left);
        this.mHost.setLayoutAnimation(new Runnable() { // from class: com.coui.appcompat.bottomfloatingtoolbar.MenuViewAnimatorImpl.2
            @Override // java.lang.Runnable
            public void run() {
                ViewParent parent = MenuViewAnimatorImpl.this.mHost.getParent();
                if (parent instanceof COUIBottomFloatingToolbar) {
                    MenuViewAnimatorImpl.this.mCounter = ((COUIBottomFloatingToolbar) parent).getAnimationCounter();
                }
                if (!MenuViewAnimatorImpl.this.mHorizontalAnimation.isRunning() && MenuViewAnimatorImpl.this.mCounter != null) {
                    MenuViewAnimatorImpl.this.mCounter.setAnimIncrement(true);
                }
                MenuViewAnimatorImpl.this.mHorizontalAnimation.setStartValue(MenuViewAnimatorImpl.this.mDrawingBounds.left);
                MenuViewAnimatorImpl.this.mHorizontalAnimation.animateToFinalPosition((float) i);
                MenuViewAnimatorImpl.this.mNotHorizontalAnim = false;
            }
        });
    }

    /* access modifiers changed from: private */
    public float getHorizontal() {
        return this.mDrawingBounds.left;
    }

    /* access modifiers changed from: private */
    public float getScale() {
        return this.mScale * 10000.0f;
    }

    private void handleMenuHide(float f) {
        if (f == 0.0f) {
            this.mHost.unbindController();
            ViewParent parent = this.mHost.getParent();
            if (parent instanceof COUIBottomFloatingToolbar) {
                ((COUIBottomFloatingToolbar) parent).endMenuViewTransition(this.mHost);
            }
            this.mRealBounds.setEmpty();
            this.mDrawingBounds.setEmpty();
        }
    }

    private void initAnimation() {
        this.mHorizontalAnimation = createSpringAnimation("horizontal", new COUISpringForce().setResponse(0.5f).setBounce(0.4f), new b(), new c(), null, new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.oplus.aiunit.vision.ayc
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                MenuViewAnimatorImpl.this.lambda$initAnimation$0(cOUIDynamicAnimation, z, f, f2);
            }
        });
        this.mScaleAnimation = createSpringAnimation("scale", new COUISpringForce().setResponse(0.5f).setBounce(0.4f), new d(), new e(), null, new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.oplus.aiunit.vision.byc
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                MenuViewAnimatorImpl.this.lambda$initAnimation$1(cOUIDynamicAnimation, z, f, f2);
            }
        });
    }

    private void invalidateParent() {
        if (this.mHost.getParent() instanceof View) {
            ((View) this.mHost.getParent()).invalidate();
        }
    }

    private boolean isBoundsChange(float f, int i, int i2) {
        if (!isCenterChange(f) || !isLeftChange(i) || !isRightChange(i2)) {
            return false;
        }
        return true;
    }

    private boolean isCenterChange(float f) {
        if (this.mRealBounds.centerX() == f || this.mDrawingBounds.centerX() == f) {
            return false;
        }
        return true;
    }

    private boolean isLeftChange(int i) {
        float f = (float) i;
        if (this.mRealBounds.left == f || this.mDrawingBounds.left == f) {
            return false;
        }
        return true;
    }

    private boolean isRightChange(int i) {
        float f = (float) i;
        if (this.mRealBounds.right == f || this.mDrawingBounds.right == f) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$initAnimation$0(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        COUIBottomFloatingToolbar.InternalActionAnimationCounter internalActionAnimationCounter = this.mCounter;
        if (internalActionAnimationCounter != null) {
            internalActionAnimationCounter.setAnimDecrement(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$initAnimation$1(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        handleMenuHide(f);
        COUIBottomFloatingToolbar.InternalActionAnimationCounter internalActionAnimationCounter = this.mCounter;
        if (internalActionAnimationCounter != null) {
            internalActionAnimationCounter.setAnimDecrement(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$updateAttachState$2(boolean z) {
        float f;
        float f2;
        COUIBottomFloatingToolbar.InternalActionAnimationCounter internalActionAnimationCounter;
        if (!this.mScaleAnimation.isRunning() && (internalActionAnimationCounter = this.mCounter) != null) {
            internalActionAnimationCounter.setAnimIncrement(true);
        }
        COUISpringForce spring = this.mScaleAnimation.getSpring();
        if (z) {
            f = 0.5f;
        } else {
            f = 0.25f;
        }
        spring.setResponse(f);
        COUISpringForce spring2 = this.mScaleAnimation.getSpring();
        float f3 = 0.0f;
        if (z) {
            f2 = 0.4f;
        } else {
            f2 = 0.0f;
        }
        spring2.setBounce(f2);
        this.mScaleAnimation.setStartValue(this.mHost.getScaleX() * 10000.0f);
        COUISpringAnimation cOUISpringAnimation = this.mScaleAnimation;
        if (z) {
            f3 = 10000.0f;
        }
        cOUISpringAnimation.animateToFinalPosition(f3);
    }

    /* access modifiers changed from: private */
    public void setHorizontal(float f) {
        RectF rectF = this.mDrawingBounds;
        rectF.offsetTo(f, rectF.top);
        this.mHost.setX(this.mDrawingBounds.left);
        invalidateParent();
    }

    /* access modifiers changed from: private */
    public void setScale(float f) {
        this.mScale = f / 10000.0f;
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView = this.mHost;
        cOUIBottomFloatingToolbarMenuView.setPivotX(((float) cOUIBottomFloatingToolbarMenuView.getWidth()) / 2.0f);
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView2 = this.mHost;
        cOUIBottomFloatingToolbarMenuView2.setPivotY(((float) cOUIBottomFloatingToolbarMenuView2.getHeight()) / 2.0f);
        this.mHost.setScaleX(this.mScale);
        this.mHost.setScaleY(this.mScale);
    }

    public void cancelHorizontalAnim() {
        if (this.mHorizontalAnimation.isRunning()) {
            this.mHorizontalAnimation.cancel();
            setHorizontal(this.mRealBounds.left);
        }
    }

    public void cancelMenuAnim() {
        cancelHorizontalAnim();
        cancelScaleAnim();
    }

    public void cancelScaleAnim() {
        float f;
        if (this.mScaleAnimation.isRunning()) {
            this.mScaleAnimation.cancel();
            if (this.mAttached) {
                f = 10000.0f;
            } else {
                f = 0.0f;
            }
            setScale(f);
            handleMenuHide(f);
        }
    }

    public RectF getDrawingBounds() {
        return this.mDrawingBounds;
    }

    public boolean getNotHorizontalAnim() {
        return this.mNotHorizontalAnim;
    }

    public RectF getRealBounds() {
        return this.mRealBounds;
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarMenuViewAnimator
    public void unbindController() {
        this.mRealBounds.setEmpty();
        this.mDrawingBounds.setEmpty();
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarMenuViewAnimator
    public void updateAttachState(boolean z, boolean z2) {
        float f;
        this.mAttached = z;
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView = this.mHost;
        cOUIBottomFloatingToolbarMenuView.setPivotX(((float) cOUIBottomFloatingToolbarMenuView.getWidth()) / 2.0f);
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView2 = this.mHost;
        cOUIBottomFloatingToolbarMenuView2.setPivotY(((float) cOUIBottomFloatingToolbarMenuView2.getHeight()) / 2.0f);
        if (z2) {
            ViewParent parent = this.mHost.getParent();
            if (parent instanceof COUIBottomFloatingToolbar) {
                this.mCounter = ((COUIBottomFloatingToolbar) parent).getAnimationCounter();
            }
            this.mHost.ensureItemViewAnimatorImpl();
            this.mHost.setAttachAnimation(new cyc(0, this, z));
            return;
        }
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView3 = this.mHost;
        float f2 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        cOUIBottomFloatingToolbarMenuView3.setScaleX(f);
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView4 = this.mHost;
        if (!z) {
            f2 = 0.0f;
        }
        cOUIBottomFloatingToolbarMenuView4.setScaleY(f2);
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarMenuViewAnimator
    public void updateRealBounds(int i, int i2, int i3, int i4, boolean z) {
        this.mNotHorizontalAnim = true;
        RectF rectF = this.mRealBounds;
        float f = (float) i;
        if (rectF.left == f && rectF.top == ((float) i2) && rectF.right == ((float) i3) && rectF.bottom == ((float) i4)) {
            this.mHost.mLayoutAnim = true;
            return;
        }
        float f2 = ((float) (i + i3)) / 2.0f;
        if (!rectF.isEmpty()) {
            COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView = this.mHost;
            if (cOUIBottomFloatingToolbarMenuView.mLayoutAnim) {
                ViewParent parent = cOUIBottomFloatingToolbarMenuView.getParent();
                boolean z2 = false;
                if ((parent instanceof COUIBottomFloatingToolbar) && ((COUIBottomFloatingToolbar) parent).getGroupAlignStyle() == 1) {
                    z2 = true;
                }
                if (z2 && z) {
                    doHorizontalAnim(i);
                } else if (z && isBoundsChange(f2, i, i3)) {
                    doHorizontalAnim(i);
                }
            } else {
                this.mDrawingBounds.set(f, (float) i2, (float) i3, (float) i4);
            }
        } else {
            this.mDrawingBounds.set(f, (float) i2, (float) i3, (float) i4);
        }
        this.mRealBounds.set(f, (float) i2, (float) i3, (float) i4);
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView2 = this.mHost;
        cOUIBottomFloatingToolbarMenuView2.mLayoutAnim = true;
        if (!cOUIBottomFloatingToolbarMenuView2.mDoItemAnimation) {
            cOUIBottomFloatingToolbarMenuView2.setRight((int) this.mRealBounds.right);
        }
    }
}
