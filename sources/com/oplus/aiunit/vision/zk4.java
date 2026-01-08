package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ColorSpaceExt.kt */
/* loaded from: classes12.dex */
public final class zk4 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f13031a = LazyKt.lazy(a.INSTANCE);
    public static final Lazy b = LazyKt.lazy(n.INSTANCE);
    public static final Lazy c = LazyKt.lazy(l.INSTANCE);
    public static final Lazy d = LazyKt.lazy(o.INSTANCE);
    public static final Lazy e = LazyKt.lazy(m.INSTANCE);
    public static final Lazy f = LazyKt.lazy(e.INSTANCE);
    public static final Lazy g = LazyKt.lazy(b.INSTANCE);
    public static final Lazy h = LazyKt.lazy(f.INSTANCE);
    public static final Lazy i = LazyKt.lazy(j.INSTANCE);
    public static final Lazy j = LazyKt.lazy(g.INSTANCE);
    public static final Lazy k = LazyKt.lazy(k.INSTANCE);
    public static final Lazy l = LazyKt.lazy(c.INSTANCE);
    public static final Lazy m = LazyKt.lazy(h.INSTANCE);
    public static final Lazy n = LazyKt.lazy(d.INSTANCE);
    public static final Lazy o = LazyKt.lazy(i.INSTANCE);

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes12.dex */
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
    /* loaded from: classes12.dex */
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
    /* loaded from: classes12.dex */
    public static final class c extends Lambda implements Function0<ColorSpace> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace invoke() {
            if (g01.a()) {
                return ColorSpace.get(ColorSpace.Named.BT2020_HLG);
            }
            return null;
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes12.dex */
    public static final class d extends Lambda implements Function0<ColorSpace> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace invoke() {
            if (g01.a()) {
                return ColorSpace.get(ColorSpace.Named.BT2020_PQ);
            }
            return null;
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes12.dex */
    public static final class e extends Lambda implements Function0<ColorSpace> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace invoke() {
            return ColorSpace.get(ColorSpace.Named.BT709);
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes12.dex */
    public static final class f extends Lambda implements Function0<ColorSpace> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace invoke() {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes12.dex */
    public static final class g extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            ColorSpace a2 = zk4.a();
            Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            ColorSpace.Rgb rgb = (ColorSpace.Rgb) a2;
            return new ColorSpace.Rgb("Display-P3 Gamma2.2", rgb.getPrimaries(), rgb.getWhitePoint(), 2.2d);
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes12.dex */
    public static final class h extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            if (!g01.a()) {
                return null;
            }
            ColorSpace a2 = zk4.a();
            Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            ColorSpace.Rgb rgb = (ColorSpace.Rgb) a2;
            return new ColorSpace.Rgb("Display-P3 HLG", rgb.getPrimaries(), rgb.getWhitePoint(), new ColorSpace.Rgb.TransferParameters(2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d, -3.0d));
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes12.dex */
    public static final class i extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            if (!g01.a()) {
                return null;
            }
            ColorSpace a2 = zk4.a();
            Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            ColorSpace.Rgb rgb = (ColorSpace.Rgb) a2;
            return new ColorSpace.Rgb("DISPLAY-P3 PQ", rgb.getPrimaries(), rgb.getWhitePoint(), new ColorSpace.Rgb.TransferParameters(-1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d, -2.0d));
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes12.dex */
    public static final class j extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            ColorSpace a2 = zk4.a();
            Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            ColorSpace.Rgb rgb = (ColorSpace.Rgb) a2;
            float[] primaries = rgb.getPrimaries();
            float[] whitePoint = rgb.getWhitePoint();
            ColorSpace.Rgb.TransferParameters transferParameters = rgb.getTransferParameters();
            Intrinsics.checkNotNull(transferParameters);
            return new ColorSpace.Rgb("HDR Display-P3", primaries, whitePoint, transferParameters);
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes12.dex */
    public static final class k extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            ColorSpace a2 = zk4.a();
            Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            ColorSpace.Rgb rgb = (ColorSpace.Rgb) a2;
            return new ColorSpace.Rgb("HDR Display-P3 Gamma2.2", rgb.getPrimaries(), rgb.getWhitePoint(), 2.2d);
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes12.dex */
    public static final class l extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            ColorSpace c = zk4.c();
            Intrinsics.checkNotNull(c, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            ColorSpace.Rgb rgb = (ColorSpace.Rgb) c;
            float[] primaries = rgb.getPrimaries();
            float[] whitePoint = rgb.getWhitePoint();
            ColorSpace.Rgb.TransferParameters transferParameters = rgb.getTransferParameters();
            Intrinsics.checkNotNull(transferParameters);
            return new ColorSpace.Rgb("HDR sRGB", primaries, whitePoint, transferParameters);
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes12.dex */
    public static final class m extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            ColorSpace c = zk4.c();
            Intrinsics.checkNotNull(c, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            ColorSpace.Rgb rgb = (ColorSpace.Rgb) c;
            return new ColorSpace.Rgb("HDR sRGB Gamma2.2", rgb.getPrimaries(), rgb.getWhitePoint(), 2.2d);
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes12.dex */
    public static final class n extends Lambda implements Function0<ColorSpace> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace invoke() {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
    }

    /* compiled from: ColorSpaceExt.kt */
    /* loaded from: classes12.dex */
    public static final class o extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            ColorSpace c = zk4.c();
            Intrinsics.checkNotNull(c, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            ColorSpace.Rgb rgb = (ColorSpace.Rgb) c;
            return new ColorSpace.Rgb("sRGB Gamma2.2", rgb.getPrimaries(), rgb.getWhitePoint(), 2.2d);
        }
    }

    public static final ColorSpace a() {
        return (ColorSpace) h.getValue();
    }

    public static final ColorSpace.Rgb b() {
        return (ColorSpace.Rgb) m.getValue();
    }

    public static final ColorSpace c() {
        return (ColorSpace) b.getValue();
    }
}
