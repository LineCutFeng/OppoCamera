package com.oplus.aiunit.aikit.base.plugin.common;

import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.callback.IAIMessenger;

/* loaded from: classes6.dex */
public interface BaseEngineInterface {
    String getAlgorithmVersion();

    String getPluginVersion();

    int handleMethod(FramePackage framePackage, String str, IAIMessenger iAIMessenger);

    void release();
}
