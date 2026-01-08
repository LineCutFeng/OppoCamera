package com.oplus.aiunit.vision;

import com.oplus.ocrclient.OcrClient;
import com.oplus.ocrservice.DetResult;

/* compiled from: OcrClient.java */
/* loaded from: classes11.dex */
public final class etd implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OcrClient f3839a;

    public etd(OcrClient ocrClient, DetResult detResult) {
        this.f3839a = ocrClient;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3839a.getClass();
        pz9.a(5, "OcrClient", "dispatchDetResult listener is null");
    }
}
