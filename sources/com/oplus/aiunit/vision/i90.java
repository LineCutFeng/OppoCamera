package com.oplus.aiunit.vision;

import android.graphics.Bitmap;

/* compiled from: AiRepairSheet.java */
/* loaded from: classes10.dex */
public final class i90 implements yae<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h90 f5394a;

    public i90(h90 h90) {
        this.f5394a = h90;
    }

    @Override // com.oplus.aiunit.vision.yae
    public final void onFail(int i, String str) {
        this.f5394a.d0();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.yae
    public final void onFinish(Bitmap bitmap) {
        h90.a0(this.f5394a, bitmap);
    }
}
