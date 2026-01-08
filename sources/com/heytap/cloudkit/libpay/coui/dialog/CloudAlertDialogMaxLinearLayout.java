package com.heytap.cloudkit.libpay.coui.dialog;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.heytap.cloudkit.libpay.R$dimen;
import com.oplus.aiunit.vision.sq3;

/* loaded from: classes6.dex */
public class CloudAlertDialogMaxLinearLayout extends LinearLayoutCompat {

    /* renamed from: a  reason: collision with root package name */
    public final float f1518a;
    public final Path b;
    public final int c;
    public final int d;
    public int e;
    public int f;

    public CloudAlertDialogMaxLinearLayout(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.b);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), this.e), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i2), this.f), View.MeasureSpec.getMode(i2)));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Path path = this.b;
        path.reset();
        int i5 = this.d;
        sq3.a(path, new RectF((float) i5, 0.0f, (float) (getWidth() - i5), (float) (getHeight() - this.c)), this.f1518a, true, true);
    }

    public void setMaxHeight(int i) {
        this.f = i;
    }

    public void setMaxWidth(int i) {
        this.e = i;
    }

    public CloudAlertDialogMaxLinearLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CloudAlertDialogMaxLinearLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1518a = (float) getResources().getDimensionPixelSize(R$dimen.cloudkit_round_corner_xxl);
        this.b = new Path();
        this.c = getResources().getDimensionPixelSize(R$dimen.cloudkit_dialog_layout_margin_vertical);
        this.d = getResources().getDimensionPixelSize(R$dimen.cloudkit_dialog_layout_margin_horizontal);
        this.e = getResources().getDimensionPixelSize(R$dimen.cloudkit_dialog_max_width);
        this.f = getResources().getDimensionPixelSize(R$dimen.cloudkit_dialog_max_height);
    }
}
