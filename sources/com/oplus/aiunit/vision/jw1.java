package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.oplus.gallery.photoeditor.R$dimen;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseStateDrawer.kt */
/* loaded from: classes10.dex */
public abstract class jw1 {

    /* renamed from: a  reason: collision with root package name */
    public final View f6068a;
    public final long b;
    public final float c;
    public final float d;
    public final Paint e;
    public float f;

    public jw1(long j, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f6068a = view;
        this.b = j;
        this.c = view.getContext().getResources().getDimension(R$dimen.olive_edit_range_bar_scale_length);
        float dimension = view.getContext().getResources().getDimension(R$dimen.olive_edit_range_bar_scale_spacing);
        this.d = dimension;
        view.getContext().getResources().getDimension(R$dimen.olive_edit_range_bar_scale_padding_start);
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setStrokeWidth(view.getContext().getResources().getDimension(R$dimen.olive_edit_range_bar_scale_width));
        this.e = paint;
        this.f = dimension;
    }

    public abstract void a(Canvas canvas, RectF rectF);

    public final Pair<Integer, Float> b(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        int width = (int) (rectF.width() / this.d);
        this.f = rectF.width() / ((float) width);
        return new Pair<>(Integer.valueOf(width), Float.valueOf(rectF.left));
    }
}
