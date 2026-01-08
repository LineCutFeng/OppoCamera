package com.oplus.ocrclient;

import android.graphics.Bitmap;
import com.coloros.ocrservice.IClassifyEngine;
import com.coloros.ocrservice.IDetEngine;
import com.coloros.ocrservice.IOcrEngine;
import com.coloros.ocrservice.IOcrObserver;
import com.coloros.ocrservice.IPaddleEngine;
import com.oplus.aiunit.vision.pz9;
import com.oplus.ocrclient.OcrClient;

/* compiled from: OcrClient.java */
/* loaded from: classes11.dex */
public final class b implements OcrClient.b<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Bitmap f15954a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ OcrClient e;

    public b(OcrClient ocrClient, Bitmap bitmap, boolean z, boolean z2, int i) {
        this.e = ocrClient;
        this.f15954a = bitmap;
        this.b = z;
        this.c = z2;
        this.d = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.ocrclient.OcrClient.b
    public final Boolean a(IOcrEngine iOcrEngine, IClassifyEngine iClassifyEngine, IPaddleEngine iPaddleEngine, IDetEngine iDetEngine) {
        Bitmap bitmap = this.f15954a;
        if (bitmap == null || bitmap.isRecycled()) {
            pz9.a(5, "OcrClient", "ocrBitmap is null or recycle!");
            return Boolean.FALSE;
        } else if (iOcrEngine == null || this.e.c == null) {
            pz9.a(5, "OcrClient", "ocr ocrEngine is null!");
            return Boolean.FALSE;
        } else {
            boolean z = this.b;
            IOcrObserver.Stub stub = null;
            if (z || this.c) {
                Bitmap bitmap2 = this.f15954a;
                int i = this.d;
                OcrClient.Connection connection = this.e.c;
                if (connection != null) {
                    stub = connection.f;
                }
                iOcrEngine.ocrWithPriority(bitmap2, i, z, stub);
            } else {
                Bitmap bitmap3 = this.f15954a;
                int i2 = this.d;
                OcrClient.Connection connection2 = this.e.c;
                if (connection2 != null) {
                    stub = connection2.f;
                }
                iOcrEngine.ocr(bitmap3, i2, z, stub);
            }
            return Boolean.TRUE;
        }
    }
}
