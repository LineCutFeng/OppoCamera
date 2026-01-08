package com.oplus.gallery.videoeditorpage.common.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.vision.jl4;

/* loaded from: classes11.dex */
public class SuitableSizeG2TextView extends COUITextView {
    public SuitableSizeG2TextView(Context context) {
        this(context, null);
    }

    private void setTextViewSize(float f) {
        setTextSize(f);
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float f2 = displayMetrics.scaledDensity;
        float f3 = displayMetrics.density;
        if (Float.compare(f3, 0.0f) <= 0) {
            f3 = 1.0f;
        }
        super.setTextSize(0, (float) ((int) jl4.b(f, f2 / f3, 2)));
    }

    public SuitableSizeG2TextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SuitableSizeG2TextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setTextViewSize(getTextSize());
    }
}
