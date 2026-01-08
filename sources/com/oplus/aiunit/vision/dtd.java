package com.oplus.aiunit.vision;

import com.oplus.ocrclient.OcrClient;
import com.oplus.ocrservice.PaddleResult;

/* compiled from: OcrClient.java */
/* loaded from: classes11.dex */
public final class dtd implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OcrClient f3410a;

    public dtd(OcrClient ocrClient, PaddleResult paddleResult) {
        this.f3410a = ocrClient;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3410a.getClass();
        pz9.a(5, "OcrClient", "dispatchPaddleResult listener is null");
    }
}
