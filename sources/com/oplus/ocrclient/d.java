package com.oplus.ocrclient;

import com.oplus.ocrclient.OcrClient;
import com.oplus.ocrservice.OcrResult;

/* compiled from: OcrClient.java */
/* loaded from: classes11.dex */
public final class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OcrResult f15956a;
    public final /* synthetic */ OcrClient b;

    public d(OcrClient ocrClient, OcrResult ocrResult) {
        this.b = ocrClient;
        this.f15956a = ocrResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OcrClient.d dVar = this.b.b;
        if (dVar != null) {
            dVar.onResult(this.f15956a);
        }
    }
}
