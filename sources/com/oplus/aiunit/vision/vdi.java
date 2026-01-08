package com.oplus.aiunit.vision;

import android.content.res.Resources;
import com.ocs.ipu.watermark.R$dimen;

/* compiled from: RMFestivalParameters.java */
/* loaded from: classes11.dex */
public final class vdi {

    /* renamed from: a  reason: collision with root package name */
    public final float f11204a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final int g;

    public vdi(float f) {
        Resources resources = eab.f3601a.getResources();
        this.g = (int) (((float) resources.getDimensionPixelSize(R$dimen.color_water_mark_height)) * f);
        this.f11204a = ((float) resources.getDimensionPixelSize(R$dimen.festival_device_text_size)) * f;
        this.b = ((float) resources.getDimensionPixelSize(R$dimen.festival_custom_info_text_size)) * f;
        this.c = ((float) resources.getDimensionPixelSize(R$dimen.festival_happy_diwali_icon_height)) * f;
        this.d = ((float) resources.getDimensionPixelSize(R$dimen.festival_oil_lamp_icon_height)) * f;
        this.e = ((float) resources.getDimensionPixelSize(R$dimen.festival_padding_left_of_right)) * f;
        this.f = ((float) resources.getDimensionPixelSize(R$dimen.festival_padding_top)) * f;
    }
}
