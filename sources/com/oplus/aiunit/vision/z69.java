package com.oplus.aiunit.vision;

/* compiled from: GlideSuppliers.java */
/* loaded from: classes5.dex */
public final class z69 implements a79<Object> {

    /* renamed from: a  reason: collision with root package name */
    public volatile Object f12862a;
    public final /* synthetic */ a79 b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public z69(a79 a79) {
        this.b = a79;
    }

    @Override // com.oplus.aiunit.vision.a79
    public final Object get() {
        if (this.f12862a == null) {
            synchronized (this) {
                if (this.f12862a == null) {
                    Object obj = this.b.get();
                    im5.b(obj);
                    this.f12862a = obj;
                }
            }
        }
        return this.f12862a;
    }
}
