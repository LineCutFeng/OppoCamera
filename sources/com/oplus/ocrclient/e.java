package com.oplus.ocrclient;

import android.graphics.Bitmap;
import com.coloros.ocrservice.IClassifyEngine;
import com.coloros.ocrservice.IDetEngine;
import com.coloros.ocrservice.IOcrEngine;
import com.coloros.ocrservice.IPaddleEngine;
import com.oplus.aiunit.vision.pz9;
import com.oplus.ocrclient.OcrClient;
import com.oplus.ocrservice.DetResult;

/* compiled from: OcrClient.java */
/* loaded from: classes11.dex */
public final class e implements OcrClient.b<DetResult> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Bitmap f15957a;

    public e(Bitmap bitmap) {
        this.f15957a = bitmap;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.ocrclient.OcrClient.b
    public final DetResult a(IOcrEngine iOcrEngine, IClassifyEngine iClassifyEngine, IPaddleEngine iPaddleEngine, IDetEngine iDetEngine) {
        if (iDetEngine != null) {
            return iDetEngine.predictImageBlocking(this.f15957a);
        }
        pz9.a(5, "OcrClient", "predictBlocking DetEngine is null!");
        return null;
    }
}
