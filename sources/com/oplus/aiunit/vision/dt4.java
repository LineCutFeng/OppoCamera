package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class dt4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ dn9 f3404a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ dt4(dn9 dn9, boolean z) {
        this.f3404a = dn9;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dn9 dn9 = this.f3404a;
        Intrinsics.checkNotNullParameter(dn9, "$observer");
        dn9.onChange(this.b);
    }
}
