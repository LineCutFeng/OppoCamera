package com.oplus.aiunit.vision;

import java.util.Set;

/* compiled from: CryptoCore.java */
/* loaded from: classes.dex */
public final class zz4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Set f13194a;
    public final /* synthetic */ int b;
    public final /* synthetic */ a05 c;

    public zz4(a05 a05, Set set, int i) {
        this.c = a05;
        this.f13194a = set;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t0m.c(new yz4(0, this, this.f13194a));
        t0m.b().postDelayed(this, ((long) this.b) * 1000);
    }
}
