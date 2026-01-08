package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.heytap.cloudkit.libpay.R$color;
import com.heytap.cloudkit.libpay.R$dimen;

/* compiled from: CloudTextViewCompatUtil.java */
/* loaded from: classes6.dex */
public final class cv3 {

    /* compiled from: CloudTextViewCompatUtil.java */
    /* loaded from: classes6.dex */
    public static class a extends ShapeDrawable {
        @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
        public final void onBoundsChange(Rect rect) {
            super.onBoundsChange(rect);
            float min = ((float) Math.min(rect.right - rect.left, rect.bottom - rect.top)) / 2.0f;
            setShape(new RoundRectShape(new float[]{min, min, min, min, min, min, min, min}, null, null));
        }
    }

    public static void a(TextView textView) {
        if (textView != null) {
            Context context = textView.getContext();
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.cloudkit_text_ripple_bg_padding_horizontal);
            int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R$dimen.cloudkit_text_ripple_bg_padding_vertical);
            RippleDrawable rippleDrawable = new RippleDrawable(AppCompatResources.getColorStateList(context, R$color.cloudkit_text_ripple_bg_color), new ColorDrawable(0), new a());
            rippleDrawable.setPadding(dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset, dimensionPixelOffset2);
            textView.setBackground(rippleDrawable);
        }
    }
}
