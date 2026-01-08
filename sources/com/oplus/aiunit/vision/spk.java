package com.oplus.aiunit.vision;

import androidx.media3.common.SimpleBasePlayer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class spk implements SimpleBasePlayer.PositionSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f10032a;
    public final /* synthetic */ long b;
    public final /* synthetic */ float c;

    public /* synthetic */ spk(long j, long j2, float f) {
        this.f10032a = j;
        this.b = j2;
        this.c = f;
    }

    @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
    public final long get() {
        return SimpleBasePlayer.PositionSupplier.lambda$getExtrapolating$1(this.f10032a, this.b, this.c);
    }
}
