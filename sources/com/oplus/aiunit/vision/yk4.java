package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ColorSpaceExt.kt */
@SourceDebugExtension({"SMAP\nColorSpaceExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorSpaceExt.kt\ncom/oplus/gallery/foundation/util/ext/ColorSpaceExt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,331:1\n1#2:332\n*E\n"})
/* loaded from: classes9.dex */
public final class yk4 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f12585a = LazyKt.lazy(a.INSTANCE);
    public static final Lazy b = LazyKt.lazy(v.INSTANCE);
    public static final Lazy c = LazyKt.lazy(p.INSTANCE);
    public static final Lazy d = LazyKt.lazy(t.INSTANCE);
    public static final Lazy e = LazyKt.lazy(x.INSTANCE);
    public static final Lazy f = LazyKt.lazy(q.INSTANCE);
    public static final Lazy g = LazyKt.lazy(f.INSTANCE);
    public static final Lazy h = LazyKt.lazy(b.INSTANCE);
    public static final Lazy i = LazyKt.lazy(h.INSTANCE);
    public static final Lazy j = LazyKt.lazy(g.INSTANCE);
    public static final Lazy k = LazyKt.lazy(m.INSTANCE);
    public static final Lazy l = LazyKt.lazy(s.INSTANCE);
    public static final Lazy m = LazyKt.lazy(j.INSTANCE);
    public static final Lazy n = LazyKt.lazy(n.INSTANCE);
    public static final Lazy o = LazyKt.lazy(c.INSTANCE);
    public static final Lazy p = LazyKt.lazy(k.INSTANCE);
    public static final Lazy q = LazyKt.lazy(e.INSTANCE);
    public static final Lazy r = LazyKt.lazy(d.INSTANCE);
    public static final Lazy s = LazyKt.lazy(l.INSTANCE);
    public static final Lazy t = LazyKt.lazy(o.INSTANCE);
    public static final Lazy u = LazyKt.lazy(r.INSTANCE);
    public static final Lazy v = LazyKt.lazy(u.INSTANCE);
    public static final Lazy w = LazyKt.lazy(w.INSTANCE);
    public static final Lazy x = LazyKt.lazy(i.INSTANCE);

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<ColorSpace> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace invoke() {
            return ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<ColorSpace> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace invoke() {
            return ColorSpace.get(ColorSpace.Named.BT2020);
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<ColorSpace> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace invoke() {
            if (h01.c()) {
                return ColorSpace.get(gl4.a());
            }
            return null;
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            if (!h01.c()) {
                return null;
            }
            ColorSpace colorSpace = (ColorSpace) yk4.h.getValue();
            Intrinsics.checkNotNull(colorSpace, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            ColorSpace.Rgb rgb = (ColorSpace.Rgb) colorSpace;
            return new ColorSpace.Rgb("BT2020 Linear", rgb.getPrimaries(), rgb.getWhitePoint(), 1.0d);
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<ColorSpace> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace invoke() {
            if (h01.c()) {
                return ColorSpace.get(hl4.a());
            }
            return null;
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<ColorSpace> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace invoke() {
            return ColorSpace.get(ColorSpace.Named.BT709);
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<ColorSpace> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace invoke() {
            return ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<ColorSpace> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace invoke() {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<ColorSpace[]> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace[] invoke() {
            return new ColorSpace[]{yk4.c(), yk4.d(), yk4.f(), yk4.g(), yk4.e(), (ColorSpace.Rgb) yk4.s.getValue(), (ColorSpace.Rgb) yk4.l.getValue()};
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            ColorSpace c = yk4.c();
            Intrinsics.checkNotNull(c, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            ColorSpace.Rgb rgb = (ColorSpace.Rgb) c;
            return new ColorSpace.Rgb("Display-P3 Gamma2.2", rgb.getPrimaries(), rgb.getWhitePoint(), 2.2d);
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            if (!h01.c()) {
                return null;
            }
            ColorSpace c = yk4.c();
            Intrinsics.checkNotNull(c, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            ColorSpace.Rgb rgb = (ColorSpace.Rgb) c;
            return new ColorSpace.Rgb("Display-P3 HLG", rgb.getPrimaries(), rgb.getWhitePoint(), new ColorSpace.Rgb.TransferParameters(2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d, -3.0d));
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            if (!h01.c()) {
                return null;
            }
            ColorSpace c = yk4.c();
            Intrinsics.checkNotNull(c, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            ColorSpace.Rgb rgb = (ColorSpace.Rgb) c;
            return new ColorSpace.Rgb("DISPLAY-P3 PQ", rgb.getPrimaries(), rgb.getWhitePoint(), new ColorSpace.Rgb.TransferParameters(-1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d, -2.0d));
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            ColorSpace c = yk4.c();
            Intrinsics.checkNotNull(c, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            ColorSpace.Rgb rgb = (ColorSpace.Rgb) c;
            float[] primaries = rgb.getPrimaries();
            float[] whitePoint = rgb.getWhitePoint();
            ColorSpace.Rgb.TransferParameters transferParameters = rgb.getTransferParameters();
            Intrinsics.checkNotNull(transferParameters);
            return new ColorSpace.Rgb("HDR Display-P3", primaries, whitePoint, transferParameters);
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            ColorSpace c = yk4.c();
            Intrinsics.checkNotNull(c, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            ColorSpace.Rgb rgb = (ColorSpace.Rgb) c;
            return new ColorSpace.Rgb("HDR Display-P3 Gamma2.2", rgb.getPrimaries(), rgb.getWhitePoint(), 2.2d);
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<ColorSpace[]> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace[] invoke() {
            return new ColorSpace[]{yk4.a(), yk4.e(), yk4.b(), (ColorSpace.Rgb) yk4.s.getValue(), yk4.h(), yk4.f(), yk4.i(), yk4.g()};
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final p INSTANCE = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            ColorSpace j = yk4.j();
            Intrinsics.checkNotNull(j, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            ColorSpace.Rgb rgb = (ColorSpace.Rgb) j;
            float[] primaries = rgb.getPrimaries();
            float[] whitePoint = rgb.getWhitePoint();
            ColorSpace.Rgb.TransferParameters transferParameters = rgb.getTransferParameters();
            Intrinsics.checkNotNull(transferParameters);
            return new ColorSpace.Rgb("HDR sRGB", primaries, whitePoint, transferParameters);
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final q INSTANCE = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            ColorSpace j = yk4.j();
            Intrinsics.checkNotNull(j, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            ColorSpace.Rgb rgb = (ColorSpace.Rgb) j;
            return new ColorSpace.Rgb("HDR sRGB Gamma2.2", rgb.getPrimaries(), rgb.getWhitePoint(), 2.2d);
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<ColorSpace[]> {
        public static final r INSTANCE = new r();

        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace[] invoke() {
            return new ColorSpace[]{yk4.a(), yk4.e()};
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class s extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final s INSTANCE = new s();

        public s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            ColorSpace c = yk4.c();
            Intrinsics.checkNotNull(c, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            ColorSpace.Rgb rgb = (ColorSpace.Rgb) c;
            return new ColorSpace.Rgb("Linear Display-P3", rgb.getPrimaries(), rgb.getWhitePoint(), 1.0d);
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class t extends Lambda implements Function0<ColorSpace> {
        public static final t INSTANCE = new t();

        public t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace invoke() {
            return ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class u extends Lambda implements Function0<ColorSpace[]> {
        public static final u INSTANCE = new u();

        public u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace[] invoke() {
            return new ColorSpace[]{yk4.j()};
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class v extends Lambda implements Function0<ColorSpace> {
        public static final v INSTANCE = new v();

        public v() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace invoke() {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class w extends Lambda implements Function0<ColorSpace[]> {
        public static final w INSTANCE = new w();

        public w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace[] invoke() {
            return new ColorSpace[]{yk4.j(), yk4.k(), yk4.h(), yk4.i(), (ColorSpace) yk4.d.getValue()};
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes9.dex */
    public static final class x extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final x INSTANCE = new x();

        public x() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            ColorSpace j = yk4.j();
            Intrinsics.checkNotNull(j, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            ColorSpace.Rgb rgb = (ColorSpace.Rgb) j;
            return new ColorSpace.Rgb("sRGB Gamma2.2", rgb.getPrimaries(), rgb.getWhitePoint(), 2.2d);
        }
    }

    public static final ColorSpace a() {
        return (ColorSpace) o.getValue();
    }

    public static final ColorSpace b() {
        return (ColorSpace) q.getValue();
    }

    public static final ColorSpace c() {
        return (ColorSpace) i.getValue();
    }

    public static final ColorSpace.Rgb d() {
        return (ColorSpace.Rgb) m.getValue();
    }

    public static final ColorSpace.Rgb e() {
        return (ColorSpace.Rgb) p.getValue();
    }

    public static final ColorSpace.Rgb f() {
        return (ColorSpace.Rgb) k.getValue();
    }

    public static final ColorSpace.Rgb g() {
        return (ColorSpace.Rgb) n.getValue();
    }

    public static final ColorSpace.Rgb h() {
        return (ColorSpace.Rgb) c.getValue();
    }

    public static final ColorSpace.Rgb i() {
        return (ColorSpace.Rgb) f.getValue();
    }

    public static final ColorSpace j() {
        return (ColorSpace) b.getValue();
    }

    public static final ColorSpace.Rgb k() {
        return (ColorSpace.Rgb) e.getValue();
    }

    public static boolean l(ColorSpace colorSpace) {
        ColorSpace colorSpace2;
        boolean z;
        Intrinsics.checkNotNullParameter(colorSpace, "<this>");
        ColorSpace[] colorSpaceArr = (ColorSpace[]) t.getValue();
        int length = colorSpaceArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                colorSpace2 = null;
                break;
            }
            colorSpace2 = colorSpaceArr[i2];
            if (colorSpace2 == colorSpace) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                break;
            }
            i2++;
        }
        if (colorSpace2 != null) {
            return true;
        }
        return false;
    }

    public static boolean m(ColorSpace colorSpace) {
        ColorSpace colorSpace2;
        boolean z;
        Intrinsics.checkNotNullParameter(colorSpace, "<this>");
        ColorSpace[] colorSpaceArr = (ColorSpace[]) w.getValue();
        int length = colorSpaceArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                colorSpace2 = null;
                break;
            }
            colorSpace2 = colorSpaceArr[i2];
            if (colorSpace2 == colorSpace) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                break;
            }
            i2++;
        }
        if (colorSpace2 != null) {
            return true;
        }
        return false;
    }

    public static ColorSpace n(ColorSpace colorSpace) {
        Intrinsics.checkNotNullParameter(colorSpace, "<this>");
        if (Intrinsics.areEqual(colorSpace, c())) {
            return d();
        }
        if (Intrinsics.areEqual(colorSpace, j())) {
            return k();
        }
        return colorSpace;
    }
}
