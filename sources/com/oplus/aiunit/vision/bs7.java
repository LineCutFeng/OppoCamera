package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.uj9;

/* compiled from: Fbo.kt */
/* loaded from: classes8.dex */
public interface bs7 extends uj9 {

    /* compiled from: Fbo.kt */
    /* loaded from: classes8.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f2495a;

        /* compiled from: Fbo.kt */
        /* renamed from: com.oplus.aiunit.vision.bs7$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0121a extends a {
            public static final C0121a b = new C0121a();

            public C0121a() {
                super(36064);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0121a)) {
                    return false;
                }
                C0121a aVar = (C0121a) obj;
                return true;
            }

            public final int hashCode() {
                return -1955451863;
            }

            public final String toString() {
                return "Color";
            }
        }

        /* compiled from: Fbo.kt */
        /* loaded from: classes8.dex */
        public static final class b extends a {
            public static final b b = new b();

            public b() {
                super(36096);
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
                return -1954822263;
            }

            public final String toString() {
                return "Depth";
            }
        }

        /* compiled from: Fbo.kt */
        /* loaded from: classes8.dex */
        public static final class c extends a {
            public static final c b = new c();

            public c() {
                super(33306);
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
                return 937525747;
            }

            public final String toString() {
                return "DepthStencil";
            }
        }

        /* compiled from: Fbo.kt */
        /* loaded from: classes8.dex */
        public static final class d extends a {
            public static final d b = new d();

            public d() {
                super(36128);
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
                return -836734718;
            }

            public final String toString() {
                return "Stencil";
            }
        }

        public a(int i) {
            this.f2495a = i;
        }
    }

    /* compiled from: Fbo.kt */
    /* loaded from: classes8.dex */
    public static final class b implements bs7 {
        static {
            new b();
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
}
