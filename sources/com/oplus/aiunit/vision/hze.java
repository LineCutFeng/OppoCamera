package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ize;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class hze implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ vye f5288a;
    public final /* synthetic */ int b;

    public /* synthetic */ hze(vye vye, int i) {
        this.f5288a = vye;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ize.a.invokeSuspend$lambda$1(this.f5288a, this.b);
    }
}
