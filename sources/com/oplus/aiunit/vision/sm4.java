package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.bpa;

/* compiled from: CommonTexture.kt */
/* loaded from: classes10.dex */
public final class sm4 implements bpa.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ rm4 f9987a;

    public sm4(rm4 rm4) {
        this.f9987a = rm4;
    }

    @Override // com.oplus.aiunit.vision.bpa.a
    public final void a() {
        boolean z;
        rm4 rm4 = this.f9987a;
        if (rm4.getTarget() == 36197) {
            z = true;
        } else {
            z = false;
        }
        rm4.w = z;
        rm4 rm42 = this.f9987a;
        if (rm42.w) {
            rm42.u = true;
        }
    }
}
