package com.oplus.aiunit.vision;

import androidx.media3.common.SimpleBasePlayer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class tpk implements SimpleBasePlayer.PositionSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f10463a;

    public /* synthetic */ tpk(long j) {
        this.f10463a = j;
    }

    @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
    public final long get() {
        return SimpleBasePlayer.PositionSupplier.lambda$getConstant$0(this.f10463a);
    }
}
