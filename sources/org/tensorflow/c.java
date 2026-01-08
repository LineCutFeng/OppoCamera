package org.tensorflow;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class c<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Operation f16394a;
    private final int b;

    public c(Operation operation, int i) {
        this.f16394a = operation;
        this.b = i;
    }

    public Operation a() {
        return this.f16394a;
    }

    public int b() {
        return this.b;
    }

    public d c() {
        return new d(this.f16394a.b(this.b));
    }

    public a d() {
        return this.f16394a.c(this.b);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.b != cVar.b || !this.f16394a.equals(cVar.f16394a)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Objects.hash(this.f16394a, Integer.valueOf(this.b));
    }

    public String toString() {
        return String.format("<%s '%s:%d' shape=%s dtype=%s>", this.f16394a.b(), this.f16394a.a(), Integer.valueOf(this.b), c().toString(), d());
    }
}
