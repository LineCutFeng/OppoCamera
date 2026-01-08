package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.ocs.ipu.watermark.R$dimen;

/* compiled from: WatermarkTextParameter.java */
/* loaded from: classes11.dex */
public final class b0o {

    /* renamed from: a  reason: collision with root package name */
    public int f2172a = 0;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    public int i = 0;
    public int j = 0;
    public int k = 0;
    public int l = 0;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;
    public int q = 0;

    public static b0o a(float f, String str) {
        int i;
        b0o b0o = new b0o();
        b0o.f2172a = cj0.h(f, R$dimen.watermark_preview_transverse);
        b0o.b = cj0.h(f, R$dimen.watermark_preview_text_interval);
        b0o.c = cj0.h(f, R$dimen.watermark_preview_logo_corner_portrait_interval);
        b0o.d = cj0.h(f, R$dimen.watermark_preview_logo_portrait_interval);
        b0o.e = cj0.h(f, R$dimen.watermark_self_transverse_interval);
        b0o.k = cj0.h(f, R$dimen.watermark_logo_text_transverse);
        b0o.l = cj0.h(f, R$dimen.watermark_hs_text_transverse);
        b0o.n = cj0.h(f, R$dimen.xpan_mode_watermark_extra_margin_left_oplus_o);
        b0o.o = cj0.h(f, R$dimen.xpan_mode_watermark_extra_margin_right_oplus_o);
        b0o.p = cj0.h(f, R$dimen.xpan_mode_watermark_extra_margin_top_oplus_o);
        b0o.m = cj0.h(f, R$dimen.xpan_mode_watermark_extra_margin_bottom_oplus_o);
        b0o.q = cj0.h(f, R$dimen.xpan_mode_watermark_extra_margin_left_portrait_oplus_o);
        cj0.h(f, R$dimen.xpan_mode_watermark_extra_margin_right_portrait_oplus_o);
        cj0.h(f, R$dimen.xpan_mode_watermark_extra_margin_top_portrait_oplus_o);
        cj0.h(f, R$dimen.xpan_mode_watermark_extra_margin_bottom_portrait_oplus_o);
        b0o.g = cj0.h(f, R$dimen.watermark_portrait_interval_hs_1to1);
        b0o.h = cj0.h(f, R$dimen.watermark_portrait_interval_hs_4to3);
        b0o.i = cj0.h(f, R$dimen.watermark_portrait_interval_hs_16to9);
        b0o.j = cj0.h(f, R$dimen.watermark_portrait_interval_hs_full);
        if ("Large".equals(str)) {
            i = R$dimen.watermark_self_portrait_interval_large;
        } else if ("Medium".equals(str)) {
            i = R$dimen.watermark_self_portrait_interval_default;
        } else {
            i = R$dimen.watermark_self_portrait_interval_small;
        }
        b0o.f = cj0.h(f, i);
        return b0o;
    }

    @NonNull
    public final String toString() {
        return "WatermarkTextParameter, mPaddingTransverse: " + this.f2172a + ", mTextInterval: " + this.b + ", mLogoCornerPortraitInterval: " + this.c + ", mLogoPortraitInterval: " + this.d + ", mWatermarkTransverseInterval: " + this.e + ", mWatermarkPortraitInterval: " + this.f;
    }
}
