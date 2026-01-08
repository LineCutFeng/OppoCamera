package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AutoCropScanner.kt */
/* loaded from: classes9.dex */
public final class vf1 extends vm8 {

    /* renamed from: a  reason: collision with root package name */
    public final tf1 f11228a = new tf1();
    public final CropRatio[] b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vf1(Context context) {
        super(context);
        CropRatio[] cropRatioArr;
        Intrinsics.checkNotNullParameter(context, "context");
        if (bi8.R()) {
            cropRatioArr = new CropRatio[]{CropRatio.RATIO_1_1, CropRatio.RATIO_16_9};
        } else {
            cropRatioArr = CropRatio.values();
        }
        this.b = cropRatioArr;
    }

    public final void a(v3d v3d, boolean z) {
        int reasonType = getReasonType(false, this.mScanCountNotInCharging, 5000);
        long endNativeHeapSize = getEndNativeHeapSize(v3d);
        HashMap hashMap = new HashMap();
        hashMap.put("is_monitor", String.valueOf(z));
        vej generateScanTrackItem = generateScanTrackItem("AutoCropScanner", endNativeHeapSize, reasonType, hashMap);
        kg8.b("GalleryScan.AutoCropScanner", 3, "track, recordItem = " + generateScanTrackItem);
        Intrinsics.checkNotNull(generateScanTrackItem);
        sej.b(generateScanTrackItem);
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return 16;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "AutoCropScanner";
    }

    @Override // com.oplus.aiunit.vision.vm8, com.oplus.aiunit.vision.rda
    public final void onMonitorRecord(v3d v3d, boolean z) {
        Intrinsics.checkNotNullParameter(v3d, NotificationCompat.CATEGORY_EVENT);
        super.onMonitorRecord(v3d, z);
        markConditionsOnStartScan();
        a(v3d, true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x011d, code lost:
        if (((java.util.List) com.oplus.aiunit.vision.tmb.a(r11, -1)).size() >= 500) goto L_0x0122;
     */
    @Override // com.oplus.aiunit.vision.vm8
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onScan(int r17, com.oplus.aiunit.vision.aej r18) {
        /*
        // Method dump skipped, instructions count: 581
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vf1.onScan(int, com.oplus.aiunit.vision.aej):void");
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        return false;
    }
}
