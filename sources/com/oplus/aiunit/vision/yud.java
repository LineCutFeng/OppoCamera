package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import com.oplus.gallery.business_lib.supertext.a;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: OcrScanner.java */
/* loaded from: classes9.dex */
public final class yud extends vm8 {
    public static final Object e = new Object();
    public a b;
    public final boolean d;

    /* renamed from: a  reason: collision with root package name */
    public ArrayList f12721a = new ArrayList();
    public int c = 0;

    public yud(Context context) {
        super(context);
        boolean z = false;
        h7a h7a = (h7a) ((GalleryApplication) this.mContext.getApplicationContext()).a(h7a.class);
        if (h7a == null) {
            kg8.l("GalleryScan.OcrScanner", 3, "isSupportSupportText, configAbility is null, return false", null);
        } else {
            z = Boolean.TRUE.equals(h7a.l6("feature_is_support_super_text_v2", false));
            h7a.close();
        }
        this.d = z;
    }

    /* JADX WARNING: Removed duplicated region for block: B:65:0x01e0  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x02f9  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0316  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0318  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x033c A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(int r30) {
        /*
        // Method dump skipped, instructions count: 891
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.yud.a(int):void");
    }

    public final void b(v3d v3d, boolean z) {
        int reasonType = getReasonType(true, this.c, 1000);
        long endNativeHeapSize = getEndNativeHeapSize(v3d);
        HashMap hashMap = new HashMap();
        hashMap.put("scan_format_count", this.mScanFormatCount.toString());
        hashMap.put("is_monitor", String.valueOf(z));
        vej generateScanTrackItem = generateScanTrackItem("OcrScanner", endNativeHeapSize, reasonType, hashMap);
        kg8.b("GalleryScan.OcrScanner", 3, "trackOcrScan, recordItem = " + generateScanTrackItem.toString());
        sej.b(generateScanTrackItem);
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return 32;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "OcrScanner";
    }

    @Override // com.oplus.aiunit.vision.vm8, com.oplus.aiunit.vision.rda
    public final void onMonitorRecord(@NonNull v3d v3d, boolean z) {
        super.onMonitorRecord(v3d, z);
        markConditionsOnStartScan();
        kg8.b("GalleryScan.OcrScanner", 3, "onMonitorRecord, event = " + v3d.toString() + ", reachThreshold = " + z);
        b(v3d, true);
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x02b9  */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x02bf A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x012e  */
    @Override // com.oplus.aiunit.vision.vm8
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onScan(int r14, com.oplus.aiunit.vision.aej r15) {
        /*
        // Method dump skipped, instructions count: 886
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.yud.onScan(int, com.oplus.aiunit.vision.aej):void");
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        return true;
    }
}
