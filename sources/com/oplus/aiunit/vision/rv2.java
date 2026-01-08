package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: CacheTopStack.kt */
/* loaded from: classes10.dex */
public final class rv2<T, R> implements eia<T, R> {

    /* renamed from: a  reason: collision with root package name */
    public final eia<T, R> f9642a;
    public R b;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.aiunit.vision.eia<? super T, ? extends R> */
    /* JADX WARN: Multi-variable type inference failed */
    public rv2(eia<? super T, ? extends R> eia) {
        Intrinsics.checkNotNullParameter(eia, "stack");
        this.f9642a = eia;
    }

    @Override // com.oplus.aiunit.vision.eia
    public final R a() {
        R a2 = this.f9642a.a();
        this.b = a2;
        return a2;
    }

    @Override // com.oplus.aiunit.vision.eia
    public final boolean b() {
        return this.f9642a.b();
    }

    @Override // com.oplus.aiunit.vision.eia
    public final R c(int i) {
        if (i == f()) {
            return peek();
        }
        return this.f9642a.c(i);
    }

    @Override // com.oplus.aiunit.vision.eia
    public final void clear() {
        this.f9642a.clear();
        this.b = null;
    }

    @Override // com.oplus.aiunit.vision.eia
    public final boolean d() {
        return this.f9642a.d();
    }

    @Override // com.oplus.aiunit.vision.eia
    public final R e() {
        R e = this.f9642a.e();
        this.b = e;
        return e;
    }

    @Override // com.oplus.aiunit.vision.eia
    public final int f() {
        return this.f9642a.f();
    }

    @Override // com.oplus.aiunit.vision.eia
    public final Object g(int i, Object obj) {
        eia<T, R> eia = this.f9642a;
        R r = (R) eia.g(i, obj);
        if (r == null) {
            return null;
        }
        if (i != eia.f()) {
            return r;
        }
        this.b = r;
        return r;
    }

    @Override // com.oplus.aiunit.vision.eia
    public final R peek() {
        R r = this.b;
        if (r != null) {
            return r;
        }
        R peek = this.f9642a.peek();
        if (peek == null) {
            return null;
        }
        this.b = peek;
        return peek;
    }

    @Override // com.oplus.aiunit.vision.eia
    public final R push(T t) {
        R push = this.f9642a.push(t);
        this.b = push;
        return push;
    }
}
