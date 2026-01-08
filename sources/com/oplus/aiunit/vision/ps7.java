package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.oplus.aiunit.vision.y11;
import com.oplus.coreapp.appfeature.AppFeatureProviderUtils;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.foundation.util.R$array;
import com.oplus.gallery.foundation.util.R$bool;
import com.oplus.gallery.foundation.util.R$string;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: FeatureUtils.kt */
/* loaded from: classes9.dex */
public final class ps7 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f8669a = LazyKt.lazy(u.INSTANCE);
    public static final Lazy b = LazyKt.lazy(q0.INSTANCE);
    public static final Lazy c = LazyKt.lazy(b0.INSTANCE);
    public static final Lazy d = LazyKt.lazy(t.INSTANCE);
    public static final Lazy e = LazyKt.lazy(g0.INSTANCE);
    public static final Lazy f = LazyKt.lazy(j.INSTANCE);
    public static final Lazy g = LazyKt.lazy(d0.INSTANCE);
    public static final Lazy h = LazyKt.lazy(e0.INSTANCE);
    public static final Lazy i = LazyKt.lazy(y.INSTANCE);
    public static final Lazy j = LazyKt.lazy(r.INSTANCE);
    public static final Lazy k = LazyKt.lazy(x.INSTANCE);
    public static final Lazy l = LazyKt.lazy(c0.INSTANCE);
    public static final Lazy m = LazyKt.lazy(z.INSTANCE);
    public static final Lazy n = LazyKt.lazy(j0.INSTANCE);
    public static final Lazy o = LazyKt.lazy(o0.INSTANCE);
    public static final Lazy p = LazyKt.lazy(n0.INSTANCE);
    public static final Lazy q = LazyKt.lazy(p0.INSTANCE);
    public static final Lazy r = LazyKt.lazy(h.INSTANCE);
    public static final Lazy s = LazyKt.lazy(h0.INSTANCE);
    public static final Lazy t = LazyKt.lazy(l0.INSTANCE);
    public static final Lazy u = LazyKt.lazy(k0.INSTANCE);
    public static final Lazy v = LazyKt.lazy(m0.INSTANCE);
    public static final Lazy w = LazyKt.lazy(d.INSTANCE);
    public static final Lazy x = LazyKt.lazy(i0.INSTANCE);
    public static final Lazy y = LazyKt.lazy(l.INSTANCE);
    public static final Lazy z = LazyKt.lazy(k.INSTANCE);
    public static final Lazy A = LazyKt.lazy(p.INSTANCE);
    public static final Lazy B = LazyKt.lazy(o.INSTANCE);
    public static final Lazy C = LazyKt.lazy(q.INSTANCE);
    public static final Lazy D = LazyKt.lazy(g.INSTANCE);
    public static final Lazy E = LazyKt.lazy(f.INSTANCE);
    public static final Lazy F = LazyKt.lazy(n.INSTANCE);
    public static final Lazy G = LazyKt.lazy(m.INSTANCE);
    public static final Lazy H = LazyKt.lazy(w.INSTANCE);
    public static final Lazy I = LazyKt.lazy(v.INSTANCE);
    public static final Lazy J = LazyKt.lazy(f0.INSTANCE);
    public static final Lazy K = LazyKt.lazy(e.INSTANCE);
    public static final Lazy L = LazyKt.lazy(i.INSTANCE);
    public static final Lazy M = LazyKt.lazy(a0.INSTANCE);
    public static final Lazy N = LazyKt.lazy(s.INSTANCE);
    public static final Lazy O = LazyKt.lazy(b.INSTANCE);
    public static final Lazy P = LazyKt.lazy(h2.INSTANCE);
    public static final Lazy Q = LazyKt.lazy(i2.INSTANCE);
    public static final Lazy R = LazyKt.lazy(k1.INSTANCE);
    public static final Lazy S = LazyKt.lazy(l1.INSTANCE);
    public static final Lazy T = LazyKt.lazy(j1.INSTANCE);
    public static final Lazy U = LazyKt.lazy(c2.INSTANCE);
    public static final Lazy V = LazyKt.lazy(x0.INSTANCE);
    public static final Lazy W = LazyKt.lazy(m1.INSTANCE);
    public static final Lazy X = LazyKt.lazy(g1.INSTANCE);
    public static final Lazy Y = LazyKt.lazy(b2.INSTANCE);
    public static final Lazy Z = LazyKt.lazy(c1.INSTANCE);
    public static final Lazy a0 = LazyKt.lazy(i1.INSTANCE);
    public static final Lazy b0 = LazyKt.lazy(b1.INSTANCE);
    public static final Lazy c0 = LazyKt.lazy(d2.INSTANCE);
    public static final Lazy d0 = LazyKt.lazy(e2.INSTANCE);
    public static final Lazy e0 = LazyKt.lazy(j2.INSTANCE);
    public static final Lazy f0 = LazyKt.lazy(v0.INSTANCE);
    public static final Lazy g0 = LazyKt.lazy(w0.INSTANCE);
    public static final Lazy h0 = LazyKt.lazy(g2.INSTANCE);
    public static final Lazy i0 = LazyKt.lazy(f2.INSTANCE);
    public static final Lazy j0 = LazyKt.lazy(h1.INSTANCE);
    public static final Lazy k0 = LazyKt.lazy(z0.INSTANCE);
    public static final Lazy l0 = LazyKt.lazy(y0.INSTANCE);
    public static final Lazy m0 = LazyKt.lazy(a2.INSTANCE);
    public static final Lazy n0 = LazyKt.lazy(v1.INSTANCE);
    public static final Lazy o0 = LazyKt.lazy(s1.INSTANCE);
    public static final Lazy p0 = LazyKt.lazy(y1.INSTANCE);
    public static final Lazy q0 = LazyKt.lazy(u1.INSTANCE);
    public static final Lazy r0 = LazyKt.lazy(e1.INSTANCE);
    public static final Lazy s0 = LazyKt.lazy(f1.INSTANCE);
    public static final Lazy t0 = LazyKt.lazy(w1.INSTANCE);
    public static final Lazy u0 = LazyKt.lazy(p1.INSTANCE);
    public static final Lazy v0 = LazyKt.lazy(n1.INSTANCE);
    public static final Lazy w0 = LazyKt.lazy(d1.INSTANCE);
    public static final Lazy x0 = LazyKt.lazy(t1.INSTANCE);
    public static final Lazy y0 = LazyKt.lazy(q1.INSTANCE);
    public static final Lazy z0 = LazyKt.lazy(z1.INSTANCE);
    public static final Lazy A0 = LazyKt.lazy(a1.INSTANCE);
    public static final Lazy B0 = LazyKt.lazy(o1.INSTANCE);
    public static final Lazy C0 = LazyKt.lazy(u0.INSTANCE);
    public static final Lazy D0 = LazyKt.lazy(l2.INSTANCE);
    public static final Lazy E0 = LazyKt.lazy(k2.INSTANCE);
    public static final Lazy F0 = LazyKt.lazy(x1.INSTANCE);
    public static final Lazy G0 = LazyKt.lazy(r1.INSTANCE);

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final Lazy f8670a = LazyKt.lazy(e.INSTANCE);
        public static final Lazy b = LazyKt.lazy(C0399a.INSTANCE);
        public static final Lazy c = LazyKt.lazy(c.INSTANCE);
        public static final Lazy d = LazyKt.lazy(b.INSTANCE);
        public static final Lazy e = LazyKt.lazy(d.INSTANCE);

        /* compiled from: FeatureUtils.kt */
        /* renamed from: com.oplus.aiunit.vision.ps7$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0399a extends Lambda implements Function0<Boolean> {
            public static final C0399a INSTANCE = new C0399a();

            public C0399a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                String str = (String) ps7.E.getValue();
                return Boolean.valueOf(AppFeatureProviderUtils.e(context.getContentResolver(), (String) ps7.D.getValue()));
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<Boolean> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                ContentResolver contentResolver = context.getContentResolver();
                Lazy lazy = ps7.f8669a;
                return Boolean.valueOf(AppFeatureProviderUtils.e(contentResolver, (String) ps7.f.getValue()));
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<Boolean> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                Object value = a.f8670a.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return Boolean.valueOf(Intrinsics.areEqual("SOFTBANK", (String) value));
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class d extends Lambda implements Function0<String> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                Lazy lazy = ps7.f8669a;
                return fo7.g((String[]) ps7.e.getValue(), Build.MODEL);
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class e extends Lambda implements Function0<String> {
            public static final e INSTANCE = new e();

            public e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                Lazy lazy = ps7.f8669a;
                return fo7.g((String[]) ps7.d.getValue(), "");
            }
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class a0 extends Lambda implements Function0<String> {
        public static final a0 INSTANCE = new a0();

        public a0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.property_after_sale_region, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class a1 extends Lambda implements Function0<Boolean> {
        public static final a1 INSTANCE = new a1();

        public a1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = c.f8671a;
            return Boolean.valueOf(((Boolean) c.q.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class a2 extends Lambda implements Function0<Boolean> {
        public static final a2 INSTANCE = new a2();

        public a2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Lazy lazy = r0.f8672a;
            return Boolean.valueOf(((Boolean) r0.e.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String[]> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.i(R$array.force_open_display_10bit_devices, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class b0 extends Lambda implements Function0<String[]> {
        public static final b0 INSTANCE = new b0();

        public b0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.i(R$array.property_regionmark, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class b1 extends Lambda implements Function0<Boolean> {
        public static final b1 INSTANCE = new b1();

        public b1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Lazy lazy = s0.f8673a;
            return Boolean.valueOf(((Boolean) s0.c.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class b2 extends Lambda implements Function0<String> {
        public static final b2 INSTANCE = new b2();

        public b2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Lazy lazy = a.f8670a;
            return (String) a.e.getValue();
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public static final String[] f8671a = {"LE2100"};
        public static final Lazy b = LazyKt.lazy(a.INSTANCE);
        public static final Lazy c = LazyKt.lazy(n.INSTANCE);
        public static final Lazy d = LazyKt.lazy(l.INSTANCE);
        public static final Lazy e = LazyKt.lazy(q.INSTANCE);
        public static final Lazy f = LazyKt.lazy(m.INSTANCE);
        public static final Lazy g = LazyKt.lazy(o.INSTANCE);
        public static final Lazy h = LazyKt.lazy(j.INSTANCE);
        public static final Lazy i = LazyKt.lazy(d.INSTANCE);
        public static final Lazy j = LazyKt.lazy(f.INSTANCE);
        public static final Lazy k = LazyKt.lazy(e.INSTANCE);
        public static final Lazy l = LazyKt.lazy(g.INSTANCE);
        public static final Lazy m = LazyKt.lazy(b.INSTANCE);
        public static final Lazy n = LazyKt.lazy(h.INSTANCE);
        public static final Lazy o = LazyKt.lazy(k.INSTANCE);
        public static final Lazy p = LazyKt.lazy(r.INSTANCE);
        public static final Lazy q = LazyKt.lazy(C0400c.INSTANCE);
        public static final Lazy r = LazyKt.lazy(i.INSTANCE);
        public static final Lazy s = LazyKt.lazy(p.INSTANCE);

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(fo7.h("ro.oplus.camera.defercap.all.quick.visible.support", false));
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<Boolean> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(Intrinsics.areEqual("PEDM00", ps7.c()) || Intrinsics.areEqual("PEEM00", ps7.c()) || Intrinsics.areEqual("CPH2173", ps7.c()) || Intrinsics.areEqual("OPG03", ps7.c()));
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* renamed from: com.oplus.aiunit.vision.ps7$c$c  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0400c extends Lambda implements Function0<Boolean> {
            public static final C0400c INSTANCE = new C0400c();

            public C0400c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                boolean z = false;
                if (ps7.h() && !ArraysKt.contains(c.f8671a, ps7.c()) && y11.i.a()) {
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    if (voe.h(context, y11.f.c())) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class d extends Lambda implements Function0<Boolean> {
            public static final d INSTANCE = new d();

            /* compiled from: FeatureUtils.kt */
            /* loaded from: classes9.dex */
            public static final class a extends Lambda implements Function0<String> {
                public static final a INSTANCE = new a();

                public a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "isSupport10Bit, at least OS13.2, result = " + ((Boolean) c.j.getValue()).booleanValue();
                }
            }

            /* compiled from: FeatureUtils.kt */
            /* loaded from: classes9.dex */
            public static final class b extends Lambda implements Function0<String> {
                public static final b INSTANCE = new b();

                public b() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "isSupport10Bit, before OS13.2, result = " + ((Boolean) c.l.getValue()).booleanValue();
                }
            }

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                boolean z;
                if (bi8.f2380a ? ((Boolean) ci8.V.getValue()).booleanValue() : false) {
                    kg8.e("FunctionLevelFeatures", "isSupport10Bit. In debug model, force open 10bit!", null);
                    z = true;
                } else if (csd.b(29)) {
                    kg8.i("FunctionLevelFeatures", a.INSTANCE, 2);
                    z = ((Boolean) c.j.getValue()).booleanValue();
                } else {
                    kg8.i("FunctionLevelFeatures", b.INSTANCE, 2);
                    z = ((Boolean) c.l.getValue()).booleanValue();
                }
                return Boolean.valueOf(z);
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class e extends Lambda implements Function0<Boolean> {
            public static final e INSTANCE = new e();

            /* compiled from: FeatureUtils.kt */
            /* loaded from: classes9.dex */
            public static final class a extends Lambda implements Function0<String> {
                final /* synthetic */ Pair<Integer, Integer> $screenInfo;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(Pair<Integer, Integer> pair) {
                    super(0);
                    this.$screenInfo = pair;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    StringBuilder sb = new StringBuilder("isSupport10BitFromDisplayManager, priScreenInfo= ");
                    x63.a(this.$screenInfo.getFirst(), sb, ", secondScreenInfo= ");
                    sb.append(this.$screenInfo.getSecond().intValue());
                    return sb.toString();
                }
            }

            public e() {
                super(0);
            }

            /* JADX WARNING: Code restructure failed: missing block: B:15:0x0065, code lost:
                if (((java.lang.Number) r1.getFirst()).intValue() == 10) goto L_0x0067;
             */
            /* JADX WARNING: Removed duplicated region for block: B:24:0x008b  */
            /* JADX WARNING: Removed duplicated region for block: B:27:0x0098  */
            @Override // kotlin.jvm.functions.Function0
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Boolean invoke() {
                /*
                    r4 = this;
                    java.lang.String r4 = "FunctionLevelFeatures"
                    r0 = 0
                    kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x007a
                    android.hardware.display.OplusDisplayManager r1 = android.hardware.display.OplusDisplayManager.getInstance()     // Catch: all -> 0x007a
                    android.os.Bundle r1 = r1.getScreenMultiBitsSupport()     // Catch: all -> 0x007a
                    if (r1 == 0) goto L_0x0069
                    java.lang.String r2 = "primary_screen_multi_bits"
                    int r2 = r1.getInt(r2)     // Catch: all -> 0x007a
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: all -> 0x007a
                    java.lang.String r3 = "secondary_screen_multi_bits"
                    int r1 = r1.getInt(r3)     // Catch: all -> 0x007a
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: all -> 0x007a
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r2, r1)     // Catch: all -> 0x007a
                    if (r1 == 0) goto L_0x0069
                    com.oplus.aiunit.vision.ps7$c$e$a r2 = new com.oplus.aiunit.vision.ps7$c$e$a     // Catch: all -> 0x007a
                    r2.<init>(r1)     // Catch: all -> 0x007a
                    r3 = 2
                    com.oplus.aiunit.vision.kg8.i(r4, r2, r3)     // Catch: all -> 0x007a
                    java.lang.Object r2 = r1.getSecond()     // Catch: all -> 0x007a
                    java.lang.Number r2 = (java.lang.Number) r2     // Catch: all -> 0x007a
                    int r2 = r2.intValue()     // Catch: all -> 0x007a
                    r3 = 10
                    if (r2 == 0) goto L_0x005b
                    java.lang.Object r2 = r1.getFirst()     // Catch: all -> 0x007a
                    java.lang.Number r2 = (java.lang.Number) r2     // Catch: all -> 0x007a
                    int r2 = r2.intValue()     // Catch: all -> 0x007a
                    if (r2 != r3) goto L_0x0070
                    java.lang.Object r1 = r1.getSecond()     // Catch: all -> 0x007a
                    java.lang.Number r1 = (java.lang.Number) r1     // Catch: all -> 0x007a
                    int r1 = r1.intValue()     // Catch: all -> 0x007a
                    if (r1 != r3) goto L_0x0070
                    goto L_0x0067
                L_0x005b:
                    java.lang.Object r1 = r1.getFirst()     // Catch: all -> 0x007a
                    java.lang.Number r1 = (java.lang.Number) r1     // Catch: all -> 0x007a
                    int r1 = r1.intValue()     // Catch: all -> 0x007a
                    if (r1 != r3) goto L_0x0070
                L_0x0067:
                    r1 = 1
                    goto L_0x0071
                L_0x0069:
                    java.lang.String[] r1 = com.oplus.aiunit.vision.ps7.c.f8671a     // Catch: all -> 0x007a
                    java.lang.String r1 = "isSupport10BitFromDisplayManager, empty bundle!"
                    com.oplus.aiunit.vision.kg8.o(r4, r1, r0)     // Catch: all -> 0x007a
                L_0x0070:
                    r1 = 0
                L_0x0071:
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch: all -> 0x007a
                    java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)     // Catch: all -> 0x007a
                    goto L_0x0085
                L_0x007a:
                    r1 = move-exception
                    kotlin.Result$Companion r2 = kotlin.Result.Companion
                    java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
                    java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)
                L_0x0085:
                    java.lang.Throwable r2 = kotlin.Result.m102exceptionOrNullimpl(r1)
                    if (r2 == 0) goto L_0x0090
                    java.lang.String r2 = "isSupport10BitFromDisplayManager, empty screenMultiBitsSupport!"
                    com.oplus.aiunit.vision.kg8.o(r4, r2, r0)
                L_0x0090:
                    java.lang.Boolean r4 = java.lang.Boolean.FALSE
                    boolean r0 = kotlin.Result.m105isFailureimpl(r1)
                    if (r0 == 0) goto L_0x0099
                    r1 = r4
                L_0x0099:
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ps7.c.e.invoke():java.lang.Boolean");
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class f extends Lambda implements Function0<Boolean> {
            public static final f INSTANCE = new f();

            /* compiled from: FeatureUtils.kt */
            /* loaded from: classes9.dex */
            public static final class a extends Lambda implements Function0<String> {
                final /* synthetic */ boolean $isSupportInAppFeature;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(boolean z) {
                    super(0);
                    this.$isSupportInAppFeature = z;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "isSupport10bitAtLeastOS132, result = " + this.$isSupportInAppFeature;
                }
            }

            public f() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                boolean z;
                Context context = zt4.f13129a;
                Context context2 = null;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                if (!AppFeatureProviderUtils.e(context.getContentResolver(), "os.graphic.gallery.photoview.display_10bit")) {
                    kg8.K("FunctionLevelFeatures", "isSupport10bitAtLeastOS132 feature not define in OS", null);
                    z = ((Boolean) c.k.getValue()).booleanValue();
                } else {
                    Context context3 = zt4.f13129a;
                    if (context3 != null) {
                        context2 = context3;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    z = AppFeatureProviderUtils.a(context2.getContentResolver(), "os.graphic.gallery.photoview.display_10bit", false);
                    kg8.i("FunctionLevelFeatures", new a(z), 2);
                }
                return Boolean.valueOf(z);
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class g extends Lambda implements Function0<Boolean> {
            public static final g INSTANCE = new g();

            /* compiled from: FeatureUtils.kt */
            /* loaded from: classes9.dex */
            public static final class a extends Lambda implements Function0<String> {
                final /* synthetic */ boolean $disable10bit;
                final /* synthetic */ boolean $isForceOpen10bit;
                final /* synthetic */ boolean $isSupportYuvEnable;
                final /* synthetic */ boolean $oplusCameraSupport10bit;
                final /* synthetic */ boolean $support10bit;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
                    super(0);
                    this.$isForceOpen10bit = z;
                    this.$support10bit = z2;
                    this.$disable10bit = z3;
                    this.$oplusCameraSupport10bit = z4;
                    this.$isSupportYuvEnable = z5;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "isSupport10bitBeforeOS132, isForceOpen10bit = " + this.$isForceOpen10bit + ", support10bit = " + this.$support10bit + ", disable10bit = " + this.$disable10bit + ", oplusCameraSupport10bit = " + this.$oplusCameraSupport10bit + ", isSupportYuvEnable = " + this.$isSupportYuvEnable;
                }
            }

            public g() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                boolean contains = ArraysKt.contains((String[]) ps7.O.getValue(), ps7.c());
                boolean z = false;
                boolean h = fo7.h((String) ps7.q.getValue(), false);
                boolean h2 = fo7.h((String) ps7.r.getValue(), false);
                boolean z2 = fo7.j((String) ps7.f8669a.getValue(), 0) == 1;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                boolean b = r8j.b(context, null, "pref_yuv_enable", true);
                boolean z3 = (contains || h || z2) && !h2;
                kg8.i("FunctionLevelFeatures", new a(contains, h, h2, z2, b), 2);
                if (z3 && b) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class h extends Lambda implements Function0<Boolean> {
            public static final h INSTANCE = new h();

            public h() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                ContentResolver contentResolver = context.getContentResolver();
                Lazy lazy = ps7.f8669a;
                return Boolean.valueOf(AppFeatureProviderUtils.a(contentResolver, (String) ps7.s.getValue(), false));
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class i extends Lambda implements Function0<Boolean> {
            public static final i INSTANCE = new i();

            public i() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(y11.f.c().length() == 0);
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class j extends Lambda implements Function0<Boolean> {
            public static final j INSTANCE = new j();

            public j() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                Lazy lazy = ps7.f8669a;
                return Boolean.valueOf(ps7.e(context, (String) ps7.o.getValue(), (String) ps7.p.getValue()));
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class k extends Lambda implements Function0<Boolean> {
            public static final k INSTANCE = new k();

            public k() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(ps7.h());
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class l extends Lambda implements Function0<Boolean> {
            public static final l INSTANCE = new l();

            public l() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                String str = (String) ps7.u.getValue();
                return Boolean.valueOf(AppFeatureProviderUtils.e(context.getContentResolver(), (String) ps7.t.getValue()));
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class m extends Lambda implements Function0<Boolean> {
            public static final m INSTANCE = new m();

            public m() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                String str = (String) ps7.z.getValue();
                return Boolean.valueOf(!AppFeatureProviderUtils.e(context.getContentResolver(), (String) ps7.y.getValue()));
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class n extends Lambda implements Function0<Boolean> {
            public static final n INSTANCE = new n();

            public n() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                boolean z = true;
                Context context = null;
                if (pg2.a() > 21) {
                    Context context2 = zt4.f13129a;
                    if (context2 != null) {
                        context = context2;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    if (context.getPackageManager().hasSystemFeature((String) ps7.j.getValue())) {
                        z = false;
                    }
                } else {
                    Context context3 = zt4.f13129a;
                    if (context3 != null) {
                        context = context3;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    z = context.getPackageManager().hasSystemFeature((String) ps7.i.getValue());
                }
                return Boolean.valueOf(z);
            }
        }

        /* compiled from: FeatureUtils.kt */
        @SourceDebugExtension({"SMAP\nFeatureUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeatureUtils.kt\ncom/oplus/gallery/foundation/util/systemcore/FeatureUtils$FunctionLevelFeatures$isSupportOplusShare$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,762:1\n1#2:763\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class o extends Lambda implements Function0<Boolean> {
            public static final o INSTANCE = new o();

            public o() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                Object obj;
                String[] strArr = c.f8671a;
                try {
                    Result.Companion companion = Result.Companion;
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    context.getPackageManager().getApplicationInfo(y11.f.d(), 0);
                    obj = Result.m99constructorimpl(Boolean.TRUE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                if (r0 != null) {
                    kg8.e("FunctionLevelFeatures", "isOSharePackageExist:", r0);
                }
                if (Result.m102exceptionOrNullimpl(obj) != null) {
                    obj = Boolean.FALSE;
                }
                return (Boolean) obj;
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class p extends Lambda implements Function0<Boolean> {
            public static final p INSTANCE = new p();

            public p() {
                super(0);
            }

            /* JADX WARNING: Code restructure failed: missing block: B:11:0x0030, code lost:
                if ((com.oplus.aiunit.vision.bi8.f2380a ? ((java.lang.Boolean) com.oplus.aiunit.vision.ci8.F.getValue()).booleanValue() : false) != false) goto L_0x0032;
             */
            @Override // kotlin.jvm.functions.Function0
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Boolean invoke() {
                /*
                    r2 = this;
                    android.content.Context r2 = com.oplus.aiunit.vision.zt4.f13129a
                    if (r2 == 0) goto L_0x0005
                    goto L_0x000b
                L_0x0005:
                    java.lang.String r2 = "context"
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                    r2 = 0
                L_0x000b:
                    kotlin.Lazy r0 = com.oplus.aiunit.vision.ps7.v
                    java.lang.Object r0 = r0.getValue()
                    java.lang.String r0 = (java.lang.String) r0
                    android.content.ContentResolver r2 = r2.getContentResolver()
                    boolean r2 = com.oplus.coreapp.appfeature.AppFeatureProviderUtils.e(r2, r0)
                    r0 = 0
                    if (r2 != 0) goto L_0x0032
                    boolean r2 = com.oplus.aiunit.vision.bi8.f2380a
                    if (r2 == 0) goto L_0x002f
                    kotlin.Lazy r2 = com.oplus.aiunit.vision.ci8.F
                    java.lang.Object r2 = r2.getValue()
                    java.lang.Boolean r2 = (java.lang.Boolean) r2
                    boolean r2 = r2.booleanValue()
                    goto L_0x0030
                L_0x002f:
                    r2 = r0
                L_0x0030:
                    if (r2 == 0) goto L_0x0047
                L_0x0032:
                    kotlin.Lazy r2 = com.oplus.aiunit.vision.y11.f.x
                    java.lang.Object r2 = r2.getValue()
                    java.lang.String r2 = (java.lang.String) r2
                    int r2 = r2.length()
                    r1 = 1
                    if (r2 <= 0) goto L_0x0043
                    r2 = r1
                    goto L_0x0044
                L_0x0043:
                    r2 = r0
                L_0x0044:
                    if (r2 == 0) goto L_0x0047
                    r0 = r1
                L_0x0047:
                    java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ps7.c.p.invoke():java.lang.Boolean");
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class q extends Lambda implements Function0<Boolean> {
            public static final q INSTANCE = new q();

            public q() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                Lazy lazy = ps7.f8669a;
                return Boolean.valueOf(ps7.e(context, (String) ps7.m.getValue(), (String) ps7.l.getValue()));
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class r extends Lambda implements Function0<Boolean> {
            public static final r INSTANCE = new r();

            public r() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                return Boolean.valueOf(ps7.e(context, "oplus.hardware.type.tablet", "oplus.hardware.type.tablet"));
            }
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class c0 extends Lambda implements Function0<String> {
        public static final c0 INSTANCE = new c0();

        public c0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.sys_feature_resolution_switch, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class c1 extends Lambda implements Function0<Boolean> {
        public static final c1 INSTANCE = new c1();

        public c1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Lazy lazy = s0.f8673a;
            return Boolean.valueOf(((Boolean) s0.f8673a.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class c2 extends Lambda implements Function0<String> {
        public static final c2 INSTANCE = new c2();

        public c2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Object value = a.f8670a.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (String) value;
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.sys_feature_optimize_q, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class d0 extends Lambda implements Function0<String[]> {
        public static final d0 INSTANCE = new d0();

        public d0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.i(R$array.property_rom_version, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class d1 extends Lambda implements Function0<Boolean> {
        public static final d1 INSTANCE = new d1();

        public d1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = c.f8671a;
            return Boolean.valueOf(((Boolean) c.n.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class d2 extends Lambda implements Function0<String> {
        public static final d2 INSTANCE = new d2();

        public d2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Lazy lazy = s0.f8673a;
            Object value = s0.d.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (String) value;
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.attr_children_mode_on, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class e0 extends Lambda implements Function0<String> {
        public static final e0 INSTANCE = new e0();

        public e0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.property_board_platform, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class e1 extends Lambda implements Function0<Boolean> {
        public static final e1 INSTANCE = new e1();

        public e1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = c.f8671a;
            return Boolean.valueOf(((Boolean) c.m.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class e2 extends Lambda implements Function0<String> {
        public static final e2 INSTANCE = new e2();

        public e2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Lazy lazy = s0.f8673a;
            Object value = s0.e.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (String) value;
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.sys_feature_cmcc_version_name_q, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class f0 extends Lambda implements Function0<String> {
        public static final f0 INSTANCE = new f0();

        public f0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.property_ro_crypto_type, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class f1 extends Lambda implements Function0<Boolean> {
        public static final f1 INSTANCE = new f1();

        public f1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = c.f8671a;
            return Boolean.valueOf(((Boolean) c.m.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class f2 extends Lambda implements Function0<String> {
        public static final f2 INSTANCE = new f2();

        public f2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Lazy lazy = s0.f8673a;
            Object value = s0.j.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (String) value;
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.sys_feature_cmcc_version_name_r, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class g0 extends Lambda implements Function0<String[]> {
        public static final g0 INSTANCE = new g0();

        public g0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.i(R$array.property_market_name, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class g1 extends Lambda implements Function0<Boolean> {
        public static final g1 INSTANCE = new g1();

        public g1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Lazy lazy = a.f8670a;
            return Boolean.valueOf(((Boolean) a.d.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class g2 extends Lambda implements Function0<String> {
        public static final g2 INSTANCE = new g2();

        public g2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Lazy lazy = s0.f8673a;
            Object value = s0.i.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (String) value;
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.property_debug_disable_10_bit, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class h0 extends Lambda implements Function0<String> {
        public static final h0 INSTANCE = new h0();

        public h0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.app_feature_aifilter_inner_style, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class h1 extends Lambda implements Function0<Boolean> {
        public static final h1 INSTANCE = new h1();

        public h1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Lazy lazy = r0.f8672a;
            return Boolean.valueOf(((Boolean) r0.f8672a.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class h2 extends Lambda implements Function0<String> {
        public static final h2 INSTANCE = new h2();

        public h2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Lazy lazy = t0.f8674a;
            return (String) t0.f8674a.getValue();
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.app_feature_phonemanager_disable_clean, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class i0 extends Lambda implements Function0<String> {
        public static final i0 INSTANCE = new i0();

        public i0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.sys_feature_support_bright_animation_q, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class i1 extends Lambda implements Function0<Boolean> {
        public static final i1 INSTANCE = new i1();

        public i1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Lazy lazy = s0.f8673a;
            return Boolean.valueOf(((Boolean) s0.b.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class i2 extends Lambda implements Function0<String> {
        public static final i2 INSTANCE = new i2();

        public i2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Lazy lazy = t0.f8674a;
            Object value = t0.b.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (String) value;
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.app_feature_disable_phone_clone, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class j0 extends Lambda implements Function0<String> {
        public static final j0 INSTANCE = new j0();

        public j0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.feature_support_hight_brightness, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class j1 extends Lambda implements Function0<Boolean> {
        public static final j1 INSTANCE = new j1();

        public j1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Lazy lazy = t0.f8674a;
            return Boolean.valueOf(((Boolean) t0.e.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class j2 extends Lambda implements Function0<String> {
        public static final j2 INSTANCE = new j2();

        public j2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Lazy lazy = s0.f8673a;
            Object value = s0.f.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (String) value;
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.sys_feature_memories_international_q, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class k0 extends Lambda implements Function0<String> {
        public static final k0 INSTANCE = new k0();

        public k0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.sys_feature_drm_support_q, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class k1 extends Lambda implements Function0<Boolean> {
        public static final k1 INSTANCE = new k1();

        public k1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Lazy lazy = t0.f8674a;
            return Boolean.valueOf(((Boolean) t0.c.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class k2 extends Lambda implements Function0<String> {
        public static final k2 INSTANCE = new k2();

        public k2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Lazy lazy = t0.f8674a;
            Object value = t0.h.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (String) value;
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.sys_feature_memories_international_r, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class l0 extends Lambda implements Function0<String> {
        public static final l0 INSTANCE = new l0();

        public l0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.sys_feature_drm_support_r, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class l1 extends Lambda implements Function0<Boolean> {
        public static final l1 INSTANCE = new l1();

        public l1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Lazy lazy = t0.f8674a;
            return Boolean.valueOf(((Boolean) t0.d.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class l2 extends Lambda implements Function0<String> {
        public static final l2 INSTANCE = new l2();

        public l2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Lazy lazy = t0.f8674a;
            Object value = t0.g.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (String) value;
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.sys_feature_slideshow_q, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class m0 extends Lambda implements Function0<String> {
        public static final m0 INSTANCE = new m0();

        public m0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.app_feature_pm_sticker, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class m1 extends Lambda implements Function0<Boolean> {
        public static final m1 INSTANCE = new m1();

        public m1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Lazy lazy = a.f8670a;
            return Boolean.valueOf(((Boolean) a.c.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.sys_feature_slideshow_r, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class n0 extends Lambda implements Function0<String> {
        public static final n0 INSTANCE = new n0();

        public n0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.sys_feature_camera_heic_q, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class n1 extends Lambda implements Function0<Boolean> {
        public static final n1 INSTANCE = new n1();

        public n1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = c.f8671a;
            return Boolean.valueOf(((Boolean) c.i.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.sys_feature_sticker_international_q, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class o0 extends Lambda implements Function0<String> {
        public static final o0 INSTANCE = new o0();

        public o0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.sys_feature_camera_heic_r, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class o1 extends Lambda implements Function0<Boolean> {
        public static final o1 INSTANCE = new o1();

        public o1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = c.f8671a;
            return Boolean.valueOf(((Boolean) c.r.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function0<String> {
        public static final p INSTANCE = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.sys_feature_sticker_international_r, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class p0 extends Lambda implements Function0<String> {
        public static final p0 INSTANCE = new p0();

        public p0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.property_support_10_bit, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class p1 extends Lambda implements Function0<Boolean> {
        public static final p1 INSTANCE = new p1();

        public p1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = c.f8671a;
            return Boolean.valueOf(((Boolean) c.h.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<String> {
        public static final q INSTANCE = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.sys_feature_mtk_pq_disable_q, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class q0 extends Lambda implements Function0<String[]> {
        public static final q0 INSTANCE = new q0();

        public q0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.i(R$array.property_region, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class q1 extends Lambda implements Function0<Boolean> {
        public static final q1 INSTANCE = new q1();

        public q1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = c.f8671a;
            return Boolean.valueOf(((Boolean) c.o.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<String> {
        public static final r INSTANCE = new r();

        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.sys_feature_multiapp_disabled, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class r0 {

        /* renamed from: a  reason: collision with root package name */
        public static final Lazy f8672a = LazyKt.lazy(d.INSTANCE);
        public static final Lazy b = LazyKt.lazy(b.INSTANCE);
        public static final Lazy c = LazyKt.lazy(a.INSTANCE);
        public static final Lazy d = LazyKt.lazy(c.INSTANCE);
        public static final Lazy e = LazyKt.lazy(e.INSTANCE);

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                ContentResolver contentResolver = context.getContentResolver();
                Lazy lazy = ps7.f8669a;
                boolean z = false;
                if (Settings.Global.getInt(contentResolver, (String) ps7.K.getValue(), 0) == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<Boolean> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(as4.b());
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<Boolean> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                Lazy lazy = ps7.f8669a;
                return Boolean.valueOf(Intrinsics.areEqual(BusinessConstants.AI_RECALL_RESOURCE_FILE, fo7.e((String) ps7.J.getValue())));
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class d extends Lambda implements Function0<Boolean> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(lce.g());
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class e extends Lambda implements Function0<Boolean> {
            public static final e INSTANCE = new e();

            public e() {
                super(0);
            }

            /* JADX WARNING: Code restructure failed: missing block: B:11:0x0023, code lost:
                if (r0 == false) goto L_0x0026;
             */
            @Override // kotlin.jvm.functions.Function0
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Boolean invoke() {
                /*
                    r3 = this;
                    kotlin.Lazy r3 = com.oplus.aiunit.vision.ps7.r0.d
                    java.lang.Object r3 = r3.getValue()
                    java.lang.Boolean r3 = (java.lang.Boolean) r3
                    boolean r3 = r3.booleanValue()
                    if (r3 != 0) goto L_0x0026
                    r3 = 1
                    android.os.UserManager r0 = com.oplus.aiunit.vision.lce.f()     // Catch: Exception -> 0x001a
                    if (r0 == 0) goto L_0x0022
                    boolean r0 = r0.isUserUnlocked()     // Catch: Exception -> 0x001a
                    goto L_0x0023
                L_0x001a:
                    r0 = move-exception
                    java.lang.String r1 = "UserManagerUtils"
                    java.lang.String r2 = "isUserUnLocked, can not find class UserManager!"
                    com.oplus.aiunit.vision.kg8.o(r1, r2, r0)
                L_0x0022:
                    r0 = r3
                L_0x0023:
                    if (r0 == 0) goto L_0x0026
                    goto L_0x0027
                L_0x0026:
                    r3 = 0
                L_0x0027:
                    java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ps7.r0.e.invoke():java.lang.Boolean");
            }
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class r1 extends Lambda implements Function0<Boolean> {
        public static final r1 INSTANCE = new r1();

        public r1() {
            super(0);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:8:0x0023, code lost:
            if ((com.oplus.aiunit.vision.bi8.f2380a ? ((java.lang.Boolean) com.oplus.aiunit.vision.ci8.s2.getValue()).booleanValue() : false) != false) goto L_0x0025;
         */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke() {
            /*
                r1 = this;
                java.lang.String[] r1 = com.oplus.aiunit.vision.ps7.c.f8671a
                kotlin.Lazy r1 = com.oplus.aiunit.vision.ps7.c.b
                java.lang.Object r1 = r1.getValue()
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                if (r1 != 0) goto L_0x0025
                boolean r1 = com.oplus.aiunit.vision.bi8.f2380a
                r0 = 0
                if (r1 == 0) goto L_0x0022
                kotlin.Lazy r1 = com.oplus.aiunit.vision.ci8.s2
                java.lang.Object r1 = r1.getValue()
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                goto L_0x0023
            L_0x0022:
                r1 = r0
            L_0x0023:
                if (r1 == 0) goto L_0x0026
            L_0x0025:
                r0 = 1
            L_0x0026:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ps7.r1.invoke():java.lang.Boolean");
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class s extends Lambda implements Function0<String[]> {
        public static final s INSTANCE = new s();

        public s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.i(R$array.property_multibrightness, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class s0 {

        /* renamed from: a  reason: collision with root package name */
        public static final Lazy f8673a = LazyKt.lazy(d.INSTANCE);
        public static final Lazy b = LazyKt.lazy(e.INSTANCE);
        public static final Lazy c = LazyKt.lazy(c.INSTANCE);
        public static final Lazy d = LazyKt.lazy(f.INSTANCE);
        public static final Lazy e = LazyKt.lazy(g.INSTANCE);
        public static final Lazy f = LazyKt.lazy(j.INSTANCE);
        public static final Lazy g = LazyKt.lazy(a.INSTANCE);
        public static final Lazy h = LazyKt.lazy(b.INSTANCE);
        public static final Lazy i = LazyKt.lazy(i.INSTANCE);
        public static final Lazy j = LazyKt.lazy(h.INSTANCE);

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return fo7.f("ro.build.version.release", "");
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return fo7.f((String) ps7.h.getValue(), "");
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<Boolean> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(StringsKt.k("msm8953", fo7.e((String) ps7.h.getValue())));
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class d extends Lambda implements Function0<Boolean> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                String str = Build.HARDWARE;
                return Boolean.valueOf(str != null ? new Regex("mt[0-9]*").matches(str) : false);
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class e extends Lambda implements Function0<Boolean> {
            public static final e INSTANCE = new e();

            public e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(Pattern.matches("qcom", Build.HARDWARE));
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class f extends Lambda implements Function0<String> {
            public static final f INSTANCE = new f();

            public f() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                Lazy lazy = ps7.f8669a;
                return fo7.g((String[]) ps7.g.getValue(), "");
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class g extends Lambda implements Function0<String> {
            public static final g INSTANCE = new g();

            public g() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return fo7.f("ro.build.version.ota", "");
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class h extends Lambda implements Function0<String> {
            public static final h INSTANCE = new h();

            public h() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return Build.MODEL;
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class i extends Lambda implements Function0<String> {
            public static final i INSTANCE = new i();

            public i() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return fo7.f("ro.product.name", "");
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class j extends Lambda implements Function0<String> {
            public static final j INSTANCE = new j();

            public j() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return fo7.f(HeaderInfoHelper.RO_BUILD_ID, "");
            }
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class s1 extends Lambda implements Function0<Boolean> {
        public static final s1 INSTANCE = new s1();

        public s1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = c.f8671a;
            return Boolean.valueOf(((Boolean) c.d.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class t extends Lambda implements Function0<String[]> {
        public static final t INSTANCE = new t();

        public t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.i(R$array.property_operator, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class t0 {

        /* renamed from: a  reason: collision with root package name */
        public static final Lazy f8674a = LazyKt.lazy(e.INSTANCE);
        public static final Lazy b = LazyKt.lazy(f.INSTANCE);
        public static final Lazy c = LazyKt.lazy(c.INSTANCE);
        public static final Lazy d = LazyKt.lazy(d.INSTANCE);
        public static final Lazy e = LazyKt.lazy(b.INSTANCE);
        public static final Lazy f = LazyKt.lazy(a.INSTANCE);
        public static final Lazy g = LazyKt.lazy(h.INSTANCE);
        public static final Lazy h = LazyKt.lazy(g.INSTANCE);

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                Lazy lazy = ps7.f8669a;
                return fo7.f((String) ps7.M.getValue(), "");
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<Boolean> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                return Boolean.valueOf(qxi.e(R$bool.property_domestic, context));
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<Boolean> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(Intrinsics.areEqual("IN", fo7.g((String[]) ps7.c.getValue(), null)));
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class d extends Lambda implements Function0<Boolean> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(Intrinsics.areEqual("VN", fo7.g((String[]) ps7.c.getValue(), null)));
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class e extends Lambda implements Function0<String> {
            public static final e INSTANCE = new e();

            public e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                Lazy lazy = ps7.f8669a;
                return fo7.g((String[]) ps7.b.getValue(), "CN");
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class f extends Lambda implements Function0<String> {
            public static final f INSTANCE = new f();

            public f() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return fo7.g((String[]) ps7.c.getValue(), "");
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class g extends Lambda implements Function0<String> {
            public static final g INSTANCE = new g();

            public g() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                return AppFeatureProviderUtils.c(context.getContentResolver(), "com.oplus.gallery3d.sticker_url");
            }
        }

        /* compiled from: FeatureUtils.kt */
        /* loaded from: classes9.dex */
        public static final class h extends Lambda implements Function0<String> {
            public static final h INSTANCE = new h();

            public h() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                return AppFeatureProviderUtils.c(context.getContentResolver(), "com.oplus.gallery3d.videoeditor_url");
            }
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class t1 extends Lambda implements Function0<Boolean> {
        public static final t1 INSTANCE = new t1();

        public t1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = c.f8671a;
            return Boolean.valueOf(((Boolean) c.m.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class u extends Lambda implements Function0<String> {
        public static final u INSTANCE = new u();

        public u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.property_oplus_camera_support_10_bit, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class u0 extends Lambda implements Function0<String> {
        public static final u0 INSTANCE = new u0();

        public u0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Lazy lazy = t0.f8674a;
            Object value = t0.f.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (String) value;
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class u1 extends Lambda implements Function0<Boolean> {
        public static final u1 INSTANCE = new u1();

        public u1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = c.f8671a;
            return Boolean.valueOf(((Boolean) c.f.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class v extends Lambda implements Function0<String> {
        public static final v INSTANCE = new v();

        public v() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.sys_feature_docvault_support_q, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class v0 extends Lambda implements Function0<String> {
        public static final v0 INSTANCE = new v0();

        public v0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Lazy lazy = s0.f8673a;
            Object value = s0.g.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (String) value;
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class v1 extends Lambda implements Function0<Boolean> {
        public static final v1 INSTANCE = new v1();

        public v1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = c.f8671a;
            return Boolean.valueOf(((Boolean) c.c.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class w extends Lambda implements Function0<String> {
        public static final w INSTANCE = new w();

        public w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.sys_feature_docvault_support_r, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class w0 extends Lambda implements Function0<String> {
        public static final w0 INSTANCE = new w0();

        public w0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Lazy lazy = s0.f8673a;
            Object value = s0.h.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (String) value;
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class w1 extends Lambda implements Function0<Boolean> {
        public static final w1 INSTANCE = new w1();

        public w1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = c.f8671a;
            return Boolean.valueOf(((Boolean) c.g.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class x extends Lambda implements Function0<String> {
        public static final x INSTANCE = new x();

        public x() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.sys_feature_forbid_setting_wallpaper, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class x0 extends Lambda implements Function0<Boolean> {
        public static final x0 INSTANCE = new x0();

        public x0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Lazy lazy = a.f8670a;
            return Boolean.valueOf(((Boolean) a.b.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class x1 extends Lambda implements Function0<Boolean> {
        public static final x1 INSTANCE = new x1();

        public x1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = c.f8671a;
            return Boolean.valueOf(((Boolean) c.s.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class y extends Lambda implements Function0<String> {
        public static final y INSTANCE = new y();

        public y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.sys_feature_multiapp_support, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class y0 extends Lambda implements Function0<Boolean> {
        public static final y0 INSTANCE = new y0();

        public y0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Lazy lazy = r0.f8672a;
            return Boolean.valueOf(((Boolean) r0.c.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class y1 extends Lambda implements Function0<Boolean> {
        public static final y1 INSTANCE = new y1();

        public y1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = c.f8671a;
            return Boolean.valueOf(((Boolean) c.e.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class z extends Lambda implements Function0<String> {
        public static final z INSTANCE = new z();

        public z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return qxi.j(R$string.sys_oplus_feature_resolution_switch, context);
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class z0 extends Lambda implements Function0<Boolean> {
        public static final z0 INSTANCE = new z0();

        public z0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Lazy lazy = r0.f8672a;
            return Boolean.valueOf(((Boolean) r0.b.getValue()).booleanValue());
        }
    }

    /* compiled from: FeatureUtils.kt */
    /* loaded from: classes9.dex */
    public static final class z1 extends Lambda implements Function0<Boolean> {
        public static final z1 INSTANCE = new z1();

        public z1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = c.f8671a;
            return Boolean.valueOf(((Boolean) c.p.getValue()).booleanValue());
        }
    }

    public static final String a() {
        return (String) f0.getValue();
    }

    public static final String b() {
        return (String) c0.getValue();
    }

    public static final String c() {
        return (String) i0.getValue();
    }

    public static final String d() {
        return (String) P.getValue();
    }

    @JvmStatic
    public static final boolean e(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "featureR");
        Intrinsics.checkNotNullParameter(str2, "featureQ");
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return false;
        }
        if (fhe.a(context, str) || packageManager.hasSystemFeature(str2)) {
            return true;
        }
        return false;
    }

    public static final boolean f() {
        return ((Boolean) r0.getValue()).booleanValue();
    }

    public static final boolean g() {
        return ((Boolean) a0.getValue()).booleanValue();
    }

    public static final boolean h() {
        return ((Boolean) T.getValue()).booleanValue();
    }

    public static final boolean i() {
        return ((Boolean) v0.getValue()).booleanValue();
    }

    public static final boolean j() {
        return ((Boolean) y0.getValue()).booleanValue();
    }

    public static final boolean k() {
        return ((Boolean) x0.getValue()).booleanValue();
    }

    public static final boolean l() {
        return ((Boolean) q0.getValue()).booleanValue();
    }

    public static final boolean m() {
        return ((Boolean) n0.getValue()).booleanValue();
    }

    public static final boolean n() {
        return ((Boolean) t0.getValue()).booleanValue();
    }

    public static final boolean o() {
        return ((Boolean) F0.getValue()).booleanValue();
    }

    public static final boolean p() {
        return ((Boolean) z0.getValue()).booleanValue();
    }
}
