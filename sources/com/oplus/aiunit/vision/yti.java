package com.oplus.aiunit.vision;

import android.graphics.Bitmap;

/* compiled from: RepairVM.kt */
/* loaded from: classes10.dex */
public final class yti implements yae<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ rti f12713a;

    public yti(rti rti) {
        this.f12713a = rti;
    }

    @Override // com.oplus.aiunit.vision.yae
    public final void onFail(int i, String str) {
        this.f12713a.q();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.yae
    public final void onFinish(Bitmap bitmap) {
        rti.o(this.f12713a, bitmap);
    }
}
