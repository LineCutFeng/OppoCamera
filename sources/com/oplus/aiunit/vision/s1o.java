package com.oplus.aiunit.vision;

/* compiled from: WhiteScreenLoadingHelper.java */
/* loaded from: classes8.dex */
public final class s1o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t1o f9726a;

    public s1o(t1o t1o) {
        this.f9726a = t1o;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mtb mtb;
        t1o t1o = this.f9726a;
        if (!t1o.e.isFinishing() && !t1o.e.isDestroyed() && (mtb = t1o.g) != null && mtb.f()) {
            t1o.g.b();
        }
    }
}
