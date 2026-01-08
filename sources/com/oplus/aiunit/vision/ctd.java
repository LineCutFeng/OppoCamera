package com.oplus.aiunit.vision;

import com.oplus.ocrclient.OcrClient;
import com.oplus.ocrservice.ClassifyLabel;

/* compiled from: OcrClient.java */
/* loaded from: classes11.dex */
public final class ctd implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OcrClient f2984a;

    public ctd(OcrClient ocrClient, ClassifyLabel[] classifyLabelArr) {
        this.f2984a = ocrClient;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2984a.getClass();
    }
}
