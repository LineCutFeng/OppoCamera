package com.oplus.aiunit.vision;

/* compiled from: PublisherDataProcess.kt */
/* loaded from: classes10.dex */
public abstract class n8i<T, R> implements f8a<T> {

    /* renamed from: a  reason: collision with root package name */
    public T f7488a;
    public boolean b = true;

    @Override // com.oplus.aiunit.vision.f8a
    public final void a(T t) {
        kg8.e("PublisherDataProcess", "process, isResumed = " + this.b + ", data = " + t, null);
        if (this.b) {
            k8i<R> c = c();
            if (c != null) {
                c.a(b(t));
                return;
            }
            return;
        }
        this.f7488a = t;
    }

    public abstract R b(T t);

    public abstract k8i<R> c();
}
