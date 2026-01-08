package com.oplus.aiunit.vision;

import android.content.res.Resources;
import com.ocs.ipu.watermark.R$dimen;

/* compiled from: RMStreetParameters.java */
/* loaded from: classes11.dex */
public final class aei {

    /* renamed from: a  reason: collision with root package name */
    public final float f1898a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;

    public aei(float f) {
        Resources resources = eab.f3601a.getResources();
        this.f1898a = ((float) resources.getDimensionPixelSize(R$dimen.slogan_filter_device_text_size)) * f;
        this.b = ((float) resources.getDimensionPixelSize(R$dimen.slogan_shot_text_size)) * f;
        this.c = ((float) resources.getDimensionPixelSize(R$dimen.slogan_padding_left)) * f;
        this.d = ((float) resources.getDimensionPixelSize(R$dimen.slogan_padding_right)) * f;
        this.e = ((float) resources.getDimensionPixelSize(R$dimen.slogan_first_line_y)) * f;
        this.f = ((float) resources.getDimensionPixelSize(R$dimen.slogan_second_line_y)) * f;
        this.g = ((float) resources.getDimensionPixelSize(R$dimen.slogan_logo_filter_gap_x)) * f;
        this.h = ((float) resources.getDimensionPixelSize(R$dimen.slogan_circle_radius)) * f;
        this.i = ((float) resources.getDimensionPixelSize(R$dimen.slogan_circle_stroke_width)) * f;
        this.j = ((float) resources.getDimensionPixelSize(R$dimen.slogan_first_circle_y)) * f;
        this.k = ((float) resources.getDimensionPixelSize(R$dimen.slogan_second_circle_y)) * f;
    }
}
