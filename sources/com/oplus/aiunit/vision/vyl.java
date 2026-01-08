package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.hardware.HardwareBuffer;
import androidx.hardware.DataSpace;
import com.oplus.aiunit.vision.tii;
import com.oplus.aiunit.vision.uj9;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: Texture.kt */
/* loaded from: classes8.dex */
public interface vyl extends uj9, yk9 {

    /* compiled from: Texture.kt */
    /* loaded from: classes8.dex */
    public static abstract class a {

        /* compiled from: Texture.kt */
        /* renamed from: com.oplus.aiunit.vision.vyl$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0522a extends a {

            /* renamed from: a  reason: collision with root package name */
            public static final C0522a f11482a = new C0522a();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0522a)) {
                    return false;
                }
                C0522a aVar = (C0522a) obj;
                return true;
            }

            public final int hashCode() {
                return 1751838098;
            }

            public final String toString() {
                return "Linear";
            }
        }
    }

    /* compiled from: Texture.kt */
    /* loaded from: classes8.dex */
    public static abstract class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f11483a;

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class a extends b {
            public static final a b = new a();

            public a() {
                super(33321);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return true;
            }

            public final int hashCode() {
                return -771395672;
            }

            @Override // com.oplus.aiunit.vision.vyl.b
            public final String toString() {
                return "Alpha8";
            }
        }

        /* compiled from: Texture.kt */
        /* renamed from: com.oplus.aiunit.vision.vyl$b$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0523b {

            /* compiled from: Texture.kt */
            /* renamed from: com.oplus.aiunit.vision.vyl$b$b$a */
            /* loaded from: classes8.dex */
            public /* synthetic */ class a {

                /* renamed from: a  reason: collision with root package name */
                public static final /* synthetic */ int[] f11484a;

                static {
                    int[] iArr = new int[Bitmap.Config.values().length];
                    try {
                        iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Bitmap.Config.RGB_565.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[Bitmap.Config.ARGB_4444.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[Bitmap.Config.ARGB_8888.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[Bitmap.Config.RGBA_F16.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr[Bitmap.Config.RGBA_1010102.ordinal()] = 6;
                    } catch (NoSuchFieldError unused6) {
                    }
                    try {
                        iArr[Bitmap.Config.HARDWARE.ordinal()] = 7;
                    } catch (NoSuchFieldError unused7) {
                    }
                    f11484a = iArr;
                }
            }

            public static j a(HardwareBuffer hardwareBuffer) {
                Intrinsics.checkNotNullParameter(hardwareBuffer, "hwBuffer");
                int format = hardwareBuffer.getFormat();
                int layers = hardwareBuffer.getLayers();
                c cVar = c.d;
                if (format == cVar.b) {
                    return cVar;
                }
                if (format == 1) {
                    return o.d;
                }
                if (format == 22) {
                    return n.d;
                }
                if (format == 43) {
                    return m.d;
                }
                if (format == 2) {
                    return p.d;
                }
                if (format == 3) {
                    return l.d;
                }
                if (format == 4) {
                    return k.d;
                }
                if (format == 33) {
                    return d.d;
                }
                if (format == 35) {
                    return r.d;
                }
                if (format == 48) {
                    return e.d;
                }
                if (format == 49) {
                    return f.d;
                }
                if (format == 50) {
                    return h.d;
                }
                if (format == 51) {
                    return g.d;
                }
                if (format == 52) {
                    return i.d;
                }
                if (format == 53) {
                    return q.d;
                }
                if (format == 54) {
                    return s.d;
                }
                return new j(format, layers);
            }

            public static b b(Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                switch (a.f11484a[bitmap.getConfig().ordinal()]) {
                    case 1:
                        return a.b;
                    case 2:
                        return t.b;
                    case 3:
                        return v.b;
                    case 4:
                        return v.b;
                    case 5:
                        return w.b;
                    case 6:
                        return u.b;
                    case 7:
                        HardwareBuffer hardwareBuffer = bitmap.getHardwareBuffer();
                        Intrinsics.checkNotNullExpressionValue(hardwareBuffer, "getHardwareBuffer(...)");
                        return a(hardwareBuffer);
                    default:
                        return x.d;
                }
            }

            public static boolean c(b bVar) {
                Intrinsics.checkNotNullParameter(bVar, "<this>");
                if (Intrinsics.areEqual(bVar, a.b) || Intrinsics.areEqual(bVar, c.d)) {
                    return true;
                }
                return false;
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class c extends j {
            public static final c d = new c();

            public c() {
                super(56, 1);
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
                return -1382576813;
            }

            @Override // com.oplus.aiunit.vision.vyl.b.j, com.oplus.aiunit.vision.vyl.b
            public final String toString() {
                return "ExternalAlpha8";
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class d extends j {
            public static final d d = new d();

            public d() {
                super(33, 1);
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
                return -318727018;
            }

            @Override // com.oplus.aiunit.vision.vyl.b.j, com.oplus.aiunit.vision.vyl.b
            public final String toString() {
                return "ExternalBlob";
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class e extends j {
            public static final e d = new e();

            public e() {
                super(48, 1);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof e)) {
                    return false;
                }
                e eVar = (e) obj;
                return true;
            }

            public final int hashCode() {
                return -148828816;
            }

            @Override // com.oplus.aiunit.vision.vyl.b.j, com.oplus.aiunit.vision.vyl.b
            public final String toString() {
                return "ExternalD16";
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class f extends j {
            public static final f d = new f();

            public f() {
                super(49, 1);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof f)) {
                    return false;
                }
                f fVar = (f) obj;
                return true;
            }

            public final int hashCode() {
                return -148828787;
            }

            @Override // com.oplus.aiunit.vision.vyl.b.j, com.oplus.aiunit.vision.vyl.b
            public final String toString() {
                return "ExternalD24";
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class g extends j {
            public static final g d = new g();

            public g() {
                super(51, 1);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof g)) {
                    return false;
                }
                g gVar = (g) obj;
                return true;
            }

            public final int hashCode() {
                return -318724132;
            }

            @Override // com.oplus.aiunit.vision.vyl.b.j, com.oplus.aiunit.vision.vyl.b
            public final String toString() {
                return "ExternalD32F";
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class h extends j {
            public static final h d = new h();

            public h() {
                super(50, 1);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof h)) {
                    return false;
                }
                h hVar = (h) obj;
                return true;
            }

            public final int hashCode() {
                return 1977728162;
            }

            @Override // com.oplus.aiunit.vision.vyl.b.j, com.oplus.aiunit.vision.vyl.b
            public final String toString() {
                return "ExternalDS248UI";
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class i extends j {
            public static final i d = new i();

            public i() {
                super(52, 1);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof i)) {
                    return false;
                }
                i iVar = (i) obj;
                return true;
            }

            public final int hashCode() {
                return 1207202637;
            }

            @Override // com.oplus.aiunit.vision.vyl.b.j, com.oplus.aiunit.vision.vyl.b
            public final String toString() {
                return "ExternalDS32F8UI";
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static class j extends b {
            public final int b;
            public final int c;

            public j(int i, int i2) {
                super(i);
                this.b = i;
                this.c = i2;
            }

            @Override // com.oplus.aiunit.vision.vyl.b
            public final int a() {
                return this.b;
            }

            @Override // com.oplus.aiunit.vision.vyl.b
            public String toString() {
                String simpleName = getClass().getSimpleName();
                return simpleName + "(handle=" + this.b + ", layers=" + this.c + ")";
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class k extends j {
            public static final k d = new k();

            public k() {
                super(4, 1);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof k)) {
                    return false;
                }
                k kVar = (k) obj;
                return true;
            }

            public final int hashCode() {
                return -931472256;
            }

            @Override // com.oplus.aiunit.vision.vyl.b.j, com.oplus.aiunit.vision.vyl.b
            public final String toString() {
                return "ExternalRGB565";
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class l extends j {
            public static final l d = new l();

            public l() {
                super(3, 1);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof l)) {
                    return false;
                }
                l lVar = (l) obj;
                return true;
            }

            public final int hashCode() {
                return -931469308;
            }

            @Override // com.oplus.aiunit.vision.vyl.b.j, com.oplus.aiunit.vision.vyl.b
            public final String toString() {
                return "ExternalRGB888";
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class m extends j {
            public static final m d = new m();

            public m() {
                super(43, 1);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof m)) {
                    return false;
                }
                m mVar = (m) obj;
                return true;
            }

            public final int hashCode() {
                return -2002077176;
            }

            @Override // com.oplus.aiunit.vision.vyl.b.j, com.oplus.aiunit.vision.vyl.b
            public final String toString() {
                return "ExternalRGBA1010102";
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class n extends j {
            public static final n d = new n();

            public n() {
                super(22, 1);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof n)) {
                    return false;
                }
                n nVar = (n) obj;
                return true;
            }

            public final int hashCode() {
                return 1189483924;
            }

            @Override // com.oplus.aiunit.vision.vyl.b.j, com.oplus.aiunit.vision.vyl.b
            public final String toString() {
                return "ExternalRGBA16F";
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class o extends j {
            public static final o d = new o();

            public o() {
                super(1, 1);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof o)) {
                    return false;
                }
                o oVar = (o) obj;
                return true;
            }

            public final int hashCode() {
                return -1780493939;
            }

            @Override // com.oplus.aiunit.vision.vyl.b.j, com.oplus.aiunit.vision.vyl.b
            public final String toString() {
                return "ExternalRGBA8888";
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class p extends j {
            public static final p d = new p();

            public p() {
                super(2, 1);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof p)) {
                    return false;
                }
                p pVar = (p) obj;
                return true;
            }

            public final int hashCode() {
                return -1759252956;
            }

            @Override // com.oplus.aiunit.vision.vyl.b.j, com.oplus.aiunit.vision.vyl.b
            public final String toString() {
                return "ExternalRGBX8888";
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class q extends j {
            public static final q d = new q();

            public q() {
                super(53, 1);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof q)) {
                    return false;
                }
                q qVar = (q) obj;
                return true;
            }

            public final int hashCode() {
                return -318271374;
            }

            @Override // com.oplus.aiunit.vision.vyl.b.j, com.oplus.aiunit.vision.vyl.b
            public final String toString() {
                return "ExternalS8UI";
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class r extends j {
            public static final r d = new r();

            public r() {
                super(35, 1);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof r)) {
                    return false;
                }
                r rVar = (r) obj;
                return true;
            }

            public final int hashCode() {
                return -1754483852;
            }

            @Override // com.oplus.aiunit.vision.vyl.b.j, com.oplus.aiunit.vision.vyl.b
            public final String toString() {
                return "ExternalYCbCr420888";
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class s extends j {
            public static final s d = new s();

            public s() {
                super(54, 1);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof s)) {
                    return false;
                }
                s sVar = (s) obj;
                return true;
            }

            public final int hashCode() {
                return 937553005;
            }

            @Override // com.oplus.aiunit.vision.vyl.b.j, com.oplus.aiunit.vision.vyl.b
            public final String toString() {
                return "ExternalYCbCrP010";
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class t extends b {
            public static final t b = new t();

            public t() {
                super(6407);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof t)) {
                    return false;
                }
                t tVar = (t) obj;
                return true;
            }

            public final int hashCode() {
                return -320288167;
            }

            @Override // com.oplus.aiunit.vision.vyl.b
            public final String toString() {
                return "RGB888";
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class u extends b {
            public static final u b = new u();

            public u() {
                super(32857);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof u)) {
                    return false;
                }
                u uVar = (u) obj;
                return true;
            }

            public final int hashCode() {
                return 1487275219;
            }

            @Override // com.oplus.aiunit.vision.vyl.b
            public final String toString() {
                return "RGBA1010102";
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class v extends b {
            public static final v b = new v();

            public v() {
                super(32856);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof v)) {
                    return false;
                }
                v vVar = (v) obj;
                return true;
            }

            public final int hashCode() {
                return 1449030306;
            }

            @Override // com.oplus.aiunit.vision.vyl.b
            public final String toString() {
                return "RGBA8888";
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class w extends b {
            public static final w b = new w();

            public w() {
                super(34842);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof w)) {
                    return false;
                }
                w wVar = (w) obj;
                return true;
            }

            public final int hashCode() {
                return -1338717175;
            }

            @Override // com.oplus.aiunit.vision.vyl.b
            public final String toString() {
                return "RGBAF16";
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class x extends j {
            public static final x d = new x();

            public x() {
                super(0, 1);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof x)) {
                    return false;
                }
                x xVar = (x) obj;
                return true;
            }

            public final int hashCode() {
                return 1532906748;
            }

            @Override // com.oplus.aiunit.vision.vyl.b.j, com.oplus.aiunit.vision.vyl.b
            public final String toString() {
                return "UNKNOWN";
            }
        }

        public b(int i2) {
            this.f11483a = i2;
        }

        public int a() {
            return this.f11483a;
        }

        public String toString() {
            String simpleName = getClass().getSimpleName();
            int a2 = a();
            return simpleName + "(handle=" + a2 + ")";
        }
    }

    /* compiled from: Texture.kt */
    /* loaded from: classes8.dex */
    public interface c extends uj9, yk9 {
        p38 g();

        vyl getContent();

        p38 j();

        p38 k();

        p38 l();

        float n();

        float p();

        p38 q();
    }

    /* compiled from: Texture.kt */
    /* loaded from: classes8.dex */
    public static abstract class e {
        public static final Lazy<List<e>> b = LazyKt.lazy(a.INSTANCE);

        /* renamed from: a  reason: collision with root package name */
        public final int f11485a;

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<List<? extends e>> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.vyl$e>' to match base method */
            @Override // kotlin.jvm.functions.Function0
            public final List<? extends e> invoke() {
                return CollectionsKt.listOf((Object[]) new e[]{c.c, d.c});
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class b {
            public static e a(b bVar) {
                Intrinsics.checkNotNullParameter(bVar, "format");
                if (bVar instanceof b.x) {
                    return c.c;
                }
                if (bVar instanceof b.a) {
                    return c.c;
                }
                if (bVar instanceof b.t) {
                    return c.c;
                }
                if (bVar instanceof b.v) {
                    return c.c;
                }
                if (bVar instanceof b.u) {
                    return c.c;
                }
                if (bVar instanceof b.w) {
                    return c.c;
                }
                if (bVar instanceof b.c) {
                    return c.c;
                }
                if (bVar instanceof b.o) {
                    return c.c;
                }
                if (bVar instanceof b.n) {
                    return c.c;
                }
                if (bVar instanceof b.m) {
                    return c.c;
                }
                if (bVar instanceof b.p) {
                    return c.c;
                }
                if (bVar instanceof b.l) {
                    return c.c;
                }
                if (bVar instanceof b.k) {
                    return c.c;
                }
                if (bVar instanceof b.d) {
                    return d.c;
                }
                if (bVar instanceof b.r) {
                    return d.c;
                }
                if (bVar instanceof b.e) {
                    return d.c;
                }
                if (bVar instanceof b.f) {
                    return d.c;
                }
                if (bVar instanceof b.h) {
                    return d.c;
                }
                if (bVar instanceof b.g) {
                    return d.c;
                }
                if (bVar instanceof b.i) {
                    return d.c;
                }
                if (bVar instanceof b.q) {
                    return d.c;
                }
                if (bVar instanceof b.s) {
                    return d.c;
                }
                if (bVar instanceof b.j) {
                    return d.c;
                }
                throw new NoWhenBranchMatchedException();
            }

            public static boolean b(e eVar) {
                Intrinsics.checkNotNullParameter(eVar, "<this>");
                return Intrinsics.areEqual(eVar, d.c);
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class c extends e {
            public static final c c = new c();

            public c() {
                super(3553);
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
                return -319244638;
            }

            public final String toString() {
                return "Texture2D";
            }
        }

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class d extends e {
            public static final d c = new d();

            public d() {
                super(36197);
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
                return -1306621203;
            }

            public final String toString() {
                return "TextureOES";
            }
        }

        public e(int i) {
            this.f11485a = i;
        }

        public final int a() {
            return this.f11485a;
        }
    }

    /* compiled from: Texture.kt */
    /* loaded from: classes8.dex */
    public static abstract class f {

        /* compiled from: Texture.kt */
        /* loaded from: classes8.dex */
        public static final class a extends f {

            /* renamed from: a  reason: collision with root package name */
            public static final a f11486a = new a();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return true;
            }

            public final int hashCode() {
                return 1750475843;
            }

            public final String toString() {
                return "Clamp";
            }
        }
    }

    void b(float f2);

    float c();

    int d();

    b getFormat();

    HardwareBuffer getHardwareBuffer();

    int getHeight();

    e getType();

    int getWidth();

    c i();

    tii o();

    void r(float f2);

    float s();

    void v(int i);

    void y(tii tii);

    /* compiled from: Texture.kt */
    /* loaded from: classes8.dex */
    public static final class d implements vyl {
        public static final e.c c = e.c.c;
        public static final b.v d = b.v.b;
        public static final tii e = tii.b.a();
        public static final int f = DataSpace.DATASPACE_DISPLAY_P3;
        public static final float g = 1.0f;
        public static final float h = 1.0f;

        static {
            new d();
            LinkedList linkedList = tii.d;
            a.C0522a aVar = a.C0522a.f11482a;
            f.a aVar2 = f.a.f11486a;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final float c() {
            return h;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final int d() {
            return f;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final b getFormat() {
            return d;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final HardwareBuffer getHardwareBuffer() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final int getHeight() {
            return 0;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final e getType() {
            return c;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final int getWidth() {
            return 0;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final c i() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.uj9
        public final boolean isValid() {
            return uj9.a.a(this);
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final tii o() {
            return e;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final float s() {
            return g;
        }

        @Override // com.oplus.aiunit.vision.uj9
        public final int u() {
            return 0;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final void y(tii tii) {
            Intrinsics.checkNotNullParameter(tii, "value");
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final void b(float f2) {
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final void r(float f2) {
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final void v(int i) {
        }
    }
}
