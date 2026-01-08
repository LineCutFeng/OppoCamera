package com.oplus.aiunit.vision;

/* compiled from: GxBuffer.kt */
/* loaded from: classes8.dex */
public interface ch9 extends uj9 {

    /* compiled from: GxBuffer.kt */
    /* loaded from: classes8.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f2795a;

        /* compiled from: GxBuffer.kt */
        /* renamed from: com.oplus.aiunit.vision.ch9$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0134a extends a {
            public static final C0134a b = new C0134a();

            public C0134a() {
                super(34963);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0134a)) {
                    return false;
                }
                C0134a aVar = (C0134a) obj;
                return true;
            }

            public final int hashCode() {
                return -1226039483;
            }

            public final String toString() {
                return "Ebo";
            }
        }

        /* compiled from: GxBuffer.kt */
        /* loaded from: classes8.dex */
        public static final class b extends a {
            public static final b b = new b();

            public b() {
                super(34962);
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
                return -1226023146;
            }

            public final String toString() {
                return "Vbo";
            }
        }

        public a(int i) {
            this.f2795a = i;
        }
    }

    a getType();
}
