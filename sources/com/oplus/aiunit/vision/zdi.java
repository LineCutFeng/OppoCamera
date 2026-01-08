package com.oplus.aiunit.vision;

import com.ocs.ipu.watermark.R$dimen;
import com.oplus.aiunit.vision.spn;

/* compiled from: RMNormalWatermarkCreator.java */
/* loaded from: classes11.dex */
public final class zdi {
    public static float a(float f, boolean z, String str) {
        int i;
        if ("Large".equals(str)) {
            if (z) {
                i = R$dimen.watermark_text_title_large;
            } else {
                i = spn.a.f10036a.a(R$dimen.watermark_text_large);
            }
        } else if ("Medium".equals(str)) {
            if (z) {
                i = R$dimen.watermark_text_title_default;
            } else {
                i = spn.a.f10036a.a(R$dimen.watermark_text_default);
            }
        } else if (z) {
            i = R$dimen.watermark_text_title_small;
        } else {
            i = spn.a.f10036a.a(R$dimen.watermark_text_small);
        }
        return ((float) eab.f3601a.getResources().getDimensionPixelSize(i)) * f;
    }
}
