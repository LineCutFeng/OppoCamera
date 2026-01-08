package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class mlj implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f7226a;
    public final /* synthetic */ long b;

    public /* synthetic */ mlj(boolean z, long j) {
        this.f7226a = z;
        this.b = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder sb = new StringBuilder("generateResult, isOnlyFuzzySearchResult=");
        sb.append(this.f7226a);
        sb.append(", generateGridTime, cost time:");
        kg8 kg8 = kg8.f6299a;
        return gg8.a(System.currentTimeMillis(), this.b, sb);
    }
}
