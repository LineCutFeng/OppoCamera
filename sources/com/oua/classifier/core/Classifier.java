package com.oua.classifier.core;

import com.oua.classifier.task.a;
import com.oua.classifier.worker.a;
import java.util.Map;

/* loaded from: classes4.dex */
public interface Classifier {
    public static final String TAG = "oua_Classifier";

    /* loaded from: classes4.dex */
    public enum RuntimeMetric {
        DECODER_TYPE,
        INFERRED_FRAMES,
        DECODED_FRAMES,
        VIDEO_DURATION,
        DECODE_TIME,
        PREPROCESS_TIME,
        INFER_TIME,
        FRAME_WIDTH,
        FRAME_HEIGHT
    }

    void close();

    Map<String, String> getSpecInfo();

    void run(a aVar, a.AbstractC1071a aVar2);

    void run(com.oua.classifier.task.a aVar, a.AbstractC1071a aVar2, boolean z);

    void setTimeLimit(int i);
}
