package com.coui.appcompat.progressbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.support.progressbar.R$attr;
import com.support.progressbar.R$style;
import com.support.progressbar.R$styleable;

/* loaded from: classes5.dex */
public class COUIHorizontalProgressBar extends ProgressBar {
    private static final int DEFAULT_BACKGROUND_COLOR = Color.argb(12, 0, 0, 0);
    private static final int DEFAULT_PROGRESS_COLOR = Color.parseColor("#FF2AD181");
    private static final int[] mAttrArray = {R$attr.couiSeekBarProgressColorDisabled};
    private ColorStateList mBackgroundColor;
    private RectF mBackgroundRect;
    private Context mContext;
    private boolean mNeedRadius;
    private Paint mPaint;
    private Path mPath;
    private ColorStateList mProgressColor;
    private Path mProgressPath;
    private RectF mProgressRect;
    private int mRadius;
    private int mStyle;

    public COUIHorizontalProgressBar(Context context) {
        this(context, null);
    }

    private int getStateColor(ColorStateList colorStateList, int i) {
        if (colorStateList == null) {
            return i;
        }
        return colorStateList.getColorForState(getDrawableState(), i);
    }

    public boolean isLayoutRtl() {
        if (getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        this.mProgressPath.reset();
        this.mPath.reset();
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        this.mPaint.setColor(getStateColor(this.mBackgroundColor, DEFAULT_BACKGROUND_COLOR));
        this.mBackgroundRect.set((float) getPaddingLeft(), (float) getPaddingTop(), (float) (getWidth() - getPaddingRight()), (float) (getHeight() - getPaddingBottom()));
        Path path = this.mPath;
        RectF rectF = this.mBackgroundRect;
        int i = this.mRadius;
        path.addRoundRect(rectF, (float) i, (float) i, Path.Direction.CCW);
        canvas.clipPath(this.mPath);
        RectF rectF2 = this.mBackgroundRect;
        int i2 = this.mRadius;
        canvas.drawRoundRect(rectF2, (float) i2, (float) i2, this.mPaint);
        float progress = ((float) getProgress()) / ((float) getMax());
        if (isLayoutRtl()) {
            int round = Math.round(((float) (getWidth() - getPaddingRight())) - (progress * ((float) width)));
            this.mProgressRect.set((float) round, (float) getPaddingTop(), (float) (round + width), (float) (getHeight() - getPaddingBottom()));
        } else {
            int round2 = Math.round(((float) getPaddingLeft()) - ((1.0f - progress) * ((float) width)));
            this.mProgressRect.set((float) round2, (float) getPaddingTop(), (float) (round2 + width), (float) (getHeight() - getPaddingBottom()));
        }
        this.mPaint.setColor(getStateColor(this.mProgressColor, DEFAULT_PROGRESS_COLOR));
        this.mProgressPath.addRoundRect(this.mProgressRect, (float) this.mRadius, 0.0f, Path.Direction.CCW);
        this.mProgressPath.op(this.mPath, Path.Op.INTERSECT);
        canvas.drawPath(this.mProgressPath, this.mPaint);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        super.onSizeChanged(i, i2, i3, i4);
        int paddingRight = (i - getPaddingRight()) - getPaddingLeft();
        int paddingTop = (i2 - getPaddingTop()) - getPaddingBottom();
        if (this.mNeedRadius) {
            if (paddingRight >= paddingTop) {
                i5 = paddingTop / 2;
            } else {
                i5 = paddingRight / 2;
            }
            this.mRadius = i5;
            return;
        }
        this.mRadius = 0;
    }

    public void refresh() {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(mAttrArray);
        obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        String resourceTypeName = getResources().getResourceTypeName(this.mStyle);
        TypedArray typedArray = null;
        if ("attr".equals(resourceTypeName)) {
            typedArray = this.mContext.obtainStyledAttributes(null, R$styleable.COUIHorizontalProgressBar, this.mStyle, 0);
        } else if (TtmlNode.TAG_STYLE.equals(resourceTypeName)) {
            typedArray = this.mContext.obtainStyledAttributes(null, R$styleable.COUIHorizontalProgressBar, 0, this.mStyle);
        }
        if (typedArray != null) {
            this.mBackgroundColor = typedArray.getColorStateList(R$styleable.COUIHorizontalProgressBar_couiHorizontalProgressBarBackgroundColor);
            this.mProgressColor = typedArray.getColorStateList(R$styleable.COUIHorizontalProgressBar_couiHorizontalProgressBarProgressColor);
            typedArray.recycle();
        }
    }

    public void setBackgroundColor(ColorStateList colorStateList) {
        this.mBackgroundColor = colorStateList;
    }

    public void setProgressColor(ColorStateList colorStateList) {
        this.mProgressColor = colorStateList;
    }

    public COUIHorizontalProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiHorizontalProgressBarStyle);
    }

    public COUIHorizontalProgressBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.COUIProgressHorizontal);
    }

    public COUIHorizontalProgressBar(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mPaint = new Paint();
        this.mBackgroundRect = new RectF();
        this.mProgressRect = new RectF();
        this.mRadius = Integer.MAX_VALUE;
        if (attributeSet == null || attributeSet.getStyleAttribute() == 0) {
            this.mStyle = i;
        } else {
            this.mStyle = attributeSet.getStyleAttribute();
        }
        this.mContext = context;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(mAttrArray);
        obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUIHorizontalProgressBar, i, i2);
        this.mBackgroundColor = obtainStyledAttributes2.getColorStateList(R$styleable.COUIHorizontalProgressBar_couiHorizontalProgressBarBackgroundColor);
        this.mProgressColor = obtainStyledAttributes2.getColorStateList(R$styleable.COUIHorizontalProgressBar_couiHorizontalProgressBarProgressColor);
        this.mNeedRadius = obtainStyledAttributes2.getBoolean(R$styleable.COUIHorizontalProgressBar_couiHorizontalProgressNeedRadius, true);
        obtainStyledAttributes2.recycle();
        this.mPaint.setDither(true);
        this.mPaint.setAntiAlias(true);
        setLayerType(1, this.mPaint);
        this.mPath = new Path();
        this.mProgressPath = new Path();
    }
}
