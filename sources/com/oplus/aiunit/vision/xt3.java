package com.oplus.aiunit.vision;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class xt3 implements tj8 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ au3 f12257a;

    public /* synthetic */ xt3(au3 au3) {
        this.f12257a = au3;
    }

    @Override // com.oplus.aiunit.vision.tj8
    public final void a(int i) {
        boolean z;
        au3 au3 = this.f12257a;
        au3.getClass();
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (au3.j != z) {
            au3.j = z;
            au3.h.post(new ff(au3, 3));
        }
    }
}
