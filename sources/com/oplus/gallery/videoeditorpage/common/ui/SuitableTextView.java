package com.oplus.gallery.videoeditorpage.common.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import androidx.appcompat.widget.AppCompatTextView;
import com.oplus.aiunit.vision.jl4;
import com.oplus.gallery.videoeditorpage.R$styleable;

/* loaded from: classes11.dex */
public class SuitableTextView extends AppCompatTextView {

    /* renamed from: a  reason: collision with root package name */
    public boolean f15635a;
    public int b;

    public SuitableTextView(Context context) {
        this(context, null);
    }

    public void setMaxSizeLevel(int i) {
        this.b = i;
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        if (!this.f15635a) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            float f = displayMetrics.density;
            if (f <= 0.0f) {
                f = 1.0f;
            }
            super.setMaxWidth((int) ((((float) i) * (((float) displayMetrics.widthPixels) / 360.0f)) / f));
            return;
        }
        super.setMaxWidth(i);
    }

    public void setSupportChangeDensity(boolean z) {
        this.f15635a = z;
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        if (this.b == 0) {
            super.setTextSize(f);
            return;
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float f2 = displayMetrics.scaledDensity;
        float f3 = displayMetrics.density;
        if (f3 <= 0.0f) {
            f3 = 1.0f;
        }
        float f4 = f2 / f3;
        float f5 = f / f4;
        int i = this.b;
        if (i > 1) {
            f5 = (float) ((int) jl4.b(f, f4, i));
        }
        super.setTextSize(0, f5);
    }

    public SuitableTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SuitableTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (attributeSet == null) {
            this.b = 0;
            this.f15635a = false;
        } else {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SuitableTextView, i, 0);
            this.b = obtainStyledAttributes.getInt(R$styleable.SuitableTextView_sizeMaxLevel, 0);
            this.f15635a = obtainStyledAttributes.getBoolean(R$styleable.SuitableTextView_supportChangeDensity, false);
            obtainStyledAttributes.recycle();
        }
        if (this.b != 0) {
            setTextSize(getTextSize());
        }
    }
}
