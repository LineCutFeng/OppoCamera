package com.oplus.ocrclient;

import android.graphics.Bitmap;
import com.coloros.ocrservice.IClassifyEngine;
import com.coloros.ocrservice.IDetEngine;
import com.coloros.ocrservice.IOcrEngine;
import com.coloros.ocrservice.IPaddleEngine;
import com.oplus.aiunit.vision.pz9;
import com.oplus.ocrclient.OcrClient;
import com.oplus.ocrservice.PaddleResult;

/* compiled from: OcrClient.java */
/* loaded from: classes11.dex */
public final class f implements OcrClient.b<PaddleResult> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Bitmap f15958a;
    public final /* synthetic */ OcrClient b;

    public f(OcrClient ocrClient, Bitmap bitmap) {
        this.b = ocrClient;
        this.f15958a = bitmap;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.ocrclient.OcrClient.b
    public final PaddleResult a(IOcrEngine iOcrEngine, IClassifyEngine iClassifyEngine, IPaddleEngine iPaddleEngine, IDetEngine iDetEngine) {
        Bitmap bitmap = this.f15958a;
        if (bitmap == null || bitmap.isRecycled()) {
            pz9.a(5, "OcrClient", "predictBlocking bitmap is null or recycle!");
        } else if (iPaddleEngine != null && this.b.c != null) {
            return iPaddleEngine.predictImageBlocking(this.f15958a);
        } else {
            pz9.a(5, "OcrClient", "predictBlocking paddleEngine is null!");
        }
        return null;
    }
}
