package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;

/* compiled from: PhotoDetailsOverlay.kt */
/* loaded from: classes9.dex */
public final class rpf implements jae {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ lpf f9566a;

    public rpf(lpf lpf) {
        this.f9566a = lpf;
    }

    @Override // com.oplus.aiunit.vision.jae
    public final void a(xmf xmf) {
        Intrinsics.checkNotNullParameter(xmf, "photoDetails");
        lpf lpf = this.f9566a;
        brf I = lpf.p().I();
        vpf vpf = new vpf(xmf, lpf);
        Intrinsics.checkNotNullParameter(I, "scope");
        Intrinsics.checkNotNullParameter(vpf, "block");
        fw4.e(I, tfj.i(Dispatchers.INSTANCE).getImmediate(), vpf);
    }
}
