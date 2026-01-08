package com.oplus.aiunit.vision;

/* compiled from: MoveToOperation.kt */
/* loaded from: classes8.dex */
public final class r9d implements y18 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s9d f9341a;

    public r9d(s9d s9d) {
        this.f9341a = s9d;
    }

    @Override // com.oplus.aiunit.vision.y18
    public final void a(int i, String str, boolean z) {
        if (z) {
            this.f9341a.w();
            return;
        }
        kg8.K("MoveToOperation", dl2.a("downloadOrigAndMoveTo, download fail , errCode is ", i, ", errMsg is ", str), null);
        gxc.m(this.f9341a, "result_failed", null, null, true, 6);
    }
}
