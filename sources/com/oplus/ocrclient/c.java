package com.oplus.ocrclient;

import com.oplus.ocrclient.OcrClient;

/* compiled from: OcrClient.java */
/* loaded from: classes11.dex */
public final class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15955a;
    public final /* synthetic */ String b;
    public final /* synthetic */ OcrClient c;

    public c(OcrClient ocrClient, int i, String str) {
        this.c = ocrClient;
        this.f15955a = i;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OcrClient.d dVar = this.c.b;
        if (dVar != null) {
            dVar.onError(this.f15955a, this.b);
        }
    }
}
