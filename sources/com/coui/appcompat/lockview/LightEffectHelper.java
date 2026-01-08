package com.coui.appcompat.lockview;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.view.View;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.aiunit.vision.xj2;

/* loaded from: classes5.dex */
class LightEffectHelper {
    private static final float APPEAR_SPRING_RESPONSE = 0.3f;
    private static final float DEFAULT_ALPHA_VALUE = 255.0f;
    private static final float DEFAULT_DELAY_PERCENT = 0.6f;
    private static final float DEFAULT_SPRING_RESPONSE = 0.3f;
    private static final float DISAPPEAR_SPRING_RESPONSE = 0.6f;
    private LightEffectHelperCallback mCallback;
    private float mInnerLightAlpha;
    private COUISpringAnimation mInnerLightAnimator;
    private float mInnerLightRadius;
    private RadialGradient mInnerLightShader;
    private float mOuterLightAlpha;
    private COUISpringAnimation mOuterLightAnimator;
    private float mOuterLightRadiusEnd;
    private float mOuterLightRadiusStart;
    private RadialGradient mOuterLightShader;
    private final Matrix mRadialMatrix;
    private final View mTargetView;

    public LightEffectHelper(View view) {
        this(view, 0.0f, 0.0f, null, null);
    }

    private void ensureLightEffectAnimator() {
        if (this.mInnerLightAnimator == null) {
            COUISpringForce a2 = xj2.a(0.0f, 0.3f);
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder(this.mInnerLightAlpha));
            this.mInnerLightAnimator = cOUISpringAnimation;
            cOUISpringAnimation.setSpring(a2);
            this.mInnerLightAnimator.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.coui.appcompat.lockview.a
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
                public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                    LightEffectHelper.this.lambda$ensureLightEffectAnimator$0(cOUIDynamicAnimation, f, f2);
                }
            });
        }
        if (this.mOuterLightAnimator == null) {
            COUISpringForce a3 = xj2.a(0.0f, 0.3f);
            COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(new FloatValueHolder(this.mOuterLightAlpha));
            this.mOuterLightAnimator = cOUISpringAnimation2;
            cOUISpringAnimation2.setSpring(a3);
            this.mOuterLightAnimator.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.coui.appcompat.lockview.b
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
                public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                    LightEffectHelper.this.lambda$ensureLightEffectAnimator$1(cOUIDynamicAnimation, f, f2);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureLightEffectAnimator$0(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        this.mInnerLightAlpha = f;
        LightEffectHelperCallback lightEffectHelperCallback = this.mCallback;
        if (lightEffectHelperCallback != null) {
            lightEffectHelperCallback.onInnerLightUpdate(f);
        }
        View view = this.mTargetView;
        if (view != null) {
            view.invalidate();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureLightEffectAnimator$1(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        this.mOuterLightAlpha = f;
        View view = this.mTargetView;
        if (view != null) {
            view.invalidate();
        }
    }

    public void drawLightEffect(Canvas canvas, float f, Path path, Paint paint, float f2, float f3) {
        if (paint != null && this.mInnerLightShader != null && this.mOuterLightShader != null) {
            float f4 = this.mOuterLightRadiusEnd;
            float f5 = this.mOuterLightRadiusStart;
            float f6 = (((this.mOuterLightAlpha / 255.0f) * (f4 - f5)) + f5) / f4;
            this.mRadialMatrix.reset();
            this.mRadialMatrix.setScale(f6, f6, f2, f3);
            this.mOuterLightShader.setLocalMatrix(this.mRadialMatrix);
            paint.setShader(this.mOuterLightShader);
            paint.setAlpha((int) this.mOuterLightAlpha);
            paint.setBlendMode(BlendMode.LIGHTEN);
            canvas.drawPath(path, paint);
            this.mRadialMatrix.reset();
            this.mRadialMatrix.setScale(f, f, f2, f3);
            this.mInnerLightShader.setLocalMatrix(this.mRadialMatrix);
            paint.setShader(this.mInnerLightShader);
            paint.setAlpha((int) this.mInnerLightAlpha);
            canvas.drawCircle(f2, f3, this.mInnerLightRadius * f, paint);
        }
    }

    public void executeLightEffectAnimator(boolean z) {
        float f;
        float f2;
        ensureLightEffectAnimator();
        COUISpringAnimation cOUISpringAnimation = this.mInnerLightAnimator;
        float f3 = 255.0f;
        if (z) {
            f = 255.0f;
        } else {
            f = 0.0f;
        }
        cOUISpringAnimation.animateToFinalPosition(f);
        COUISpringForce spring = this.mOuterLightAnimator.getSpring();
        if (z) {
            f2 = 0.3f;
        } else {
            f2 = 0.6f;
        }
        spring.setResponse(f2);
        COUISpringAnimation cOUISpringAnimation2 = this.mOuterLightAnimator;
        if (!z) {
            f3 = 0.0f;
        }
        cOUISpringAnimation2.animateToFinalPosition(f3);
    }

    public void setCallback(LightEffectHelperCallback lightEffectHelperCallback) {
        this.mCallback = lightEffectHelperCallback;
    }

    public void updateLightShaderConfig(float f, float f2, RadialGradient radialGradient, RadialGradient radialGradient2) {
        this.mInnerLightRadius = f;
        this.mOuterLightRadiusStart = 0.6f * f2;
        this.mOuterLightRadiusEnd = f2;
        this.mInnerLightShader = radialGradient;
        this.mOuterLightShader = radialGradient2;
    }

    public LightEffectHelper(View view, float f, float f2, RadialGradient radialGradient, RadialGradient radialGradient2) {
        this.mTargetView = view;
        this.mRadialMatrix = new Matrix();
        this.mInnerLightRadius = f;
        this.mOuterLightRadiusStart = 0.6f * f2;
        this.mOuterLightRadiusEnd = f2;
        this.mInnerLightShader = radialGradient;
        this.mOuterLightShader = radialGradient2;
    }

    /* loaded from: classes5.dex */
    public interface LightEffectHelperCallback {
        default void onInnerLightUpdate(float f) {
        }
    }
}
