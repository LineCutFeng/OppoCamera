package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ColorStandards.kt */
@SourceDebugExtension({"SMAP\nColorStandards.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorStandards.kt\ncom/oplus/gallery/cobox/gfx/misc/ColorSpaces\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,620:1\n1#2:621\n*E\n"})
/* loaded from: classes8.dex */
public final class fl4 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f4182a = LazyKt.lazy(i.INSTANCE);
    public static final Lazy b = LazyKt.lazy(o.INSTANCE);
    public static final Lazy c = LazyKt.lazy(p.INSTANCE);
    public static final Lazy d = LazyKt.lazy(m.INSTANCE);
    public static final Lazy e = LazyKt.lazy(n.INSTANCE);
    public static final Lazy f = LazyKt.lazy(j.INSTANCE);
    public static final Lazy g = LazyKt.lazy(k.INSTANCE);
    public static final Lazy h = LazyKt.lazy(l.INSTANCE);
    public static final Lazy i = LazyKt.lazy(h.INSTANCE);
    public static final Lazy j = LazyKt.lazy(e.INSTANCE);
    public static final Lazy k = LazyKt.lazy(f.INSTANCE);
    public static final Lazy l = LazyKt.lazy(g.INSTANCE);
    public static final Lazy m = LazyKt.lazy(a.INSTANCE);
    public static final Lazy n = LazyKt.lazy(c.INSTANCE);
    public static final Lazy o = LazyKt.lazy(b.INSTANCE);
    public static final Lazy p = LazyKt.lazy(d.INSTANCE);
    public static final float[] q = {0.64f, 0.33f, 0.29f, 0.6f, 0.15f, 0.06f};
    public static final Lazy r = LazyKt.lazy(q.INSTANCE);
    public static final Lazy s = LazyKt.lazy(r.INSTANCE);

    /* compiled from: ColorStandards.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            Lazy lazy = fl4.f4182a;
            ColorSpace a2 = fl4.a(ColorSpace.Named.BT2020);
            Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            return (ColorSpace.Rgb) a2;
        }
    }

    /* compiled from: ColorStandards.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            if (!il4.c()) {
                return fl4.b();
            }
            Lazy lazy = fl4.f4182a;
            ColorSpace a2 = fl4.a(gl4.a());
            Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            return (ColorSpace.Rgb) a2;
        }
    }

    /* compiled from: ColorStandards.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            return new ColorSpace.Rgb("BT2020 Linear", fl4.b().getPrimaries(), fl4.b().getWhitePoint(), 1.0d);
        }
    }

    /* compiled from: ColorStandards.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            if (!il4.c()) {
                return fl4.b();
            }
            Lazy lazy = fl4.f4182a;
            ColorSpace a2 = fl4.a(hl4.a());
            Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            return (ColorSpace.Rgb) a2;
        }
    }

    /* compiled from: ColorStandards.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            Lazy lazy = fl4.f4182a;
            ColorSpace a2 = fl4.a(ColorSpace.Named.SMPTE_C);
            Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            return (ColorSpace.Rgb) a2;
        }
    }

    /* compiled from: ColorStandards.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            float[] fArr = fl4.q;
            float[] fArr2 = ColorSpace.ILLUMINANT_D65;
            Lazy lazy = fl4.f4182a;
            return new ColorSpace.Rgb("BT.601_625", fArr, fArr2, (ColorSpace.Rgb.TransferParameters) fl4.r.getValue());
        }
    }

    /* compiled from: ColorStandards.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            Lazy lazy = fl4.f4182a;
            ColorSpace a2 = fl4.a(ColorSpace.Named.BT709);
            Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            return (ColorSpace.Rgb) a2;
        }
    }

    /* compiled from: ColorStandards.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            return new ColorSpace.Rgb("CDisplay-P3", fl4.c().getPrimaries(), fl4.c().getWhitePoint(), 2.2d);
        }
    }

    /* compiled from: ColorStandards.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            return (ColorSpace.Rgb) fl4.b.getValue();
        }
    }

    /* compiled from: ColorStandards.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            Lazy lazy = fl4.f4182a;
            ColorSpace a2 = fl4.a(ColorSpace.Named.DISPLAY_P3);
            Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            return (ColorSpace.Rgb) a2;
        }
    }

    /* compiled from: ColorStandards.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            return new ColorSpace.Rgb("Display-P3 HLG", fl4.c().getPrimaries(), fl4.c().getWhitePoint(), (ColorSpace.Rgb.TransferParameters) fl4.s.getValue());
        }
    }

    /* compiled from: ColorStandards.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            return new ColorSpace.Rgb("Display-P3 Linear", fl4.c().getPrimaries(), fl4.c().getWhitePoint(), 1.0d);
        }
    }

    /* compiled from: ColorStandards.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            Lazy lazy = fl4.f4182a;
            ColorSpace a2 = fl4.a(ColorSpace.Named.EXTENDED_SRGB);
            Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            return (ColorSpace.Rgb) a2;
        }
    }

    /* compiled from: ColorStandards.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            Lazy lazy = fl4.f4182a;
            ColorSpace a2 = fl4.a(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
            Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            return (ColorSpace.Rgb) a2;
        }
    }

    /* compiled from: ColorStandards.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            Lazy lazy = fl4.f4182a;
            ColorSpace a2 = fl4.a(ColorSpace.Named.SRGB);
            Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            return (ColorSpace.Rgb) a2;
        }
    }

    /* compiled from: ColorStandards.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<ColorSpace.Rgb> {
        public static final p INSTANCE = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb invoke() {
            Lazy lazy = fl4.f4182a;
            ColorSpace a2 = fl4.a(ColorSpace.Named.LINEAR_SRGB);
            Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            return (ColorSpace.Rgb) a2;
        }
    }

    /* compiled from: ColorStandards.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<ColorSpace.Rgb.TransferParameters> {
        public static final q INSTANCE = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb.TransferParameters invoke() {
            return new ColorSpace.Rgb.TransferParameters(0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 2.2222222222222223d);
        }
    }

    /* compiled from: ColorStandards.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function0<ColorSpace.Rgb.TransferParameters> {
        public static final r INSTANCE = new r();

        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace.Rgb.TransferParameters invoke() {
            return new ColorSpace.Rgb.TransferParameters(2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d, -3.0d);
        }
    }

    static {
        new LinkedHashMap();
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        Intrinsics.checkNotNullExpressionValue(reentrantReadWriteLock.readLock(), "readLock(...)");
        Intrinsics.checkNotNullExpressionValue(reentrantReadWriteLock.writeLock(), "writeLock(...)");
    }

    public static ColorSpace a(ColorSpace.Named named) {
        Intrinsics.checkNotNullParameter(named, "<this>");
        ColorSpace colorSpace = ColorSpace.get(named);
        Intrinsics.checkNotNullExpressionValue(colorSpace, "get(...)");
        return colorSpace;
    }

    public static ColorSpace.Rgb b() {
        return (ColorSpace.Rgb) m.getValue();
    }

    public static ColorSpace.Rgb c() {
        return (ColorSpace.Rgb) f.getValue();
    }

    public static ColorSpace d(int i2) {
        if (i2 == 142671872) {
            return (ColorSpace.Rgb) b.getValue();
        }
        if (i2 == 138477568) {
            return (ColorSpace.Rgb) c.getValue();
        }
        if (i2 == 411107328) {
            return (ColorSpace.Rgb) d.getValue();
        }
        if (i2 == 406913024) {
            return (ColorSpace.Rgb) e.getValue();
        }
        if (i2 == 143261696) {
            return c();
        }
        if (i2 == f65.b) {
            return (ColorSpace.Rgb) g.getValue();
        }
        if (i2 == f65.d) {
            return (ColorSpace.Rgb) h.getValue();
        }
        if (i2 == f65.c) {
            return (ColorSpace.Rgb) i.getValue();
        }
        if (i2 == 281280512) {
            return (ColorSpace.Rgb) j.getValue();
        }
        if (i2 == 281149440) {
            return (ColorSpace.Rgb) k.getValue();
        }
        if (i2 == 281083904) {
            return (ColorSpace.Rgb) l.getValue();
        }
        if (i2 == 147193856) {
            return b();
        }
        if (i2 == f65.e) {
            return (ColorSpace.Rgb) o.getValue();
        }
        if (i2 == f65.f) {
            return (ColorSpace.Rgb) p.getValue();
        }
        if (i2 == f65.g) {
            return (ColorSpace.Rgb) n.getValue();
        }
        return ColorSpace.getFromDataSpace(i2);
    }
}
