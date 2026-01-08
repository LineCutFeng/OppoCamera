package com.coui.appcompat.scroll;

import android.os.Bundle;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.version.COUIVersionUtil;
import com.oplus.aiunit.vision.vm2;
import com.oplus.dynamicframerate.DynamicFrameRateManager;

/* loaded from: classes5.dex */
public class COUlFrameRateScrollSceneHelper {
    public static final int ANIMATION_TYPE_LIST_SCROLL = 10102;
    public static final int FRAME_RATE_MIN_SUB_SDK = 10;
    public static final String TAG = "COUlFrameRateHelper";
    private boolean mFrameRateIsOpening = false;
    private boolean mSupportRateVSdk;

    public COUlFrameRateScrollSceneHelper(boolean z) {
        enableFrameRate(z);
    }

    public final void enableFrameRate(boolean z) {
        if (!z || !COUIVersionUtil.checkOPlusViewSubSDK(34, 10)) {
            this.mSupportRateVSdk = false;
            return;
        }
        int dynamicFrameRateType = DynamicFrameRateManager.getDynamicFrameRateType();
        if (dynamicFrameRateType == 1 || dynamicFrameRateType == 2) {
            this.mSupportRateVSdk = true;
        }
    }

    public void setFrameRate(boolean z) {
        int i;
        if (!this.mSupportRateVSdk) {
            COUILog.d(TAG, "SetFrameRate not success, mSupportRateVSdk is false");
        } else if (this.mFrameRateIsOpening != z) {
            if (z) {
                i = -1;
            } else {
                i = -2;
            }
            DynamicFrameRateManager.setFrameRate(this, (int) ANIMATION_TYPE_LIST_SCROLL, i, (Bundle) null);
            COUILog.d(TAG, vm2.b("setFrameRate isStart:", z), new Throwable());
            this.mFrameRateIsOpening = z;
        }
    }
}
