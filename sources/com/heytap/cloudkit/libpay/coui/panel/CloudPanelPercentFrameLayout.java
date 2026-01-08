package com.heytap.cloudkit.libpay.coui.panel;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.heytap.cloudkit.libpay.R$dimen;
import com.heytap.cloudkit.libpay.R$integer;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.lq3;
import com.oplus.aiunit.vision.sq3;

/* loaded from: classes6.dex */
public class CloudPanelPercentFrameLayout extends FrameLayout implements OnApplyWindowInsetsListener {

    /* renamed from: a  reason: collision with root package name */
    public final Path f1520a;
    public final float b;
    public int c;
    public int d;

    public CloudPanelPercentFrameLayout(@NonNull Context context) {
        this(context, null);
    }

    private int getPanelMaxWidth() {
        int i = getResources().getDisplayMetrics().widthPixels;
        if (lq3.b(getContext())) {
            return i;
        }
        int integer = getResources().getInteger(R$integer.cloudkit_bottom_sheet_dialog_layout_percent_column);
        int integer2 = getResources().getInteger(R$integer.cloudkit_bottom_sheet_dialog_content_percent_column);
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R$dimen.cloudkit_bottom_sheet_dialog_layout_percent_margin_horizontal);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.cloudkit_bottom_sheet_dialog_layout_percent_gap);
        return ((integer2 - 1) * dimensionPixelSize) + ((((i - (dimensionPixelOffset * 2)) - ((integer - 1) * dimensionPixelSize)) / integer) * integer2);
    }

    public final void a() {
        int i;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = getResources().getDimensionPixelSize(R$dimen.cloudkit_bottom_sheet_dialog_layout_margin_top);
            layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R$dimen.cloudkit_bottom_sheet_dialog_layout_margin_bottom);
            if (!lq3.b(getContext())) {
                i = 17;
            } else {
                i = 80;
            }
            layoutParams2.gravity = i;
            setLayoutParams(layoutParams2);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.f1520a);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        int i;
        boolean a2 = lq3.a(getContext());
        if (a2) {
            i = windowInsetsCompat.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.navigationBars()).bottom;
        } else {
            i = 0;
        }
        int paddingBottom = getPaddingBottom();
        el3.d("CloudPanelPercentFrameLayout", "onApplyWindowInsets isPhoneMode=" + a2 + ", mInsetBottom=" + i + ",paddingBottom=" + paddingBottom);
        if (i != paddingBottom) {
            setPaddingRelative(0, 0, 0, i);
        }
        return windowInsetsCompat;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        el3.d("CloudPanelPercentFrameLayout", "onConfigurationChanged");
        this.c = getPanelMaxWidth();
        this.d = getResources().getDimensionPixelSize(R$dimen.cloudkit_bottom_sheet_dialog_layout_max_height);
        a();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!lq3.b(getContext())) {
            i = View.MeasureSpec.makeMeasureSpec(this.c, View.MeasureSpec.getMode(i));
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i2), this.d), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Path path = this.f1520a;
        path.reset();
        RectF rectF = new RectF(0.0f, 0.0f, (float) getWidth(), (float) getHeight());
        boolean z = !lq3.b(getContext());
        sq3.a(path, rectF, this.b, z, z);
    }

    @Override // android.view.View
    public final boolean performClick() {
        return super.performClick();
    }

    public CloudPanelPercentFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CloudPanelPercentFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        this.f1520a = new Path();
        this.b = (float) getResources().getDimensionPixelSize(R$dimen.cloudkit_round_corner_xl);
        this.c = getPanelMaxWidth();
        this.d = getResources().getDimensionPixelSize(R$dimen.cloudkit_bottom_sheet_dialog_layout_max_height);
        setForceDarkAllowed(false);
        ViewCompat.setOnApplyWindowInsetsListener(this, this);
        a();
    }
}
