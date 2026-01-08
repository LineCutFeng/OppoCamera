package com.oplus.gallery.pictureeditorpage.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatTextView;
import com.heytap.addon.util.OplusChangeTextUtil;
import com.oplus.aiunit.vision.tge;
import com.oplus.gallery.basebiz.R$dimen;

/* loaded from: classes10.dex */
public class PressAnimTextView extends AppCompatTextView {

    /* renamed from: a  reason: collision with root package name */
    public float f15334a = 1.0f;
    public float b = 1.0f;

    public PressAnimTextView(Context context) {
        super(context);
        a();
    }

    public final void a() {
        TypedValue typedValue = new TypedValue();
        getResources().getValue(R$dimen.common_state_pressed_alpha, typedValue, true);
        this.f15334a = typedValue.getFloat();
        getResources().getValue(R$dimen.common_state_default_alpha, typedValue, true);
        this.b = typedValue.getFloat();
        setTextSize(getTextSize());
    }

    @Override // android.view.View
    public final void dispatchSetPressed(boolean z) {
        float f;
        super.dispatchSetPressed(z);
        if (isPressed()) {
            f = this.f15334a;
        } else {
            f = this.b;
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

    public PressAnimTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public PressAnimTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}
