package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import com.oplus.aiunit.vision.asi;
import com.oplus.aiunit.vision.bs7;
import com.oplus.aiunit.vision.ch9;
import com.oplus.aiunit.vision.vyl;
import com.oplus.aiunit.vision.wj4;
import java.nio.Buffer;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GxResources.kt */
/* loaded from: classes8.dex */
public interface vj9 {

    /* compiled from: GxResources.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static /* synthetic */ boolean a(vj9 vj9, asi asi, wj4 wj4, Float f, Integer num, int i) {
            if ((i & 4) != 0) {
                Lazy<wj4> lazy = wj4.d;
                wj4 = wj4.g.a();
            }
            if ((i & 8) != 0) {
                f = Float.valueOf(1.0f);
            }
            if ((i & 16) != 0) {
                num = 0;
            }
            return vj9.f(asi, null, wj4, f, num);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: com.oplus.aiunit.vision.vj9 */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ asi b(vj9 vj9, int i, int i2, List list, asi.a.d dVar, c cVar, int i3) {
            asi.a.d dVar2;
            c cVar2;
            if ((i3 & 4) != 0) {
                list = CollectionsKt.emptyList();
            }
            if ((i3 & 8) != 0) {
                dVar2 = null;
            } else {
                dVar2 = dVar;
            }
            if ((i3 & 16) != 0) {
                cVar2 = null;
            } else {
                cVar2 = cVar;
            }
            return vj9.k(i, i2, list, dVar2, cVar2);
        }
    }

    /* compiled from: GxResources.kt */
    /* loaded from: classes8.dex */
    public static final class b {
        public static final b e = new b(0);

        /* renamed from: a */
        public final vyl f11288a;
        public final List<vyl> b;
        public final jfi c;
        public final jfi d;

        public b() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f11288a, bVar.f11288a) && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c) && Intrinsics.areEqual(this.d, bVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3 = 0;
            vyl vyl = this.f11288a;
            if (vyl == null) {
                i = 0;
            } else {
                i = vyl.hashCode();
            }
            int a2 = ra3.a(this.b, i * 31, 31);
            jfi jfi = this.c;
            if (jfi == null) {
                i2 = 0;
            } else {
                i2 = jfi.hashCode();
            }
            int i4 = (a2 + i2) * 31;
            jfi jfi2 = this.d;
            if (jfi2 != null) {
                i3 = jfi2.hashCode();
            }
            return i4 + i3;
        }

        public final String toString() {
            return "RenderTargetComponent(colorBuffer=" + this.f11288a + ", colorBuffers=" + this.b + ", depthBuffer=" + this.c + ", stencilBuffer=" + this.d + ")";
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.vyl> */
        /* JADX WARN: Multi-variable type inference failed */
        public b(vyl vyl, List<? extends vyl> list, jfi jfi, jfi jfi2) {
            Intrinsics.checkNotNullParameter(list, "colorBuffers");
            this.f11288a = vyl;
            this.b = list;
            this.c = jfi;
            this.d = jfi2;
        }

        public /* synthetic */ b(int i) {
            this(null, CollectionsKt.emptyList(), null, null);
        }
    }

    /* compiled from: GxResources.kt */
    /* loaded from: classes8.dex */
    public static final class c {

        /* renamed from: a */
        public final boolean f11289a;
        public final long b;

        public c() {
            this(false, 2816);
        }

        public final boolean equals(Object obj) {
            c cVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && this.f11289a == (cVar = (c) obj).f11289a && this.b == cVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.b) + (Boolean.hashCode(this.f11289a) * 31);
        }

        public final String toString() {
            return "RenderTargetHint(useHardwareBuffer=" + this.f11289a + ", hardwareBufferUsage=" + this.b + ")";
        }

        public c(boolean z, long j) {
            this.f11289a = z;
            this.b = j;
        }
    }

    /* compiled from: GxResources.kt */
    /* loaded from: classes8.dex */
    public interface d<T> {

        /* compiled from: GxResources.kt */
        /* loaded from: classes8.dex */
        public static final class a implements d<Bitmap> {

            /* renamed from: a */
            public final Bitmap f11290a;
            public final int b;
            public final boolean c = false;

            public a(Bitmap bitmap, int i) {
                Intrinsics.checkNotNullParameter(bitmap, "source");
                this.f11290a = bitmap;
                this.b = i;
            }

            @Override // com.oplus.aiunit.vision.vj9.d
            public final int d() {
                return this.b;
            }

            @Override // com.oplus.aiunit.vision.vj9.d
            public final boolean e() {
                return this.c;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                if (Intrinsics.areEqual(this.f11290a, aVar.f11290a) && this.b == aVar.b && this.c == aVar.c) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.c) + l65.a(this.b, this.f11290a.hashCode() * 31, 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("BitmapTexSource(source=");
                sb.append(this.f11290a);
                sb.append(", dataSpace=");
                sb.append(this.b);
                sb.append(", shouldManageSource=");
                return c21.b(sb, this.c, ")");
            }
        }

        /* compiled from: GxResources.kt */
        /* loaded from: classes8.dex */
        public static final class b implements d<HardwareBuffer> {

            /* renamed from: a */
            public final HardwareBuffer f11291a;
            public final int b;
            public final boolean c;

            public b(HardwareBuffer hardwareBuffer, int i, boolean z, int i2) {
                i = (i2 & 2) != 0 ? ((ColorSpace.Rgb) fl4.f4182a.getValue()).getDataSpace() : i;
                z = (i2 & 4) != 0 ? false : z;
                Intrinsics.checkNotNullParameter(hardwareBuffer, "source");
                this.f11291a = hardwareBuffer;
                this.b = i;
                this.c = z;
            }

            @Override // com.oplus.aiunit.vision.vj9.d
            public final int d() {
                return this.b;
            }

            @Override // com.oplus.aiunit.vision.vj9.d
            public final boolean e() {
                return this.c;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                if (Intrinsics.areEqual(this.f11291a, bVar.f11291a) && this.b == bVar.b && this.c == bVar.c) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.c) + l65.a(this.b, this.f11291a.hashCode() * 31, 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("HardwareBufferTexSource(source=");
                sb.append(this.f11291a);
                sb.append(", dataSpace=");
                sb.append(this.b);
                sb.append(", shouldManageSource=");
                return c21.b(sb, this.c, ")");
            }
        }

        int d();

        boolean e();
    }

    /* compiled from: GxResources.kt */
    /* loaded from: classes8.dex */
    public static final class e {

        /* renamed from: a */
        public final String f11292a;
        public final int b;
        public final int c = 5126;
        public final boolean d = false;
        public final int e = 20;
        public final int f;

        public e(String str, int i, int i2) {
            Intrinsics.checkNotNullParameter(str, "name");
            this.f11292a = str;
            this.b = i;
            this.f = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (Intrinsics.areEqual(this.f11292a, eVar.f11292a) && this.b == eVar.b && this.c == eVar.c && this.d == eVar.d && this.e == eVar.e && this.f == eVar.f) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f) + l65.a(this.e, rd5.a(this.d, l65.a(this.c, l65.a(this.b, this.f11292a.hashCode() * 31, 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("VertexDesc(name=");
            sb.append(this.f11292a);
            sb.append(", size=");
            sb.append(this.b);
            sb.append(", type=");
            sb.append(this.c);
            sb.append(", isNormalized=");
            sb.append(this.d);
            sb.append(", stride=");
            sb.append(this.e);
            sb.append(", offset=");
            return cic.a(sb, this.f, ")");
        }
    }

    @Override // com.oplus.aiunit.vision.lj9
    void a(z5i z5i);

    @Override // com.oplus.aiunit.vision.mk9
    Bitmap b(vyl vyl);

    @Override // com.oplus.aiunit.vision.dh9
    ch9 c(ch9.a aVar, Buffer buffer);

    @Override // com.oplus.aiunit.vision.mk9
    boolean d(vyl vyl, d<?> dVar);

    @Override // com.oplus.aiunit.vision.wi9
    vi9 e(int i, int i2, int i3, long j);

    @Override // com.oplus.aiunit.vision.sj9
    boolean f(asi asi, tii tii, wj4 wj4, Float f, Integer num);

    @Override // com.oplus.aiunit.vision.mk9
    vyl g(int i, int i2, vyl.b bVar, vyl.e eVar, boolean z);

    @Override // com.oplus.aiunit.vision.mk9
    void h(vyl vyl);

    @Override // com.oplus.aiunit.vision.sj9
    b i(asi asi, boolean z, boolean z2, boolean z3);

    String j();

    @Override // com.oplus.aiunit.vision.sj9
    asi k(int i, int i2, List<? extends vyl.b> list, asi.a aVar, c cVar);

    @Override // com.oplus.aiunit.vision.ji9
    bs7 l(Map<bs7.a, ? extends List<? extends yk9>> map);

    @Override // com.oplus.aiunit.vision.lj9
    z5i m(String str, String str2, vk4 vk4);

    @Override // com.oplus.aiunit.vision.mk9
    int n();

    @Override // com.oplus.aiunit.vision.sj9
    b o(asi asi, List<? extends vyl> list, jfi jfi, jfi jfi2);

    @Override // com.oplus.aiunit.vision.mk9
    int p(int i, int i2, vyl vyl);

    @Override // com.oplus.aiunit.vision.vk9
    ran q(z5i z5i, ch9 ch9, Map<ch9, ? extends List<e>> map);

    @Override // com.oplus.aiunit.vision.vk9
    void r(ran ran);

    @Override // com.oplus.aiunit.vision.wi9
    void s(vi9 vi9);

    @Override // com.oplus.aiunit.vision.ji9
    int t();

    @Override // com.oplus.aiunit.vision.sj9
    void u(asi asi);

    @Override // com.oplus.aiunit.vision.ji9
    void v(bs7 bs7);

    @Override // com.oplus.aiunit.vision.dh9
    void w(ch9 ch9);
}
