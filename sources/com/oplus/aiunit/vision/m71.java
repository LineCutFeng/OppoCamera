package com.oplus.aiunit.vision;

/* compiled from: AssetManagerCtrl.kt */
/* loaded from: classes8.dex */
public interface m71 extends l71 {

    /* compiled from: AssetManagerCtrl.kt */
    /* loaded from: classes8.dex */
    public interface a {

        /* compiled from: AssetManagerCtrl.kt */
        /* renamed from: com.oplus.aiunit.vision.m71$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0324a implements a {

            /* renamed from: a  reason: collision with root package name */
            public static final C0324a f7068a = new C0324a();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0324a)) {
                    return false;
                }
                C0324a aVar = (C0324a) obj;
                return true;
            }

            public final int hashCode() {
                return 1905553999;
            }

            public final String toString() {
                return "Export";
            }
        }

        /* compiled from: AssetManagerCtrl.kt */
        /* loaded from: classes8.dex */
        public static final class b implements a {

            /* renamed from: a  reason: collision with root package name */
            public static final b f7069a = new b();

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
                return -66496371;
            }

            public final String toString() {
                return "Preview";
            }
        }
    }

    void C0();

    boolean D();

    g81 J0();

    int L();

    int L0(int i, int i2, float f, int i3, boolean z);

    void Q(a aVar);

    boolean T();

    g81 W();

    void f0();

    boolean q0();

    boolean s();
}
