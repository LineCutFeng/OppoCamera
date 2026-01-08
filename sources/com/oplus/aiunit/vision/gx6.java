package com.oplus.aiunit.vision;

/* compiled from: EditorWatermarkUIController.kt */
/* loaded from: classes10.dex */
public final class gx6 implements i3a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ dx6 f4826a;

    public gx6(dx6 dx6) {
        this.f4826a = dx6;
    }

    @Override // com.oplus.aiunit.vision.i3a
    public final void a() {
        dx6 dx6 = this.f4826a;
        int i = dx6.B;
        if (i == 0) {
            dx6.z0(dx6, new ex6());
        } else if (i == 1) {
            dx6.J0();
            dx6.A0(false);
        } else if (i != 3) {
            dx6.A0(false);
        } else if (!dx6.u) {
            dx6.z0(dx6, new fx6());
            dx6.N0();
        } else {
            return;
        }
        dx6.B = -1;
    }
}
