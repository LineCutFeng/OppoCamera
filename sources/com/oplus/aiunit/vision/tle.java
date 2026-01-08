package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.jle;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class tle implements haa {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CoroutineScope f10404a;
    public final /* synthetic */ jle b;

    public /* synthetic */ tle(CoroutineScope coroutineScope, jle jle) {
        this.f10404a = coroutineScope;
        this.b = jle;
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.s2.a.invokeSuspend$lambda$3(this.f10404a, this.b);
    }
}
