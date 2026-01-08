package com.coui.appcompat.searchview;

import android.animation.ArgbEvaluator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coui.appcompat.roundRect.COUIShapePath;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.oplus.graphics.OplusPathAdapter;

/* compiled from: COUISearchBarBackgroundDrawable.java */
/* access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class COUISearchBarDrawingProxyDrawable extends Drawable {
    private static final ArgbEvaluator DEFAULT_EVALUATOR = new ArgbEvaluator();
    private int mButtonDividerColor;
    private int mCurrentBackgroundColor;
    private final Path mNormalBackgroundPath;
    private OplusPathAdapter mOplusPathAdapter;
    private RectF mSmoothRoundRect;
    private final Rect mDividerRect = new Rect();
    private final Paint mPressFeedbackPaint = new Paint(1);
    private final Paint mNormalPaint = new Paint(1);
    private float mDividerAlpha = 0.0f;

    public COUISearchBarDrawingProxyDrawable() {
        Path path = new Path();
        this.mNormalBackgroundPath = path;
        if (isOs16()) {
            this.mOplusPathAdapter = new OplusPathAdapter(path, 1);
            this.mSmoothRoundRect = new RectF();
        }
    }

    private boolean isOs16() {
        if (RoundCornerUtil.getSmoothStyleType() == 1) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (isOs16()) {
            canvas.save();
            canvas.clipPath(this.mNormalBackgroundPath);
            this.mPressFeedbackPaint.setStyle(Paint.Style.FILL);
            this.mPressFeedbackPaint.setColor(this.mCurrentBackgroundColor);
            canvas.drawColor(this.mPressFeedbackPaint.getColor());
            canvas.restore();
        } else {
            this.mPressFeedbackPaint.setStyle(Paint.Style.FILL);
            this.mPressFeedbackPaint.setColor(this.mCurrentBackgroundColor);
            canvas.drawPath(this.mNormalBackgroundPath, this.mPressFeedbackPaint);
        }
        this.mNormalPaint.setColor(((Integer) DEFAULT_EVALUATOR.evaluate(this.mDividerAlpha, 0, Integer.valueOf(this.mButtonDividerColor))).intValue());
        canvas.drawRect(this.mDividerRect, this.mNormalPaint);
    }

    public int getCurrentBackgroundColor() {
        return this.mCurrentBackgroundColor;
    }

    public Path getNormalBackgroundPath() {
        return this.mNormalBackgroundPath;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public void setBackgroundRect(Rect rect) {
        if (isOs16()) {
            this.mSmoothRoundRect.set(rect);
            this.mNormalBackgroundPath.reset();
            OplusPathAdapter oplusPathAdapter = this.mOplusPathAdapter;
            RectF rectF = this.mSmoothRoundRect;
            oplusPathAdapter.addSmoothRoundRect(rectF, rectF.height() / 2.0f, this.mSmoothRoundRect.height() / 2.0f, Path.Direction.CCW);
        } else {
            COUIShapePath.getRoundRectPath(this.mNormalBackgroundPath, new RectF(rect), ((float) (rect.bottom - rect.top)) / 2.0f, true, true, true, true);
        }
        invalidateSelf();
    }

    public void setButtonDividerColor(int i) {
        this.mButtonDividerColor = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        invalidateSelf();
    }

    public void setCurrentBackgroundColor(int i) {
        this.mCurrentBackgroundColor = i;
        invalidateSelf();
    }

    public void setDividerAlpha(float f) {
        this.mDividerAlpha = f;
        invalidateSelf();
    }

    public void setDividerRect(Rect rect) {
        this.mDividerRect.set(rect);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }
}
