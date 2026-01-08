package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;

/* compiled from: BaseWatermarkCreator.java */
/* loaded from: classes11.dex */
public abstract class ny1 {
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00be  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.HashMap a(android.content.Context r23, float r24, com.oplus.ocs.ipu.watermark.beans.WatermarkYuvInfo r25, boolean r26) {
        /*
        // Method dump skipped, instructions count: 452
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ny1.a(android.content.Context, float, com.oplus.ocs.ipu.watermark.beans.WatermarkYuvInfo, boolean):java.util.HashMap");
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str) || !str.endsWith(BaseDrawConfig.PREMIUM_EDITION_TEXT)) {
            return false;
        }
        return true;
    }
}
