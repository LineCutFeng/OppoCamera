package com.oplus.aiunit.vision;

/* compiled from: AsyncDbCommand.java */
/* loaded from: classes11.dex */
public final class ea1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f3595a;
    public final /* synthetic */ fa1 b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public ea1(fa1 fa1, Object obj) {
        this.b = fa1;
        this.f3595a = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h35 h35 = this.b.f4050a;
        if (h35 != null) {
            h35.onResult(this.f3595a);
        }
    }
}
