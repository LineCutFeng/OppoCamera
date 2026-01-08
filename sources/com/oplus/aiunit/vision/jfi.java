package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.uj9;

/* compiled from: Rbo.kt */
/* loaded from: classes8.dex */
public interface jfi extends uj9, yk9 {

    /* compiled from: Rbo.kt */
    /* loaded from: classes8.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f5877a;

        /* compiled from: Rbo.kt */
        /* renamed from: com.oplus.aiunit.vision.jfi$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0270a extends a {
            public static final C0270a b = new C0270a();

            public C0270a() {
                super(33189);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0270a)) {
                    return false;
                }
                C0270a aVar = (C0270a) obj;
                return true;
            }

            public final int hashCode() {
                return -1210485706;
            }

            public final String toString() {
                return "Depth16";
            }
        }

        /* compiled from: Rbo.kt */
        /* loaded from: classes8.dex */
        public static final class b extends a {
            public static final b b = new b();

            public b() {
                super(33190);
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
                return -1210485677;
            }

            public final String toString() {
                return "Depth24";
            }
        }

        /* compiled from: Rbo.kt */
        /* loaded from: classes8.dex */
        public static final class c extends a {
            public static final c b = new c();

            public c() {
                super(35056);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return true;
            }

            public final int hashCode() {
                return 1010827119;
            }

            public final String toString() {
                return "Depth24Stencil8";
            }
        }

        /* compiled from: Rbo.kt */
        /* loaded from: classes8.dex */
        public static final class d extends a {
            public static final d b = new d();

            public d() {
                super(36168);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return true;
            }

            public final int hashCode() {
                return 1609098158;
            }

            public final String toString() {
                return "Stencil8";
            }
        }

        public a(int i) {
            this.f5877a = i;
        }
    }

    /* compiled from: Rbo.kt */
    /* loaded from: classes8.dex */
    public static final class b implements jfi {
        public static final a.c c = a.c.b;

        static {
            new b();
        }

        @Override // com.oplus.aiunit.vision.jfi
        public final a getFormat() {
            return c;
        }

        @Override // com.oplus.aiunit.vision.uj9
        public final boolean isValid() {
            return uj9.a.a(this);
        }

        @Override // com.oplus.aiunit.vision.uj9
        public final int u() {
            return 0;
        }
    }

    a getFormat();
}
