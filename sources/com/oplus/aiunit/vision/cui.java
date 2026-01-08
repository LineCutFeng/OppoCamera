package com.oplus.aiunit.vision;

/* compiled from: RepairVM.kt */
/* loaded from: classes10.dex */
public final class cui implements yae<Object> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ rti f2998a;

    public cui(rti rti) {
        this.f2998a = rti;
    }

    @Override // com.oplus.aiunit.vision.yae
    public final void onFail(int i, String str) {
        this.f2998a.t(2);
    }

    @Override // com.oplus.aiunit.vision.yae
    public final void onFinish(Object obj) {
        this.f2998a.r();
    }
}
