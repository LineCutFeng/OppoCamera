package com.oplus.aiunit.vision;

import androidx.hardware.SyncFenceCompat;
import com.oplus.aiunit.vision.uj9;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RenderTarget.kt */
/* loaded from: classes8.dex */
public interface asi extends uj9 {

    /* compiled from: RenderTarget.kt */
    /* loaded from: classes8.dex */
    public static abstract class a {

        /* compiled from: RenderTarget.kt */
        /* renamed from: com.oplus.aiunit.vision.asi$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0096a extends a {

            /* renamed from: a  reason: collision with root package name */
            public static final C0096a f2059a = new C0096a();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0096a)) {
                    return false;
                }
                C0096a aVar = (C0096a) obj;
                return true;
            }

            public final int hashCode() {
                return 1927762651;
            }

            public final String toString() {
                return "Depth16";
            }
        }

        /* compiled from: RenderTarget.kt */
        /* loaded from: classes8.dex */
        public static final class b extends a {

            /* renamed from: a  reason: collision with root package name */
            public static final b f2060a = new b();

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
                return 1927762680;
            }

            public final String toString() {
                return "Depth24";
            }
        }

        /* compiled from: RenderTarget.kt */
        /* loaded from: classes8.dex */
        public static final class c extends a {

            /* renamed from: a  reason: collision with root package name */
            public static final c f2061a = new c();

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
                return 565646803;
            }

            public final String toString() {
                return "Depth24UnionStencil8";
            }
        }

        /* compiled from: RenderTarget.kt */
        /* loaded from: classes8.dex */
        public static final class d extends a {

            /* renamed from: a  reason: collision with root package name */
            public static final d f2062a = new d();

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
                return 110549417;
            }

            public final String toString() {
                return "Stencil8";
            }
        }
    }

    /* compiled from: RenderTarget.kt */
    /* loaded from: classes8.dex */
    public static final class c implements b {
        public final vj9 c;
        public final int d;
        public final int e;
        public final bs7 f;
        public final List<vyl> g;
        public final jfi h = null;
        public final jfi i = null;
        public SyncFenceCompat j;

        public c(vj9 vj9, int i, int i2, bs7 bs7, List list) {
            Intrinsics.checkNotNullParameter(vj9, "gxResources");
            Intrinsics.checkNotNullParameter(list, "colorBuffers");
            this.c = vj9;
            this.d = i;
            this.e = i2;
            this.f = bs7;
            this.g = list;
        }

        @Override // com.oplus.aiunit.vision.asi
        public final bs7 a() {
            return this.f;
        }

        @Override // com.oplus.aiunit.vision.asi
        public final SyncFenceCompat e() {
            return this.j;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.areEqual(this.c, cVar.c) && this.d == cVar.d && this.e == cVar.e && Intrinsics.areEqual(this.f, cVar.f) && Intrinsics.areEqual(this.g, cVar.g) && Intrinsics.areEqual(this.h, cVar.h) && Intrinsics.areEqual(this.i, cVar.i)) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.asi
        public final jfi f() {
            return this.h;
        }

        @Override // com.oplus.aiunit.vision.asi
        public final int getHeight() {
            return this.e;
        }

        @Override // com.oplus.aiunit.vision.asi
        public final int getWidth() {
            return this.d;
        }

        @Override // com.oplus.aiunit.vision.asi
        public final vyl h() {
            return (vyl) CollectionsKt.firstOrNull((List<? extends Object>) this.g);
        }

        public final int hashCode() {
            int i;
            int i2;
            int a2 = l65.a(this.e, l65.a(this.d, this.c.hashCode() * 31, 31), 31);
            int i3 = 0;
            bs7 bs7 = this.f;
            if (bs7 == null) {
                i = 0;
            } else {
                i = bs7.hashCode();
            }
            int a3 = ra3.a(this.g, (a2 + i) * 31, 31);
            jfi jfi = this.h;
            if (jfi == null) {
                i2 = 0;
            } else {
                i2 = jfi.hashCode();
            }
            int i4 = (a3 + i2) * 31;
            jfi jfi2 = this.i;
            if (jfi2 != null) {
                i3 = jfi2.hashCode();
            }
            return i4 + i3;
        }

        @Override // com.oplus.aiunit.vision.uj9
        public final boolean isValid() {
            return uj9.a.a(this);
        }

        @Override // com.oplus.aiunit.vision.asi
        public final void m(SyncFenceCompat syncFenceCompat) {
            this.j = syncFenceCompat;
        }

        @Override // com.oplus.aiunit.vision.asi
        public final boolean t(tii tii, wj4 wj4, Float f, Integer num) {
            return this.c.f(this, tii, wj4, f, num);
        }

        public final String toString() {
            return "RuntimeWrapper(gxResources=" + this.c + ", width=" + this.d + ", height=" + this.e + ", fbo=" + this.f + ", colorBuffers=" + this.g + ", depthBuffer=" + this.h + ", stencilBuffer=" + this.i + ")";
        }

        @Override // com.oplus.aiunit.vision.uj9
        public final int u() {
            bs7 bs7 = this.f;
            if (bs7 != null) {
                return bs7.u();
            }
            return 0;
        }

        @Override // com.oplus.aiunit.vision.asi
        public final jfi w() {
            return this.i;
        }

        @Override // com.oplus.aiunit.vision.asi
        public final List<vyl> x() {
            return this.g;
        }
    }

    bs7 a();

    SyncFenceCompat e();

    jfi f();

    int getHeight();

    int getWidth();

    vyl h();

    void m(SyncFenceCompat syncFenceCompat);

    boolean t(tii tii, wj4 wj4, Float f, Integer num);

    jfi w();

    List<vyl> x();

    /* compiled from: RenderTarget.kt */
    /* loaded from: classes8.dex */
    public interface b extends asi {
        public static final /* synthetic */ int b = 0;

        /* compiled from: RenderTarget.kt */
        /* loaded from: classes8.dex */
        public static final class a implements b {
            public static final /* synthetic */ a c = new a();

            @Override // com.oplus.aiunit.vision.asi
            public final bs7 a() {
                return null;
            }

            @Override // com.oplus.aiunit.vision.asi
            public final SyncFenceCompat e() {
                return null;
            }

            @Override // com.oplus.aiunit.vision.asi
            public final jfi f() {
                return null;
            }

            @Override // com.oplus.aiunit.vision.asi
            public final int getHeight() {
                return 0;
            }

            @Override // com.oplus.aiunit.vision.asi
            public final int getWidth() {
                return 0;
            }

            @Override // com.oplus.aiunit.vision.asi
            public final vyl h() {
                return null;
            }

            @Override // com.oplus.aiunit.vision.uj9
            public final boolean isValid() {
                return uj9.a.a(this);
            }

            @Override // com.oplus.aiunit.vision.asi
            public final boolean t(tii tii, wj4 wj4, Float f, Integer num) {
                return false;
            }

            @Override // com.oplus.aiunit.vision.uj9
            public final int u() {
                return 0;
            }

            @Override // com.oplus.aiunit.vision.asi
            public final jfi w() {
                return null;
            }

            @Override // com.oplus.aiunit.vision.asi
            public final List<vyl> x() {
                return CollectionsKt.emptyList();
            }

            @Override // com.oplus.aiunit.vision.asi
            public final void m(SyncFenceCompat syncFenceCompat) {
            }
        }
    }
}
