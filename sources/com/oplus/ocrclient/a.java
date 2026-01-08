package com.oplus.ocrclient;

import android.graphics.Bitmap;
import com.coloros.ocrservice.IClassifyEngine;
import com.coloros.ocrservice.IDetEngine;
import com.coloros.ocrservice.IOcrEngine;
import com.coloros.ocrservice.IPaddleEngine;
import com.oplus.aiunit.vision.pz9;
import com.oplus.ocrclient.OcrClient;
import com.oplus.ocrservice.ClassifyLabel;

/* compiled from: OcrClient.java */
/* loaded from: classes11.dex */
public final class a implements OcrClient.b<ClassifyLabel[]> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Bitmap f15953a;

    public a(Bitmap bitmap) {
        this.f15953a = bitmap;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.ocrclient.OcrClient.b
    public final ClassifyLabel[] a(IOcrEngine iOcrEngine, IClassifyEngine iClassifyEngine, IPaddleEngine iPaddleEngine, IDetEngine iDetEngine) {
        if (iClassifyEngine != null) {
            return iClassifyEngine.classifyImageBlocking(this.f15953a);
        }
        pz9.a(5, "OcrClient", "classifyBlocking classifyEngine is null!");
        return null;
    }
}
