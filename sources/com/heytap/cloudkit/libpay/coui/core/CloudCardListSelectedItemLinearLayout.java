package com.heytap.cloudkit.libpay.coui.core;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.content.ContextCompat;
import com.heytap.cloudkit.libpay.R$dimen;
import com.heytap.cloudkit.libpay.R$drawable;
import com.oplus.aiunit.vision.sq3;

/* loaded from: classes6.dex */
public class CloudCardListSelectedItemLinearLayout extends LinearLayoutCompat {

    /* renamed from: a  reason: collision with root package name */
    public final Path f1512a;
    public float b;

    public CloudCardListSelectedItemLinearLayout(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.f1512a);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Path path = this.f1512a;
        path.reset();
        sq3.a(path, new RectF(0.0f, 0.0f, (float) getWidth(), (float) getHeight()), this.b, true, true);
    }

    public void setRadius(float f) {
        this.b = f;
    }

    public CloudCardListSelectedItemLinearLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CloudCardListSelectedItemLinearLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1512a = new Path();
        this.b = (float) context.getResources().getDimensionPixelSize(R$dimen.cloudkit_round_corner_m);
        setBackground(ContextCompat.getDrawable(context, R$drawable.cloudkit_card_list_selected_item_layout_background));
        setForceDarkAllowed(false);
    }
}
