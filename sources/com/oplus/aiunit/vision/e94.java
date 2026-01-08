package com.oplus.aiunit.vision;

/* compiled from: CollageExportViewModel.kt */
/* loaded from: classes8.dex */
public final class e94 implements om7 {
    @Override // com.oplus.aiunit.vision.om7
    public final boolean a(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return false;
        }
        if (Math.max(i, i2) / Math.min(i, i2) >= bq4.f("collage_export_join_image_resolution_ratio_threshold", 0)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.om7
    public final lnb b() {
        return new lnb(bq4.f("collage_export_join_image_limit_resolution", 0));
    }
}
