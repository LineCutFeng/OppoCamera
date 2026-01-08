package com.oplus.aiunit.vision;

import com.airbnb.lottie.model.layer.a;
import com.oplus.aiunit.vision.oq1;

/* compiled from: BaseLayer.java */
/* loaded from: classes.dex */
public final class sq1 implements oq1.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f10038a;

    public sq1(a aVar) {
        this.f10038a = aVar;
    }

    @Override // com.oplus.aiunit.vision.oq1.a
    public final void d() {
        boolean z;
        a aVar = this.f10038a;
        if (aVar.p.l() == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z != aVar.v) {
            aVar.v = z;
            aVar.m.invalidateSelf();
        }
    }
}
