package com.oplus.aiunit.vision;

/* compiled from: AiRepairSheet.java */
/* loaded from: classes10.dex */
public final class j90 implements yae {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h90 f5806a;

    public j90(h90 h90) {
        this.f5806a = h90;
    }

    @Override // com.oplus.aiunit.vision.yae
    public final void onFail(int i, String str) {
        pe6 pe6 = this.f5806a.e.h;
        if (pe6 != null) {
            pe6.q0(2);
        }
    }

    @Override // com.oplus.aiunit.vision.yae
    public final void onFinish(Object obj) {
        this.f5806a.e0();
    }
}
