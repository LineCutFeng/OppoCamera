package com.oplus.aiunit.vision;

import android.util.SparseIntArray;
import com.ocs.ipu.watermark.R$dimen;
import com.ocs.ipu.watermark.R$drawable;
import com.ocs.ipu.watermark.R$integer;

/* compiled from: WatermarkDeviceResUtils.java */
/* loaded from: classes11.dex */
public final class spn {

    /* renamed from: a  reason: collision with root package name */
    public final SparseIntArray f10035a;
    public final SparseIntArray c;
    public final SparseIntArray d;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final SparseIntArray b = new SparseIntArray();
    public final SparseIntArray e = new SparseIntArray();

    /* compiled from: WatermarkDeviceResUtils.java */
    /* loaded from: classes11.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final spn f10036a = new spn();
    }

    public spn() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        this.f10035a = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        this.c = sparseIntArray2;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        this.d = sparseIntArray3;
        new SparseIntArray();
        sparseIntArray2.put(R$integer.watermark_hasselblad_watermark_marketname_extra_margin_bottom, R$integer.folder_watermark_hasselblad_watermark_marketname_extra_margin_bottom);
        sparseIntArray2.put(R$dimen.watermark_text_device_small, R$dimen.folder_watermark_hasselblad_watermark_margin_bottom_visiual);
        sparseIntArray2.put(R$dimen.watermark_hasselblad_watermark_margin_left, R$dimen.folder_watermark_hasselblad_watermark_margin_left);
        int i = R$dimen.watermark_hasselblad_watermark_spacing;
        sparseIntArray2.put(i, R$dimen.folder_watermark_hasselblad_watermark_spacing);
        sparseIntArray2.put(R$dimen.watermark_hasselblad_watermark_shotinfo_circleY_visiual, R$dimen.folder_watermark_hasselblad_watermark_shotinfo_circleY_visiual);
        sparseIntArray2.put(R$drawable.bg_watermark_visualization, R$drawable.bg_watermark_visualization_folder);
        sparseIntArray.put(R$dimen.watermark_hasselblad_watermark_margin_bottom_visiual, R$dimen.folder_watermark_hasselblad_watermark_margin_bottom_visiual_v2);
        sparseIntArray2.put(R$integer.watermark_hasselblad_shot_info_circle_y_offset, R$integer.folder_watermark_hasselblad_shot_info_circle_y_offset_v2);
        sparseIntArray3.put(R$dimen.watermark_divider_left_hs_title, R$dimen.watermark_divider_left_hs_title_up_down);
        sparseIntArray3.put(R$dimen.watermark_divider_left_hs_normal, R$dimen.watermark_divider_left_hs_normal_up_down);
        sparseIntArray3.put(R$dimen.watermark_divider_right_hs_title, R$dimen.watermark_divider_right_hs_title_up_down);
        sparseIntArray3.put(R$dimen.watermark_divider_right_hs_normal, R$dimen.watermark_divider_right_hs_normal_up_down);
        sparseIntArray3.put(i, R$dimen.updown_watermark_hasselblad_watermark_spacing);
    }

    public final int a(int i) {
        SparseIntArray sparseIntArray;
        if (this.f) {
            if (this.g) {
                sparseIntArray = this.f10035a;
            } else if (this.h) {
                sparseIntArray = this.b;
            } else {
                sparseIntArray = this.c;
            }
        } else if (this.i) {
            sparseIntArray = this.d;
        } else {
            sparseIntArray = this.e;
        }
        int i2 = sparseIntArray.get(i, -1);
        if (-1 != i2) {
            return i2;
        }
        return i;
    }
}
