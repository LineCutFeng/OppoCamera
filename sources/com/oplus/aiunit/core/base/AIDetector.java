package com.oplus.aiunit.core.base;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.callback.DetectStateCallback;
import com.oplus.aiunit.core.callback.ProcessCallback;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.core.protocol.common.ErrorCode;

/* loaded from: classes6.dex */
public interface AIDetector<I extends FrameInputSlot, O extends FrameOutputSlot> {
    I createInputSlot();

    O createOutputSlot();

    int getApiLevel();

    int getDetectorState();

    Bundle getExtras();

    String getName();

    default int getProtocol() {
        return AIProtocol.getClientProtocol();
    }

    boolean isSupported();

    ErrorCode process(I i, O o);

    void processAsync(I i, ProcessCallback<O> processCallback);

    int start();

    void startDetectAsync(@NonNull DetectStateCallback detectStateCallback);

    int stop();

    void stopAsync();
}
