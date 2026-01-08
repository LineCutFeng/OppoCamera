package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;

/* compiled from: EngineResource.java */
/* loaded from: classes5.dex */
public final class q87<Z> implements zwi<Z> {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f8861a;
    public final boolean b;
    public final zwi<Z> c;
    public final a d;
    public final heb e;
    public int f;
    public boolean g;

    /* compiled from: EngineResource.java */
    /* loaded from: classes5.dex */
    public interface a {
        void a(heb heb, q87<?> q87);
    }

    public q87(zwi<Z> zwi, boolean z, boolean z2, heb heb, a aVar) {
        im5.b(zwi);
        this.c = zwi;
        this.f8861a = z;
        this.b = z2;
        this.e = heb;
        im5.b(aVar);
        this.d = aVar;
    }

    @Override // com.oplus.aiunit.vision.zwi
    @NonNull
    public final Class<Z> a() {
        return this.c.a();
    }

    public final synchronized void b() {
        if (!this.g) {
            this.f++;
        } else {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
    }

    public final void c() {
        boolean z;
        synchronized (this) {
            int i = this.f;
            if (i > 0) {
                z = true;
                int i2 = i - 1;
                this.f = i2;
                if (i2 != 0) {
                    z = false;
                }
            } else {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
        }
        if (z) {
            this.d.a(this.e, this);
        }
    }

    @Override // com.oplus.aiunit.vision.zwi
    @NonNull
    public final Z get() {
        return this.c.get();
    }

    @Override // com.oplus.aiunit.vision.zwi
    public final int getSize() {
        return this.c.getSize();
    }

    @Override // com.oplus.aiunit.vision.zwi
    public final synchronized void recycle() {
        if (this.f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        } else if (!this.g) {
            this.g = true;
            if (this.b) {
                this.c.recycle();
            }
        } else {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f8861a + ", listener=" + this.d + ", key=" + this.e + ", acquired=" + this.f + ", isRecycled=" + this.g + ", resource=" + this.c + '}';
    }
}
