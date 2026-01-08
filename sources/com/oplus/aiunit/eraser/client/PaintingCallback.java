package com.oplus.aiunit.eraser.client;

import com.oplus.aiunit.eraser.data.InpaintingResult;

/* loaded from: classes6.dex */
public interface PaintingCallback {
    void onComplete(int i, InpaintingResult inpaintingResult);

    void onProgress(int i);
}
