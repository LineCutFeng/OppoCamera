package com.coui.appcompat.reddot;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.support.reddot.R$style;
import com.support.reddot.R$styleable;

/* loaded from: classes5.dex */
public class COUIRedDotDrawable extends Drawable {
    private COUIHintRedDotHelper mCOUIHintRedDotHelper;
    private int mPointMode;
    private int mPointNumber;
    private RectF mRectF;

    public COUIRedDotDrawable(int i, int i2, Context context, RectF rectF) {
        this.mPointMode = i;
        this.mPointNumber = i2;
        this.mRectF = rectF;
        this.mCOUIHintRedDotHelper = new COUIHintRedDotHelper(context, null, R$styleable.COUIHintRedDot, 0, R$style.Widget_COUI_COUIHintRedDot_Small);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        this.mCOUIHintRedDotHelper.drawRedPoint(canvas, this.mPointMode, String.valueOf(this.mPointNumber), this.mRectF);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
    }
}
