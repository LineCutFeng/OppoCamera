package com.oplus.aiunit.vision;

import android.graphics.Paint;
import android.view.View;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RangeBarDividerDrawer.kt */
/* loaded from: classes10.dex */
public final class xei {

    /* renamed from: a  reason: collision with root package name */
    public final View f12080a;
    public float b;
    public float c;
    public final Paint d;

    public xei(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f12080a = view;
        this.b = view.getResources().getDimension(R$dimen.olive_edit_range_bar_divider_length);
        this.c = view.getResources().getDimension(R$dimen.olive_edit_range_bar_divider_width);
        view.getResources().getDimension(R$dimen.olive_edit_range_bar_divider_padding_start);
        Paint paint = new Paint();
        paint.setColor(view.getResources().getColor(R$color.picture3d_olive_slow_motion_range_bar_divider_color));
        paint.setStrokeWidth(this.c);
        this.d = paint;
    }
}
