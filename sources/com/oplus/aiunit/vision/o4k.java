package com.oplus.aiunit.vision;

/* compiled from: Shader.kt */
/* loaded from: classes8.dex */
public interface o4k extends uj9 {

    /* compiled from: Shader.kt */
    /* loaded from: classes8.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f7888a;

        /* compiled from: Shader.kt */
        /* renamed from: com.oplus.aiunit.vision.o4k$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0363a extends a {
            public static final C0363a b = new C0363a();

            public C0363a() {
                super(35632);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0363a)) {
                    return false;
                }
                C0363a aVar = (C0363a) obj;
                return true;
            }

            public final int hashCode() {
                return 292756529;
            }

            public final String toString() {
                return "Fragment";
            }
        }

        /* compiled from: Shader.kt */
        /* loaded from: classes8.dex */
        public static final class b extends a {
            public static final b b = new b();

            public b() {
                super(35633);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return true;
            }

            public final int hashCode() {
                return -808980539;
            }

            public final String toString() {
                return "Vertex";
            }
        }

        public a(int i) {
            this.f7888a = i;
        }
    }

    a getType();
}
