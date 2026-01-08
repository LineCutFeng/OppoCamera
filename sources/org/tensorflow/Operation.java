package org.tensorflow;

import org.tensorflow.Graph;

/* loaded from: classes3.dex */
public final class Operation {

    /* renamed from: a  reason: collision with root package name */
    private final long f16386a;
    private final Graph b;

    public Operation(Graph graph, long j) {
        this.b = graph;
        this.f16386a = j;
    }

    private static native int dtype(long j, long j2, int i);

    private static native String name(long j);

    private static native long[] shape(long j, long j2, int i);

    private static native String type(long j);

    public String a() {
        Graph.a a2 = this.b.a();
        try {
            return name(this.f16386a);
        } finally {
            a2.close();
        }
    }

    public String b() {
        Graph.a a2 = this.b.a();
        try {
            return type(this.f16386a);
        } finally {
            a2.close();
        }
    }

    public long c() {
        return this.f16386a;
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Operation)) {
            return false;
        }
        Operation operation = (Operation) obj;
        Graph graph = this.b;
        if (graph != operation.b) {
            return false;
        }
        Graph.a a2 = graph.a();
        try {
            if (this.f16386a != operation.f16386a) {
                z = false;
            }
            return z;
        } finally {
            a2.close();
        }
    }

    public int hashCode() {
        return Long.valueOf(this.f16386a).hashCode();
    }

    public String toString() {
        return String.format("<%s '%s'>", b(), a());
    }

    public <T> c<T> a(int i) {
        return new c<>(this, i);
    }

    public long[] b(int i) {
        Graph.a a2 = this.b.a();
        try {
            return shape(a2.a(), this.f16386a, i);
        } finally {
            a2.close();
        }
    }

    public a c(int i) {
        Graph.a a2 = this.b.a();
        try {
            return a.a(dtype(a2.a(), this.f16386a, i));
        } finally {
            a2.close();
        }
    }
}
