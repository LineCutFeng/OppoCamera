package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.v9d;

/* compiled from: BaseSafeBox.kt */
/* loaded from: classes8.dex */
public final class iv1 implements rka {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ gv1<Object> f5643a;
    public final /* synthetic */ rka b;

    public iv1(gv1 gv1, v9d.a aVar) {
        this.f5643a = gv1;
        this.b = aVar;
    }

    @Override // com.oplus.aiunit.vision.rka
    public final void onFinished(int i, int i2) {
        gv1<Object> gv1 = this.f5643a;
        gv1.h(gv1);
        rka rka = this.b;
        if (rka != null) {
            rka.onFinished(i, i2);
        }
        gv1.h = null;
    }

    @Override // com.oplus.aiunit.vision.rka
    public final void onProgress(int i) {
        gv1.h(this.f5643a);
        rka rka = this.b;
        if (rka != null) {
            rka.onProgress(i);
        }
    }

    @Override // com.oplus.aiunit.vision.rka
    public final void onStarted() {
        gv1.h(this.f5643a);
        rka rka = this.b;
        if (rka != null) {
            rka.onStarted();
        }
    }

    @Override // com.oplus.aiunit.vision.rka
    public final void a() {
    }
}
