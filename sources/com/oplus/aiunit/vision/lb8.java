package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: FrameRenderingReplyImpl.kt */
/* loaded from: classes9.dex */
public final class lb8 implements waa {

    /* renamed from: a  reason: collision with root package name */
    public final waa f6694a;

    public lb8(waa waa) {
        this.f6694a = waa;
    }

    @Override // com.oplus.aiunit.vision.waa
    public final void G0(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "errorMessage");
        waa waa = this.f6694a;
        if (waa != null) {
            waa.G0(i, str);
        }
    }

    @Override // com.oplus.aiunit.vision.waa
    public final void X(String str) {
        Intrinsics.checkNotNullParameter(str, "cause");
        waa waa = this.f6694a;
        if (waa != null) {
            waa.X(str);
        }
    }

    @Override // com.oplus.aiunit.vision.waa
    public final void n() {
        waa waa = this.f6694a;
        if (waa != null) {
            waa.n();
        }
    }
}
