package com.oplus.aiunit.vision;

import android.content.res.Resources;
import com.ocs.ipu.watermark.R$dimen;
import com.ocs.ipu.watermark.R$drawable;

/* compiled from: RMLonelyPlanetParameters.java */
/* loaded from: classes11.dex */
public final class xdi {

    /* renamed from: a  reason: collision with root package name */
    public final int f12069a = R$drawable.rm_oplusr_longly_planet;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;

    public xdi(float f) {
        Resources resources = eab.f3601a.getResources();
        this.b = (int) (((float) resources.getDimensionPixelSize(R$dimen.lonely_planet_water_mark_height)) * f);
        this.c = ((float) resources.getDimensionPixelSize(R$dimen.lonely_planet_device_text_size)) * f;
        this.d = ((float) resources.getDimensionPixelSize(R$dimen.lonely_planet_device_text_margin_top)) * f;
        this.e = ((float) resources.getDimensionPixelSize(R$dimen.lonely_planet_logo_height)) * f;
        this.f = ((float) resources.getDimensionPixelSize(R$dimen.lonely_planet_logo_margin_top)) * f;
        this.g = ((float) resources.getDimensionPixelSize(R$dimen.lonely_planet_gap_line_stroke_width)) * f;
        this.i = ((float) resources.getDimensionPixelSize(R$dimen.lonely_planet_gap_line_margin_top)) * f;
        this.h = ((float) resources.getDimensionPixelSize(R$dimen.lonely_planet_gap_line_height)) * f;
        this.j = ((float) resources.getDimensionPixelSize(R$dimen.lonely_planet_padding)) * f;
    }
}
