package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsAppAbility.kt */
/* loaded from: classes7.dex */
public abstract class fl implements m3a {

    /* renamed from: a  reason: collision with root package name */
    public z1a f4180a;

    @Override // com.oplus.aiunit.vision.m3a
    public void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        Intrinsics.checkNotNullParameter(z1a, "<set-?>");
        this.f4180a = z1a;
    }

    public final z1a U0() {
        z1a z1a = this.f4180a;
        if (z1a != null) {
            return z1a;
        }
        Intrinsics.throwUninitializedPropertyAccessException("abilityBus");
        return null;
    }

    @Override // com.oplus.aiunit.vision.m3a
    public void onTrimMemory(int i) {
        Intrinsics.checkNotNullParameter(this, "this");
    }

    @Override // com.oplus.aiunit.vision.m3a
    public void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
    }
}
