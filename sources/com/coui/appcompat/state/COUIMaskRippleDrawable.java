package com.coui.appcompat.state;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import androidx.annotation.NonNull;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.log.COUILog;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;

/* loaded from: classes5.dex */
public class COUIMaskRippleDrawable extends RippleStatefulDrawable {
    private static final float DEFAULT_SPRING_BOUNCE = 0.0f;
    private static final float DEFAULT_SPRING_RESPONSE = 0.3f;
    private static final int[] PRESS_ENTERED_STATE_SET = {DrawableStateProxy.STATE_ENABLED, DrawableStateProxy.STATE_PRESSED};
    private static final int[] PRESS_EXITED_STATE_SET = {DrawableStateProxy.STATE_ENABLED};
    public static final int RIPPLE_MASK_TYPE_CIRCLE = 0;
    public static final int RIPPLE_MASK_TYPE_CUSTOM_PATH = 1;
    private static final int RIPPLE_RADIUS_AUTO = -1;
    public static final int RIPPLE_TYPE_CHECKBOX_RADIUS = 1;
    public static final int RIPPLE_TYPE_ICON_RADIUS = 0;
    private static final String TAG = "COUIMaskRippleDrawable";
    private static final int U = 34;
    private final StateEffectAnimator mFocusAnimator;
    private final StateEffectAnimator mHoverAnimator;
    private Path mMaskPath;
    private RectF mMaskRect;
    private int mRadius;
    private int mRippleMaskType;
    private final Path mClipPath = new Path();
    private final Paint mPaint = new Paint(1);
    private boolean mAnimateEnabled = true;
    private float mMaskRadiusX = 0.0f;
    private float mMaskRadiusY = 0.0f;
    private final Rect mHostBounds = getBounds();

    public COUIMaskRippleDrawable(Context context) {
        super(TAG);
        int attrColor = COUIContextUtil.getAttrColor(context, R$attr.couiColorPress);
        int i = Build.VERSION.SDK_INT;
        if (i == 34) {
            attrColor = COUIContextUtil.getAttrColor(context, R$attr.couiColorPressBackground);
        } else if (i < 34) {
            attrColor = COUIContextUtil.getAttrColor(context, R$attr.couiColorRipplePressBackground);
        }
        setColor(ColorStateList.valueOf(attrColor));
        setCircleRippleMask(0);
        StateEffectAnimator stateEffectAnimator = new StateEffectAnimator(this, "hover", 0, COUIContextUtil.getAttrColor(context, R$attr.couiColorHover));
        this.mHoverAnimator = stateEffectAnimator;
        StateEffectAnimator stateEffectAnimator2 = new StateEffectAnimator(this, "focus", 0, COUIContextUtil.getAttrColor(context, R$attr.couiColorFocus));
        this.mFocusAnimator = stateEffectAnimator2;
        stateEffectAnimator.setSpringBounce(0.0f);
        stateEffectAnimator.setSpringResponse(0.3f);
        stateEffectAnimator2.setSpringBounce(0.0f);
        stateEffectAnimator2.setSpringResponse(0.3f);
    }

    private void clipPathOrRect(Canvas canvas) {
        Path path = this.mMaskPath;
        if (path != null) {
            canvas.clipPath(path);
        } else if (this.mMaskRect != null) {
            this.mClipPath.reset();
            this.mClipPath.addRoundRect(this.mMaskRect, this.mMaskRadiusX, this.mMaskRadiusY, Path.Direction.CCW);
            canvas.clipPath(this.mClipPath);
        } else {
            Rect bounds = getBounds();
            float max = ((float) Math.max(0, Math.min(bounds.width(), bounds.height()))) / 2.0f;
            this.mClipPath.reset();
            this.mClipPath.addRoundRect((float) bounds.left, (float) bounds.top, (float) bounds.right, (float) bounds.bottom, max, max, Path.Direction.CCW);
            canvas.clipPath(this.mClipPath);
        }
    }

    private void drawPathOrRect(Canvas canvas) {
        int i = this.mRippleMaskType;
        if (i == 0) {
            canvas.drawCircle((float) this.mHostBounds.centerX(), (float) this.mHostBounds.centerY(), (float) this.mRadius, this.mPaint);
        } else if (i == 1) {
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
            float max = ((float) Math.max(0, Math.min(bounds.width(), bounds.height()))) / 2.0f;
            canvas.drawRoundRect((float) bounds.left, (float) bounds.top, (float) bounds.right, (float) bounds.bottom, max, max, this.mPaint);
        }
    }

    public static int getMaskRippleRadiusByType(Context context, int i) {
        if (i == 0) {
            return context.getResources().getDimensionPixelOffset(R$dimen.icon_ripple_bg_radius);
        }
        if (i == 1) {
            return context.getResources().getDimensionPixelOffset(R$dimen.checkbox_ripple_bg_radius);
        }
        COUILog.e(TAG, "wrong mask type!");
        return 0;
    }

    private void setRadiusCompat(int i) {
        setRadius(i);
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (isDrawableEnabled()) {
            if (this.mRippleMaskType == 1) {
                canvas.save();
                clipPathOrRect(canvas);
            }
            if (this.mHoverAnimator.getCurrentMaskColor() != 0) {
                this.mPaint.setColor(this.mHoverAnimator.getCurrentMaskColor());
                drawPathOrRect(canvas);
            }
            if (this.mFocusAnimator.getCurrentMaskColor() != 0) {
                this.mPaint.setColor(this.mFocusAnimator.getCurrentMaskColor());
                drawPathOrRect(canvas);
            }
            super.draw(canvas);
            if (this.mRippleMaskType == 1) {
                canvas.restore();
            }
        }
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        this.mDrawableStateManager.onStateChange(iArr);
        return false;
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public void onViewStateChanged(int i) {
        if (isEnabled()) {
            float f = 10000.0f;
            if (i == 16842908 && !isStateLocked(DrawableStateProxy.STATE_FOCUSED)) {
                StateEffectAnimator stateEffectAnimator = this.mFocusAnimator;
                if (!isFocused()) {
                    f = 0.0f;
                }
                stateEffectAnimator.animateToProgress(f, this.mAnimateEnabled);
            } else if (i == 16843623 && !isStateLocked(DrawableStateProxy.STATE_HOVERED)) {
                StateEffectAnimator stateEffectAnimator2 = this.mHoverAnimator;
                if (!isHovered()) {
                    f = 0.0f;
                }
                stateEffectAnimator2.animateToProgress(f, this.mAnimateEnabled);
            } else if (i == 16842919) {
                boolean isPressed = isPressed();
                int i2 = DrawableStateProxy.STATE_ENABLED;
                if (isPressed) {
                    int[] iArr = PRESS_ENTERED_STATE_SET;
                    if (!isEnabled()) {
                        i2 = -16842910;
                    }
                    iArr[0] = i2;
                    super.onStateChange(iArr);
                } else {
                    int[] iArr2 = PRESS_EXITED_STATE_SET;
                    if (!isEnabled()) {
                        i2 = -16842910;
                    }
                    iArr2[0] = i2;
                    super.onStateChange(iArr2);
                }
                invalidateSelf();
            }
        }
    }

    @Override // com.coui.appcompat.state.IStateEffect
    public void refresh(Context context) {
        this.mHoverAnimator.setEndMaskColor(COUIContextUtil.getAttrColor(context, R$attr.couiColorHover));
        this.mFocusAnimator.setEndMaskColor(COUIContextUtil.getAttrColor(context, R$attr.couiColorFocus));
        int attrColor = COUIContextUtil.getAttrColor(context, R$attr.couiColorPress);
        int i = Build.VERSION.SDK_INT;
        if (i == 34) {
            attrColor = COUIContextUtil.getAttrColor(context, R$attr.couiColorPressBackground);
        } else if (i < 34) {
            attrColor = COUIContextUtil.getAttrColor(context, R$attr.couiColorRipplePressBackground);
        }
        setColor(ColorStateList.valueOf(attrColor));
    }

    @Override // com.coui.appcompat.state.IStateEffect
    public void reset() {
        this.mHoverAnimator.animateToProgress(0.0f, false);
        this.mFocusAnimator.animateToProgress(0.0f, false);
    }

    @Override // com.coui.appcompat.state.IStateEffect
    public void setAnimateEnabled(boolean z) {
        this.mAnimateEnabled = z;
    }

    public void setCircleRippleMask(int i) {
        if (i < 0) {
            COUILog.e(TAG, "radius should larger than 0!");
            return;
        }
        this.mRippleMaskType = 0;
        setRadiusCompat(i);
        this.mRadius = i;
    }

    public void setCustomRippleMask() {
        this.mRippleMaskType = 1;
        setRadiusCompat(-1);
    }

    public void setFocusStateLocked(boolean z, boolean z2, boolean z3) {
        setStateLocked(DrawableStateProxy.STATE_FOCUSED, z, z2, z3);
    }

    public void setHoverStateLocked(boolean z, boolean z2, boolean z3) {
        setStateLocked(DrawableStateProxy.STATE_HOVERED, z, z2, z3);
    }

    public void setMaskPath(Path path) {
        this.mMaskPath = path;
    }

    public void setMaskRect(RectF rectF, float f, float f2) {
        this.mMaskRect = rectF;
        this.mMaskRadiusX = f;
        this.mMaskRadiusY = f2;
    }

    @Override // com.coui.appcompat.state.RippleStatefulDrawable, com.coui.appcompat.state.DrawableStateProxy
    public void setStateLocked(int i, boolean z, boolean z2, boolean z3) {
        float f;
        super.setStateLocked(i, z, z2, z3);
        if (i == 16842919) {
            COUILog.w(TAG, "Lock state press in COUIMaskRippleDrawable is not allowed!");
        }
        float f2 = 10000.0f;
        if (i == 16843623) {
            StateEffectAnimator stateEffectAnimator = this.mHoverAnimator;
            if (z2) {
                f = 10000.0f;
            } else {
                f = 0.0f;
            }
            stateEffectAnimator.animateToProgress(f, z3);
        }
        if (i == 16842908) {
            StateEffectAnimator stateEffectAnimator2 = this.mFocusAnimator;
            if (!z2) {
                f2 = 0.0f;
            }
            stateEffectAnimator2.animateToProgress(f2, z3);
        }
    }
}
