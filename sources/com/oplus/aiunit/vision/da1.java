package com.oplus.aiunit.vision;

/* compiled from: AsyncDbCommand.java */
/* loaded from: classes11.dex */
public final class da1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ fa1 f3168a;

    public da1(fa1 fa1) {
        this.f3168a = fa1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            fa1 fa1 = this.f3168a;
            t3c.a().post(new ea1(fa1, fa1.a()));
        } catch (Exception e) {
            kg8.o("AsyncDbCommand", "run", e);
        }
    }
}
