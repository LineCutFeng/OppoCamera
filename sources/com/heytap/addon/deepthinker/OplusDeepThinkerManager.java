package com.heytap.addon.deepthinker;

import com.coloros.deepthinker.IColorDeepThinkerManager;
import com.heytap.addon.eventhub.sdk.aidl.EventRequestConfig;
import com.heytap.addon.eventhub.sdk.aidl.IEventCallback;
import com.heytap.addon.eventhub.sdk.aidl.proton.deepsleep.TotalPredictResult;
import com.heytap.addon.utils.VersionUtils;
import com.oplus.deepthinker.IOplusDeepThinkerManager;

/* loaded from: classes6.dex */
public class OplusDeepThinkerManager implements IOplusDeepThinkerManager {
    private IColorDeepThinkerManager mIColorDeepThinkerManager;
    private IOplusDeepThinkerManager mIOplusDeepThinkerManager;

    public OplusDeepThinkerManager(IOplusDeepThinkerManager iOplusDeepThinkerManager) {
        this.mIOplusDeepThinkerManager = iOplusDeepThinkerManager;
    }

    @Override // com.heytap.addon.deepthinker.IOplusDeepThinkerManager
    public TotalPredictResult getDeepSleepTotalPredictResult() {
        if (VersionUtils.greaterOrEqualsToR()) {
            com.oplus.deepthinker.sdk.aidl.proton.deepsleep.TotalPredictResult deepSleepTotalPredictResult = this.mIOplusDeepThinkerManager.getDeepSleepTotalPredictResult();
            if (deepSleepTotalPredictResult != null) {
                return new TotalPredictResult(deepSleepTotalPredictResult);
            }
            return null;
        }
        com.coloros.deepthinker.sdk.aidl.proton.deepsleep.TotalPredictResult deepSleepTotalPredictResult2 = this.mIColorDeepThinkerManager.getDeepSleepTotalPredictResult();
        if (deepSleepTotalPredictResult2 != null) {
            return new TotalPredictResult(deepSleepTotalPredictResult2);
        }
        return null;
    }

    @Override // com.heytap.addon.deepthinker.IOplusDeepThinkerManager
    public boolean registerCallback(IEventCallback iEventCallback, EventRequestConfig eventRequestConfig) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mIOplusDeepThinkerManager.registerCallback(iEventCallback.getEventCallbackR(), eventRequestConfig.getEventRequestConfigR());
        }
        return this.mIColorDeepThinkerManager.registerCallback(iEventCallback.getEventCallbackQ(), eventRequestConfig.getEventRequestConfigQ());
    }

    @Override // com.heytap.addon.deepthinker.IOplusDeepThinkerManager
    public boolean unregisterCallback(IEventCallback iEventCallback) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mIOplusDeepThinkerManager.unregisterCallback(iEventCallback.getEventCallbackR());
        }
        return this.mIColorDeepThinkerManager.unregisterCallback(iEventCallback.getEventCallbackQ());
    }

    public OplusDeepThinkerManager(IColorDeepThinkerManager iColorDeepThinkerManager) {
        this.mIColorDeepThinkerManager = iColorDeepThinkerManager;
    }
}
