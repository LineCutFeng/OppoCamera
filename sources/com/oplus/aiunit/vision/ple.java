package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.jle;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class ple implements haa {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ jle f8555a;
    public final /* synthetic */ long b;

    public /* synthetic */ ple(jle jle, long j) {
        this.f8555a = jle;
        this.b = j;
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.l.invoke$lambda$0(this.f8555a, this.b);
    }
}
