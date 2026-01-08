package org.tensorflow;

/* loaded from: classes3.dex */
public final class Graph implements AutoCloseable {

    /* renamed from: a  reason: collision with root package name */
    private final Object f16384a = new Object();
    private int c = 0;
    private long b = allocate();

    /* loaded from: classes3.dex */
    public class a implements AutoCloseable {

        /* renamed from: a  reason: collision with root package name */
        public boolean f16385a;

        public a() {
            boolean z;
            synchronized (Graph.this.f16384a) {
                if (Graph.this.b != 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.f16385a = z;
                if (z) {
                    this.f16385a = true;
                    Graph.c(Graph.this);
                } else {
                    throw new IllegalStateException("close() has been called on the Graph");
                }
            }
        }

        public final long a() {
            long j;
            synchronized (Graph.this.f16384a) {
                if (this.f16385a) {
                    j = Graph.this.b;
                } else {
                    j = 0;
                }
            }
            return j;
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
            synchronized (Graph.this.f16384a) {
                if (this.f16385a) {
                    this.f16385a = false;
                    if (Graph.d(Graph.this) == 0) {
                        Graph.this.f16384a.notifyAll();
                    }
                }
            }
        }
    }

    static {
        TensorFlow.a();
    }

    private static native long allocate();

    public static /* synthetic */ int c(Graph graph) {
        int i = graph.c;
        graph.c = i + 1;
        return i;
    }

    public static /* synthetic */ int d(Graph graph) {
        int i = graph.c - 1;
        graph.c = i;
        return i;
    }

    private static native void delete(long j);

    private static native void importGraphDef(long j, byte[] bArr, String str);

    private static native long operation(long j, String str);

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.f16384a) {
            if (this.b != 0) {
                while (this.c > 0) {
                    try {
                        this.f16384a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                delete(this.b);
                this.b = 0;
            }
        }
    }

    public a a() {
        return new a();
    }

    public Operation a(String str) {
        synchronized (this.f16384a) {
            long operation = operation(this.b, str);
            if (operation == 0) {
                return null;
            }
            return new Operation(this, operation);
        }
    }

    public void a(byte[] bArr) {
        a(bArr, "");
    }

    public void a(byte[] bArr, String str) {
        if (bArr == null || str == null) {
            throw new IllegalArgumentException("graphDef and prefix cannot be null");
        }
        synchronized (this.f16384a) {
            importGraphDef(this.b, bArr, str);
        }
    }
}
