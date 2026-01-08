package com.oplus.aiunit.vision;

import android.graphics.Paint;
import android.view.View;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RangeBarBackgroundDrawer.kt */
/* loaded from: classes10.dex */
public final class wei {

    /* renamed from: a  reason: collision with root package name */
    public final Paint f11667a;
    public final float b;
    public final float c;

    public wei(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Paint paint = new Paint();
        paint.setColor(view.getResources().getColor(R$color.picture3d_olive_slow_motion_range_bar_loading_background_color));
        paint.setStyle(Paint.Style.FILL);
        this.f11667a = paint;
        this.b = view.getResources().getDimension(R$dimen.olive_edit_range_bar_background_radius_x);
        this.c = view.getResources().getDimension(R$dimen.olive_edit_range_bar_background_radius_y);
    }
}
