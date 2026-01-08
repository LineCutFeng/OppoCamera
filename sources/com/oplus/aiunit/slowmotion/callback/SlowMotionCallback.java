package com.oplus.aiunit.slowmotion.callback;

import com.oplus.aiunit.aikit.base.callback.BaseCallback;
import com.oplus.aiunit.slowmotion.data.AvailableRspData;
import com.oplus.aiunit.slowmotion.data.ProcessRspData;

/* loaded from: classes7.dex */
public interface SlowMotionCallback extends BaseCallback {
    void onDataAvailable(AvailableRspData availableRspData);

    void onProcess(ProcessRspData processRspData);
}
