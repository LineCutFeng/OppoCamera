package com.oplus.gallery.business_lib.template.editor.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatTextView;
import com.heytap.addon.util.OplusChangeTextUtil;
import com.oplus.aiunit.vision.tge;
import com.oplus.gallery.basebiz.R$styleable;

/* loaded from: classes8.dex */
public class AlphaTextView extends AppCompatTextView {

    /* renamed from: a  reason: collision with root package name */
    public float f13617a = 1.0f;
    public float b = 0.8f;
    public float c = 0.3f;

    public AlphaTextView(Context context) {
        super(context);
        a(null);
    }

    public final void a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.base_view);
            this.b = obtainStyledAttributes.getFloat(R$styleable.base_view_base_pressedAlpha, this.b);
            this.f13617a = obtainStyledAttributes.getFloat(R$styleable.base_view_base_defaultAlpha, this.f13617a);
            this.c = obtainStyledAttributes.getFloat(R$styleable.base_view_base_disabledAlpha, this.c);
            obtainStyledAttributes.recycle();
            boolean z = !isEnabled();
            float f = this.f13617a;
            if (z) {
                f = this.c;
            }
            setAlpha(f);
        }
        setTextSize(getTextSize());
    }

    @Override // android.view.View
    public final void dispatchSetPressed(boolean z) {
        float f;
        super.dispatchSetPressed(z);
        if (isPressed()) {
            f = this.b;
        } else {
            f = this.f13617a;
        }
        setAlpha(f);
    }

    public void setImageResource(@DrawableRes int i) {
        setCompoundDrawablesWithIntrinsicBounds(0, i, 0, 0);
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float f2 = displayMetrics.scaledDensity;
        float f3 = displayMetrics.density;
        if (Float.compare(f3, 0.0f) == 0) {
            f3 = 1.0f;
        }
        super.setTextSize(0, (float) ((int) OplusChangeTextUtil.getSuitableFontSize(f, f2 / f3, tge.f10344a)));
    }

    public AlphaTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(attributeSet);
    }

    public AlphaTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(attributeSet);
    }
}
