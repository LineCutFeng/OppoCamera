package com.oplus.tbluniformeditor.plugins.beauty.engine;

import com.arcsoft.livebroadcast.ArcSpotlightBeautyGPU;
import com.arcsoft.livebroadcast.ArcSpotlightVersion;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.onb;
import com.oplus.aiunit.vision.yge;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.tbluniformeditor.plugins.beauty.entry.BeautyEntry;
import java.util.Map;

/* loaded from: classes2.dex */
public class BeautyEngine {
    private static final int ASL_NO_ERROR = 0;
    private static final int ORIENTATION = 0;
    private static final String TAG = e93.d("BeautyEngine");
    private ArcSpotlightBeautyGPU mArcBeauty;
    private boolean mHasInitialized = false;

    public BeautyEngine() {
        int i;
        ArcSpotlightBeautyGPU arcSpotlightBeautyGPU = new ArcSpotlightBeautyGPU();
        this.mArcBeauty = arcSpotlightBeautyGPU;
        ArcSpotlightVersion version = arcSpotlightBeautyGPU.getVersion();
        String str = TAG;
        StringBuilder sb = new StringBuilder("[BeautyEngine] contract, version: ");
        if (version != null) {
            i = version.Version;
        } else {
            i = 0;
        }
        sb.append(i);
        cj0.c(str, sb.toString());
    }

    private String getErrorMessage(int i) {
        if (i == 32768) {
            return "Spotlight engine verify package name failed";
        }
        switch (i) {
            case 0:
                return "No error";
            case 1:
                return IndexProtocol.ERROR_MSG_UNKNOWN;
            case 2:
                return "Input invalid parameters";
            case 3:
                return "Unsupported processing";
            case 4:
                return "No enough memory";
            case 5:
                return "Bad state";
            case 6:
                return "Not found necessary file";
            case 7:
                return "Spotlight engine is time expired";
            default:
                return onb.a("Excepted error (code: ", i, ")");
        }
    }

    private void oneKeyBeautySetLevels(Map<String, BeautyEntry> map) {
        if (map == null) {
            cj0.f(TAG, "[oneKeyBeautySetLevels] fail: beautyConfigMap is null", null);
            return;
        }
        for (Map.Entry<String, BeautyEntry> entry : map.entrySet()) {
            BeautyEntry value = entry.getValue();
            this.mArcBeauty.setFeatureLevel(value.getType().getBeautyFeature(), value.getCurrentLevel());
        }
    }

    public boolean hasInitialized() {
        return this.mHasInitialized;
    }

    public boolean initEngine() {
        try {
            if (this.mArcBeauty.initialize() == 0) {
                this.mHasInitialized = true;
            }
        } catch (Exception e) {
            yge.b(e, new StringBuilder("[initEngine] fail: "), TAG, null);
        }
        String str = TAG;
        cj0.c(str, "[initEngine] success: " + this.mHasInitialized);
        return this.mHasInitialized;
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00ff  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0127  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean process(com.oplus.tbluniformeditor.plugins.beauty.engine.BeautyFacePreProcessEngine r23, int r24, int r25, int r26, int r27, java.util.Map<java.lang.String, com.oplus.tbluniformeditor.plugins.beauty.entry.BeautyEntry> r28) {
        /*
        // Method dump skipped, instructions count: 336
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.beauty.engine.BeautyEngine.process(com.oplus.tbluniformeditor.plugins.beauty.engine.BeautyFacePreProcessEngine, int, int, int, int, java.util.Map):boolean");
    }

    public void release() {
        if (this.mHasInitialized) {
            try {
                this.mArcBeauty.uninitialize();
            } catch (Exception e) {
                yge.b(e, new StringBuilder("[release] fail: "), TAG, null);
            }
            this.mHasInitialized = false;
            cj0.c(TAG, "[release] success: done");
        }
    }
}
