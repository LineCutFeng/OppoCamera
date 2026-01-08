package com.oplus.aiunit.breakframe.callback;

import com.oplus.aiunit.aikit.base.callback.BaseCallback;
import com.oplus.aiunit.breakframe.data.ImageRspData;
import com.oplus.aiunit.breakframe.data.ProcessRspData;
import com.oplus.aiunit.breakframe.data.VideoRspData;

/* loaded from: classes6.dex */
public interface BreakFrameCallback extends BaseCallback {
    void onImageDataAvailable(ImageRspData imageRspData);

    void onImageFinish();

    void onProcess(ProcessRspData processRspData);

    void onVideoDataAvailable(VideoRspData videoRspData);

    void onVideoFinish();
}
