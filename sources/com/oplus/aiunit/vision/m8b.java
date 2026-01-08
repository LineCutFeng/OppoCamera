package com.oplus.aiunit.vision;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class m8b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l8b f7077a;
    public final /* synthetic */ z7b b;
    public final /* synthetic */ int c;

    public /* synthetic */ m8b(l8b l8b, z7b z7b, int i) {
        this.f7077a = l8b;
        this.b = z7b;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l8b l8b = this.f7077a;
        l8b.q = l8b.a(this.b, this.c);
        if (l8b.q != null) {
            l8b.q.show();
        }
    }
}
