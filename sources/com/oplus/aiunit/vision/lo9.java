package com.oplus.aiunit.vision;

import android.content.res.Resources;
import com.ocs.ipu.watermark.R$dimen;
import com.ocs.ipu.watermark.R$integer;
import com.oplus.aiunit.vision.spn;
import com.oplus.ocs.ipu.watermark.WatermarkConstant$FrameWatermarkStyle;
import com.oplus.ocs.ipu.watermark.beans.WatermarkYuvInfo;

/* compiled from: HasselbladWaterParameter.java */
/* loaded from: classes11.dex */
public final class lo9 {

    /* renamed from: a  reason: collision with root package name */
    public final float f6854a;
    public final float b;
    public float c;
    public float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;

    public lo9(float f, WatermarkYuvInfo watermarkYuvInfo) {
        boolean z;
        if (WatermarkConstant$FrameWatermarkStyle.HASSELBLAD == watermarkYuvInfo.mFrameWatermarkStyle) {
            z = true;
        } else {
            z = false;
        }
        Resources resources = eab.f3601a.getResources();
        if (watermarkYuvInfo.isFromVisual) {
            if (z) {
                this.f6854a = eab.a(R$dimen.watermark_custom_hasselblad_water_marketname_size) * f;
                this.e = eab.a(R$dimen.watermark_custom_hasselblad_water_shotinfo_size) * f;
            } else {
                this.f6854a = eab.a(R$dimen.watermark_frame_general_style_marketname_size_visual) * f;
                this.e = eab.a(R$dimen.watermark_frame_general_style_shotinfo_size_visual) * f;
            }
            eab.a(R$dimen.watermark_hasselblad_watermark_bottom);
            spn spn = spn.a.f10036a;
            this.b = eab.a(spn.a(R$dimen.watermark_hasselblad_watermark_margin_left)) * f;
            this.c = eab.a(spn.a(R$dimen.watermark_hasselblad_watermark_margin_bottom_visiual)) * f;
            this.d = eab.a(spn.a(R$dimen.watermark_hasselblad_watermark_spacing)) * f;
            this.f = eab.a(R$dimen.watermark_custom_hasselblad_water_shoticon_marginright) * f;
            this.g = eab.a(R$dimen.watermark_custom_hasselblad_water_shoticon_radius) * f;
            this.h = eab.a(R$dimen.watermark_hasselblad_watermark_brandlogo_margin_bottom_visiual) * f;
            this.i = (eab.a(spn.a(R$dimen.watermark_hasselblad_watermark_shotinfo_circleY_visiual)) * f) + ((float) resources.getInteger(spn.a(R$integer.watermark_hasselblad_shot_info_circle_y_offset)));
            if (watermarkYuvInfo.mbIsFoldProject) {
                this.j = ((float) resources.getInteger(spn.a(R$integer.watermark_hasselblad_watermark_marketname_extra_margin_bottom))) * f;
                return;
            }
            return;
        }
        if (z) {
            if (watermarkYuvInfo.isFromQuick) {
                this.f6854a = resources.getFloat(R$dimen.watermark_custom_hasselblad_water_shotinfo_size_quickjpeg) * f;
            } else {
                this.f6854a = resources.getFloat(R$dimen.watermark_custom_hasselblad_water_marketname_size_picture) * f;
            }
            this.e = resources.getFloat(R$dimen.watermark_custom_hasselblad_water_shotinfo_size_picture) * f;
        } else {
            this.f6854a = resources.getFloat(R$dimen.watermark_frame_general_style_marketname_size_picture) * f;
            this.e = resources.getFloat(R$dimen.watermark_frame_general_style_shotinfo_size_picture) * f;
        }
        this.b = ((float) resources.getInteger(R$integer.watermark_hasselblad_watermark_margin_left_picture)) * f;
        this.c = ((float) resources.getInteger(R$integer.watermark_hasselblad_watermark_margin_bottom_visiual)) * f;
        resources.getInteger(R$integer.watermark_hasselblad_watermark_bottom);
        this.d = ((float) resources.getInteger(R$integer.watermark_hasselblad_watermark_spacing)) * f;
        this.f = ((float) resources.getInteger(R$integer.watermark_custom_hasselblad_water_shoticon_marginright_picture)) * f;
        this.g = ((float) resources.getInteger(R$integer.watermark_custom_hasselblad_water_shoticon_radius_picture)) * f;
        this.h = ((float) resources.getInteger(R$integer.watermark_hasselblad_watermark_brandlogo_margin_bottom_visiual)) * f;
        this.i = ((float) resources.getInteger(R$integer.watermark_hasselblad_watermark_shotinfo_circleY_picture)) * f;
        this.j = ((float) resources.getInteger(R$integer.watermark_hasselblad_watermark_marketname_extra_margin_bottom)) * f;
        this.k = ((float) resources.getInteger(R$integer.watermark_hasselblad_watermark_brandLogo_extra_margin_right)) * f;
        this.l = ((float) resources.getInteger(R$integer.watermark_hasselblad_watermark_shotinfo_extral_move)) * f;
    }
}
