package com.heytap.cloudkit.libpay.coui.button;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.ContextCompat;
import com.heytap.cloudkit.libpay.R$color;
import com.oplus.aiunit.vision.ud3;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;

/* loaded from: classes6.dex */
public class CloudButton extends AppCompatButton implements View.OnTouchListener {
    public static final /* synthetic */ int c = 0;

    /* renamed from: a  reason: collision with root package name */
    public GradientDrawable f1511a;
    public int b;

    public CloudButton(@NonNull Context context) {
        this(context, null);
    }

    public final void a(View view, boolean z) {
        float f;
        int i;
        PathInterpolator pathInterpolator;
        float f2;
        float f3 = 1.0f;
        if (z) {
            f = 0.92f;
        } else {
            f = 1.0f;
        }
        if (z) {
            i = 200;
        } else {
            i = Constant.CODE_COMPLETE_PRE_COMPLETE_LAYER_NULL;
        }
        if (z) {
            pathInterpolator = new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f);
        } else {
            pathInterpolator = new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
        }
        long j = (long) i;
        view.animate().scaleX(f).scaleY(f).setDuration(j).setInterpolator(pathInterpolator).start();
        float[] fArr = new float[2];
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.8f;
        }
        fArr[0] = f2;
        if (z) {
            f3 = 0.8f;
        }
        fArr[1] = f3;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.addUpdateListener(new ud3(this, view, 0));
        ofFloat.setDuration(j);
        ofFloat.start();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f1511a.setCornerRadius((float) (getMeasuredHeight() / 2));
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            a(view, true);
        } else if (action == 3 || action == 1) {
            a(view, false);
        }
        return false;
    }

    public void setDrawableColor(@ColorInt int i) {
        this.b = i;
        this.f1511a.setColor(i);
    }

    public CloudButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CloudButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = ContextCompat.getColor(getContext(), R$color.cloudkit_color_primary);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.f1511a = gradientDrawable;
        gradientDrawable.setColor(this.b);
        setBackground(this.f1511a);
        setOnTouchListener(this);
    }
}
