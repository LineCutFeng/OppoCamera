package com.coui.appcompat.reddot;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import com.coui.appcompat.roundRect.COUIRoundRectUtil;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.oplus.aiunit.vision.vp1;
import com.support.appcompat.R$color;
import com.support.reddot.R$dimen;
import com.support.reddot.R$styleable;

/* loaded from: classes5.dex */
public class COUIHintRedDotHelper {
    public static final int CONSTANT_VALUE_0 = 0;
    public static final int CONSTANT_VALUE_10 = 10;
    public static final int CONSTANT_VALUE_100 = 100;
    public static final int CONSTANT_VALUE_1000 = 1000;
    private static final int MAX_ALPHA_VALUE = 255;
    private static final int RATIO = 2;
    private int mBgColor;
    private Paint mBgPaint;
    private int mCornerRadius;
    private int mDotCornerRadius;
    private int mDotDiameter;
    private int mEllipsisDiameter;
    private int mEllipsisSpacing;
    private int mLargeWidth;
    private int mMediumWidth;
    private int mNaviSmallWidth;
    private int mSmallWidth;
    private int mStrokeColor;
    private Paint mStrokePaint;
    private int mStrokeWidth;
    private int mTextColor;
    private TextPaint mTextPaint;
    private int mTextSize;
    private int mViewHeight;

    public COUIHintRedDotHelper(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
        this.mBgColor = obtainStyledAttributes.getColor(R$styleable.COUIHintRedDot_couiHintRedDotColor, 0);
        this.mTextColor = obtainStyledAttributes.getColor(R$styleable.COUIHintRedDot_couiHintRedDotTextColor, 0);
        this.mTextSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiHintTextSize, 0);
        this.mSmallWidth = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiSmallWidth, 0);
        this.mMediumWidth = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiMediumWidth, 0);
        this.mLargeWidth = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiLargeWidth, 0);
        this.mViewHeight = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiHeight, 0);
        this.mCornerRadius = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiCornerRadius, 0);
        this.mDotDiameter = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiDotDiameter, 0);
        this.mEllipsisDiameter = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiEllipsisDiameter, 0);
        obtainStyledAttributes.recycle();
        this.mDotCornerRadius = context.getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_rect_radius);
        this.mNaviSmallWidth = context.getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_navi_small_width);
        this.mEllipsisSpacing = context.getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_ellipsis_spacing);
        this.mStrokeWidth = context.getResources().getDimensionPixelSize(R$dimen.coui_dot_stroke_width);
        this.mStrokeColor = ContextCompat.getColor(context, R$color.coui_color_white);
        TextPaint textPaint = new TextPaint();
        this.mTextPaint = textPaint;
        textPaint.setAntiAlias(true);
        this.mTextPaint.setColor(this.mTextColor);
        this.mTextPaint.setTextSize((float) this.mTextSize);
        this.mTextPaint.setTypeface(Typeface.create(COUIChangeTextUtil.MEDIUM_FONT, 0));
        Paint paint = new Paint();
        this.mBgPaint = paint;
        paint.setAntiAlias(true);
        this.mBgPaint.setColor(this.mBgColor);
        this.mBgPaint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.mStrokePaint = paint2;
        paint2.setAntiAlias(true);
        this.mStrokePaint.setColor(this.mStrokeColor);
        this.mStrokePaint.setStyle(Paint.Style.FILL);
    }

    private void drawNumber(Canvas canvas, int i, int i2, RectF rectF, boolean z) {
        if (i > 0) {
            if (z) {
                this.mTextPaint.setAlpha(Math.max(0, Math.min(255, i2)));
            }
            if (i < 1000) {
                String valueOf = String.valueOf(i);
                Paint.FontMetricsInt fontMetricsInt = this.mTextPaint.getFontMetricsInt();
                float f = rectF.left;
                canvas.drawText(valueOf, vp1.a(rectF.right - f, (float) ((int) this.mTextPaint.measureText(valueOf)), 2.0f, f), (((rectF.top + rectF.bottom) - ((float) fontMetricsInt.ascent)) - ((float) fontMetricsInt.descent)) / 2.0f, this.mTextPaint);
            } else {
                float f2 = (rectF.left + rectF.right) / 2.0f;
                float f3 = (rectF.top + rectF.bottom) / 2.0f;
                for (int i3 = -1; i3 <= 1; i3++) {
                    int i4 = this.mEllipsisSpacing;
                    int i5 = this.mEllipsisDiameter;
                    canvas.drawCircle(((float) ((i4 + i5) * i3)) + f2, f3, ((float) i5) / 2.0f, this.mTextPaint);
                }
            }
            this.mTextPaint.setColor(this.mTextColor);
        }
    }

    private void drawPointOnly(Canvas canvas, RectF rectF) {
        float f = rectF.bottom;
        float f2 = rectF.top;
        float f3 = (f - f2) / 2.0f;
        canvas.drawCircle(rectF.left + f3, f2 + f3, f3, this.mBgPaint);
    }

    private void drawPointStroke(Canvas canvas, RectF rectF) {
        float f = rectF.bottom;
        float f2 = rectF.top;
        float f3 = (f - f2) / 2.0f;
        canvas.drawCircle(rectF.left + f3, f2 + f3, f3 - ((float) this.mStrokeWidth), this.mBgPaint);
    }

    private void drawPointWithNumber(Canvas canvas, Object obj, RectF rectF) {
        Path path;
        boolean z = obj instanceof String;
        if (z) {
            if (TextUtils.isEmpty((CharSequence) obj)) {
                return;
            }
        } else if (!(obj instanceof Integer)) {
            throw new IllegalArgumentException("params 'number' must be String or Integer!");
        } else if (((Integer) obj).intValue() <= 0) {
            return;
        }
        if (Math.min(rectF.right - rectF.left, rectF.bottom - rectF.top) < ((float) (this.mCornerRadius * 2))) {
            path = COUIRoundRectUtil.getInstance().getPath(rectF, (float) (((int) Math.min(rectF.right - rectF.left, rectF.bottom - rectF.top)) / 2));
        } else {
            path = COUIRoundRectUtil.getInstance().getPath(rectF, (float) this.mCornerRadius);
        }
        canvas.drawPath(path, this.mBgPaint);
        if (z) {
            drawText(canvas, (String) obj, rectF);
        } else {
            drawNumber(canvas, ((Integer) obj).intValue(), 255, rectF, false);
        }
    }

    private void drawPointWithStroke(Canvas canvas, Object obj, RectF rectF) {
        boolean z = obj instanceof String;
        if (z) {
            if (TextUtils.isEmpty((CharSequence) obj)) {
                return;
            }
        } else if (!(obj instanceof Integer)) {
            throw new IllegalArgumentException("params 'number' must be String or Integer!");
        } else if (((Integer) obj).intValue() <= 0) {
            return;
        }
        RectF rectF2 = new RectF();
        rectF2.left = 0.0f;
        float f = rectF.right;
        int i = this.mStrokeWidth;
        float f2 = f - ((float) (i * 2));
        rectF2.right = f2;
        rectF2.top = 0.0f;
        float f3 = rectF.bottom - ((float) (i * 2));
        rectF2.bottom = f3;
        canvas.drawPath(COUIRoundRectUtil.getInstance().getPath(rectF, (float) this.mCornerRadius), this.mStrokePaint);
        canvas.save();
        int i2 = this.mStrokeWidth;
        canvas.translate((float) i2, (float) i2);
        canvas.drawPath(COUIRoundRectUtil.getInstance().getPath(rectF2, (float) (((int) Math.min(f2 - 0.0f, f3 - 0.0f)) / 2)), this.mBgPaint);
        canvas.restore();
        if (z) {
            drawText(canvas, (String) obj, rectF);
        } else {
            drawNumber(canvas, ((Integer) obj).intValue(), 255, rectF, false);
        }
    }

    private void drawText(Canvas canvas, String str, RectF rectF) {
        if (!TextUtils.isEmpty(str)) {
            float measureText = this.mTextPaint.measureText(str);
            if (measureText < this.mTextPaint.measureText(String.valueOf(1000))) {
                Paint.FontMetricsInt fontMetricsInt = this.mTextPaint.getFontMetricsInt();
                float f = rectF.left;
                canvas.drawText(str, (((rectF.right - f) - measureText) / 2.0f) + f, (((rectF.top + rectF.bottom) - ((float) fontMetricsInt.ascent)) - ((float) fontMetricsInt.descent)) / 2.0f, this.mTextPaint);
                return;
            }
            float f2 = (rectF.left + rectF.right) / 2.0f;
            float f3 = (rectF.top + rectF.bottom) / 2.0f;
            for (int i = -1; i <= 1; i++) {
                int i2 = this.mEllipsisSpacing;
                int i3 = this.mEllipsisDiameter;
                canvas.drawCircle(((float) ((i2 + i3) * i)) + f2, f3, ((float) i3) / 2.0f, this.mTextPaint);
            }
        }
    }

    private int getBgHeight() {
        return this.mViewHeight;
    }

    private int getBgWidth(int i) {
        if (i < 10) {
            return Math.max(this.mSmallWidth, this.mViewHeight);
        }
        if (i < 100) {
            return Math.max(this.mMediumWidth, this.mViewHeight);
        }
        if (i < 1000) {
            return Math.max(this.mLargeWidth, this.mViewHeight);
        }
        return Math.max(this.mMediumWidth, this.mViewHeight);
    }

    private int getNaviBgWidth(int i) {
        if (i < 10) {
            return this.mNaviSmallWidth;
        }
        if (i < 100) {
            return this.mSmallWidth;
        }
        return this.mMediumWidth;
    }

    private boolean isNumeric(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int length = str.length();
        do {
            length--;
            if (length < 0) {
                return true;
            }
        } while (Character.isDigit(str.charAt(length)));
        return false;
    }

    public void drawPointWithFadeNumber(Canvas canvas, int i, int i2, int i3, int i4, RectF rectF) {
        canvas.drawPath(COUIRoundRectUtil.getInstance().getPath(rectF, (float) this.mCornerRadius), this.mBgPaint);
        if (i2 > i4) {
            drawNumber(canvas, i, i2, rectF, true);
            drawNumber(canvas, i3, i4, rectF, true);
            return;
        }
        drawNumber(canvas, i3, i4, rectF, true);
        drawNumber(canvas, i, i2, rectF, true);
    }

    public void drawRedPoint(Canvas canvas, int i, Object obj, RectF rectF) {
        if (i == 1) {
            drawPointOnly(canvas, rectF);
        } else if (i == 2 || i == 3) {
            drawPointWithNumber(canvas, obj, rectF);
        } else if (i == 4) {
            drawPointStroke(canvas, rectF);
        } else if (i == 5) {
            drawPointWithStroke(canvas, obj, rectF);
        }
    }

    public int getViewHeight(int i) {
        if (i != 1) {
            if (!(i == 2 || i == 3)) {
                if (i != 4) {
                    if (i != 5) {
                        return 0;
                    }
                }
            }
            return getBgHeight();
        }
        return this.mDotDiameter;
    }

    public int getViewWidth(int i, int i2) {
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return getNaviBgWidth(i2);
                }
                if (i != 4) {
                    if (i != 5) {
                        return 0;
                    }
                }
            }
            return getBgWidth(i2);
        }
        return this.mDotDiameter;
    }

    public void setBgColor(int i) {
        this.mBgColor = i;
        this.mBgPaint.setColor(i);
    }

    public void setCornerRadius(int i) {
        this.mCornerRadius = i;
    }

    public void setDotDiameter(int i) {
        this.mDotDiameter = i;
    }

    public void setEllipsisDiameter(int i) {
        this.mEllipsisDiameter = i;
    }

    public void setLargeWidth(int i) {
        this.mLargeWidth = i;
    }

    public void setMediumWidth(int i) {
        this.mMediumWidth = i;
    }

    public void setSmallWidth(int i) {
        this.mSmallWidth = i;
    }

    public void setTextColor(int i) {
        this.mTextColor = i;
        this.mTextPaint.setColor(i);
    }

    public void setTextSize(int i) {
        this.mTextSize = i;
    }

    public void setViewHeight(int i) {
        this.mViewHeight = i;
        setCornerRadius(i / 2);
    }

    private int getNaviBgWidth(String str) {
        float measureText = (float) ((int) this.mTextPaint.measureText(str));
        if (measureText < this.mTextPaint.measureText(String.valueOf(10))) {
            return this.mNaviSmallWidth;
        }
        if (measureText < this.mTextPaint.measureText(String.valueOf(100))) {
            return this.mMediumWidth;
        }
        if (measureText < this.mTextPaint.measureText(String.valueOf(1000))) {
            return this.mLargeWidth;
        }
        return this.mMediumWidth;
    }

    public int getViewWidth(int i, String str) {
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return getNaviBgWidth(str);
                }
                if (i != 4) {
                    if (i != 5) {
                        return 0;
                    }
                }
            }
            return getBgWidth(str);
        }
        return this.mDotDiameter;
    }

    private int getBgWidth(String str) {
        if (TextUtils.isEmpty(str)) {
            return this.mSmallWidth;
        }
        if (isNumeric(str)) {
            return getBgWidth(Integer.parseInt(str));
        }
        float measureText = (float) ((int) this.mTextPaint.measureText(str));
        if (measureText < this.mTextPaint.measureText(String.valueOf(10))) {
            return Math.max(this.mSmallWidth, this.mViewHeight);
        }
        if (measureText < this.mTextPaint.measureText(String.valueOf(100))) {
            return Math.max(this.mMediumWidth, this.mViewHeight);
        }
        if (measureText < this.mTextPaint.measureText(String.valueOf(1000))) {
            return Math.max(this.mLargeWidth, this.mViewHeight);
        }
        return Math.max(this.mMediumWidth, this.mViewHeight);
    }
}
