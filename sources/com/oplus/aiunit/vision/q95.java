package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.p95;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class q95 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p95.b.a f8874a;
    public final /* synthetic */ ax2 b;
    public final /* synthetic */ Throwable c;

    public /* synthetic */ q95(p95.b.a aVar, ax2 ax2, Throwable th) {
        this.f8874a = aVar;
        this.b = ax2;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.onFailure(p95.b.this, this.c);
    }
}
