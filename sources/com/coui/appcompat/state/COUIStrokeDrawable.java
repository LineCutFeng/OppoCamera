package com.coui.appcompat.state;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;

/* loaded from: classes5.dex */
public class COUIStrokeDrawable extends StatefulDrawable {
    private static final float DEFAULT_SPRING_BOUNCE = 0.0f;
    private static final float DEFAULT_SPRING_RESPONSE = 0.3f;
    public static final int TYPE_INNER = 1;
    public static final int TYPE_OUTER = 0;
    private final StateEffectAnimator mFocusAnimator;
    private float mRadiusX;
    private float mRadiusY;
    private final Paint mStrokePaint;
    private Path mStrokePath;
    private RectF mStrokeRect;
    private final Path mClipPath = new Path();
    private boolean mAnimateEnabled = true;
    private StatefulDrawableListener mListener = null;
    private int mStrokeType = 0;

    public COUIStrokeDrawable(Context context) {
        super("COUIStrokeDrawable");
        Paint paint = new Paint(1);
        this.mStrokePaint = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth((float) (context.getResources().getDimensionPixelOffset(R$dimen.default_focus_stroke_radius) * 2));
        StateEffectAnimator stateEffectAnimator = new StateEffectAnimator(this, "focus", 0, COUIContextUtil.getAttrColor(context, R$attr.couiColorFocusOutline));
        this.mFocusAnimator = stateEffectAnimator;
        stateEffectAnimator.setSpringBounce(0.0f);
        stateEffectAnimator.setSpringResponse(0.3f);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (isDrawableEnabled() && this.mFocusAnimator.getCurrentMaskColor() != 0) {
            this.mStrokePaint.setColor(this.mFocusAnimator.getCurrentMaskColor());
            canvas.save();
            Path path = this.mStrokePath;
            if (path != null) {
                if (this.mStrokeType == 1) {
                    canvas.clipPath(path);
                } else {
                    canvas.clipPath(path, Region.Op.DIFFERENCE);
                }
                canvas.drawPath(this.mStrokePath, this.mStrokePaint);
            } else if (this.mStrokeRect != null) {
                this.mClipPath.reset();
                this.mClipPath.addRoundRect(this.mStrokeRect, this.mRadiusX, this.mRadiusY, Path.Direction.CCW);
                if (this.mStrokeType == 1) {
                    canvas.clipPath(this.mClipPath);
                } else {
                    canvas.clipPath(this.mClipPath, Region.Op.DIFFERENCE);
                }
                canvas.drawPath(this.mClipPath, this.mStrokePaint);
            } else {
                Rect bounds = getBounds();
                float max = ((float) Math.max(0, Math.min(bounds.width(), bounds.height()))) / 2.0f;
                this.mClipPath.reset();
                this.mClipPath.addRoundRect((float) bounds.left, (float) bounds.top, (float) bounds.right, (float) bounds.bottom, max, max, Path.Direction.CCW);
                if (this.mStrokeType == 1) {
                    canvas.clipPath(this.mClipPath);
                } else {
                    canvas.clipPath(this.mClipPath, Region.Op.DIFFERENCE);
                }
                canvas.drawPath(this.mClipPath, this.mStrokePaint);
            }
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        StatefulDrawableListener statefulDrawableListener = this.mListener;
        if (statefulDrawableListener != null) {
            statefulDrawableListener.onDrawableUpdate();
        }
    }

    @Override // com.coui.appcompat.state.DrawableStateProxy
    public void onViewStateChanged(int i) {
        float f = 0.0f;
        if (i == 16842910 && !isEnabled()) {
            this.mFocusAnimator.animateToProgress(0.0f, false);
        } else if (isEnabled() && i == 16842908) {
            StateEffectAnimator stateEffectAnimator = this.mFocusAnimator;
            if (isFocused()) {
                f = 10000.0f;
            }
            stateEffectAnimator.animateToProgress(f, this.mAnimateEnabled);
        }
    }

    @Override // com.coui.appcompat.state.IStateEffect
    public void refresh(Context context) {
        this.mFocusAnimator.setEndMaskColor(COUIContextUtil.getAttrColor(context, R$attr.couiColorFocusOutline));
    }

    @Override // com.coui.appcompat.state.IStateEffect
    public void reset() {
        this.mFocusAnimator.animateToProgress(0.0f, false);
    }

    @Override // com.coui.appcompat.state.IStateEffect
    public void setAnimateEnabled(boolean z) {
        this.mAnimateEnabled = z;
    }

    @Override // com.coui.appcompat.state.StatefulDrawable, com.coui.appcompat.state.DrawableStateProxy
    public void setDrawableEnabled(boolean z) {
        super.setDrawableEnabled(z);
        if (!z) {
            this.mFocusAnimator.animateToProgress(0.0f, false);
        }
    }

    public void setFocusStateLocked(boolean z, boolean z2, boolean z3) {
        setStateLocked(DrawableStateProxy.STATE_FOCUSED, z, z2, z3);
    }

    @Override // com.coui.appcompat.state.StatefulDrawable, com.coui.appcompat.state.DrawableStateProxy
    public void setStateLocked(int i, boolean z, boolean z2, boolean z3) {
        float f;
        super.setStateLocked(i, z, z2, z3);
        if (i == 16842908) {
            StateEffectAnimator stateEffectAnimator = this.mFocusAnimator;
            if (z2) {
                f = 10000.0f;
            } else {
                f = 0.0f;
            }
            stateEffectAnimator.animateToProgress(f, z3);
        }
    }

    public void setStatefulDrawableListener(StatefulDrawableListener statefulDrawableListener) {
        this.mListener = statefulDrawableListener;
    }

    public void setStrokePath(Path path) {
        this.mStrokePath = path;
    }

    public void setStrokeRect(RectF rectF, float f, float f2) {
        this.mStrokeRect = rectF;
        this.mRadiusX = f;
        this.mRadiusY = f2;
    }

    public void setStrokeType(int i) {
        this.mStrokeType = i;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
    }
}
