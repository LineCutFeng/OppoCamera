package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.jp7;
import com.oplus.aiunit.vision.v7l;

/* compiled from: LockedResource.java */
/* loaded from: classes5.dex */
public final class kzb<Z> implements zwi<Z>, jp7.d {
    public static final jp7.c e = jp7.a(20, new a());

    /* renamed from: a  reason: collision with root package name */
    public final v7l.a f6559a = new v7l.a();
    public zwi<Z> b;
    public boolean c;
    public boolean d;

    /* compiled from: LockedResource.java */
    /* loaded from: classes5.dex */
    public class a implements jp7.b<kzb<?>> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.jp7.b
        public final kzb<?> create() {
            return new kzb<>();
        }
    }

    @Override // com.oplus.aiunit.vision.zwi
    @NonNull
    public final Class<Z> a() {
        return this.b.a();
    }

    @Override // com.oplus.aiunit.vision.jp7.d
    @NonNull
    public final v7l.a b() {
        return this.f6559a;
    }

    public final synchronized void c() {
        this.f6559a.a();
        if (this.c) {
            this.c = false;
            if (this.d) {
                recycle();
            }
        } else {
            throw new IllegalStateException("Already unlocked");
        }
    }

    @Override // com.oplus.aiunit.vision.zwi
    @NonNull
    public final Z get() {
        return this.b.get();
    }

    @Override // com.oplus.aiunit.vision.zwi
    public final int getSize() {
        return this.b.getSize();
    }

    @Override // com.oplus.aiunit.vision.zwi
    public final synchronized void recycle() {
        this.f6559a.a();
        this.d = true;
        if (!this.c) {
            this.b.recycle();
            this.b = null;
            e.release(this);
        }
    }
}
