package com.oplus.aiunit.vision;

import android.content.Context;
import android.provider.Settings;
import com.oplus.gallery.addon.app.OplusJankWrapper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GProperty.kt */
/* loaded from: classes9.dex */
public final class bi8 {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public static boolean f2380a = fo7.h("persist.sys.assert.panic", false);
    public static final Lazy b = LazyKt.lazy(b.INSTANCE);
    public static final Lazy c = LazyKt.lazy(c.INSTANCE);
    public static final Lazy d = LazyKt.lazy(d.INSTANCE);
    public static final Lazy e = LazyKt.lazy(e.INSTANCE);
    public static final Lazy f = LazyKt.lazy(f.INSTANCE);
    public static final Lazy g = LazyKt.lazy(h.INSTANCE);
    public static final Lazy h = LazyKt.lazy(g.INSTANCE);
    public static final Lazy i = LazyKt.lazy(i.INSTANCE);
    public static final Lazy j = LazyKt.lazy(a.INSTANCE);
    public static final boolean k;
    public static final boolean l;
    public static final boolean m;
    public static final boolean n;
    public static final int o;
    public static final boolean p;
    public static final boolean q;
    public static final int r;
    public static final int s;

    /* compiled from: GProperty.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(fo7.h("debug.gallery.bitmaprequester", false));
        }
    }

    /* compiled from: GProperty.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(fo7.j("debug.bulk.insert.log.count", 10));
        }
    }

    /* compiled from: GProperty.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(fo7.h("debug.gallery.ai_best_take_func_recommend", false));
        }
    }

    /* compiled from: GProperty.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(fo7.h("debug.gallery.ai_best_take_hd_scan_trigger", true));
        }
    }

    /* compiled from: GProperty.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(fo7.h("debug.gallery.photopage.details", true));
        }
    }

    /* compiled from: GProperty.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Boolean> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(fo7.h("debug.gallery.photopage.details.log", false));
        }
    }

    /* compiled from: GProperty.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Integer> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(fo7.j("ro.product.first_api_level", 0));
        }
    }

    /* compiled from: GProperty.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<Integer> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(fo7.j("ro.secure", 1));
        }
    }

    /* compiled from: GProperty.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<Boolean> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            if (!h01.f()) {
                Lazy lazy = ci8.f2806a;
                if (!((Boolean) ci8.i3.getValue()).booleanValue()) {
                    z = false;
                    return Boolean.valueOf(z);
                }
            }
            z = true;
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: GProperty.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[refreshDebugSwitch] isDebug:");
            sb.append(bi8.f2380a);
            sb.append(" , dev_on:");
            sb.append(bi8.f2380a ? ((Boolean) ci8.Z1.getValue()).booleanValue() : false);
            sb.append(" , log_always_on:");
            sb.append(((Boolean) ci8.f2806a.getValue()).booleanValue());
            return sb.toString();
        }
    }

    static {
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        int i3 = 0;
        boolean z4 = true;
        if (!f2380a || !((Boolean) ci8.l3.getValue()).booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        k = z;
        if (!f2380a || !((Boolean) ci8.m3.getValue()).booleanValue()) {
            z2 = false;
        } else {
            z2 = true;
        }
        l = z2;
        if (!f2380a || !((Boolean) ci8.n3.getValue()).booleanValue()) {
            z3 = false;
        } else {
            z3 = true;
        }
        m = z3;
        if (!f2380a || !((Boolean) ci8.q3.getValue()).booleanValue()) {
            z4 = false;
        }
        n = z4;
        o = ((Number) ci8.o3.getValue()).intValue();
        p = ((Boolean) ci8.p3.getValue()).booleanValue();
        q = ((Boolean) ci8.r3.getValue()).booleanValue();
        if (f2380a) {
            i2 = ((Number) ci8.s3.getValue()).intValue();
        } else {
            i2 = 0;
        }
        r = i2;
        if (f2380a) {
            i3 = ((Number) ci8.t3.getValue()).intValue();
        }
        s = i3;
    }

    public static final int A() {
        if (f2380a) {
            return ((Number) ci8.J0.getValue()).intValue();
        }
        return 0;
    }

    public static final boolean B() {
        if (f2380a) {
            return ((Boolean) ci8.q.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean C() {
        if (f2380a) {
            return ((Boolean) ci8.y1.getValue()).booleanValue();
        }
        return true;
    }

    public static boolean D() {
        if (f2380a) {
            return ((Boolean) ci8.f1.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean E() {
        if (f2380a) {
            return ((Boolean) ci8.E.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean F() {
        if (f2380a) {
            return ((Boolean) ci8.N1.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean G() {
        if (f2380a) {
            return ((Boolean) ci8.Z.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean H() {
        if (f2380a) {
            return ((Boolean) ci8.B2.getValue()).booleanValue();
        }
        return false;
    }

    public static final int I() {
        if (f2380a) {
            return ((Number) ci8.R0.getValue()).intValue();
        }
        return 0;
    }

    public static final boolean J() {
        if (f2380a) {
            return ((Boolean) ci8.x1.getValue()).booleanValue();
        }
        return false;
    }

    public static boolean K() {
        if (f2380a) {
            return ((Boolean) ci8.g1.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean L() {
        if (f2380a) {
            return ((Boolean) ci8.a3.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean M() {
        if (f2380a) {
            return ((Boolean) ci8.b.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean N() {
        if (f2380a) {
            return ((Boolean) ci8.K.getValue()).booleanValue();
        }
        return false;
    }

    public static boolean O() {
        if (f2380a) {
            return ((Boolean) ci8.U2.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean P() {
        if (f2380a) {
            return ((Boolean) ci8.T1.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean Q() {
        return ((Boolean) f.getValue()).booleanValue();
    }

    public static final boolean R() {
        if (f2380a) {
            return ((Boolean) ci8.U.getValue()).booleanValue();
        }
        return true;
    }

    public static final boolean S() {
        if (f2380a) {
            return ((Boolean) ci8.b3.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean T() {
        if (f2380a) {
            return ((Boolean) ci8.h0.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean U() {
        if (f2380a) {
            return ((Boolean) ci8.j2.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean V() {
        if (f2380a) {
            return ((Boolean) ci8.c2.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean W() {
        if (f2380a) {
            return ((Boolean) ci8.C.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean X() {
        if (f2380a) {
            return ((Boolean) ci8.r2.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean Y() {
        if (f2380a) {
            return ((Boolean) ci8.P1.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean Z() {
        if (f2380a) {
            return ((Boolean) ci8.d.getValue()).booleanValue();
        }
        if (((Number) g.getValue()).intValue() != 0) {
            return true;
        }
        return false;
    }

    public static final boolean a() {
        return ((Boolean) j.getValue()).booleanValue();
    }

    public static boolean a0() {
        if (f2380a) {
            return ((Boolean) ci8.T2.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean b() {
        if (f2380a) {
            return ((Boolean) ci8.n2.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean b0() {
        if (f2380a) {
            return ((Boolean) ci8.Y1.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean c() {
        if (f2380a) {
            return ((Boolean) ci8.M1.getValue()).booleanValue();
        }
        return false;
    }

    public static final int c0() {
        return ((Number) h.getValue()).intValue();
    }

    public static final boolean d() {
        if (f2380a) {
            return ((Boolean) ci8.q1.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean d0() {
        if (f2380a) {
            return ((Boolean) ci8.z2.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean e() {
        if (f2380a) {
            return ((Boolean) ci8.m1.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean e0() {
        if (f2380a) {
            return ((Boolean) ci8.z.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean f() {
        if (f2380a) {
            return ((Boolean) ci8.A2.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean f0() {
        if (f2380a) {
            return ((Boolean) ci8.f.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean g() {
        if (f2380a) {
            return ((Boolean) ci8.f2.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean g0() {
        if (f2380a) {
            return ((Boolean) ci8.s.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean h() {
        if (f2380a) {
            return ((Boolean) ci8.v2.getValue()).booleanValue();
        }
        return false;
    }

    public static boolean h0() {
        if (f2380a) {
            return ((Boolean) ci8.d3.getValue()).booleanValue();
        }
        return false;
    }

    public static final int i() {
        if (f2380a) {
            return ((Number) ci8.d2.getValue()).intValue();
        }
        return 0;
    }

    public static final boolean i0() {
        if (f2380a) {
            return ((Boolean) ci8.c3.getValue()).booleanValue();
        }
        return false;
    }

    public static boolean j() {
        if (f2380a) {
            return ((Boolean) ci8.K1.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean j0() {
        if (f2380a) {
            return ((Boolean) ci8.t.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean k() {
        if (f2380a) {
            return ((Boolean) ci8.k2.getValue()).booleanValue();
        }
        return false;
    }

    @JvmStatic
    public static final void k0() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        boolean z = false;
        boolean z2 = true;
        if (Settings.System.getInt(context.getContentResolver(), "log_switch_type", 0) != 1) {
            z2 = false;
        }
        f2380a = z2;
        boolean z3 = OplusJankWrapper.f13292a;
        OplusJankWrapper.f13292a = f2380a;
        if (f2380a) {
            z = ((Boolean) ci8.Z1.getValue()).booleanValue();
        }
        ada ada = kg8.b;
        ada.i(z);
        ada.j(f2380a);
        ada.n(((Boolean) ci8.f2806a.getValue()).booleanValue());
        kg8.x("GProperty", 3, j.INSTANCE);
    }

    public static final boolean l() {
        if (f2380a) {
            return ((Boolean) ci8.J.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean m() {
        if (f2380a) {
            return ((Boolean) ci8.l.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean n() {
        if (f2380a) {
            return ((Boolean) ci8.g.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean o() {
        if (f2380a) {
            return ((Boolean) ci8.k.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean p() {
        if (f2380a) {
            return ((Boolean) ci8.m2.getValue()).booleanValue();
        }
        return false;
    }

    public static boolean q() {
        if (f2380a) {
            return ((Boolean) ci8.d1.getValue()).booleanValue();
        }
        return false;
    }

    public static boolean r() {
        if (f2380a) {
            return ((Boolean) ci8.U1.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean s() {
        if (f2380a) {
            return ((Boolean) ci8.n.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean t() {
        if (f2380a) {
            return ((Boolean) ci8.h1.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean u() {
        if (f2380a) {
            return ((Boolean) ci8.R1.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean v() {
        if (f2380a) {
            return ((Boolean) ci8.X2.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean w() {
        if (f2380a) {
            return ((Boolean) ci8.l0.getValue()).booleanValue();
        }
        return true;
    }

    public static boolean x() {
        if (f2380a) {
            return ((Boolean) ci8.b1.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean y() {
        if (f2380a) {
            return ((Boolean) ci8.o2.getValue()).booleanValue();
        }
        return false;
    }

    public static final boolean z() {
        if (f2380a) {
            return ((Boolean) ci8.m.getValue()).booleanValue();
        }
        return false;
    }
}
