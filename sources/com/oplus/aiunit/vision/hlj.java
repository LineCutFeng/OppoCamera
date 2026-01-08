package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class hlj implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f5131a;

    public /* synthetic */ hlj(long j) {
        this.f5131a = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder sb = new StringBuilder("[generateResult] query costTime = ");
        kg8 kg8 = kg8.f6299a;
        return gg8.a(System.currentTimeMillis(), this.f5131a, sb);
    }
}
