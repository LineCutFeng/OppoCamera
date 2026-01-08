package com.coui.appcompat.cardview;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.oplus.graphics.OplusOutline;
import com.oplus.graphics.OplusOutlineAdapter;

/* access modifiers changed from: package-private */
@RequiresApi(21)
/* loaded from: classes5.dex */
public class RoundRectDrawable extends Drawable {
    private ColorStateList mBackground;
    private final RectF mBoundsF;
    private final Rect mBoundsI;
    private float mCardRoundCornerRadius;
    private boolean mInsetForPadding;
    private boolean mInsetForRadius;
    private boolean mIsSupportSmoothRoundCorner;
    private float mPadding;
    private final Paint mPaint;
    private float mRadius;
    private ColorStateList mTint;
    private PorterDuffColorFilter mTintFilter;
    private PorterDuff.Mode mTintMode;
    private float mWeight;

    public RoundRectDrawable(ColorStateList colorStateList, float f, float f2) {
        this(colorStateList, f, 0.0f, f2);
    }

    private PorterDuffColorFilter createTintFilter(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    private boolean execute15SRC() {
        if (isAdaptedOn15() || isAdaptedOn16()) {
            return true;
        }
        return false;
    }

    private boolean execute16SRC() {
        if (RoundCornerUtil.getSmoothStyleType() != 1 || this.mCardRoundCornerRadius == 0.0f) {
            return false;
        }
        return true;
    }

    private boolean isAdaptedOn15() {
        if (RoundCornerUtil.getSmoothStyleType() != 0 || this.mRadius == 0.0f || this.mWeight == 0.0f) {
            return false;
        }
        return true;
    }

    private boolean isAdaptedOn16() {
        if (RoundCornerUtil.getSmoothStyleType() != 1 || this.mCardRoundCornerRadius != 0.0f || this.mRadius == 0.0f || this.mWeight == 0.0f) {
            return false;
        }
        return true;
    }

    private boolean isUseSmoothRoundRect() {
        if (!this.mIsSupportSmoothRoundCorner || !isWeightValid()) {
            return false;
        }
        return true;
    }

    private boolean isWeightValid() {
        if (this.mWeight != 0.0f) {
            return true;
        }
        return false;
    }

    private void setBackground(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.mBackground = colorStateList;
        this.mPaint.setColor(colorStateList.getColorForState(getState(), this.mBackground.getDefaultColor()));
    }

    private void updateBounds(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.mBoundsF.set((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom);
        this.mBoundsI.set(rect);
        if (this.mInsetForPadding) {
            float calculateVerticalPadding = RoundRectDrawableWithShadow.calculateVerticalPadding(this.mPadding, this.mRadius, this.mInsetForRadius);
            this.mBoundsI.inset((int) Math.ceil((double) RoundRectDrawableWithShadow.calculateHorizontalPadding(this.mPadding, this.mRadius, this.mInsetForRadius)), (int) Math.ceil((double) calculateVerticalPadding));
            this.mBoundsF.set(this.mBoundsI);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z;
        Paint paint = this.mPaint;
        if (this.mTintFilter == null || paint.getColorFilter() != null) {
            z = false;
        } else {
            paint.setColorFilter(this.mTintFilter);
            z = true;
        }
        canvas.drawColor(paint.getColor());
        if (z) {
            paint.setColorFilter(null);
        }
    }

    public float getCardRoundCornerRadius() {
        return this.mCardRoundCornerRadius;
    }

    public ColorStateList getColor() {
        return this.mBackground;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(@NonNull Outline outline) {
        if (execute16SRC()) {
            new OplusOutlineAdapter(outline, 1).setSmoothRoundRect(this.mBoundsI, this.mCardRoundCornerRadius);
        } else if (execute15SRC()) {
            new OplusOutline(outline).setSmoothRoundRect(this.mBoundsI, this.mRadius, this.mWeight);
        } else {
            Rect rect = this.mBoundsI;
            float f = this.mCardRoundCornerRadius;
            if (f == 0.0f) {
                f = this.mRadius;
            }
            outline.setRoundRect(rect, f);
        }
    }

    public float getPadding() {
        return this.mPadding;
    }

    public float getRadius() {
        return this.mRadius;
    }

    public float getWeight() {
        return this.mWeight;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.mTint;
        if ((colorStateList2 == null || !colorStateList2.isStateful()) && (((colorStateList = this.mBackground) == null || !colorStateList.isStateful()) && !super.isStateful())) {
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        updateBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.mBackground;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (colorForState != this.mPaint.getColor()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.mPaint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.mTint;
        if (colorStateList2 == null || (mode = this.mTintMode) == null) {
            return z;
        }
        this.mTintFilter = createTintFilter(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.mPaint.setAlpha(i);
    }

    public void setCardRoundCornerRadius(float f) {
        if (f != this.mCardRoundCornerRadius) {
            this.mCardRoundCornerRadius = f;
            updateBounds(null);
            invalidateSelf();
        }
    }

    public void setColor(@Nullable ColorStateList colorStateList) {
        setBackground(colorStateList);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mPaint.setColorFilter(colorFilter);
    }

    public void setPadding(float f, boolean z, boolean z2) {
        if (f != this.mPadding || this.mInsetForPadding != z || this.mInsetForRadius != z2) {
            this.mPadding = f;
            this.mInsetForPadding = z;
            this.mInsetForRadius = z2;
            updateBounds(null);
            invalidateSelf();
        }
    }

    public void setRadius(float f) {
        if (f != this.mRadius) {
            this.mRadius = f;
            updateBounds(null);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.mTint = colorStateList;
        this.mTintFilter = createTintFilter(colorStateList, this.mTintMode);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.mTintMode = mode;
        this.mTintFilter = createTintFilter(this.mTint, mode);
        invalidateSelf();
    }

    public void setWeight(float f) {
        if (f != this.mWeight) {
            this.mWeight = f;
            updateBounds(null);
            invalidateSelf();
        }
    }

    public RoundRectDrawable(ColorStateList colorStateList, float f, float f2, float f3) {
        this.mInsetForPadding = false;
        this.mInsetForRadius = true;
        this.mTintMode = PorterDuff.Mode.SRC_IN;
        this.mIsSupportSmoothRoundCorner = false;
        this.mRadius = f;
        this.mWeight = f2;
        this.mCardRoundCornerRadius = f3;
        this.mPaint = new Paint(5);
        setBackground(colorStateList);
        this.mBoundsF = new RectF();
        this.mBoundsI = new Rect();
        this.mIsSupportSmoothRoundCorner = RoundCornerUtil.isVersionSupport();
    }
}
