package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.os.Process;
import android.os.UserHandle;
import android.provider.MediaStore;
import android.provider.Settings;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.heytap.addon.multiuser.OplusMultiUserManager;
import com.oplus.aiunit.vision.ev0;
import com.oplus.aiunit.vision.hic;
import com.oplus.aiunit.vision.qx2;
import com.oplus.aiunit.vision.util.OcrCompatUtil;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.ys9;
import com.oplus.coreapp.appfeature.AppFeatureProviderUtils;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.framework.flags.Flags;
import com.oplus.gallery.foundation.codec.CodecMediaType;
import com.oplus.gallery.foundation.util.R$array;
import com.oplus.gallery.foundation.util.R$string;
import com.oplus.gallery.foundation.util.cpu.PerformanceLevelUtils;
import com.oplus.gallery.framework.abilities.config.R$bool;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.ocs.camera.ipuapi.IPUClient;
import com.oplus.synergy.sdk.SynergyClientBuilder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;

/* compiled from: OtherSystemStorage.kt */
@SourceDebugExtension({"SMAP\nOtherSystemStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OtherSystemStorage.kt\ncom/oplus/gallery/framework/abilities/config/storage/OtherSystemStorage\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,4497:1\n1855#2:4498\n1856#2:4501\n37#3,2:4499\n1#4:4502\n*S KotlinDebug\n*F\n+ 1 OtherSystemStorage.kt\ncom/oplus/gallery/framework/abilities/config/storage/OtherSystemStorage\n*L\n3053#1:4498\n3053#1:4501\n3054#1:4499,2\n*E\n"})
/* loaded from: classes9.dex */
public final class jle implements dna {
    public static volatile jle P3;
    public Boolean Q;

    /* renamed from: a */
    public final Context f5946a;
    public final m7a b;
    public static final a O3 = new a();
    public static final String[] Q3 = {"mt6885", "mt6779", "mt6853", "mt6873"};
    public final Lazy c = LazyKt.lazy(new v7(this));
    public final Lazy d = LazyKt.lazy(new q7(this));
    public final Lazy e = LazyKt.lazy(new t7(this));
    public final Lazy f = LazyKt.lazy(new r8(this));
    public final Lazy g = LazyKt.lazy(new s8(this));
    public final Lazy h = LazyKt.lazy(new o8(this));
    public final Lazy i = LazyKt.lazy(new z7(this));
    public final Lazy j = LazyKt.lazy(new s7(this));
    public final Lazy k = LazyKt.lazy(new r7(this));
    public final Lazy l = LazyKt.lazy(new e8(this));
    public final Lazy m = LazyKt.lazy(new u7(this));
    public final Lazy n = LazyKt.lazy(new y7(this));
    public final Lazy o = LazyKt.lazy(new x8(this));
    public final Lazy p = LazyKt.lazy(new k8(this));
    public final Lazy q = LazyKt.lazy(new p7(this));
    public final Lazy r = LazyKt.lazy(new n8(this));
    public final Lazy s = LazyKt.lazy(new m8(this));
    public final Lazy t = LazyKt.lazy(new l8(this));
    public final Lazy u = LazyKt.lazy(new d8(this));
    public final Lazy v = LazyKt.lazy(new a8(this));
    public final Lazy w = LazyKt.lazy(new b8(this));
    public final Lazy x = LazyKt.lazy(new i8(this));
    public final Lazy y = LazyKt.lazy(new v8(this));
    public final Lazy z = LazyKt.lazy(new t8(this));
    public final Lazy A = LazyKt.lazy(new f2(this));
    public final Lazy B = LazyKt.lazy(new j8(this));
    public final Lazy C = LazyKt.lazy(new h8(this));
    public final Lazy D = LazyKt.lazy(new g8(this));
    public final Lazy E = LazyKt.lazy(new p8(this));
    public final Lazy F = LazyKt.lazy(new u8(this));
    public final Lazy G = LazyKt.lazy(new c8(this));
    public final Lazy H = LazyKt.lazy(new q8(this));
    public final Lazy I = LazyKt.lazy(new w8(this));
    public final Lazy J = LazyKt.lazy(new f8(this));
    public final Lazy K = LazyKt.lazy(new x7(this));
    public final Lazy L = LazyKt.lazy(new w7(this));
    public final Lazy M = LazyKt.lazy(new z2(this));
    public final Lazy N = LazyKt.lazy(new s4(this));
    public final Lazy O = LazyKt.lazy(f1.INSTANCE);
    public final Lazy P = LazyKt.lazy(new k7(this));
    public final Lazy R = LazyKt.lazy(new r2(this));
    public final Lazy S = LazyKt.lazy(new m2(this));
    public final Lazy T = LazyKt.lazy(new r5(this));
    public final Lazy U = LazyKt.lazy(new j7(this));
    public final Lazy V = LazyKt.lazy(new f0(this));
    public final Lazy W = LazyKt.lazy(new o(this));
    public final Lazy X = LazyKt.lazy(new n2(this));
    public final Lazy Y = LazyKt.lazy(new p2(this));
    public final Lazy Z = LazyKt.lazy(new q2(this));
    public final Lazy a0 = LazyKt.lazy(new j1(this));
    public final Lazy b0 = LazyKt.lazy(new o2(this));
    public final Lazy c0 = LazyKt.lazy(new y3(this));
    public final Lazy d0 = LazyKt.lazy(new r1(this));
    public final Lazy e0 = LazyKt.lazy(new y0(this));
    public final Lazy f0 = LazyKt.lazy(new m4(this));
    public final Lazy g0 = LazyKt.lazy(new k5(this));
    public final Lazy h0 = LazyKt.lazy(new j5(this));
    public final Lazy i0 = LazyKt.lazy(new l4(this));
    public final Lazy j0 = LazyKt.lazy(new c7(this));
    public final Lazy k0 = LazyKt.lazy(new u(this));
    public final Lazy l0 = LazyKt.lazy(new m0(this));
    public final Lazy m0 = LazyKt.lazy(new s1(this));
    public final Lazy n0 = LazyKt.lazy(new e1(this));
    public final Lazy o0 = LazyKt.lazy(new u1(this));
    public final Lazy p0 = LazyKt.lazy(new k(this));
    public final Lazy q0 = LazyKt.lazy(a9.INSTANCE);
    public final Lazy r0 = LazyKt.lazy(c9.INSTANCE);
    public final Lazy s0 = LazyKt.lazy(y8.INSTANCE);
    public final Lazy t0 = LazyKt.lazy(new f6(this));
    public final Lazy u0 = LazyKt.lazy(d6.INSTANCE);
    public final Lazy v0 = LazyKt.lazy(new f7(this));
    public final Lazy w0 = LazyKt.lazy(new g4(this));
    public final Lazy x0 = LazyKt.lazy(new s6(this));
    public final Lazy y0 = LazyKt.lazy(d.INSTANCE);
    public final Lazy z0 = LazyKt.lazy(c.INSTANCE);
    public final Lazy A0 = LazyKt.lazy(new a1(this));
    public final Lazy B0 = LazyKt.lazy(new p1(this));
    public final Lazy C0 = LazyKt.lazy(new n7(this));
    public final Lazy D0 = LazyKt.lazy(new n0(this));
    public final Lazy E0 = LazyKt.lazy(new l1(this));
    public final Lazy F0 = LazyKt.lazy(m7.INSTANCE);
    public final Lazy G0 = LazyKt.lazy(new l7(this));
    public final Lazy H0 = LazyKt.lazy(new z0(this));
    public final Lazy I0 = LazyKt.lazy(new d2(this));
    public final Lazy J0 = LazyKt.lazy(b1.INSTANCE);
    public final Lazy K0 = LazyKt.lazy(p.INSTANCE);
    public final Lazy L0 = LazyKt.lazy(new c0(this));
    public final Lazy M0 = LazyKt.lazy(new p0(this));
    public final Lazy N0 = LazyKt.lazy(new b0(this));
    public final Lazy O0 = LazyKt.lazy(new r0(this));
    public final Lazy P0 = LazyKt.lazy(new q0(this));
    public final Lazy Q0 = LazyKt.lazy(new e0(this));
    public final Lazy R0 = LazyKt.lazy(new q1(this));
    public final Lazy S0 = LazyKt.lazy(i6.INSTANCE);
    public final Lazy T0 = LazyKt.lazy(h6.INSTANCE);
    public final Lazy U0 = LazyKt.lazy(new r(this));
    public final Lazy V0 = LazyKt.lazy(new t(this));
    public final Lazy W0 = LazyKt.lazy(new o0(this));
    public final Lazy X0 = LazyKt.lazy(new x4(this));
    public final Lazy Y0 = LazyKt.lazy(new c1(this));
    public final Lazy Z0 = LazyKt.lazy(new q(this));
    public final Lazy a1 = LazyKt.lazy(n1.INSTANCE);
    public final Lazy b1 = LazyKt.lazy(new i3(this));
    public final Lazy c1 = LazyKt.lazy(new v1(this));
    public final Lazy d1 = LazyKt.lazy(u0.INSTANCE);
    public final Lazy e1 = LazyKt.lazy(new t0(this));
    public final Lazy f1 = LazyKt.lazy(new s0(this));
    public final Lazy g1 = LazyKt.lazy(new l2(this));
    public final Lazy h1 = LazyKt.lazy(new w(this));
    public final Lazy i1 = LazyKt.lazy(new a2(this));
    public final Lazy j1 = LazyKt.lazy(s5.INSTANCE);
    public final Lazy k1 = LazyKt.lazy(new x3(this));
    public final Lazy l1 = LazyKt.lazy(new c2(this));
    public final Lazy m1 = LazyKt.lazy(new s(this));
    public final Lazy n1 = LazyKt.lazy(new v0(this));
    public final Lazy o1 = LazyKt.lazy(new n(this));
    public final Lazy p1 = LazyKt.lazy(new i7(this));
    public final Lazy q1 = LazyKt.lazy(new k0(this));
    public final Lazy r1 = LazyKt.lazy(new u2(this));
    public final Lazy s1 = LazyKt.lazy(new v2(this));
    public final Lazy t1 = LazyKt.lazy(new m1(this));
    public final Lazy u1 = LazyKt.lazy(new t2(this));
    public final Lazy v1 = LazyKt.lazy(new g5(this));
    public final Lazy w1 = LazyKt.lazy(new f5(this));
    public final Lazy x1 = LazyKt.lazy(new w3(this));
    public final Lazy y1 = LazyKt.lazy(new l(this));
    public final Lazy z1 = LazyKt.lazy(new d5(this));
    public final Lazy A1 = LazyKt.lazy(new l0(this));
    public final Lazy B1 = LazyKt.lazy(new l5(this));
    public final Lazy C1 = LazyKt.lazy(new h3(this));
    public final Lazy D1 = LazyKt.lazy(new c4(this));
    public final Lazy E1 = LazyKt.lazy(new o6(this));
    public final Lazy F1 = LazyKt.lazy(new g3(this));
    public final Lazy G1 = LazyKt.lazy(new i5(this));
    public final Lazy H1 = LazyKt.lazy(new l6(this));
    public final Lazy I1 = LazyKt.lazy(new d4(this));
    public final Lazy J1 = LazyKt.lazy(new i(this));
    public final Lazy K1 = LazyKt.lazy(new h(this));
    public final Lazy L1 = LazyKt.lazy(new e2(this));
    public final Lazy M1 = LazyKt.lazy(new k4(this));
    public final Lazy N1 = LazyKt.lazy(new e5(this));
    public final Lazy O1 = LazyKt.lazy(w0.INSTANCE);
    public final Lazy P1 = LazyKt.lazy(b4.INSTANCE);
    public final Lazy Q1 = LazyKt.lazy(b2.INSTANCE);
    public final Lazy R1 = LazyKt.lazy(u3.INSTANCE);
    public final Lazy S1 = LazyKt.lazy(e3.INSTANCE);
    public final Lazy T1 = LazyKt.lazy(t1.INSTANCE);
    public final Lazy U1 = LazyKt.lazy(x.INSTANCE);
    public final Lazy V1 = LazyKt.lazy(new v(this));
    public final Lazy W1 = LazyKt.lazy(new h4(this));
    public final Lazy X1 = LazyKt.lazy(new i4(this));
    public final Lazy Y1 = LazyKt.lazy(j4.INSTANCE);
    public final Lazy Z1 = LazyKt.lazy(c5.INSTANCE);
    public final Lazy a2 = LazyKt.lazy(y4.INSTANCE);
    public final Lazy b2 = LazyKt.lazy(z4.INSTANCE);
    public final Lazy c2 = LazyKt.lazy(new q6(this));
    public final Lazy d2 = LazyKt.lazy(new o7(this));
    public final Lazy e2 = LazyKt.lazy(i1.INSTANCE);
    public final Lazy f2 = LazyKt.lazy(new g2(this));
    public final Lazy g2 = LazyKt.lazy(g1.INSTANCE);
    public final Lazy h2 = LazyKt.lazy(z1.INSTANCE);
    public final Lazy i2 = LazyKt.lazy(new h7(this));
    public final Lazy j2 = LazyKt.lazy(new i0(this));
    public final Lazy k2 = LazyKt.lazy(new j0(this));
    public final Lazy l2 = LazyKt.lazy(new m(this));
    public final Lazy m2 = LazyKt.lazy(new b5(this));
    public final Lazy n2 = LazyKt.lazy(w4.INSTANCE);
    public final Lazy o2 = LazyKt.lazy(new v4(this));
    public final Lazy p2 = LazyKt.lazy(new t5(this));
    public final Lazy q2 = LazyKt.lazy(new v5(this));
    public final Lazy r2 = LazyKt.lazy(new z5(this));
    public final Lazy s2 = LazyKt.lazy(new c6(this));
    public final Lazy t2 = LazyKt.lazy(b6.INSTANCE);
    public final Lazy u2 = LazyKt.lazy(new x5(this));
    public final Lazy v2 = LazyKt.lazy(new m6(this));
    public final Lazy w2 = LazyKt.lazy(new y5(this));
    public final Lazy x2 = LazyKt.lazy(new j3(this));
    public final Lazy y2 = LazyKt.lazy(new f3(this));
    public final Lazy z2 = LazyKt.lazy(new k3(this));
    public final Lazy A2 = LazyKt.lazy(new d3(this));
    public final Lazy B2 = LazyKt.lazy(new k1(this));
    public final Lazy C2 = LazyKt.lazy(new k6(this));
    public final Lazy D2 = LazyKt.lazy(new i2(this));
    public final Lazy E2 = LazyKt.lazy(new j2(this));
    public final Lazy F2 = LazyKt.lazy(new b9(this));
    public final Lazy G2 = LazyKt.lazy(new h2(this));
    public final Lazy H2 = LazyKt.lazy(new o1(this));
    public final Lazy I2 = LazyKt.lazy(new f(this));
    public final Lazy J2 = LazyKt.lazy(new g(this));
    public final Lazy K2 = LazyKt.lazy(b.INSTANCE);
    public final Lazy L2 = LazyKt.lazy(d9.INSTANCE);
    public final Lazy M2 = LazyKt.lazy(g6.INSTANCE);
    public final Lazy N2 = LazyKt.lazy(e6.INSTANCE);
    public final Lazy O2 = LazyKt.lazy(new n6(this));
    public final Lazy P2 = LazyKt.lazy(new h1(this));
    public final Lazy Q2 = LazyKt.lazy(new a0(this));
    public final Lazy R2 = LazyKt.lazy(new w6(this));
    public final Lazy S2 = LazyKt.lazy(new h5(this));
    public final Lazy T2 = LazyKt.lazy(new n4(this));
    public final Lazy U2 = LazyKt.lazy(new z6(this));
    public final Lazy V2 = LazyKt.lazy(new r4(this));
    public final Lazy W2 = LazyKt.lazy(new q5(this));
    public final Lazy X2 = LazyKt.lazy(w5.INSTANCE);
    public final Lazy Y2 = LazyKt.lazy(new m5(this));
    public final Lazy Z2 = LazyKt.lazy(new a7(this));
    public final Lazy a3 = LazyKt.lazy(new y1(this));
    public final Lazy b3 = LazyKt.lazy(new x1(this));
    public final Lazy c3 = LazyKt.lazy(new w1(this));
    public final Lazy d3 = LazyKt.lazy(new q3(this));
    public final Lazy e3 = LazyKt.lazy(new u6(this));
    public final Lazy f3 = LazyKt.lazy(t6.INSTANCE);
    public final Lazy g3 = LazyKt.lazy(new j6(this));
    public final Lazy h3 = LazyKt.lazy(p6.INSTANCE);
    public final Lazy i3 = LazyKt.lazy(d0.INSTANCE);
    public final Lazy j3 = LazyKt.lazy(a3.INSTANCE);
    public final Lazy k3 = LazyKt.lazy(new b3(this));
    public final Lazy l3 = LazyKt.lazy(new e4(this));
    public final Lazy m3 = LazyKt.lazy(new f4(this));
    public final Lazy n3 = LazyKt.lazy(new n5(this));
    public final Lazy o3 = LazyKt.lazy(g0.INSTANCE);
    public final Lazy p3 = LazyKt.lazy(k2.INSTANCE);
    public final Lazy q3 = LazyKt.lazy(new e9(this));
    public final Lazy r3 = LazyKt.lazy(new h0(this));
    public final Lazy s3 = LazyKt.lazy(new y2(this));
    public final Lazy t3 = LazyKt.lazy(new f9(this));
    public final Lazy u3 = LazyKt.lazy(d1.INSTANCE);
    public final Lazy v3 = LazyKt.lazy(z8.INSTANCE);
    public final Lazy w3 = LazyKt.lazy(g7.INSTANCE);
    public final Lazy x3 = LazyKt.lazy(v6.INSTANCE);
    public final Lazy y3 = LazyKt.lazy(new y6(this));
    public final Lazy z3 = LazyKt.lazy(new r6(this));
    public final Lazy A3 = LazyKt.lazy(a5.INSTANCE);
    public final Lazy B3 = LazyKt.lazy(new x6(this));
    public final Lazy C3 = LazyKt.lazy(new a6(this));
    public final Lazy D3 = LazyKt.lazy(new e(this));
    public final Lazy E3 = LazyKt.lazy(new u5(this));
    public final Lazy F3 = LazyKt.lazy(new d7(this));
    public final Lazy G3 = LazyKt.lazy(new b7(this));
    public final Lazy H3 = LazyKt.lazy(new o5(this));
    public final Lazy I3 = LazyKt.lazy(new p5(this));
    public final Lazy J3 = LazyKt.lazy(new e7(this));
    public final Lazy K3 = LazyKt.lazy(new z(this));
    public final Lazy L3 = LazyKt.lazy(new z3(this));
    public final Lazy M3 = LazyKt.lazy(new a4(this));
    public final Lazy N3 = LazyKt.lazy(new x0(this));

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class a0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a0(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = vp4.f11365a;
            return Boolean.valueOf(CollectionsKt.contains((List) vp4.u.getValue(), this.this$0.b.R6("phone_model", "")));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class a1 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$it = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isLocalHdrSupported] it is supported localHdr：" + this.$it;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a1(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Boolean valueOf = Boolean.valueOf(this.this$0.p() > 0);
            kg8.i("OtherSystemStorage", new a(valueOf.booleanValue()), 2);
            return valueOf;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class a2 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a2(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            String str = (String) this.this$0.B.getValue();
            return Boolean.valueOf(jle.m(jle, jle.f5946a, (String) jle.B.getValue()));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class a3 extends Lambda implements Function0<Boolean> {
        public static final a3 INSTANCE = new a3();

        public a3() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(csd.b(34));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class a4 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportCollagePopout] has enabled popout for Livephoto from debug command";
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportCollagePopout] unsupport on rm device";
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z) {
                super(0);
                this.$it = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportCollagePopout] support:" + this.$it;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a4(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            if (bi8.f2380a ? ((Boolean) ci8.j.getValue()).booleanValue() : false) {
                kg8.x("OtherSystemStorage", 3, a.INSTANCE);
                z = true;
            } else if (Intrinsics.areEqual(this.this$0.b.l6("is_realme_brand", false), Boolean.TRUE)) {
                kg8.x("OtherSystemStorage", 3, b.INSTANCE);
                return Boolean.FALSE;
            } else {
                jle jle = this.this$0;
                Context context = jle.f5946a;
                z = ls7.a(new ls7(context, jle.b, null, null, new u21(context, "os.graphic.gallery.collage.asset_bounds_break", false), 44));
                kg8.x("OtherSystemStorage", 3, new c(z));
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class a5 extends Lambda implements Function0<Boolean> {
        public static final a5 INSTANCE = new a5();

        public a5() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class a6 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a6(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.X2());
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class a7 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            return Boolean.valueOf(jle.n(jle, jle.f5946a, "oplus.velocitytracker.strategy.support", "oplus.velocitytracker.strategy.support"));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class a8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.sys_feature_is_fold, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class a9 extends Lambda implements Function0<Long> {
        public static final a9 INSTANCE = new a9();

        public a9() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            Long valueOf = Long.valueOf(((Number) new v0e().b.getValue()).longValue());
            kg8.e("OtherSystemStorage", lp6.a("oliveClipPlayPositionMaxLimitInMs = ", valueOf.longValue(), " ms"), null);
            return valueOf;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i = -1;
            if ((bi8.f2380a ? ((Number) ci8.h2.getValue()).intValue() : -1) <= 0) {
                i = RangesKt.coerceAtLeast((int) ((float) Math.floor((double) (((float) (tt.c().totalMem - 6442450944L)) / ((float) 8589934592L)))), 0);
            } else if (bi8.f2380a) {
                i = ((Number) ci8.h2.getValue()).intValue();
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class b0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $this_apply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$this_apply = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "isDolbyBrightenAutoSupported dolby feature:" + this.$this_apply;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b0(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            if (csd.b(37)) {
                jle jle = this.this$0;
                boolean a2 = fhe.a(jle.f5946a, (String) jle.L.getValue());
                kg8.H("OtherSystemStorage", 3, new a(a2));
                if (a2) {
                    z = true;
                    return Boolean.valueOf(z);
                }
            }
            z = false;
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class b1 extends Lambda implements Function0<Boolean> {
        public static final b1 INSTANCE = new b1();

        public b1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            try {
                Result.Companion companion = Result.Companion;
                Class<?> cls = Class.forName("com.oplus.view.OplusEdrUtils");
                Intrinsics.checkNotNull(cls);
                Object invoke = cls.getMethod("getLocalHdrSubDisplaySupport", new Class[0]).invoke(cls.newInstance(), new Object[0]);
                Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.Boolean");
                z = ((Boolean) invoke).booleanValue();
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Throwable c = vp1.c(th);
                if (c != null) {
                    q8j.f("EdrUtilsWrapper", "supportLocalHdrOnSubDisplay failed with exception " + c.getMessage(), null);
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class b2 extends Lambda implements Function0<Boolean> {
        public static final b2 INSTANCE = new b2();

        public b2() {
            super(0);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:8:0x001b, code lost:
            if ((com.oplus.aiunit.vision.bi8.f2380a ? ((java.lang.Boolean) com.oplus.aiunit.vision.ci8.r0.getValue()).booleanValue() : false) != false) goto L_0x001d;
         */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke() {
            /*
                r1 = this;
                r1 = 30
                boolean r1 = com.oplus.aiunit.vision.csd.b(r1)
                if (r1 != 0) goto L_0x001d
                boolean r1 = com.oplus.aiunit.vision.bi8.f2380a
                r0 = 0
                if (r1 == 0) goto L_0x001a
                kotlin.Lazy r1 = com.oplus.aiunit.vision.ci8.r0
                java.lang.Object r1 = r1.getValue()
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                goto L_0x001b
            L_0x001a:
                r1 = r0
            L_0x001b:
                if (r1 == 0) goto L_0x001e
            L_0x001d:
                r0 = 1
            L_0x001e:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jle.b2.invoke():java.lang.Boolean");
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class b3 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b3(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = vp4.f11365a;
            return Boolean.valueOf(!ArraysKt.contains(vp4.f11365a, this.this$0.b.R6("phone_model", "")));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class b4 extends Lambda implements Function0<Boolean> {
        public static final b4 INSTANCE = new b4();

        public b4() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(csd.b(29));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class b5 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b5(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            Boolean l6 = this.this$0.b.l6("is_support_high_brightness", false);
            if (l6 != null) {
                z = l6.booleanValue();
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class b6 extends Lambda implements Function0<Boolean> {
        public static final b6 INSTANCE = new b6();

        public b6() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if ((bi8.f2380a ? ((Number) ci8.W0.getValue()).intValue() : 0) != -1) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class b7 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $it;
            final /* synthetic */ boolean $version1501Support;
            final /* synthetic */ boolean $version1502Support;
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, boolean z2, boolean z3, jle jle) {
                super(0);
                this.$it = z;
                this.$version1501Support = z2;
                this.$version1502Support = z3;
                this.this$0 = jle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportVideoAndOliveUhdrExportFeature] result=" + this.$it + ", version1501Support=" + this.$version1501Support + ",version1502Support=" + this.$version1502Support + ", isSupportOLive=" + this.this$0.v2();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(boolean z, boolean z2, jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            if ((z || z2) && jle.v2()) {
                return true;
            }
            return false;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = true;
            boolean z2 = csd.a() == 35;
            boolean contains = CollectionsKt.contains((List) vp4.D.getValue(), this.this$0.b.R6("phone_model", ""));
            if (!z2 || !contains) {
                z = false;
            }
            boolean b = csd.b(36);
            jle jle = this.this$0;
            Boolean valueOf = Boolean.valueOf(ls7.a(new ls7(jle.f5946a, jle.b, new ame(z, b, jle), null, null, 56)));
            kg8.c("OtherSystemStorage", 3, new a(valueOf.booleanValue(), z, b, this.this$0));
            return valueOf;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class b8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.sys_feature_is_fold_remap_display_disabled, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class b9 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b9(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String R6 = this.this$0.b.R6("olive_cover_proxdr_component_current_component_dir", "");
            if (R6 == null) {
                return "";
            }
            return R6;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Integer valueOf = Integer.valueOf(vx6.c());
            sum.a("getDolbyEdrVersion success, version：", valueOf.intValue(), "OtherSystemStorage", null);
            return valueOf;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class c0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c0(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.e0() || ((Number) this.this$0.z0.getValue()).intValue() > 0);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class c1 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c1(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            qx2.a aVar = qx2.g;
            jle jle = this.this$0;
            qx2 a2 = aVar.a(jle.f5946a, jle.b);
            a2.b();
            boolean z = false;
            Boolean l6 = a2.b.l6("is_lonely_planet_watermark_supported", false);
            if (l6 != null) {
                z = l6.booleanValue();
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class c2 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c2(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            qx2.a aVar = qx2.g;
            jle jle = this.this$0;
            qx2 a2 = aVar.a(jle.f5946a, jle.b);
            a2.b();
            boolean z = false;
            Boolean l6 = a2.b.l6("is_quick_photo_public_supported", false);
            if (l6 != null) {
                z = l6.booleanValue();
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class c3 extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c3(boolean z, jle jle) {
            super(0);
            this.$it = z;
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isSupportAiComposition] support:" + this.$it + "， osVersion:" + csd.a() + ",product_series:" + this.this$0.b.R6("product_series", null);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class c4 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$it = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportDeReflection] support:" + this.$it + "， cpuLevel:" + PerformanceLevelUtils.b() + ",gpuLevel:" + ((PerformanceLevelUtils.PerformanceLevel) PerformanceLevelUtils.c.getValue());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c4(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            return ((Boolean) jle.J1.getValue()).booleanValue();
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            boolean a2 = ls7.a(new ls7(jle.f5946a, jle.b, new uij(jle, 2), null, null, 56));
            kg8.z("OtherSystemStorage", null, new a(a2));
            return Boolean.valueOf(a2);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class c5 extends Lambda implements Function0<Boolean> {
        public static final c5 INSTANCE = new c5();

        public c5() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            List<String> list;
            MediaCodecInfo.CodecCapabilities capabilitiesForType;
            hic hic = hic.f5087a;
            CodecMediaType codecMediaType = CodecMediaType.HLG;
            hic.getClass();
            Intrinsics.checkNotNullParameter(codecMediaType, "mediaType");
            int i = hic.c.f5090a[codecMediaType.ordinal()];
            boolean z = true;
            if (i == 1) {
                if (((Boolean) ps7.Z.getValue()).booleanValue()) {
                    list = hic.a.f5088a;
                } else if (ps7.g()) {
                    list = hic.b.f5089a;
                } else {
                    kg8.o("MediaCodecDetector", "[getHLGVideoEncoderCanonicalNameList] is Empty.", null);
                    list = CollectionsKt.emptyList();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (String str : list) {
                    int hashCode = str.hashCode();
                    if (hashCode != -1962130047) {
                        if (hashCode != -782354407) {
                            if (hashCode == 1301817791 && str.equals("c2.qti.hevc.encoder")) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(new qic());
                                linkedHashMap.put(str, new ric(str, arrayList));
                            }
                        } else if (str.equals("OMX.qcom.video.encoder.hevc")) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(new qic());
                            linkedHashMap.put(str, new ric(str, arrayList));
                        }
                    } else if (str.equals("c2.mtk.hevc.encoder")) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(new qic());
                        arrayList2.add(new qic(1, 54));
                        linkedHashMap.put(str, new ric(str, arrayList2));
                    }
                }
                boolean z2 = false;
                if (!linkedHashMap.isEmpty()) {
                    if (linkedHashMap.isEmpty()) {
                        kg8.K("MediaCodecDetector", "[isSupportCodecWithProfileType], filterInfoList can't be null or empty", null);
                    } else {
                        MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
                        Intrinsics.checkNotNull(codecInfos);
                        loop1: for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                            ric ric = (ric) linkedHashMap.get(mediaCodecInfo.getCanonicalName());
                            if (!(ric == null || (capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(ric.b)) == null)) {
                                Intrinsics.checkNotNull(capabilitiesForType);
                                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = capabilitiesForType.profileLevels;
                                if (codecProfileLevelArr == null) {
                                    continue;
                                } else {
                                    Intrinsics.checkNotNull(codecProfileLevelArr);
                                    for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                                        for (qic qic : ric.c) {
                                            if (codecProfileLevel.profile == qic.f9004a) {
                                                Integer num = qic.b;
                                                if (num == null) {
                                                    break loop1;
                                                }
                                                int[] iArr = capabilitiesForType.colorFormats;
                                                Intrinsics.checkNotNullExpressionValue(iArr, "colorFormats");
                                                if (ArraysKt.contains(iArr, num.intValue())) {
                                                    break loop1;
                                                }
                                            }
                                        }
                                    }
                                    continue;
                                }
                            }
                        }
                    }
                    z = false;
                    z2 = z;
                }
                return Boolean.valueOf(z2);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class c6 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c6(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            if (!csd.b(34) || !((Boolean) jle.F0.getValue()).booleanValue()) {
                return false;
            }
            return true;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            int intValue = bi8.f2380a ? ((Number) ci8.V0.getValue()).intValue() : 0;
            if (intValue != -1) {
                z = true;
                if (intValue != 1) {
                    jle jle = this.this$0;
                    z = ls7.a(new ls7(jle.f5946a, jle.b, new rac(jle), null, null, 56));
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class c7 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(jle jle) {
                super(0);
                this.this$0 = jle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.b.R6("cpu_info_part_number", null);
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(jle jle) {
                super(0);
                this.this$0 = jle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.b.R6("cpu_info", null);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = vp4.f11365a;
            return Boolean.valueOf(ArraysKt.contains((String[]) vp4.e.getValue(), an2.a(new a(this.this$0), new b(this.this$0))));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class c8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.app_feature_rm_ai_deblur_is_cloud, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class c9 extends Lambda implements Function0<Long> {
        public static final c9 INSTANCE = new c9();

        public c9() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            Long valueOf = Long.valueOf(((Number) new v0e().f11058a.getValue()).longValue());
            kg8.e("OtherSystemStorage", lp6.a("olive played threshold time for lns show is ", valueOf.longValue(), " ms"), null);
            return valueOf;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Integer valueOf = Integer.valueOf(vx6.d());
            sum.a("getLocalHdrVersion success, version：", valueOf.intValue(), "OtherSystemStorage", null);
            return valueOf;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class d0 extends Lambda implements Function0<Boolean> {
        public static final d0 INSTANCE = new d0();

        public d0() {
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

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class d1 extends Lambda implements Function0<Boolean> {
        public static final d1 INSTANCE = new d1();

        public d1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(PerformanceLevelUtils.a() == PerformanceLevelUtils.PerformanceLevel.LOW || PerformanceLevelUtils.a() == PerformanceLevelUtils.PerformanceLevel.LOWER);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class d2 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d2(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0() {
            boolean z;
            if (csd.b(30)) {
                if (bi8.f2380a) {
                    z = ((Boolean) ci8.r.getValue()).booleanValue();
                } else {
                    z = true;
                }
                if (z) {
                    return true;
                }
            }
            return false;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            Context context = jle.f5946a;
            return Boolean.valueOf(ls7.a(new ls7(context, jle.b, new ij8(), null, new u21(context, "os.graphic.gallery.photoeditor.raw", true), 40)));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class d3 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d3(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0042, code lost:
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.this$0.b.l6("is_realme_brand", false), java.lang.Boolean.TRUE) != false) goto L_0x0044;
         */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke() {
            /*
                r5 = this;
                boolean r0 = com.oplus.aiunit.vision.bi8.f2380a
                r1 = 0
                if (r0 == 0) goto L_0x0012
                kotlin.Lazy r0 = com.oplus.aiunit.vision.ci8.N0
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                goto L_0x0013
            L_0x0012:
                r0 = r1
            L_0x0013:
                if (r0 == 0) goto L_0x0016
                goto L_0x0044
            L_0x0016:
                com.oplus.aiunit.vision.jle r0 = r5.this$0
                android.content.Context r2 = r0.f5946a
                kotlin.Lazy r3 = r0.s
                java.lang.Object r3 = r3.getValue()
                java.lang.String r3 = (java.lang.String) r3
                com.oplus.aiunit.vision.jle r4 = r5.this$0
                kotlin.Lazy r4 = r4.s
                java.lang.Object r4 = r4.getValue()
                java.lang.String r4 = (java.lang.String) r4
                boolean r0 = com.oplus.aiunit.vision.jle.m(r0, r2, r3)
                if (r0 == 0) goto L_0x0045
                com.oplus.aiunit.vision.jle r5 = r5.this$0
                com.oplus.aiunit.vision.m7a r5 = r5.b
                java.lang.String r0 = "is_realme_brand"
                java.lang.Boolean r5 = r5.l6(r0, r1)
                java.lang.Boolean r0 = java.lang.Boolean.TRUE
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                if (r5 == 0) goto L_0x0045
            L_0x0044:
                r1 = 1
            L_0x0045:
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jle.d3.invoke():java.lang.Boolean");
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class d4 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$it = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportDeblur] support:" + this.$it;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d4(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            if (((Boolean) jle.J1.getValue()).booleanValue() || ((Boolean) jle.H1.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            boolean a2 = ls7.a(new ls7(jle.f5946a, jle.b, new j4b(jle), null, null, 56));
            kg8.z("OtherSystemStorage", null, new a(a2));
            return Boolean.valueOf(a2);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class d5 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$it = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportImageQualityEnhance] support:" + this.$it;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d5(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            if (!((Boolean) jle.J1.getValue()).booleanValue() || Intrinsics.areEqual(jle.b.l6("is_realme_brand", false), Boolean.TRUE)) {
                return false;
            }
            return true;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            boolean a2 = ls7.a(new ls7(jle.f5946a, jle.b, new xle(jle), null, null, 56));
            kg8.z("OtherSystemStorage", null, new a(a2));
            return Boolean.valueOf(a2);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class d6 extends Lambda implements Function0<Boolean> {
        public static final d6 INSTANCE = new d6();

        public d6() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bi8.f2380a ? ((Boolean) ci8.Z2.getValue()).booleanValue() : false);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class d7 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isDebugOn;
            final /* synthetic */ boolean $isFeatureSupport;
            final /* synthetic */ boolean $isSupport;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, boolean z2, boolean z3) {
                super(0);
                this.$isSupport = z;
                this.$isDebugOn = z2;
                this.$isFeatureSupport = z3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[isSupportVideoExtractOlive] result: ");
                sb.append(this.$isSupport);
                sb.append(" (isDebugOn: ");
                sb.append(this.$isDebugOn);
                sb.append(", isFeatureSupport: ");
                return lg2.c(sb, this.$isFeatureSupport, ')');
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            boolean booleanValue = bi8.f2380a ? ((Boolean) ci8.y2.getValue()).booleanValue() : false;
            boolean booleanValue2 = ((Boolean) this.this$0.G3.getValue()).booleanValue();
            if (booleanValue || booleanValue2) {
                z = true;
            }
            kg8.c("OtherSystemStorage", 3, new a(z, booleanValue, booleanValue2));
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class d8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.sys_feature_is_tablet, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class d9 extends Lambda implements Function0<Integer> {
        public static final d9 INSTANCE = new d9();

        public d9() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            long j = tt.c().totalMem;
            int i = 10;
            if (j >= 8589934592L) {
                if (8589934592L <= j && j < 17179869184L) {
                    i = 20;
                } else if (17179869184L <= j) {
                    i = 30;
                }
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x001d, code lost:
            if ((com.oplus.aiunit.vision.bi8.c0() <= 35) != false) goto L_0x0021;
         */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Integer invoke() {
            /*
                r4 = this;
                r0 = 36
                boolean r0 = com.oplus.aiunit.vision.csd.c(r0)
                r1 = 1
                if (r0 != 0) goto L_0x0021
                r0 = 37
                boolean r0 = com.oplus.aiunit.vision.csd.b(r0)
                r2 = 0
                if (r0 == 0) goto L_0x0020
                int r0 = com.oplus.aiunit.vision.bi8.c0()
                r3 = 35
                if (r0 > r3) goto L_0x001c
                r0 = r1
                goto L_0x001d
            L_0x001c:
                r0 = r2
            L_0x001d:
                if (r0 == 0) goto L_0x0020
                goto L_0x0021
            L_0x0020:
                r1 = r2
            L_0x0021:
                if (r1 != 0) goto L_0x0037
                com.oplus.aiunit.vision.jle r4 = r4.this$0
                kotlin.Lazy r4 = r4.n1
                java.lang.Object r4 = r4.getValue()
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r4 = r4.booleanValue()
                if (r4 != 0) goto L_0x0034
                goto L_0x0037
            L_0x0034:
                com.oplus.gallery.business_lib.model.data.config.PhotoPresentType r4 = com.oplus.gallery.business_lib.model.data.config.PhotoPresentType.IMMERSE
                goto L_0x0039
            L_0x0037:
                com.oplus.gallery.business_lib.model.data.config.PhotoPresentType r4 = com.oplus.gallery.business_lib.model.data.config.PhotoPresentType.DATE
            L_0x0039:
                int r4 = r4.value()
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jle.e.invoke():java.lang.Integer");
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class e0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e0(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            int intValue = bi8.f2380a ? ((Number) ci8.G1.getValue()).intValue() : 0;
            if (intValue != -1 && (intValue == 1 || (csd.b(35) && this.this$0.h0()))) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class e1 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e1(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            boolean b = csd.b(24);
            if (jle.W0()) {
                return b;
            }
            return true;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            Context context = jle.f5946a;
            return Boolean.valueOf(ls7.a(new ls7(context, jle.b, new ui7(this.this$0), null, new u21(context, "os.graphic.gallery.photolistview.map_page", true), 40)));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class e2 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e2(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Lazy lazy = yb.f12477a;
            m7a m7a = this.this$0.b;
            Intrinsics.checkNotNullParameter(m7a, "configAbility");
            return Boolean.valueOf(yb.b(m7a, (List) vp4.B.getValue()));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class e3 extends Lambda implements Function0<Boolean> {
        public static final e3 INSTANCE = new e3();

        public e3() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(!csd.b(31));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class e4 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e4(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = vp4.f11365a;
            return Boolean.valueOf(ArraysKt.contains((String[]) vp4.g.getValue(), this.this$0.b.R6("phone_model", "")));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class e5 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$it = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportIntelliFuncRecommend] support:" + this.$it;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e5(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            Lazy lazy = yb.f12477a;
            m7a m7a = jle.b;
            Intrinsics.checkNotNullParameter(m7a, "configAbility");
            if (!yb.a(m7a) || Intrinsics.areEqual(m7a.l6("is_product_light", false), Boolean.TRUE)) {
                return yb.b(m7a, (List) vp4.q.getValue());
            }
            return true;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            boolean a2 = ls7.a(new ls7(jle.f5946a, jle.b, new nf5(jle), null, null, 56));
            kg8.z("OtherSystemStorage", null, new a(a2));
            return Boolean.valueOf(a2);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class e6 extends Lambda implements Function0<Boolean> {
        public static final e6 INSTANCE = new e6();

        public e6() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            int intValue = bi8.f2380a ? ((Number) ci8.w3.getValue()).intValue() : 0;
            if (intValue != -1) {
                z = true;
                if (intValue != 1) {
                    Lazy lazy = gbn.f4514a;
                    z = gbn.f(37, 16);
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class e7 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$it = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return c21.b(new StringBuilder("[isSupportVideoWallpaper] is "), this.$it, ", if true will show the entrance of setting as wallpaper");
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportVideoWallpaper] Video wallpaper must be on OS16 or OS16+";
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportVideoWallpaper] false due to Confidential feature";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean b2 = csd.b(37);
            boolean z = false;
            boolean z2 = b2 && (Flags.coloros1600ConfidentialInfinite() || Flags.coloros1600ConfidentialOdc());
            if (!b2) {
                kg8.c("OtherSystemStorage", 3, b.INSTANCE);
            } else if (z2) {
                kg8.c("OtherSystemStorage", 3, c.INSTANCE);
            } else {
                z = AppFeatureProviderUtils.a(this.this$0.f5946a.getContentResolver(), "com.oplus.wallpapers.video_wallpaper", true);
            }
            Boolean valueOf = Boolean.valueOf(z);
            kg8.c("OtherSystemStorage", 3, new a(valueOf.booleanValue()));
            return valueOf;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class e8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.sys_feature_mtk_pq_disable_q, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class e9 extends Lambda implements Function0<Integer> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i) {
                super(0);
                this.$it = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "tileMaxCount, " + this.$it;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e9(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Integer valueOf = Integer.valueOf(this.this$0.g3() ? 12 : 9);
            kg8.c("OtherSystemStorage", 3, new a(valueOf.intValue()));
            return valueOf;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<List<? extends String>> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<? extends String> invoke() {
            List list;
            jle jle = this.this$0;
            jle.getClass();
            Object c = po3.c(po3.f8587a, "module_hassel_watermark", "string_devices_support_hassel_edit", null, 12);
            String str = c instanceof String ? (String) c : null;
            boolean z = str == null || str.length() == 0;
            Context context = jle.f5946a;
            if (z) {
                kg8.i("OtherSystemStorage", lle.INSTANCE, 2);
                return ArraysKt.toList(qxi.i(R$array.hassel_devices_from_cloud, context));
            }
            kg8.i("OtherSystemStorage", new mle(str), 2);
            try {
                Result.Companion companion = Result.Companion;
                list = Result.m99constructorimpl(StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, (Object) null));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                list = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m102exceptionOrNullimpl(list) != null) {
                kg8.u("OtherSystemStorage", null, nle.INSTANCE, 2);
            }
            List list2 = ArraysKt.toList(qxi.i(R$array.hassel_devices_from_cloud, context));
            if (Result.m105isFailureimpl(list)) {
                list = list2;
            }
            return (List) list;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class f0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f0(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            Context context = jle.f5946a;
            return Boolean.valueOf(ls7.a(new ls7(context, jle.b, null, null, new u21(context, "os.graphic.gallery.photoeditor.eliminate_pen", true), 44)));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class f1 extends Lambda implements Function0<Boolean> {
        public static final f1 INSTANCE = new f1();

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Throwable $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Throwable th) {
                super(0);
                this.$it = th;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isMediaSupport10Bit] createDecoderByType fail " + this.$it + " ,media not support 10 bit.";
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ Ref.BooleanRef $isMediaSupport;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Ref.BooleanRef booleanRef) {
                super(0);
                this.$isMediaSupport = booleanRef;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isMediaSupport10Bit] isMediaSupport: " + this.$isMediaSupport.element;
            }
        }

        public f1() {
            super(0);
        }

        /* JADX WARN: Type inference failed for: r4v3, types: [android.media.MediaCodec, T] */
        /* JADX WARNING: Unknown variable types count: 1 */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke() {
            /*
                r11 = this;
                java.lang.String r11 = "video/hevc"
                kotlin.jvm.internal.Ref$BooleanRef r0 = new kotlin.jvm.internal.Ref$BooleanRef
                r0.<init>()
                kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
                r1.<init>()
                r2 = 2
                r3 = 0
                kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x0044
                android.media.MediaCodec r4 = android.media.MediaCodec.createDecoderByType(r11)     // Catch: all -> 0x0044
                android.media.MediaCodecInfo r5 = r4.getCodecInfo()     // Catch: all -> 0x0044
                android.media.MediaCodecInfo$CodecCapabilities r11 = r5.getCapabilitiesForType(r11)     // Catch: all -> 0x0044
                android.media.MediaCodecInfo$CodecProfileLevel[] r11 = r11.profileLevels     // Catch: all -> 0x0044
                if (r11 == 0) goto L_0x003b
                int r5 = r11.length     // Catch: all -> 0x0044
                r6 = 0
                r7 = r6
            L_0x0024:
                r8 = 1
                if (r7 >= r5) goto L_0x0036
                r9 = r11[r7]     // Catch: all -> 0x0044
                int r10 = r9.profile     // Catch: all -> 0x0044
                if (r10 != r2) goto L_0x002f
                r10 = r8
                goto L_0x0030
            L_0x002f:
                r10 = r6
            L_0x0030:
                if (r10 == 0) goto L_0x0033
                goto L_0x0037
            L_0x0033:
                int r7 = r7 + 1
                goto L_0x0024
            L_0x0036:
                r9 = r3
            L_0x0037:
                if (r9 == 0) goto L_0x003b
                r0.element = r8     // Catch: all -> 0x0044
            L_0x003b:
                r1.element = r4     // Catch: all -> 0x0044
                kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0044
                java.lang.Object r11 = kotlin.Result.m99constructorimpl(r11)     // Catch: all -> 0x0044
                goto L_0x004f
            L_0x0044:
                r11 = move-exception
                kotlin.Result$Companion r4 = kotlin.Result.Companion
                java.lang.Object r11 = kotlin.ResultKt.createFailure(r11)
                java.lang.Object r11 = kotlin.Result.m99constructorimpl(r11)
            L_0x004f:
                java.lang.Throwable r11 = kotlin.Result.m102exceptionOrNullimpl(r11)
                java.lang.String r4 = "OtherSystemStorage"
                if (r11 == 0) goto L_0x005f
                com.oplus.aiunit.vision.jle$f1$a r5 = new com.oplus.aiunit.vision.jle$f1$a
                r5.<init>(r11)
                com.oplus.aiunit.vision.kg8.u(r4, r3, r5, r2)
            L_0x005f:
                T r11 = r1.element
                android.media.MediaCodec r11 = (android.media.MediaCodec) r11
                if (r11 == 0) goto L_0x006b
                r11.stop()
                r11.release()
            L_0x006b:
                com.oplus.aiunit.vision.jle$f1$b r11 = new com.oplus.aiunit.vision.jle$f1$b
                r11.<init>(r0)
                com.oplus.aiunit.vision.kg8.i(r4, r11, r2)
                boolean r11 = r0.element
                java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jle.f1.invoke():java.lang.Boolean");
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class f2 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f2(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            Boolean l6 = this.this$0.b.l6("is_region_cn", false);
            if (l6 != null) {
                z = l6.booleanValue();
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class f3 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isSupport;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$isSupport = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportAiGraffiti] : " + this.$isSupport;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f3(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            boolean z2 = true;
            if (!(bi8.f2380a ? ((Boolean) ci8.O0.getValue()).booleanValue() : false)) {
                if (((Boolean) new xd().f12060a.getValue()).booleanValue()) {
                    jle jle = this.this$0;
                    String str = (String) this.this$0.t.getValue();
                    if (jle.m(jle, jle.f5946a, (String) jle.t.getValue())) {
                        z = true;
                    }
                }
                kg8.c("OtherSystemStorage", 3, new a(z));
                z2 = z;
            }
            return Boolean.valueOf(z2);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class f4 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f4(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = vp4.f11365a;
            return Boolean.valueOf(ArraysKt.contains((String[]) vp4.h.getValue(), this.this$0.b.R6("phone_model", "")));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class f5 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f5(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            return IPUClient.b(jle.f5946a, IPUClient.IPUFeature.FACE_BEAUTY);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            int intValue = bi8.f2380a ? ((Number) ci8.n1.getValue()).intValue() : -1;
            if (intValue < 0) {
                jle jle = this.this$0;
                z = ls7.a(new ls7(jle.f5946a, jle.b, new vij(jle), null, null, 56));
                nl.f("[isSupportIpuBeauty] isSupport:", z, "OtherSystemStorage", null);
            } else {
                mq.b("[isSupportIpuBeauty] debugValue ", intValue, "OtherSystemStorage", 3);
                z = intValue > 0;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class f6 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(jle jle) {
                super(0);
                this.this$0 = jle;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:19:0x0045, code lost:
                if (kotlin.collections.CollectionsKt.contains(com.oplus.aiunit.vision.p0h.a(), r5.b.R6("phone_model", null)) == false) goto L_0x0049;
             */
            @Override // kotlin.jvm.functions.Function0
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Boolean invoke() {
                /*
                    r5 = this;
                    com.oplus.aiunit.vision.p0h r0 = new com.oplus.aiunit.vision.p0h
                    r0.<init>()
                    com.oplus.aiunit.vision.jle r5 = r5.this$0
                    kotlin.Lazy r0 = com.oplus.gallery.foundation.util.cpu.PerformanceLevelUtils.d
                    java.lang.Object r0 = r0.getValue()
                    com.oplus.gallery.foundation.util.cpu.PerformanceLevelUtils$PerformanceLevel r0 = (com.oplus.gallery.foundation.util.cpu.PerformanceLevelUtils.PerformanceLevel) r0
                    r1 = 1
                    r2 = 0
                    if (r0 == 0) goto L_0x001d
                    com.oplus.gallery.foundation.util.cpu.PerformanceLevelUtils$PerformanceLevel r3 = com.oplus.gallery.foundation.util.cpu.PerformanceLevelUtils.PerformanceLevel.HIGH
                    if (r0 == r3) goto L_0x001b
                    com.oplus.gallery.foundation.util.cpu.PerformanceLevelUtils$PerformanceLevel r3 = com.oplus.gallery.foundation.util.cpu.PerformanceLevelUtils.PerformanceLevel.MIDDLE
                    if (r0 != r3) goto L_0x001d
                L_0x001b:
                    r0 = r1
                    goto L_0x001e
                L_0x001d:
                    r0 = r2
                L_0x001e:
                    if (r0 != 0) goto L_0x0021
                    goto L_0x0048
                L_0x0021:
                    java.util.Set r0 = com.oplus.aiunit.vision.p0h.a()
                    if (r0 == 0) goto L_0x0030
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L_0x002e
                    goto L_0x0030
                L_0x002e:
                    r0 = r2
                    goto L_0x0031
                L_0x0030:
                    r0 = r1
                L_0x0031:
                    if (r0 == 0) goto L_0x0034
                    goto L_0x0049
                L_0x0034:
                    java.util.Set r0 = com.oplus.aiunit.vision.p0h.a()
                    com.oplus.aiunit.vision.m7a r5 = r5.b
                    r3 = 0
                    java.lang.String r4 = "phone_model"
                    java.lang.String r5 = r5.R6(r4, r3)
                    boolean r5 = kotlin.collections.CollectionsKt.contains(r0, r5)
                    if (r5 != 0) goto L_0x0048
                    goto L_0x0049
                L_0x0048:
                    r1 = r2
                L_0x0049:
                    java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jle.f6.a.invoke():java.lang.Boolean");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f6(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0() {
            return csd.b(29);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            int intValue = bi8.f2380a ? ((Number) ci8.Q.getValue()).intValue() : 0;
            if (intValue != -1) {
                z = true;
                if (intValue != 1) {
                    jle jle = this.this$0;
                    Context context = jle.f5946a;
                    z = ls7.a(new ls7(context, jle.b, new vk4(), new amb(new a(this.this$0)), new u21(context, "os.graphic.gallery.photoview.thumb_line", true), 32));
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class f7 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.p() >= 2);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class f8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.app_feature_open_image_brightness_enhance, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class f9 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f9(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            jle.getClass();
            boolean z = true;
            if (csd.a() >= 34) {
                if (!h01.f()) {
                    kg8.u("OtherSystemStorage", null, sle.INSTANCE, 2);
                } else {
                    z = true ^ jle.Q0();
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<List<? extends String>> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<? extends String> invoke() {
            return ArraysKt.toList(qxi.i(R$array.lumo_devices_from_local, this.this$0.f5946a));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class g0 extends Lambda implements Function0<Boolean> {
        public static final g0 INSTANCE = new g0();

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$it = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "isEnableImageRegionDecode, " + this.$it;
            }
        }

        public g0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Boolean bool = null;
            Object c = po3.c(po3.f8587a, "module_image_codec", "is_enable_image_region_decode", null, 12);
            if (c instanceof Boolean) {
                bool = (Boolean) c;
            }
            Boolean valueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
            kg8.c("OtherSystemStorage", 3, new a(valueOf.booleanValue()));
            return valueOf;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class g1 extends Lambda implements Function0<Boolean> {
        public static final g1 INSTANCE = new g1();

        public g1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String str = Build.HARDWARE;
            return Boolean.valueOf(str != null ? new Regex("mt[0-9]*").matches(str) : false);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class g2 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g2(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (y11.i.a() && Intrinsics.areEqual(this.this$0.b.l6("is_region_cn", false), Boolean.TRUE)) {
                jle jle = this.this$0;
                if (!jle.y((String) jle.n.getValue())) {
                    z = true;
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class g3 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(jle jle) {
                super(0);
                this.this$0 = jle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(!Intrinsics.areEqual(this.this$0.b.l6("is_realme_brand", false), Boolean.TRUE));
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(boolean z) {
                super(0);
                this.$it = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportAiLighting] support:" + this.$it;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g3(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            Lazy lazy = yb.f12477a;
            m7a m7a = jle.b;
            Intrinsics.checkNotNullParameter(m7a, "configAbility");
            boolean z = false;
            if (csd.b(37)) {
                if (h01.d()) {
                    return true;
                }
                String R6 = m7a.R6("product_series", null);
                if (R6 == null) {
                    R6 = "";
                }
                boolean a2 = qyj.a(R6, 1, 6, 7, 3, 2, 14, 4, 18, 17, 0);
                boolean z2 = !Intrinsics.areEqual(m7a.l6("is_product_light", false), Boolean.TRUE);
                if (h01.e() && z2 && a2) {
                    z = true;
                }
            }
            return z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            if (bi8.f2380a ? ((Boolean) ci8.O2.getValue()).booleanValue() : false) {
                kg8.e("OtherSystemStorage", "[isSupportAiLighting] is support from debug command", null);
                z = true;
            } else {
                jle jle = this.this$0;
                Context context = jle.f5946a;
                z = ls7.a(new ls7(context, jle.b, new ahd(this.this$0), null, new u21(context, "os.graphic.gallery.photoeditor.ailighting", new a(jle)), 40));
                kg8.z("OtherSystemStorage", null, new b(z));
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class g4 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(jle jle) {
                super(0);
                this.this$0 = jle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "isSupportDisableLocalHdrLayer isLocalHdrSupported: " + this.this$0.q0() + ", isDolbyBrightenSupported: " + this.this$0.P() + ", isSupportDolbyDecode: " + this.this$0.S1() + ", isSupportHlgEncode: " + this.this$0.j2() + ", isHdrVisionSupported: " + this.this$0.h0();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g4(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0055, code lost:
            if (r0 != false) goto L_0x0057;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x0075, code lost:
            if (com.oplus.aiunit.vision.csd.b(26) != false) goto L_0x0016;
         */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke() {
            /*
                r5 = this;
                boolean r0 = com.oplus.aiunit.vision.bi8.f2380a
                r1 = 0
                if (r0 == 0) goto L_0x0012
                kotlin.Lazy r0 = com.oplus.aiunit.vision.ci8.c0
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                goto L_0x0013
            L_0x0012:
                r0 = r1
            L_0x0013:
                r2 = 1
                if (r0 == 0) goto L_0x0018
            L_0x0016:
                r1 = r2
                goto L_0x0078
            L_0x0018:
                com.oplus.aiunit.vision.jle$g4$a r0 = new com.oplus.aiunit.vision.jle$g4$a
                com.oplus.aiunit.vision.jle r3 = r5.this$0
                r0.<init>(r3)
                java.lang.String r3 = "OtherSystemStorage"
                r4 = 3
                com.oplus.aiunit.vision.kg8.c(r3, r4, r0)
                com.oplus.aiunit.vision.jle r0 = r5.this$0
                boolean r0 = r0.P()
                if (r0 == 0) goto L_0x0037
                com.oplus.aiunit.vision.jle r0 = r5.this$0
                boolean r0 = r0.S1()
                if (r0 == 0) goto L_0x0037
                r0 = r2
                goto L_0x0038
            L_0x0037:
                r0 = r1
            L_0x0038:
                com.oplus.aiunit.vision.jle r3 = r5.this$0
                boolean r3 = r3.j2()
                if (r3 == 0) goto L_0x004a
                com.oplus.aiunit.vision.jle r3 = r5.this$0
                boolean r3 = r3.h0()
                if (r3 == 0) goto L_0x004a
                r3 = r2
                goto L_0x004b
            L_0x004a:
                r3 = r1
            L_0x004b:
                com.oplus.aiunit.vision.jle r4 = r5.this$0
                boolean r4 = r4.q0()
                if (r4 == 0) goto L_0x0078
                if (r3 != 0) goto L_0x0057
                if (r0 == 0) goto L_0x0078
            L_0x0057:
                r0 = 30
                boolean r0 = com.oplus.aiunit.vision.csd.b(r0)
                if (r0 != 0) goto L_0x0016
                com.oplus.aiunit.vision.jle r5 = r5.this$0
                kotlin.Lazy r5 = r5.v0
                java.lang.Object r5 = r5.getValue()
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                if (r5 == 0) goto L_0x0078
                r5 = 26
                boolean r5 = com.oplus.aiunit.vision.csd.b(r5)
                if (r5 == 0) goto L_0x0078
                goto L_0x0016
            L_0x0078:
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jle.g4.invoke():java.lang.Boolean");
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class g5 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g5(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            return IPUClient.b(jle.f5946a, IPUClient.IPUFeature.FILTER);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            if (bi8.f2380a ? ((Boolean) ci8.k1.getValue()).booleanValue() : false) {
                kg8.b("OtherSystemStorage", 3, "[isSupportIpuFilter] result true, debug switch open");
                z = true;
            } else {
                jle jle = this.this$0;
                z = ls7.a(new ls7(jle.f5946a, jle.b, new pf5(jle), null, null, 56));
                nl.f("[isSupportIpuFilter] isSupport:", z, "OtherSystemStorage", null);
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class g6 extends Lambda implements Function0<Boolean> {
        public static final g6 INSTANCE = new g6();

        public g6() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            int intValue = bi8.f2380a ? ((Number) ci8.O1.getValue()).intValue() : 0;
            if (intValue != -1) {
                z = true;
                if (intValue != 1) {
                    z = csd.b(34);
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class g7 extends Lambda implements Function0<Boolean> {
        public static final g7 INSTANCE = new g7();

        public g7() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (bi8.f2380a ? ((Boolean) ci8.V1.getValue()).booleanValue() : false) {
                return Boolean.FALSE;
            }
            boolean h = fo7.h("sys.display.vrr.vote.support", false);
            if (csd.b(34) && h) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class g8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.sys_feature_product_light_h, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isSupport;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$isSupport = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isAIBestTakeSupported] AIFuncFeatureHelper isSupport:" + this.$isSupport;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:12:0x003f, code lost:
            if (com.oplus.aiunit.vision.qyj.a(r6, 1, 6, 7, 3, 2, 14, 4) != false) goto L_0x0041;
         */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke() {
            /*
                r6 = this;
                kotlin.Lazy r0 = com.oplus.aiunit.vision.yb.f12477a
                com.oplus.aiunit.vision.jle r6 = r6.this$0
                com.oplus.aiunit.vision.m7a r6 = r6.b
                java.lang.String r0 = "configAbility"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                r0 = 34
                boolean r0 = com.oplus.aiunit.vision.csd.b(r0)
                r1 = 0
                r2 = 0
                if (r0 == 0) goto L_0x0043
                boolean r3 = com.oplus.aiunit.vision.h01.f()
                r4 = 1
                if (r3 == 0) goto L_0x001d
                goto L_0x0041
            L_0x001d:
                java.lang.String r3 = "product_series"
                java.lang.String r6 = r6.R6(r3, r1)
                java.lang.String r6 = java.lang.String.valueOf(r6)
                int r3 = com.oplus.aiunit.vision.bi8.c0()
                r5 = 33
                if (r3 < r5) goto L_0x0032
                r3 = r4
                goto L_0x0033
            L_0x0032:
                r3 = r2
            L_0x0033:
                if (r3 == 0) goto L_0x0043
                r3 = 7
                int[] r3 = new int[r3]
                r3 = {x005e: FILL_ARRAY_DATA  , data: [1, 6, 7, 3, 2, 14, 4} // fill-array
                boolean r6 = com.oplus.aiunit.vision.qyj.a(r6, r3)
                if (r6 == 0) goto L_0x0043
            L_0x0041:
                r2 = r4
                goto L_0x004e
            L_0x0043:
                com.oplus.aiunit.vision.zb r6 = new com.oplus.aiunit.vision.zb
                r6.<init>(r0)
                java.lang.String r0 = "AIFuncFeatureHelper"
                r3 = 3
                com.oplus.aiunit.vision.kg8.c(r0, r3, r6)
            L_0x004e:
                com.oplus.aiunit.vision.jle$h$a r6 = new com.oplus.aiunit.vision.jle$h$a
                r6.<init>(r2)
                java.lang.String r0 = "OtherSystemStorage"
                com.oplus.aiunit.vision.kg8.z(r0, r1, r6)
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r2)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jle.h.invoke():java.lang.Boolean");
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class h0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h0(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            if (bi8.f2380a ? ((Boolean) ci8.B1.getValue()).booleanValue() : false) {
                z = true;
            } else {
                String[] strArr = vp4.f11365a;
                z = ArraysKt.contains((String[]) vp4.f.getValue(), this.this$0.b.R6("phone_model", ""));
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class h1 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h1(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.W() && this.this$0.X());
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class h2 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(jle jle) {
                super(0);
                this.this$0 = jle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.b.R6("cpu_info_part_number", null);
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(jle jle) {
                super(0);
                this.this$0 = jle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.b.R6("cpu_info", null);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h2(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            this.this$0.getClass();
            ArrayList arrayList = new ArrayList();
            for (String str : (List) vp4.l.getValue()) {
                String[] strArr = (String[]) StringsKt__StringsKt.split$default(str, new String[]{"|"}, false, 0, 6, (Object) null).toArray(new String[0]);
                if (Integer.parseInt(strArr[1]) >= 3840) {
                    arrayList.add(strArr[0]);
                }
            }
            return Boolean.valueOf(CollectionsKt.contains(arrayList, an2.a(new a(this.this$0), new b(this.this$0))));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class h3 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h3(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.W0() && ((Boolean) this.this$0.F1.getValue()).booleanValue());
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class h4 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h4(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            boolean z2 = false;
            if (this.this$0.b.contains("is_dolby_decode_device")) {
                Boolean l6 = this.this$0.b.l6("is_dolby_decode_device", false);
                z = l6 != null ? l6.booleanValue() : false;
            } else {
                boolean m = q64.m(false);
                this.this$0.b.w2("is_dolby_decode_device", m);
                z = m;
            }
            if (csd.b(27) && z) {
                z2 = true;
            }
            return Boolean.valueOf(z2);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class h5 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h5(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            return Boolean.valueOf(jle.n(jle, jle.f5946a, (String) jle.g.getValue(), (String) this.this$0.g.getValue()));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class h6 extends Lambda implements Function0<Boolean> {
        public static final h6 INSTANCE = new h6();

        public h6() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if ((bi8.f2380a ? ((Boolean) ci8.i1.getValue()).booleanValue() : false) || csd.b(37)) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class h7 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            return Boolean.valueOf(jle.n(jle, jle.f5946a, (String) jle.u.getValue(), (String) this.this$0.u.getValue()));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class h8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.sys_feature_product_light, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Lazy lazy = yb.f12477a;
            return Boolean.valueOf(yb.a(this.this$0.b));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class i0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i0(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            return Boolean.valueOf(jle.n(jle, jle.f5946a, (String) jle.v.getValue(), (String) this.this$0.v.getValue()));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class i1 extends Lambda implements Function0<Boolean> {
        public static final i1 INSTANCE = new i1();

        public i1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            UserHandle myUserHandle = Process.myUserHandle();
            Intrinsics.checkNotNullExpressionValue(myUserHandle, "myUserHandle(...)");
            Intrinsics.checkNotNullParameter(myUserHandle, TriggerEvent.NOTIFICATION_USER);
            return Boolean.valueOf(OplusMultiUserManager.getInstance().isMultiSystemUserHandle(myUserHandle));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class i2 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i2(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = vp4.f11365a;
            return Boolean.valueOf(CollectionsKt.contains((List) vp4.m.getValue(), this.this$0.b.R6("phone_model", "")));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class i3 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i3(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            if (!csd.b(34) || !IPUClient.b(jle.f5946a, IPUClient.IPUFeature.AI_MASTER_WATERMARK)) {
                return false;
            }
            return true;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            int intValue = bi8.f2380a ? ((Number) ci8.l1.getValue()).intValue() : 0;
            if (intValue != -1) {
                z = true;
                if (intValue != 1) {
                    jle jle = this.this$0;
                    z = ls7.a(new ls7(jle.f5946a, jle.b, new i4b(jle), null, null, 56));
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class i4 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i4(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            boolean z2 = true;
            if (this.this$0.b.contains("is_dolby_encode_device")) {
                Boolean l6 = this.this$0.b.l6("is_dolby_encode_device", false);
                z = l6 != null ? l6.booleanValue() : false;
            } else {
                boolean m = q64.m(true);
                this.this$0.b.w2("is_dolby_encode_device", m);
                z = m;
            }
            if (!csd.b(27) || !z) {
                z2 = false;
            }
            return Boolean.valueOf(z2);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class i5 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(jle jle) {
                super(0);
                this.this$0 = jle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(!Intrinsics.areEqual(this.this$0.b.l6("is_realme_brand", false), Boolean.TRUE));
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(boolean z) {
                super(0);
                this.$it = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportLivePhotoSlowMotion] support:" + this.$it;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i5(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:16:0x0058, code lost:
            if (r0 != false) goto L_0x005a;
         */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x005f  */
        /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static final boolean invoke$lambda$0(com.oplus.aiunit.vision.jle r4) {
            /*
                java.lang.String r0 = "this$0"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                boolean r0 = r4.M2()
                r1 = 0
                if (r0 == 0) goto L_0x0060
                boolean r0 = r4.v2()
                if (r0 == 0) goto L_0x0060
                kotlin.Lazy r0 = com.oplus.aiunit.vision.yb.f12477a
                com.oplus.aiunit.vision.m7a r4 = r4.b
                java.lang.String r0 = "configAbility"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                r0 = 37
                boolean r0 = com.oplus.aiunit.vision.csd.b(r0)
                r2 = 1
                if (r0 == 0) goto L_0x005c
                boolean r0 = com.oplus.aiunit.vision.h01.d()
                if (r0 == 0) goto L_0x002c
                goto L_0x005a
            L_0x002c:
                r0 = 0
                java.lang.String r3 = "product_series"
                java.lang.String r0 = r4.R6(r3, r0)
                if (r0 != 0) goto L_0x0038
                java.lang.String r0 = ""
            L_0x0038:
                r3 = 10
                int[] r3 = new int[r3]
                r3 = {x0062: FILL_ARRAY_DATA  , data: [1, 6, 7, 3, 2, 14, 4, 18, 17, 0} // fill-array
                boolean r0 = com.oplus.aiunit.vision.qyj.a(r0, r3)
                java.lang.String r3 = "is_product_light"
                java.lang.Boolean r4 = r4.l6(r3, r1)
                java.lang.Boolean r3 = java.lang.Boolean.TRUE
                boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r3)
                r4 = r4 ^ r2
                boolean r3 = com.oplus.aiunit.vision.h01.e()
                if (r3 == 0) goto L_0x005c
                if (r4 == 0) goto L_0x005c
                if (r0 == 0) goto L_0x005c
            L_0x005a:
                r4 = r2
                goto L_0x005d
            L_0x005c:
                r4 = r1
            L_0x005d:
                if (r4 == 0) goto L_0x0060
                r1 = r2
            L_0x0060:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jle.i5.invoke$lambda$0(com.oplus.aiunit.vision.jle):boolean");
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            if (bi8.f2380a ? ((Boolean) ci8.S2.getValue()).booleanValue() : false) {
                kg8.e("OtherSystemStorage", "[isSupportLivePhotoSlowMotion] is support from debug command", null);
                z = true;
            } else {
                jle jle = this.this$0;
                Context context = jle.f5946a;
                z = ls7.a(new ls7(context, jle.b, new y3b(this.this$0), null, new u21(context, "os.graphic.gallery.photoeditor.olive.slow_motion", new a(jle)), 40));
                kg8.z("OtherSystemStorage", null, new b(z));
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class i6 extends Lambda implements Function0<Boolean> {
        public static final i6 INSTANCE = new i6();

        public i6() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(csd.b(27) && csd.c(36));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class i7 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            if (csd.b(37)) {
                Lazy lazy = gbn.f4514a;
                if (gbn.b() && PerformanceLevelUtils.a() == PerformanceLevelUtils.PerformanceLevel.HIGH && !bi8.L() && jle.o(this.this$0)) {
                    z = true;
                    return Boolean.valueOf(z);
                }
            }
            z = false;
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class i8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.app_feature_ptc_nfc_json_animation, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isDeviceSupport;
        final /* synthetic */ boolean $isOffline;
        final /* synthetic */ boolean $isSupport;
        final /* synthetic */ boolean $needQueue;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(boolean z, boolean z2, boolean z3, boolean z4) {
            super(0);
            this.$isSupport = z;
            this.$isDeviceSupport = z2;
            this.$needQueue = z3;
            this.$isOffline = z4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isAiEliminateSupported] isSupport:" + this.$isSupport + ", isDeviceSupport:" + this.$isDeviceSupport + ", isQueued:" + this.$needQueue + ", isOffline:" + this.$isOffline;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class j0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j0(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            return Boolean.valueOf(jle.n(jle, jle.f5946a, (String) jle.w.getValue(), (String) this.this$0.w.getValue()));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class j1 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(hd8.b("pref_new_date_taken_parse_enable", true));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j1(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            return Boolean.valueOf(ls7.a(new ls7(jle.f5946a, jle.b, null, new amb(a.INSTANCE), null, 52)));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class j2 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j2(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = vp4.f11365a;
            return Boolean.valueOf(CollectionsKt.contains((List) vp4.s.getValue(), this.this$0.b.R6("phone_model", "")));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class j3 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isSupport;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$isSupport = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportAihd] : " + this.$isSupport;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j3(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            boolean z2 = true;
            if (!(bi8.f2380a ? ((Boolean) ci8.M0.getValue()).booleanValue() : false)) {
                if (((Boolean) new ab0().f1845a.getValue()).booleanValue()) {
                    jle jle = this.this$0;
                    String str = (String) this.this$0.r.getValue();
                    if (jle.m(jle, jle.f5946a, (String) jle.r.getValue()) && Intrinsics.areEqual(this.this$0.b.l6("is_realme_brand", false), Boolean.TRUE)) {
                        z = true;
                    }
                }
                kg8.c("OtherSystemStorage", 3, new a(z));
                z2 = z;
            }
            return Boolean.valueOf(z2);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class j4 extends Lambda implements Function0<Boolean> {
        public static final j4 INSTANCE = new j4();

        public j4() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(!q64.f8820a.contains(Build.MODEL));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class j5 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j5(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = vp4.f11365a;
            return Boolean.valueOf(!ArraysKt.contains((String[]) vp4.i.getValue(), this.this$0.b.R6("phone_model", "")));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class j6 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isLowLevel;
            final /* synthetic */ boolean $isReno;
            final /* synthetic */ boolean $it;
            final /* synthetic */ boolean $osSupport;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, boolean z2, boolean z3, boolean z4) {
                super(0);
                this.$it = z;
                this.$osSupport = z2;
                this.$isLowLevel = z3;
                this.$isReno = z4;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[isSupportProjectSave] result = ");
                sb.append(this.$it);
                sb.append(", osSupport = ");
                sb.append(this.$osSupport);
                sb.append(", isLowLevel = ");
                sb.append(this.$isLowLevel);
                sb.append(", isReno = ");
                return lg2.c(sb, this.$isReno, '}');
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j6(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = true;
            if (bi8.K()) {
                kg8.b("OtherSystemStorage", 3, "[isSupportProjectSave] result true, debug switch open");
            } else {
                boolean b = csd.b(33);
                boolean z2 = fo7.j("persist.sys.oplus.anim_level", 0) > 3;
                boolean a2 = qyj.a(String.valueOf(this.this$0.b.R6("product_series", null)), 6);
                if (!b || (z2 && ((!a2 || !z2) && !this.this$0.P0()))) {
                    z = false;
                }
                kg8.c("OtherSystemStorage", 3, new a(z, b, z2, a2));
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class j7 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            Context context = jle.f5946a;
            return Boolean.valueOf(ls7.a(new ls7(context, jle.b, null, null, new u21(context, "os.graphic.gallery.photolistview.timeline_page_multi_view_switch", true), 44)));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class j8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.app_feature_quick_anim_duration_shot, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            boolean z;
            Intrinsics.checkNotNullParameter(jle, "this$0");
            if (!voe.b(jle.f5946a.getPackageName(), "isSupportAIIDPhoto")) {
                return false;
            }
            Boolean l6 = jle.b.l6("is_region_cn", false);
            if (l6 != null) {
                z = l6.booleanValue();
            } else {
                z = false;
            }
            if (z) {
                return true;
            }
            return false;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            return Boolean.valueOf(ls7.a(new ls7(jle.f5946a, jle.b, new pok(jle), null, null, 56)));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class k0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k0(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            boolean z2 = true;
            if (!(bi8.f2380a ? ((Boolean) ci8.p0.getValue()).booleanValue() : false)) {
                Integer d4 = this.this$0.b.d4(0, "first_api_level");
                if ((d4 != null ? d4.intValue() : 0) >= 34) {
                    z = true;
                }
                z2 = z;
            }
            return Boolean.valueOf(z2);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class k1 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k1(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if ((csd.b(34) || (csd.b(30) && !this.this$0.O0())) && ps7.n() && (this.this$0.y("android.hardware.nfc.any") || Intrinsics.areEqual(this.this$0.b.l6("is_tablet", false), Boolean.TRUE))) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class k2 extends Lambda implements Function0<Boolean> {
        public static final k2 INSTANCE = new k2();

        public k2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (fo7.j("ro.oplus.gallery3d.single.SurfaceView.enable", 0) == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class k3 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k3(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if ((bi8.f2380a ? ((Boolean) ci8.Q0.getValue()).booleanValue() : false) && ((Boolean) this.this$0.x2.getValue()).booleanValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class k4 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $result;
            final /* synthetic */ long $startTime;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, long j) {
                super(0);
                this.$result = z;
                this.$startTime = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("isSupportDolbyGPUDecode isSupportDolbyGPUDecode = ");
                sb.append(this.$result);
                sb.append(" cost time = ");
                long j = this.$startTime;
                kg8 kg8 = kg8.f6299a;
                return wr3.a(j, sb);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k4(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            boolean z2;
            long currentTimeMillis = System.currentTimeMillis();
            boolean z3 = false;
            if (this.this$0.b.contains("is_dolby_gpu_decoder_device")) {
                Boolean l6 = this.this$0.b.l6("is_dolby_gpu_decoder_device", false);
                z = l6 != null ? l6.booleanValue() : false;
            } else {
                List<String> list = q64.f8820a;
                kg8.c("CodecHelper", 3, new gjb(1));
                MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
                int length = codecInfos.length;
                int i = 0;
                loop0: while (true) {
                    if (i >= length) {
                        z2 = false;
                        break;
                    }
                    MediaCodecInfo mediaCodecInfo = codecInfos[i];
                    if (!mediaCodecInfo.isEncoder()) {
                        for (String str : mediaCodecInfo.getSupportedTypes()) {
                            if ("video/dolby-vision".equalsIgnoreCase(str)) {
                                z2 = mediaCodecInfo.getName().startsWith("c2.dolby.decoder");
                                break loop0;
                            }
                        }
                        continue;
                    }
                    i++;
                }
                this.this$0.b.w2("is_dolby_gpu_decoder_device", z2);
                z = z2;
            }
            if (csd.b(27) && z) {
                z3 = true;
            }
            kg8.c("OtherSystemStorage", 3, new a(z3, currentTimeMillis));
            return Boolean.valueOf(z3);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class k5 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k5(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = vp4.f11365a;
            return Boolean.valueOf(CollectionsKt.contains((List) vp4.z.getValue(), this.this$0.b.R6("phone_model", "")));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class k6 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k6(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Boolean bool = (Boolean) voe.d("com.android.settings", "privacy_password_protection_v2");
            boolean z = false;
            if ((bool != null ? bool.booleanValue() : false) && this.this$0.K0()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class k7 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (!this.this$0.W0()) {
                kg8.K("OtherSystemStorage", "isTranslateSupported, not domestic", null);
            } else {
                if (y11.f.e().length() == 0) {
                    kg8.K("OtherSystemStorage", "isTranslateSupported, translate package is not exit", null);
                } else {
                    Integer num = (Integer) voe.d(y11.f.e(), "support_screen_translation");
                    if (num == null || num.intValue() != 1) {
                        kg8.K("OtherSystemStorage", "isTranslateSupported, meta data not support", null);
                    } else if (Intrinsics.areEqual(this.this$0.l1(), Boolean.FALSE)) {
                        kg8.K("OtherSystemStorage", "isTranslateSupported, not support", null);
                    } else {
                        kg8.e("OtherSystemStorage", "isTranslateSupported, is supported", null);
                        z = true;
                    }
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class k8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.app_feature_sticker_url, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<isAiSupportFaceExpression> force open group photo!";
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<isAiSupportFaceExpression> force close group photo!";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle, long j) {
            boolean z;
            Intrinsics.checkNotNullParameter(jle, "this$0");
            if (!csd.b(37)) {
                boolean b2 = csd.b(33);
                Boolean l6 = jle.b.l6("feature_is_device_support_ai_expression_opt", false);
                if (l6 != null) {
                    z = l6.booleanValue();
                } else {
                    z = false;
                }
                StringBuilder b3 = nx9.b("<isAiSupportFaceExpression> isOSSupport:", b2, ", isDeviceSupport=", z, ",cost time:");
                kg8 kg8 = kg8.f6299a;
                wy5.a(j, b3, "ms", "OtherSystemStorage", null);
                if (!b2 || !z) {
                    return false;
                }
            }
            return true;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            int intValue = bi8.f2380a ? ((Number) ci8.K0.getValue()).intValue() : 0;
            if (intValue != -1) {
                z = true;
                if (intValue != 1) {
                    long currentTimeMillis = System.currentTimeMillis();
                    jle jle = this.this$0;
                    z = ls7.a(new ls7(jle.f5946a, jle.b, new ple(jle, currentTimeMillis), null, null, 56));
                } else {
                    kg8.i("OtherSystemStorage", a.INSTANCE, 2);
                }
            } else {
                kg8.i("OtherSystemStorage", b.INSTANCE, 2);
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class l0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l0(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Context context = this.this$0.f5946a;
            boolean z = bi8.f2380a;
            boolean booleanValue = bi8.f2380a ? ((Boolean) ci8.A0.getValue()).booleanValue() : false;
            Intrinsics.checkNotNullParameter(context, "context");
            if (!AppFeatureProviderUtils.e(context.getContentResolver(), "os.graphic.gallery.os15_secrecy")) {
                return Boolean.valueOf(booleanValue);
            }
            return Boolean.valueOf(AppFeatureProviderUtils.a(context.getContentResolver(), "os.graphic.gallery.os15_secrecy", false));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class l1 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l1(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0035, code lost:
            if (r3.this$0.k3() == false) goto L_0x0018;
         */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke() {
            /*
                r3 = this;
                boolean r0 = com.oplus.aiunit.vision.bi8.f2380a
                boolean r0 = com.oplus.aiunit.vision.bi8.f2380a
                r1 = 0
                if (r0 == 0) goto L_0x0014
                kotlin.Lazy r0 = com.oplus.aiunit.vision.ci8.J1
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                goto L_0x0015
            L_0x0014:
                r0 = r1
            L_0x0015:
                r2 = 1
                if (r0 == 0) goto L_0x001a
            L_0x0018:
                r1 = r2
                goto L_0x0038
            L_0x001a:
                boolean r0 = com.oplus.aiunit.vision.h01.a()
                if (r0 != 0) goto L_0x0027
                com.oplus.aiunit.vision.jle r3 = r3.this$0
                boolean r1 = r3.q0()
                goto L_0x0038
            L_0x0027:
                com.oplus.aiunit.vision.jle r0 = r3.this$0
                boolean r0 = r0.q0()
                if (r0 == 0) goto L_0x0038
                com.oplus.aiunit.vision.jle r3 = r3.this$0
                boolean r3 = r3.k3()
                if (r3 != 0) goto L_0x0038
                goto L_0x0018
            L_0x0038:
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r1)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jle.l1.invoke():java.lang.Boolean");
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class l2 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l2(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            qx2.a aVar = qx2.g;
            jle jle = this.this$0;
            qx2 a2 = aVar.a(jle.f5946a, jle.b);
            a2.b();
            boolean z = false;
            Boolean l6 = a2.b.l6("IS_STREET_WATERMARK_SUPPORTED", false);
            if (l6 != null) {
                z = l6.booleanValue();
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class l3 extends Lambda implements Function0<String> {
        public static final l3 INSTANCE = new l3();

        public l3() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isSupportAilightingRecommend] isSupport:false, because device is not support";
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class l4 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(jle jle) {
                super(0);
                this.this$0 = jle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.b.R6("cpu_info_part_number", null);
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(jle jle) {
                super(0);
                this.this$0 = jle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.b.R6("cpu_info", null);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l4(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (csd.b(34)) {
                String[] strArr = vp4.f11365a;
                z = ArraysKt.contains((String[]) vp4.c.getValue(), an2.a(new a(this.this$0), new b(this.this$0)));
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class l5 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l5(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Boolean valueOf = Boolean.valueOf(this.this$0.Q() && csd.b(37));
            u4c.a("[isSupportLocalAntiSpam] isSupport:", valueOf.booleanValue(), "OtherSystemStorage", 3);
            return valueOf;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class l6 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l6(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (Intrinsics.areEqual(this.this$0.b.l6("is_realme_brand", false), Boolean.TRUE)) {
                jle jle = this.this$0;
                String str = (String) this.this$0.F.getValue();
                z = jle.m(jle, jle.f5946a, (String) jle.F.getValue());
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class l7 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            boolean z;
            Intrinsics.checkNotNullParameter(jle, "this$0");
            if (jle.k3() && csd.b(30)) {
                if (bi8.f2380a) {
                    z = ((Boolean) ci8.p.getValue()).booleanValue();
                } else {
                    z = true;
                }
                if (z) {
                    return true;
                }
            }
            return false;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            return Boolean.valueOf(ls7.a(new ls7(jle.f5946a, jle.b, new rg0(jle, 2), null, null, 56)));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class l8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.app_feature_ai_graffiti_support, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            Boolean l6 = this.this$0.b.l6("is_support_backlight_optimize", false);
            if (l6 != null) {
                z = l6.booleanValue();
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class m0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(((Boolean) new z49().c.getValue()).booleanValue());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m0(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0() {
            return csd.b(29);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = true;
            if (!bi8.y()) {
                kg8.A("OtherSystemStorage", "isGifSynthesisSupported, start");
                jle jle = this.this$0;
                Context context = jle.f5946a;
                z = ls7.a(new ls7(context, jle.b, new wr3(), new amb(a.INSTANCE), new u21(context, "os.graphic.gallery.photoeditor.gif_synthesis", true), 32));
                kg8.A("OtherSystemStorage", "isGifSynthesisSupported, end, isGifSynthesisSupported=" + z);
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class m1 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(jle jle) {
                super(0);
                this.this$0 = jle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.b.R6("cpu_info_part_number", null);
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(jle jle) {
                super(0);
                this.this$0 = jle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.b.R6("cpu_info", null);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m1(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = vp4.f11365a;
            return Boolean.valueOf(CollectionsKt.contains((List) vp4.w.getValue(), an2.a(new a(this.this$0), new b(this.this$0))));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class m2 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "isSuperTextJumpOcrScannerSupported, domestic region, version is low 15.0.2 or meta data not support ";
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "isSuperTextJumpOcrScannerSupported, export region, version is low 16.0.0 or meta data not support";
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "isSuperTextJumpOcrScannerSupported, OcrScanner package is not exit";
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class d extends Lambda implements Function0<String> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "isSuperTextJumpOcrScannerSupported, is supported";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m2(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Integer num;
            Integer num2;
            boolean z = true;
            if (this.this$0.W0() && (!csd.b(36) || (num2 = (Integer) voe.d(y11.f.f(), "document_support_version")) == null || num2.intValue() != 1)) {
                kg8.H("OtherSystemStorage", 3, a.INSTANCE);
            } else if (this.this$0.W0() || (csd.b(37) && (num = (Integer) voe.d(y11.f.f(), "document_support_version_export")) != null && num.intValue() == 1)) {
                if (y11.f.f().length() == 0) {
                    kg8.H("OtherSystemStorage", 3, c.INSTANCE);
                } else {
                    kg8.c("OtherSystemStorage", 3, d.INSTANCE);
                    return Boolean.valueOf(z);
                }
            } else {
                kg8.H("OtherSystemStorage", 3, b.INSTANCE);
            }
            z = false;
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class m3 extends Lambda implements Function0<String> {
        public static final m3 INSTANCE = new m3();

        public m3() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isSupportAilightingRecommend] isSupport:false because don't support flawRecommend";
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class m4 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(jle jle) {
                super(0);
                this.this$0 = jle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.b.R6("cpu_info_part_number", null);
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(jle jle) {
                super(0);
                this.this$0 = jle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.b.R6("cpu_info", null);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m4(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = vp4.f11365a;
            return Boolean.valueOf(CollectionsKt.contains((List) vp4.x.getValue(), an2.a(new a(this.this$0), new b(this.this$0))));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class m5 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Ref.BooleanRef $isFeatureSupport;
            final /* synthetic */ Ref.BooleanRef $isModelSupport;
            final /* synthetic */ String $phoneModel;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, String str) {
                super(0);
                this.$isFeatureSupport = booleanRef;
                this.$isModelSupport = booleanRef2;
                this.$phoneModel = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportLumoWatermark] series-find: isFeatureSupport=" + this.$isFeatureSupport.element + ", isModelSupport=" + this.$isModelSupport.element + ", phoneModel=" + this.$phoneModel;
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ Ref.BooleanRef $isFeatureSupport;
            final /* synthetic */ Ref.BooleanRef $isModelSupport;
            final /* synthetic */ String $phoneModel;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, String str) {
                super(0);
                this.$isFeatureSupport = booleanRef;
                this.$isModelSupport = booleanRef2;
                this.$phoneModel = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportLumoWatermark] series-onePlus: isFeatureSupport=" + this.$isFeatureSupport.element + ", isModelSupport=" + this.$isModelSupport.element + ", phoneModel=" + this.$phoneModel;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m5(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0() {
            return csd.b(35);
        }

        public static final boolean invoke$lambda$1() {
            return csd.b(37);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean f = h01.f();
            String R6 = this.this$0.b.R6("product_series", null);
            if (R6 == null) {
                R6 = "";
            }
            boolean z = true;
            boolean a2 = qyj.a(R6, 1);
            boolean a3 = qyj.a(R6, 2);
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            if (a2) {
                jle jle = this.this$0;
                booleanRef.element = ls7.a(new ls7(jle.f5946a, jle.b, new pr7(3), null, null, 56));
                String R62 = this.this$0.b.R6("phone_model", "");
                booleanRef2.element = !ArraysKt.contains(vp4.b, R62);
                kg8.c("OtherSystemStorage", 3, new a(booleanRef, booleanRef2, R62));
            } else if (a3) {
                jle jle2 = this.this$0;
                booleanRef.element = ls7.a(new ls7(jle2.f5946a, jle2.b, new slc(3), null, null, 56));
                String R63 = this.this$0.b.R6("phone_model", "");
                booleanRef2.element = ArraysKt.contains(vp4.d, R63);
                kg8.c("OtherSystemStorage", 3, new b(booleanRef, booleanRef2, R63));
            }
            if (!f || !booleanRef.element || !booleanRef2.element) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class m6 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m6(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            if (!jle.v2() || !jle.M2()) {
                return false;
            }
            return true;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (!(bi8.f2380a ? ((Boolean) ci8.A1.getValue()).booleanValue() : false)) {
                int I = bi8.I();
                if (I != -1) {
                    if (I != 1) {
                        jle jle = this.this$0;
                        z = ls7.a(new ls7(jle.f5946a, jle.b, new yle(jle), null, null, 56));
                    }
                }
                return Boolean.valueOf(z);
            }
            z = true;
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class m7 extends Lambda implements Function0<Boolean> {
        public static final m7 INSTANCE = new m7();

        public m7() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            long currentTimeMillis = System.currentTimeMillis();
            boolean z = h01.c() && com.oplus.gallery.foundation.hdrtransform.a.b();
            StringBuilder a2 = ddo.a("[isUHdrTransformSupport] isSupport:", z, ", cost time:");
            kg8 kg8 = kg8.f6299a;
            a2.append(System.currentTimeMillis() - currentTimeMillis);
            a2.append(" ms");
            kg8.b("OtherSystemStorage", 3, a2.toString());
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class m8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.app_feature_ai_face_hd_support, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            if (csd.b(36)) {
                Lazy lazy = gbn.f4514a;
                if (gbn.b() && PerformanceLevelUtils.a() == PerformanceLevelUtils.PerformanceLevel.HIGH && !bi8.L() && jle.o(this.this$0)) {
                    z = true;
                    return Boolean.valueOf(z);
                }
            }
            z = false;
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class n0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n0(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = true;
            if (!(bi8.f2380a ? ((Boolean) ci8.u.getValue()).booleanValue() : true) && !this.this$0.k3()) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class n1 extends Lambda implements Function0<Boolean> {
        public static final n1 INSTANCE = new n1();

        public n1() {
            super(0);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:5:0x000f, code lost:
            if (com.oplus.aiunit.vision.fo7.h("debug.gallery.photo.editor.watermark.switcher", false) != false) goto L_0x0011;
         */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke() {
            /*
                r1 = this;
                r1 = 27
                boolean r1 = com.oplus.aiunit.vision.csd.b(r1)
                if (r1 != 0) goto L_0x0011
                java.lang.String r1 = "debug.gallery.photo.editor.watermark.switcher"
                r0 = 0
                boolean r1 = com.oplus.aiunit.vision.fo7.h(r1, r0)
                if (r1 == 0) goto L_0x0012
            L_0x0011:
                r0 = 1
            L_0x0012:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jle.n1.invoke():java.lang.Boolean");
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class n2 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                boolean z = !hd8.a("doc");
                boolean z2 = false;
                boolean z3 = !hd8.a("ppt") && !hd8.a("word");
                if (z || z3) {
                    z2 = true;
                }
                return Boolean.valueOf(!z2);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n2(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            Boolean l6 = jle.b.l6("is_region_cn", false);
            if (l6 != null) {
                return l6.booleanValue();
            }
            return false;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            Context context = jle.f5946a;
            m7a m7a = jle.b;
            u21 u21 = new u21(context, "os.graphic.gallery.supertextv1.convert_doc", true);
            return Boolean.valueOf(ls7.a(new ls7(context, m7a, new gt7(this.this$0), new amb(a.INSTANCE), u21, 32)));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class n3 extends Lambda implements Function0<String> {
        public static final n3 INSTANCE = new n3();

        public n3() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isSupportAilightingRecommend] plugin unavailable";
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class n4 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isAtLeastAndroidU;
            final /* synthetic */ boolean $isSupportEdr;
            final /* synthetic */ boolean $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, boolean z2, boolean z3) {
                super(0);
                this.$it = z;
                this.$isAtLeastAndroidU = z2;
                this.$isSupportEdr = z3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportEdrListener] it is supported edr listener：" + this.$it + ", isAtLeastAndroidU:" + this.$isAtLeastAndroidU + ", isSupportEdr:" + this.$isSupportEdr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n4(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean c = h01.c();
            boolean z = false;
            boolean h = fo7.h((String) this.this$0.H.getValue(), false);
            if (c && h) {
                z = true;
            }
            Boolean valueOf = Boolean.valueOf(z);
            kg8.i("OtherSystemStorage", new a(valueOf.booleanValue(), c, h), 2);
            return valueOf;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class n5 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Ref.BooleanRef $result;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref.BooleanRef booleanRef) {
                super(0);
                this.$result = booleanRef;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportMediaStoreCameraQuickUri] " + this.$result.element;
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ Throwable $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Throwable th) {
                super(0);
                this.$it = th;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return hb5.b(this.$it, new StringBuilder("configList media store camera quick uri is error,"));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n5(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Object obj;
            Unit unit;
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            jle jle = this.this$0;
            try {
                Result.Companion companion = Result.Companion;
                Cursor query = jle.f5946a.getContentResolver().query(MediaStore.Images.Media.getContentUri("external"), new String[]{"_camera_quick_uri"}, null, null);
                if (query != null) {
                    Cursor cursor = query;
                    if (cursor.getColumnIndex("_camera_quick_uri") >= 0) {
                        booleanRef.element = true;
                    }
                    kg8.c("OtherSystemStorage", 3, new a(booleanRef));
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, null);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                obj = Result.m99constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r7 = Result.m102exceptionOrNullimpl(obj);
            if (r7 != null) {
                kg8.s("OtherSystemStorage", 3, null, new b(r7), 4);
            }
            return Boolean.valueOf(booleanRef.element);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class n6 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n6(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0() {
            boolean z;
            if (!csd.b(27)) {
                synchronized (v1c.class) {
                    if (v1c.f11066a) {
                        v1c.a();
                        v1c.f11066a = false;
                    }
                    z = v1c.f;
                }
                if (z) {
                    return false;
                }
            }
            return true;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            Context context = jle.f5946a;
            return Boolean.valueOf(ls7.a(new ls7(context, jle.b, new zle(), null, new u21(context, "os.graphic.gallery.photolistview.senior_picked", true), 40)));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class n7 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$it = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isUltraHdrSupported] OS version is at least 14.0.1：" + this.$it;
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(boolean z) {
                super(0);
                this.$it = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isUltraHdrSupported] OS version is at least 14.0.0：" + this.$it;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Object obj;
            boolean z = false;
            if (csd.b(31)) {
                try {
                    Result.Companion companion = Result.Companion;
                    Class<?> cls = Class.forName("com.oplus.view.OplusEdrUtils");
                    Intrinsics.checkNotNull(cls);
                    Object invoke = cls.getMethod("isUHDRSupport", new Class[0]).invoke(cls, new Object[0]);
                    Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.Boolean");
                    obj = Result.m99constructorimpl(Boolean.valueOf(((Boolean) invoke).booleanValue()));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                if (r0 != null) {
                    q8j.f("EdrUtilsWrapper", "isUHDRSupport failed with exception", r0);
                }
                obj = Boolean.FALSE;
                if (Result.m105isFailureimpl(obj)) {
                }
                z = ((Boolean) obj).booleanValue();
                kg8.i("OtherSystemStorage", new a(z), 2);
            } else if (csd.b(30)) {
                z = fo7.h((String) this.this$0.I.getValue(), false);
                kg8.i("OtherSystemStorage", new b(z), 2);
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class n8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.app_feature_aihd_support, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(((Boolean) new b82().f2253a.getValue()).booleanValue());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0() {
            return !csd.b(34);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            Context context = jle.f5946a;
            return Boolean.valueOf(ls7.a(new ls7(context, jle.b, new bdj(), new amb(a.INSTANCE), new u21(context, "os.graphic.gallery.photoeditor.blurring", true), 32)));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class o0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o0(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            qx2.a aVar = qx2.g;
            jle jle = this.this$0;
            qx2 a2 = aVar.a(jle.f5946a, jle.b);
            a2.b();
            boolean z = false;
            Boolean l6 = a2.b.l6("is_hassel_watermark_supported", false);
            if (l6 != null) {
                z = l6.booleanValue();
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class o1 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o1(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(CollectionsKt.contains((List) vp4.j.getValue(), this.this$0.b.R6("phone_model", "")) || (h01.d() && qyj.a(String.valueOf(this.this$0.b.R6("product_series", null)), 6)));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class o2 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(hd8.a("excel"));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o2(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            Boolean l6 = jle.b.l6("is_region_cn", false);
            if (l6 != null) {
                return l6.booleanValue();
            }
            return false;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            Context context = jle.f5946a;
            m7a m7a = jle.b;
            u21 u21 = new u21(context, "os.graphic.gallery.supertextv1.convert_doc", true);
            return Boolean.valueOf(ls7.a(new ls7(context, m7a, new ht7(this.this$0), new amb(a.INSTANCE), u21, 32)));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class o3 extends Lambda implements Function0<String> {
        public static final o3 INSTANCE = new o3();

        public o3() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isSupportAilightingRecommend] isSupport:false, because don't agree gallery export privacy";
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class o4 extends Lambda implements Function0<String> {
        public static final o4 INSTANCE = new o4();

        public o4() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isSupportFlawRecommend] isSupport:false, because gallery privacy don't agree";
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class o5 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o5(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            int i = bi8.r;
            if (i == 0) {
                z = CollectionsKt.contains((List) vp4.E.getValue(), this.this$0.b.R6("phone_model", ""));
            } else {
                z = true;
                if (i != 1) {
                    z = false;
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class o6 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o6(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (csd.b(30) && Intrinsics.areEqual(this.this$0.b.l6("is_region_cn", false), Boolean.TRUE)) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class o7 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        /* JADX WARNING: Removed duplicated region for block: B:15:0x002c  */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke() {
            /*
                r4 = this;
                com.oplus.aiunit.vision.jle r4 = r4.this$0
                com.oplus.aiunit.vision.m7a r4 = r4.b
                java.lang.String r0 = "is_fbe_version"
                r1 = 0
                java.lang.Boolean r4 = r4.l6(r0, r1)
                if (r4 == 0) goto L_0x0012
                boolean r4 = r4.booleanValue()
                goto L_0x0013
            L_0x0012:
                r4 = r1
            L_0x0013:
                if (r4 != 0) goto L_0x002d
                r4 = 1
                android.os.UserManager r0 = com.oplus.aiunit.vision.lce.f()     // Catch: Exception -> 0x0021
                if (r0 == 0) goto L_0x0029
                boolean r0 = r0.isUserUnlocked()     // Catch: Exception -> 0x0021
                goto L_0x002a
            L_0x0021:
                r0 = move-exception
                java.lang.String r2 = "UserManagerUtils"
                java.lang.String r3 = "isUserUnLocked, can not find class UserManager!"
                com.oplus.aiunit.vision.kg8.o(r2, r3, r0)
            L_0x0029:
                r0 = r4
            L_0x002a:
                if (r0 == 0) goto L_0x002d
                r1 = r4
            L_0x002d:
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jle.o7.invoke():java.lang.Boolean");
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class o8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.sys_feature_support_bright_animation_q, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function0<Boolean> {
        public static final p INSTANCE = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Lazy<Boolean> lazy = ys9.f;
            return Boolean.valueOf(ys9.b.a());
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class p0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(jle jle) {
                super(0);
                this.this$0 = jle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "isHdrBrightenAutoSupported isDolbyBrightenAutoSupported:" + this.this$0.O() + ",isHdrVisionAutoSupported：" + this.this$0.g0();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p0(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            kg8.H("OtherSystemStorage", 3, new a(this.this$0));
            return Boolean.valueOf(this.this$0.O() || this.this$0.g0());
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class p1 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p1(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0039, code lost:
            if (r2 != false) goto L_0x003b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0041, code lost:
            if (com.oplus.aiunit.vision.csd.b(30) == false) goto L_0x0044;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
            return true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:8:0x001f, code lost:
            if (r0 == false) goto L_0x0021;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static final boolean invoke$lambda$0(com.oplus.aiunit.vision.jle r2) {
            /*
                java.lang.String r0 = "this$0"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                boolean r0 = r2.q0()
                r1 = 1
                if (r0 == 0) goto L_0x0021
                boolean r0 = com.oplus.aiunit.vision.bi8.f2380a
                if (r0 == 0) goto L_0x001e
                kotlin.Lazy r0 = com.oplus.aiunit.vision.ci8.o
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                goto L_0x001f
            L_0x001e:
                r0 = r1
            L_0x001f:
                if (r0 != 0) goto L_0x003b
            L_0x0021:
                boolean r2 = r2.k3()
                if (r2 == 0) goto L_0x0044
                boolean r2 = com.oplus.aiunit.vision.bi8.f2380a
                if (r2 == 0) goto L_0x0038
                kotlin.Lazy r2 = com.oplus.aiunit.vision.ci8.p
                java.lang.Object r2 = r2.getValue()
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                goto L_0x0039
            L_0x0038:
                r2 = r1
            L_0x0039:
                if (r2 == 0) goto L_0x0044
            L_0x003b:
                r2 = 30
                boolean r2 = com.oplus.aiunit.vision.csd.b(r2)
                if (r2 == 0) goto L_0x0044
                goto L_0x0045
            L_0x0044:
                r1 = 0
            L_0x0045:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jle.p1.invoke$lambda$0(com.oplus.aiunit.vision.jle):boolean");
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            Context context = jle.f5946a;
            return Boolean.valueOf(ls7.a(new ls7(context, jle.b, new vi7(this.this$0, 1), null, new u21(context, "os.graphic.gallery.photoeditor.local_hdr", true), 40)));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class p2 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(hd8.a("ppt"));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p2(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            Boolean l6 = jle.b.l6("is_region_cn", false);
            if (l6 != null) {
                return l6.booleanValue();
            }
            return false;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            Context context = jle.f5946a;
            m7a m7a = jle.b;
            u21 u21 = new u21(context, "os.graphic.gallery.supertextv1.convert_doc", true);
            return Boolean.valueOf(ls7.a(new ls7(context, m7a, new it7(this.this$0), new amb(a.INSTANCE), u21, 32)));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class p3 extends Lambda implements Function0<String> {
        public static final p3 INSTANCE = new p3();

        public p3() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isSupportAilightingRecommend] isSupport:true";
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class p4 extends Lambda implements Function0<String> {
        public static final p4 INSTANCE = new p4();

        public p4() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isSupportFlawRecommend] isSupport:false, because network permission don't agree";
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class p5 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p5(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            int i = bi8.s;
            if (i == 0) {
                z = CollectionsKt.contains((List) vp4.E.getValue(), this.this$0.b.R6("phone_model", ""));
            } else {
                z = true;
                if (i != 1) {
                    z = false;
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class p6 extends Lambda implements Function0<Boolean> {
        public static final p6 INSTANCE = new p6();

        public p6() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class p7 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.app_feature_aihd_url, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class p8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.app_feature_border_caption_support, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            qx2.a aVar = qx2.g;
            jle jle = this.this$0;
            qx2 a2 = aVar.a(jle.f5946a, jle.b);
            a2.b();
            boolean z = false;
            Boolean l6 = a2.b.l6("is_camera_config_watermark_new", false);
            if (l6 != null) {
                z = l6.booleanValue();
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class q0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $this_apply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$this_apply = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "isHdrVisionAutoSupported hdr vision feature:" + this.$this_apply;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q0(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            if (csd.b(37)) {
                jle jle = this.this$0;
                boolean a2 = fhe.a(jle.f5946a, (String) jle.K.getValue());
                kg8.H("OtherSystemStorage", 3, new a(a2));
                if (a2) {
                    z = true;
                    return Boolean.valueOf(z);
                }
            }
            z = false;
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class q1 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q1(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(((Boolean) this.this$0.S0.getValue()).booleanValue() || ((Boolean) this.this$0.T0.getValue()).booleanValue());
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class q2 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(hd8.a("word"));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q2(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            Boolean l6 = jle.b.l6("is_region_cn", false);
            if (l6 != null) {
                return l6.booleanValue();
            }
            return false;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            Context context = jle.f5946a;
            m7a m7a = jle.b;
            u21 u21 = new u21(context, "os.graphic.gallery.supertextv1.convert_doc", true);
            return Boolean.valueOf(ls7.a(new ls7(context, m7a, new jt7(this.this$0), new amb(a.INSTANCE), u21, 32)));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class q3 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q3(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            String str = (String) this.this$0.J.getValue();
            return Boolean.valueOf(jle.m(jle, jle.f5946a, (String) jle.J.getValue()));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class q4 extends Lambda implements Function0<String> {
        public static final q4 INSTANCE = new q4();

        public q4() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isSupportFlawRecommend] plugin unavailable";
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class q5 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q5(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0() {
            return csd.b(33);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            int I = bi8.I();
            if (I != -1) {
                z = true;
                if (I != 1) {
                    jle jle = this.this$0;
                    Context context = jle.f5946a;
                    z = ls7.a(new ls7(context, jle.b, new vr7(3), null, new fv0(context), 40));
                    kg8.A("OtherSystemStorage", "isSupportOLive=" + z);
                }
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class q6 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q6(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.g3() || (this.this$0.W() && !this.this$0.X()));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class q7 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.sys_feature_optimize_q, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class q8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.property_persist_sys_feature_support_edrlistener, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $this_apply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$this_apply = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "isCameraJpegExifThumbnailSupported:" + this.$this_apply;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            qx2.a aVar = qx2.g;
            jle jle = this.this$0;
            qx2 a2 = aVar.a(jle.f5946a, jle.b);
            a2.b();
            boolean z = false;
            Boolean l6 = a2.b.l6("is_camera_jpeg_exif_thumbnail_supported", false);
            if (l6 != null) {
                z = l6.booleanValue();
            }
            Boolean valueOf = Boolean.valueOf(z);
            kg8.i("OtherSystemStorage", new a(valueOf.booleanValue()), 2);
            return valueOf;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class r0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r0(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            int i;
            if (!this.this$0.e0()) {
                if (csd.b(30)) {
                    i = vx6.j();
                    sum.a("supportHdrVisionVersion success, version：", i, "OtherSystemStorage", null);
                } else {
                    i = -1;
                }
                if (i <= 0) {
                    z = false;
                    return Boolean.valueOf(z);
                }
            }
            z = true;
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class r1 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r1(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if ((bi8.f2380a ? ((Boolean) ci8.e3.getValue()).booleanValue() : false) || ((Boolean) this.this$0.E0.getValue()).booleanValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class r2 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r2(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            if (!jle.W0() || (!((Boolean) jle.T.getValue()).booleanValue() && !OcrCompatUtil.isOcr1Supported(jle.f5946a, NetworkMonitor.d))) {
                return false;
            }
            return true;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            Context context = jle.f5946a;
            return Boolean.valueOf(ls7.a(new ls7(context, jle.b, new kt7(this.this$0), null, new u21(context, "os.graphic.gallery.supertextv1.ocr", true), 40)));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class r3 extends Lambda implements Function0<String> {
        public static final r3 INSTANCE = new r3();

        public r3() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isSupportAndesSearch, debug, search mode=" + yij.f12569a;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class r4 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "isSupportGoogleCloudLocal, start";
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(boolean z) {
                super(0);
                this.$it = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "isSupportGoogleCloudLocal=" + this.$it;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r4(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            Intrinsics.checkNotNullParameter(jle, "this$0");
            StringBuilder sb = new StringBuilder("isSupportGoogleCloudLocal regionmark[");
            sb.append(jle.b.R6("region_mark", null));
            sb.append("], TU-");
            m7a m7a = jle.b;
            sb.append(m7a.l6("is_region_turkey", false));
            sb.append(", RU-");
            sb.append(m7a.l6("is_region_russia", false));
            sb.append(", BE-");
            sb.append(m7a.l6("is_region_belarus", false));
            kg8.e("OtherSystemStorage", sb.toString(), null);
            Boolean l6 = m7a.l6("is_region_cn", false);
            if (l6 == null || l6.booleanValue()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                return false;
            }
            Boolean l62 = m7a.l6("is_region_turkey", false);
            if (l62 == null || l62.booleanValue()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                return false;
            }
            Boolean l63 = m7a.l6("is_region_russia", false);
            if (l63 == null || l63.booleanValue()) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (!z3) {
                return false;
            }
            Boolean l64 = m7a.l6("is_region_belarus", false);
            if (l64 == null || l64.booleanValue()) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (z4) {
                return true;
            }
            return false;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            if (bi8.f2380a ? ((Boolean) ci8.X.getValue()).booleanValue() : false) {
                return Boolean.TRUE;
            }
            kg8.z("OtherSystemStorage", null, a.INSTANCE);
            jle jle = this.this$0;
            Boolean valueOf = Boolean.valueOf(ls7.a(new ls7(jle.f5946a, jle.b, new xrd(jle), null, null, 56)));
            kg8.z("OtherSystemStorage", null, new b(valueOf.booleanValue()));
            return valueOf;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class r5 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isSupOcrSer;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$isSupOcrSer = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportOcrService] isSupportOcrService=" + this.$isSupOcrSer;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r5(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (this.this$0.f5946a.getPackageManager().queryIntentServices(new Intent((String) y11.a.g.getValue()), 0).size() > 0) {
                z = true;
            }
            kg8.i("OtherSystemStorage", new a(z), 2);
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class r6 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r6(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.X2() && this.this$0.W0());
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class r7 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.sys_feature_cmcc_version_name_q, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class r8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.feature_support_hight_brightness, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class s extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            qx2.a aVar = qx2.g;
            jle jle = this.this$0;
            qx2 a2 = aVar.a(jle.f5946a, jle.b);
            a2.b();
            boolean z = false;
            Boolean l6 = a2.b.l6("is_camera_review_rotate_supported", false);
            if (l6 != null && !l6.booleanValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class s0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s0(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bi8.w() && IPUClient.b(this.this$0.f5946a, IPUClient.IPUFeature.FRONT_BLUR));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class s1 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(((Boolean) new h83().b.getValue()).booleanValue());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s1(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            boolean z = false;
            Boolean l6 = jle.b.l6("is_single_codec_device", false);
            if (l6 != null) {
                z = l6.booleanValue();
            }
            nl.f("isPresentationCastSupported isSingleCodecDevice=", z, "OtherSystemStorage", null);
            return !z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            if (h83.c) {
                z = true;
            } else {
                jle jle = this.this$0;
                z = ls7.a(new ls7(jle.f5946a, jle.b, new dt7(jle), new amb(a.INSTANCE), null, 48));
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.config.storage.OtherSystemStorage$isSuperTextV2Supported$1", f = "OtherSystemStorage.kt", i = {}, l = {692}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class s2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.config.storage.OtherSystemStorage$isSuperTextV2Supported$1$1", f = "OtherSystemStorage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(jle jle, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = jle;
            }

            /* JADX WARNING: Removed duplicated region for block: B:25:0x0073  */
            /* JADX WARNING: Removed duplicated region for block: B:28:0x007f  */
            /* JADX WARNING: Removed duplicated region for block: B:31:0x0084  */
            /* JADX WARNING: Removed duplicated region for block: B:32:0x0089  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public static final boolean invokeSuspend$lambda$3(kotlinx.coroutines.CoroutineScope r8, com.oplus.aiunit.vision.jle r9) {
                /*
                    java.lang.String r8 = "OtherSystemStorage"
                    java.lang.String r0 = "isSuperTextV2Supported = "
                    java.lang.String r1 = "isSupportSuperText = "
                    r2 = 0
                    r3 = 1
                    r4 = 0
                    kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch: all -> 0x0062
                    android.content.Context r5 = r9.f5946a     // Catch: all -> 0x0062
                    boolean r5 = com.oplus.aiunit.vision.ibn.a(r5)     // Catch: all -> 0x0062
                    java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: all -> 0x0062
                    r6.<init>(r1)     // Catch: all -> 0x0062
                    r6.append(r5)     // Catch: all -> 0x0062
                    java.lang.String r1 = r6.toString()     // Catch: all -> 0x0062
                    com.oplus.aiunit.vision.kg8.e(r8, r1, r4)     // Catch: all -> 0x0062
                    if (r5 == 0) goto L_0x0058
                    int r1 = com.oplus.aiunit.vision.ibn.f5438a     // Catch: all -> 0x0062
                    r5 = -1
                    if (r1 != r5) goto L_0x003e
                    java.lang.String r1 = "android.widget.OplusSuperTextHelper"
                    java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: Exception -> 0x003b, all -> 0x0062
                    java.lang.String r5 = "startInsertionActionMode"
                    java.lang.Class[] r6 = new java.lang.Class[r3]     // Catch: Exception -> 0x003b, all -> 0x0062
                    java.lang.Class<android.widget.TextView> r7 = android.widget.TextView.class
                    r6[r2] = r7     // Catch: Exception -> 0x003b, all -> 0x0062
                    r1.getMethod(r5, r6)     // Catch: Exception -> 0x003b, all -> 0x0062
                    r1 = r3
                    goto L_0x003c
                L_0x003b:
                    r1 = r2
                L_0x003c:
                    com.oplus.aiunit.vision.ibn.f5438a = r1     // Catch: all -> 0x0062
                L_0x003e:
                    int r1 = com.oplus.aiunit.vision.ibn.f5438a     // Catch: all -> 0x0062
                    if (r1 != r3) goto L_0x0044
                    r1 = r3
                    goto L_0x0045
                L_0x0044:
                    r1 = r2
                L_0x0045:
                    java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: all -> 0x0062
                    r5.<init>(r0)     // Catch: all -> 0x0062
                    r5.append(r1)     // Catch: all -> 0x0062
                    java.lang.String r0 = r5.toString()     // Catch: all -> 0x0062
                    com.oplus.aiunit.vision.kg8.e(r8, r0, r4)     // Catch: all -> 0x0062
                    if (r1 == 0) goto L_0x0058
                    r0 = r3
                    goto L_0x0059
                L_0x0058:
                    r0 = r2
                L_0x0059:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: all -> 0x0062
                    java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)     // Catch: all -> 0x0062
                    goto L_0x006d
                L_0x0062:
                    r0 = move-exception
                    kotlin.Result$Companion r1 = kotlin.Result.Companion
                    java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
                    java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)
                L_0x006d:
                    java.lang.Throwable r1 = kotlin.Result.m102exceptionOrNullimpl(r0)
                    if (r1 == 0) goto L_0x0078
                    java.lang.String r1 = "isSupportSuperText: permission denied."
                    com.oplus.aiunit.vision.kg8.K(r8, r1, r4)
                L_0x0078:
                    boolean r8 = kotlin.Result.m105isFailureimpl(r0)
                    if (r8 == 0) goto L_0x007f
                    goto L_0x0080
                L_0x007f:
                    r4 = r0
                L_0x0080:
                    java.lang.Boolean r4 = (java.lang.Boolean) r4
                    if (r4 == 0) goto L_0x0089
                    boolean r8 = r4.booleanValue()
                    goto L_0x008a
                L_0x0089:
                    r8 = r2
                L_0x008a:
                    if (r8 == 0) goto L_0x0093
                    boolean r8 = r9.W0()
                    if (r8 == 0) goto L_0x0093
                    r2 = r3
                L_0x0093:
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jle.s2.a.invokeSuspend$lambda$3(kotlinx.coroutines.CoroutineScope, com.oplus.aiunit.vision.jle):boolean");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.this$0, continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    jle jle = this.this$0;
                    Context context = jle.f5946a;
                    jle.Q = Boxing.boxBoolean(ls7.a(new ls7(context, jle.b, new tle((CoroutineScope) this.L$0, this.this$0), null, new u21(context, "os.graphic.gallery.supertextv2", true), 40)));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s2(jle jle, Continuation<? super s2> continuation) {
            super(2, continuation);
            this.this$0 = jle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new s2(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = new a(this.this$0, null);
                this.label = 1;
                if (TimeoutKt.withTimeout(3000, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((s2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class s3 extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $andesSearchFeature;
        final /* synthetic */ boolean $isAndesSearchEnabled;
        final /* synthetic */ boolean $isMatchCN;
        final /* synthetic */ boolean $isOsVersionEnabled;
        final /* synthetic */ boolean $isSupportAndesSearch;
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s3(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, jle jle) {
            super(0);
            this.$isSupportAndesSearch = z;
            this.$andesSearchFeature = z2;
            this.$isOsVersionEnabled = z3;
            this.$isMatchCN = z4;
            this.$isAndesSearchEnabled = z5;
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isSupportAndesSearch, result=" + this.$isSupportAndesSearch + ", andesSearchFeature=" + this.$andesSearchFeature + ", isOsVersionEnabled=" + this.$isOsVersionEnabled + ", isMatchCN=" + this.$isMatchCN + ", isAndesSearchEnabled=" + this.$isAndesSearchEnabled + ", isProductLight=" + this.this$0.O0();
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class s4 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $this_apply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$this_apply = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportGoogleLens] isSupport:" + this.$this_apply;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s4(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0029, code lost:
            if (kotlin.text.StringsKt__StringsKt.contains$default(r0, r4, false, 2, (java.lang.Object) null) != false) goto L_0x002d;
         */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke() {
            /*
                r4 = this;
                java.lang.String r0 = "ro.com.google.lens.oem_image_package"
                java.lang.String r0 = com.oplus.aiunit.vision.fo7.e(r0)
                com.oplus.aiunit.vision.jle r4 = r4.this$0
                android.content.Context r4 = r4.f5946a
                java.lang.String r4 = r4.getPackageName()
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L_0x001c
                int r3 = r0.length()
                if (r3 != 0) goto L_0x001a
                goto L_0x001c
            L_0x001a:
                r3 = r2
                goto L_0x001d
            L_0x001c:
                r3 = r1
            L_0x001d:
                if (r3 != 0) goto L_0x002c
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
                boolean r4 = kotlin.text.StringsKt.e(r0, r4)
                if (r4 == 0) goto L_0x002c
                goto L_0x002d
            L_0x002c:
                r1 = r2
            L_0x002d:
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
                boolean r0 = r4.booleanValue()
                com.oplus.aiunit.vision.jle$s4$a r1 = new com.oplus.aiunit.vision.jle$s4$a
                r1.<init>(r0)
                java.lang.String r0 = "OtherSystemStorage"
                r2 = 3
                com.oplus.aiunit.vision.kg8.c(r0, r2, r1)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jle.s4.invoke():java.lang.Boolean");
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class s5 extends Lambda implements Function0<Boolean> {
        public static final s5 INSTANCE = new s5();

        public s5() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            if (bi8.f2380a ? ((Boolean) ci8.e2.getValue()).booleanValue() : false) {
                z = true;
            } else {
                z = csd.b(33);
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class s6 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s6(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0048, code lost:
            if ((com.oplus.aiunit.vision.bi8.f2380a ? ((java.lang.Boolean) com.oplus.aiunit.vision.ci8.q0.getValue()).booleanValue() : false) != false) goto L_0x004a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:5:0x0018, code lost:
            if (r0.y((java.lang.String) r0.z.getValue()) == false) goto L_0x001a;
         */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke() {
            /*
                r2 = this;
                com.oplus.aiunit.vision.jle r0 = r2.this$0
                java.lang.String r1 = "android.hardware.strongbox_keystore"
                boolean r0 = r0.y(r1)
                if (r0 == 0) goto L_0x001a
                com.oplus.aiunit.vision.jle r0 = r2.this$0
                kotlin.Lazy r1 = r0.z
                java.lang.Object r1 = r1.getValue()
                java.lang.String r1 = (java.lang.String) r1
                boolean r0 = r0.y(r1)
                if (r0 != 0) goto L_0x004a
            L_0x001a:
                com.oplus.aiunit.vision.jle r2 = r2.this$0
                kotlin.Lazy r0 = r2.y
                java.lang.Object r0 = r0.getValue()
                java.lang.String r0 = (java.lang.String) r0
                boolean r2 = r2.y(r0)
                if (r2 == 0) goto L_0x0035
                java.lang.String r2 = "com.oplus.encryption"
                java.lang.String r0 = "support_se_chip"
                boolean r2 = com.oplus.aiunit.vision.voe.b(r2, r0)
                if (r2 != 0) goto L_0x004a
            L_0x0035:
                boolean r2 = com.oplus.aiunit.vision.bi8.f2380a
                r0 = 0
                if (r2 == 0) goto L_0x0047
                kotlin.Lazy r2 = com.oplus.aiunit.vision.ci8.q0
                java.lang.Object r2 = r2.getValue()
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                goto L_0x0048
            L_0x0047:
                r2 = r0
            L_0x0048:
                if (r2 == 0) goto L_0x004b
            L_0x004a:
                r0 = 1
            L_0x004b:
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jle.s6.invoke():java.lang.Boolean");
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class s7 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.sys_feature_cmcc_version_name_r, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class s8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.sys_oplus_feature_lhdr_only_dimming, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class t extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $this_apply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$this_apply = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "isCameraProxdrSuppoted:" + this.$this_apply;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            qx2.a aVar = qx2.g;
            jle jle = this.this$0;
            qx2 a2 = aVar.a(jle.f5946a, jle.b);
            a2.b();
            boolean z = false;
            Boolean l6 = a2.b.l6("is_camera_proxdr_supported", false);
            if (l6 != null) {
                z = l6.booleanValue();
            }
            Boolean valueOf = Boolean.valueOf(z);
            kg8.i("OtherSystemStorage", new a(valueOf.booleanValue()), 2);
            return valueOf;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class t0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t0(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bi8.w() && IPUClient.b(this.this$0.f5946a, IPUClient.IPUFeature.BACK_BLUR));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class t1 extends Lambda implements Function0<Boolean> {
        public static final t1 INSTANCE = new t1();

        public t1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(lce.g());
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class t2 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(jle jle) {
                super(0);
                this.this$0 = jle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.b.R6("cpu_info_part_number", null);
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(jle jle) {
                super(0);
                this.this$0 = jle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.b.R6("cpu_info", null);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t2(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = vp4.f11365a;
            return Boolean.valueOf(CollectionsKt.contains((List) vp4.I.getValue(), an2.a(new a(this.this$0), new b(this.this$0))));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class t3 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ boolean $isAndesSearchEnabled;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t3(boolean z) {
            super(0);
            this.$isAndesSearchEnabled = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.$isAndesSearchEnabled);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class t4 extends Lambda implements Function0<String> {
        public static final t4 INSTANCE = new t4();

        public t4() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isSupportGooglePassScan] is support from debug command";
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class t5 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t5(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            if (!csd.b(34) || !qyj.a(String.valueOf(jle.b.R6("product_series", null)), 1, 6, 2, 14)) {
                return false;
            }
            return true;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            int intValue = bi8.f2380a ? ((Number) ci8.X0.getValue()).intValue() : 0;
            if (intValue != -1) {
                z = true;
                if (intValue != 1) {
                    jle jle = this.this$0;
                    z = ls7.a(new ls7(jle.f5946a, jle.b, new tg0(jle, 5), null, null, 56));
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class t6 extends Lambda implements Function0<Boolean> {
        public static final t6 INSTANCE = new t6();

        public t6() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(csd.b(34));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class t7 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.sys_feature_camera_brighten_uniformity, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class t8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.oplus_secure_nfc_ese, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class u extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0() {
            boolean z;
            boolean z2;
            Boolean bool = (Boolean) voe.d("com.oplus.cast", "self_adaption_relay_enable");
            if (bool != null) {
                z = bool.booleanValue();
            } else {
                z = false;
            }
            Boolean bool2 = (Boolean) voe.d(SynergyClientBuilder.OPSYNERGY_PACKAGE_NAME_NEW, "self_adaption_relay_enable");
            if (bool2 != null) {
                z2 = bool2.booleanValue();
            } else {
                z2 = false;
            }
            if (!z || !z2) {
                return false;
            }
            return true;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            Context context = jle.f5946a;
            return Boolean.valueOf(ls7.a(new ls7(context, jle.b, new qle(), null, new u21(context, "os.graphic.gallery.photoview.heycast", true), 40)));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class u0 extends Lambda implements Function0<Boolean> {
        public static final u0 INSTANCE = new u0();

        public u0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bi8.w());
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class u1 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u1(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            boolean z;
            Boolean bool;
            Intrinsics.checkNotNullParameter(jle, "this$0");
            if (!csd.b(26)) {
                return false;
            }
            Context context = jle.f5946a;
            if (true && true) {
                z = true;
            } else {
                z = false;
            }
            Intrinsics.checkNotNullParameter(context, "context");
            if (!AppFeatureProviderUtils.e(context.getContentResolver(), "com.oplus.stdsp.stdpps_enabled")) {
                bool = Boolean.valueOf(z);
            } else {
                bool = Boolean.valueOf(AppFeatureProviderUtils.a(context.getContentResolver(), "com.oplus.stdsp.stdpps_enabled", false));
            }
            if (!Intrinsics.areEqual(bool, Boolean.TRUE) || jle.O0()) {
                return false;
            }
            return true;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            Context context = jle.f5946a;
            return Boolean.valueOf(ls7.a(new ls7(context, jle.b, new et7(this.this$0), null, new u21(context, "os.graphic.gallery.photoeditor.mosaic.privacy_protection_assistant", true), 40)));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class u2 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u2(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$1(jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            if (csd.b(37) && h01.e()) {
                boolean a2 = qyj.a(String.valueOf(jle.b.R6("product_series", "")), 1, 2);
                u4c.a("[isSupport200MEdit] isSupport: ", a2, "OtherSystemStorage", 3);
                if (a2) {
                    return true;
                }
            }
            return false;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            if (bi8.f2380a ? ((Boolean) ci8.y3.getValue()).booleanValue() : false) {
                kg8.b("OtherSystemStorage", 3, "[isSupport200MEdit] debug switch open.");
                z = true;
            } else {
                jle jle = this.this$0;
                z = ls7.a(new ls7(jle.f5946a, jle.b, new co(jle), null, null, 56));
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class u3 extends Lambda implements Function0<Boolean> {
        public static final u3 INSTANCE = new u3();

        public u3() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(csd.b(29));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class u4 extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u4(boolean z, jle jle) {
            super(0);
            this.$it = z;
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[isSupportGooglePassScan] support:");
            sb.append(this.$it);
            sb.append("， osVersion:");
            sb.append(csd.a());
            sb.append(",is_oneplus_brand:");
            boolean z = false;
            Boolean l6 = this.this$0.b.l6("is_oneplus_brand", false);
            if (l6 != null) {
                z = l6.booleanValue();
            }
            sb.append(z);
            sb.append("export:");
            sb.append(!this.this$0.Q());
            return sb.toString();
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class u5 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isDebugOn;
            final /* synthetic */ boolean $isFeatureSupport;
            final /* synthetic */ boolean $isSupport;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, boolean z2, boolean z3) {
                super(0);
                this.$isSupport = z;
                this.$isDebugOn = z2;
                this.$isFeatureSupport = z3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[isSupportOliveExtractUhdrFrame] result: ");
                sb.append(this.$isSupport);
                sb.append(" (isDebugOn: ");
                sb.append(this.$isDebugOn);
                sb.append(", isFeatureSupport: ");
                return lg2.c(sb, this.$isFeatureSupport, ')');
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u5(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            boolean booleanValue = bi8.f2380a ? ((Boolean) ci8.x2.getValue()).booleanValue() : false;
            boolean booleanValue2 = ((Boolean) this.this$0.G3.getValue()).booleanValue();
            if (booleanValue || booleanValue2) {
                z = true;
            }
            kg8.c("OtherSystemStorage", 3, new a(z, booleanValue, booleanValue2));
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class u6 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u6(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            if (!csd.b(34) || !Intrinsics.areEqual(jle.b.l6("is_region_cn", false), Boolean.TRUE)) {
                return false;
            }
            return true;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            Boolean valueOf = Boolean.valueOf(ls7.a(new ls7(jle.f5946a, jle.b, new p2i(jle), null, null, 56)));
            boolean booleanValue = valueOf.booleanValue();
            kg8.A("OtherSystemStorage", "isSupportSystemSettingSearch=" + booleanValue);
            return valueOf;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class u7 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.attr_children_mode_on, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class u8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.app_feature_rm_ai_deblur_support, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class v extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (Settings.Global.getInt(this.this$0.f5946a.getContentResolver(), (String) this.this$0.m.getValue(), 0) == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class v0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v0(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(!this.this$0.Q0());
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class v1 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v1(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            boolean z2 = false;
            if (((Boolean) this.this$0.a1.getValue()).booleanValue()) {
                if (bi8.f2380a ? ((Boolean) ci8.m0.getValue()).booleanValue() : false) {
                    z = true;
                } else {
                    z = Intrinsics.areEqual(this.this$0.b.l6("is_region_cn", false), Boolean.TRUE);
                }
                if (z) {
                    z2 = true;
                }
            }
            return Boolean.valueOf(z2);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class v2 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(jle jle) {
                super(0);
                this.this$0 = jle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.b.R6("cpu_info_part_number", null);
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(jle jle) {
                super(0);
                this.this$0 = jle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.b.R6("cpu_info", null);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v2(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = vp4.f11365a;
            return Boolean.valueOf(CollectionsKt.contains((List) vp4.v.getValue(), an2.a(new a(this.this$0), new b(this.this$0))));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class v3 extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v3(boolean z, jle jle) {
            super(0);
            this.$it = z;
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isSupportAutoCorrection] support:" + this.$it + "， osVersion:" + csd.a() + ",product_series:" + this.this$0.b.R6("product_series", null);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class v4 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(((Boolean) new wf9().f11673a.getValue()).booleanValue());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v4(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0() {
            return csd.b(31);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            int A = bi8.A();
            if (A != -1) {
                z = true;
                if (A != 1) {
                    jle jle = this.this$0;
                    Context context = jle.f5946a;
                    z = ls7.a(new ls7(context, jle.b, new l85(), new amb(a.INSTANCE), new u21(context, "os.graphic.gallery.photoview.group_photo", true), 32));
                }
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class v5 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v5(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0() {
            if (!csd.b(34) || !h01.f() || (PerformanceLevelUtils.a() != PerformanceLevelUtils.PerformanceLevel.MIDDLE && PerformanceLevelUtils.a() != PerformanceLevelUtils.PerformanceLevel.HIGH)) {
                return false;
            }
            return true;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            int intValue = bi8.f2380a ? ((Number) ci8.w2.getValue()).intValue() : 0;
            if (intValue != -1) {
                z = true;
                if (intValue != 1) {
                    jle jle = this.this$0;
                    z = ls7.a(new ls7(jle.f5946a, jle.b, new pch(3), null, null, 56));
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class v6 extends Lambda implements Function0<Boolean> {
        public static final v6 INSTANCE = new v6();

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isOS1600;
            final /* synthetic */ boolean $isSupport;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, boolean z2) {
                super(0);
                this.$isSupport = z;
                this.$isOS1600 = z2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportThemeClassify] result: " + this.$isSupport + ", isOS16.0.0:" + this.$isOS1600;
            }
        }

        public v6() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            boolean z2 = true;
            if (!fo7.h("debug.gallery.theme_classify", false)) {
                boolean b = csd.b(37);
                if (b && !Flags.coloros1600ConfidentialOdc()) {
                    z = true;
                }
                kg8.c("OtherSystemStorage", 3, new a(z, b));
                z2 = z;
            }
            return Boolean.valueOf(z2);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class v7 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.sys_feature_display_support_wcg_v2, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class v8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.oplus_hardware_secure_element_ese2, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class w extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            qx2.a aVar = qx2.g;
            jle jle = this.this$0;
            qx2 a2 = aVar.a(jle.f5946a, jle.b);
            a2.b();
            boolean z = false;
            Boolean l6 = a2.b.l6("is_color_watermark_supported", false);
            if (l6 != null) {
                z = l6.booleanValue();
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class w0 extends Lambda implements Function0<Boolean> {
        public static final w0 INSTANCE = new w0();

        public w0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = true;
            if (bi8.f2380a ? ((Boolean) ci8.E0.getValue()).booleanValue() : false) {
                kg8.e("OtherSystemStorage", "[isInteractiveSegmentSupport] isInteractiveSegmentSupport from debug value is true", null);
            } else {
                Object c = po3.c(po3.f8587a, "module_ai_eliminate", "boolean_is_interactive_segment_support", null, 12);
                Boolean bool = c instanceof Boolean ? (Boolean) c : null;
                kg8.e("AiEliminateSwitcherManager", "[isInteractiveSegmentSupport] isCloudSupport:" + bool, null);
                if (bool != null) {
                    z = bool.booleanValue();
                }
                nl.f("[isInteractiveSegmentSupport] isSupport = ", z, "OtherSystemStorage", null);
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class w1 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w1(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            kg8.b("OtherSystemStorage", 3, "isProductLightLow == " + this.this$0.Q0() + " isProductLightHigh == " + this.this$0.P0());
            return Boolean.valueOf(this.this$0.Q0() || this.this$0.P0());
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class w2 extends Lambda implements Function0<String> {
        public static final w2 INSTANCE = new w2();

        public w2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isSupportAIBestTakeRecommend] isSupport:false, because gallery privacy don't agree";
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class w3 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "isSupportBeautyEntrance: false";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w3(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = true;
            if (bi8.c0() >= 37) {
                z = ((Boolean) this.this$0.w1.getValue()).booleanValue();
            }
            if (!z) {
                kg8.s("OtherSystemStorage", 3, null, a.INSTANCE, 4);
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class w4 extends Lambda implements Function0<Boolean> {
        public static final w4 INSTANCE = new w4();

        public w4() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = jle.Q3;
            for (int i = 0; i < 4; i++) {
                Intrinsics.areEqual(Build.HARDWARE, strArr[i]);
            }
            return Boolean.TRUE;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class w5 extends Lambda implements Function0<Boolean> {
        public static final w5 INSTANCE = new w5();

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$it = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "isSupportOLiveHdrVideo=" + this.$it;
            }
        }

        public w5() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if ((bi8.f2380a ? ((Number) ci8.U0.getValue()).intValue() : 0) != -1) {
                z = true;
            }
            Boolean valueOf = Boolean.valueOf(z);
            kg8.c("OtherSystemStorage", 3, new a(valueOf.booleanValue()));
            return valueOf;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class w6 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w6(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(!((Boolean) this.this$0.P2.getValue()).booleanValue() && !((Boolean) this.this$0.Q2.getValue()).booleanValue());
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class w7 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.sys_feature_dolby_vision_support, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class w8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.property_persist_sys_feature_support_uhdr, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class x extends Lambda implements Function0<Boolean> {
        public static final x INSTANCE = new x();

        public x() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(as4.b());
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class x0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x0(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            int j = fo7.j("persist.sys.oplus.anim_level", 0);
            jle jle = this.this$0;
            if (jle.n(jle, jle.f5946a, "oplus.software.adaptive_smooth_animation", "oplus.software.adaptive_smooth_animation") && (j == 4 || j == 3)) {
                z = true;
            }
            Boolean valueOf = Boolean.valueOf(z);
            nl.f("isLightOsAnimLevel: ", valueOf.booleanValue(), "OtherSystemStorage", null);
            return valueOf;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class x1 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x1(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            return Boolean.valueOf(jle.n(jle, jle.f5946a, (String) jle.D.getValue(), (String) this.this$0.D.getValue()));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class x2 extends Lambda implements Function0<String> {
        public static final x2 INSTANCE = new x2();

        public x2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isSupportAIBestTakeRecommend] isSupport:false, because network permission don't agree";
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class x3 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x3(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            if (bi8.f2380a ? ((Boolean) ci8.W.getValue()).booleanValue() : false) {
                z = true;
            } else {
                jle jle = this.this$0;
                String str = (String) this.this$0.E.getValue();
                z = jle.m(jle, jle.f5946a, (String) jle.E.getValue());
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class x4 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $this_apply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$this_apply = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "isSupportHasselDevice:" + this.$this_apply;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x4(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            qx2.a aVar = qx2.g;
            jle jle = this.this$0;
            qx2 a2 = aVar.a(jle.f5946a, jle.b);
            a2.b();
            boolean z = false;
            Boolean l6 = a2.b.l6("is_support_hassel_device", false);
            if (l6 != null) {
                z = l6.booleanValue();
            }
            Boolean valueOf = Boolean.valueOf(z);
            kg8.i("OtherSystemStorage", new a(valueOf.booleanValue()), 2);
            return valueOf;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class x5 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x5(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0() {
            return csd.b(34);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            int I = bi8.I();
            if (I != -1) {
                z = true;
                if (I != 1) {
                    jle jle = this.this$0;
                    Context context = jle.f5946a;
                    z = ls7.a(new ls7(context, jle.b, new wch(3), null, new fv0(context), 40));
                }
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class x6 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x6(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            if (this.this$0.X2()) {
                this.this$0.W0();
            }
            return false;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class x7 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.sys_feature_hdr_vision_support, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class x8 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x8(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.app_feature_videoeditor_url, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class y extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $inpaintingSupport;
        final /* synthetic */ boolean $isDeviceSupport;
        final /* synthetic */ boolean $segmentationSupport;
        final /* synthetic */ long $start;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y(boolean z, boolean z2, boolean z3, long j) {
            super(0);
            this.$segmentationSupport = z;
            this.$inpaintingSupport = z2;
            this.$isDeviceSupport = z3;
            this.$start = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[isDeviceSupportAiEliminate] segmentationSupport:");
            sb.append(this.$segmentationSupport);
            sb.append(", inpaintingSupport:");
            sb.append(this.$inpaintingSupport);
            sb.append(", isDeviceSupport:");
            sb.append(this.$isDeviceSupport);
            sb.append(", cost time:");
            long j = this.$start;
            kg8 kg8 = kg8.f6299a;
            return i3c.a(j, sb, "ms");
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class y0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            final /* synthetic */ jle this$0;

            /* compiled from: OtherSystemStorage.kt */
            /* renamed from: com.oplus.aiunit.vision.jle$y0$a$a */
            /* loaded from: classes9.dex */
            public static final class C0273a extends Lambda implements Function0<String> {
                final /* synthetic */ jle this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0273a(jle jle) {
                    super(0);
                    this.this$0 = jle;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return this.this$0.b.R6("cpu_info_part_number", null);
                }
            }

            /* compiled from: OtherSystemStorage.kt */
            /* loaded from: classes9.dex */
            public static final class b extends Lambda implements Function0<String> {
                final /* synthetic */ jle this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(jle jle) {
                    super(0);
                    this.this$0 = jle;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return this.this$0.b.R6("cpu_info", null);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(jle jle) {
                super(0);
                this.this$0 = jle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                List list;
                List list2;
                new wrb();
                jle jle = this.this$0;
                Context context = jle.f5946a;
                b bVar = new b(this.this$0);
                boolean z = true;
                String a2 = an2.a(new C0273a(jle), bVar);
                Intrinsics.checkNotNullParameter(context, "context");
                int i = R$array.lns_cpu_whitelist;
                if (!CollectionsKt.contains(ArraysKt.toList(qxi.i(i, context)), a2)) {
                    Object c = po3.c(po3.f8587a, "module_lift_and_shift", "string_cpu_part_number_whitelist", null, 12);
                    String str = c instanceof String ? (String) c : null;
                    if (str == null || str.length() == 0) {
                        kg8.i("LnSSwitchParser", urb.INSTANCE, 2);
                        list2 = ArraysKt.toList(qxi.i(i, context));
                    } else {
                        try {
                            Result.Companion companion = Result.Companion;
                            list = Result.m99constructorimpl(StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, (Object) null));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            list = Result.m99constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m102exceptionOrNullimpl(list) != null) {
                            kg8.u("LnSSwitchParser", null, vrb.INSTANCE, 2);
                        }
                        List list3 = ArraysKt.toList(qxi.i(R$array.lns_cpu_whitelist, context));
                        if (Result.m105isFailureimpl(list)) {
                            list = list3;
                        }
                        list2 = (List) list;
                    }
                    z = CollectionsKt.contains(list2, a2);
                }
                return Boolean.valueOf(z);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y0(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0() {
            return csd.b(30);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = true;
            if (!bi8.G()) {
                if (!h01.f()) {
                    jle jle = this.this$0;
                    Context context = jle.f5946a;
                    z = ls7.a(new ls7(context, jle.b, new rle(), new amb(new a(this.this$0)), new u21(context, "os.graphic.gallery.photoview.lns", true), 32));
                    kg8.A("OtherSystemStorage", "[isLnSSupported] lift and shift is support:" + z);
                } else if (CollectionsKt.contains((List) vp4.y.getValue(), this.this$0.b.R6("phone_model", ""))) {
                    z = false;
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class y1 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y1(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            return Boolean.valueOf(jle.n(jle, jle.f5946a, (String) jle.C.getValue(), (String) this.this$0.C.getValue()));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class y2 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y2(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = vp4.f11365a;
            return Boolean.valueOf(CollectionsKt.contains((List) vp4.F.getValue(), this.this$0.b.R6("phone_model", "")));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class y3 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $hasUniformityFeature;
            final /* synthetic */ boolean $isAtLeastOs14;
            final /* synthetic */ boolean $isNotBrightEnhance;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, boolean z2, boolean z3) {
                super(0);
                this.$isAtLeastOs14 = z;
                this.$isNotBrightEnhance = z2;
                this.$hasUniformityFeature = z3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportBrightenUniformity] isAtLeastOs14=" + this.$isAtLeastOs14 + " isNotBrightEnhance=" + this.$isNotBrightEnhance + " hasUniformityFeature=" + this.$hasUniformityFeature;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y3(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0055, code lost:
            if (r6 != false) goto L_0x0057;
         */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke() {
            /*
                r6 = this;
                boolean r0 = com.oplus.aiunit.vision.bi8.f2380a
                r1 = 0
                if (r0 == 0) goto L_0x0012
                kotlin.Lazy r0 = com.oplus.aiunit.vision.ci8.a0
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                goto L_0x0013
            L_0x0012:
                r0 = r1
            L_0x0013:
                if (r0 == 0) goto L_0x0016
                goto L_0x0057
            L_0x0016:
                r0 = 30
                boolean r0 = com.oplus.aiunit.vision.csd.b(r0)
                com.oplus.aiunit.vision.jle r2 = r6.this$0
                com.oplus.aiunit.vision.m7a r2 = r2.b
                java.lang.String r3 = "is_support_brightness_enhance"
                java.lang.Boolean r2 = r2.l6(r3, r1)
                java.lang.Boolean r3 = java.lang.Boolean.FALSE
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
                com.oplus.aiunit.vision.jle r3 = r6.this$0
                android.content.Context r4 = r3.f5946a
                kotlin.Lazy r5 = r3.e
                java.lang.Object r5 = r5.getValue()
                java.lang.String r5 = (java.lang.String) r5
                com.oplus.aiunit.vision.jle r6 = r6.this$0
                kotlin.Lazy r6 = r6.e
                java.lang.Object r6 = r6.getValue()
                java.lang.String r6 = (java.lang.String) r6
                boolean r6 = com.oplus.aiunit.vision.jle.n(r3, r4, r5, r6)
                com.oplus.aiunit.vision.jle$y3$a r3 = new com.oplus.aiunit.vision.jle$y3$a
                r3.<init>(r0, r2, r6)
                java.lang.String r4 = "OtherSystemStorage"
                r5 = 2
                com.oplus.aiunit.vision.kg8.i(r4, r3, r5)
                if (r0 == 0) goto L_0x0058
                if (r2 == 0) goto L_0x0058
                if (r6 == 0) goto L_0x0058
            L_0x0057:
                r1 = 1
            L_0x0058:
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r1)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jle.y3.invoke():java.lang.Boolean");
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class y4 extends Lambda implements Function0<Boolean> {
        public static final y4 INSTANCE = new y4();

        public y4() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            hic.f5087a.getClass();
            return Boolean.valueOf(hic.a(4096));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class y5 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y5(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            return ((Boolean) jle.G0.getValue()).booleanValue();
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            int intValue = bi8.f2380a ? ((Number) ci8.T0.getValue()).intValue() : 0;
            if (intValue != -1) {
                z = true;
                if (intValue != 1) {
                    jle jle = this.this$0;
                    z = ls7.a(new ls7(jle.f5946a, jle.b, new uj3(jle), null, null, 56));
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class y6 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y6(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(((Boolean) this.this$0.B3.getValue()).booleanValue());
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class y7 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.oplus_companyname_not_support, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class y8 extends Lambda implements Function0<Long> {
        public static final y8 INSTANCE = new y8();

        public y8() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            Long valueOf = Long.valueOf(((Number) new zmb().f13057a.getValue()).longValue());
            kg8.e("OtherSystemStorage", lp6.a("lift and shift short long press time out is ", valueOf.longValue(), " ms"), null);
            return valueOf;
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class z extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public z(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String[] strArr = vp4.f11365a;
            return Boolean.valueOf(CollectionsKt.contains((List) vp4.H.getValue(), this.this$0.b.R6("phone_model", "")));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class z0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public z0(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            boolean z;
            Intrinsics.checkNotNullParameter(jle, "this$0");
            if (jle.q0() && csd.b(30)) {
                if (bi8.f2380a) {
                    z = ((Boolean) ci8.o.getValue()).booleanValue();
                } else {
                    z = true;
                }
                if (z) {
                    return true;
                }
            }
            return false;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            jle jle = this.this$0;
            Context context = jle.f5946a;
            return Boolean.valueOf(ls7.a(new ls7(context, jle.b, new ti7(this.this$0), null, new u21(context, "os.graphic.gallery.photoeditor.local_hdr", true), 40)));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class z1 extends Lambda implements Function0<Boolean> {
        public static final z1 INSTANCE = new z1();

        public z1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(Pattern.matches("qcom", Build.HARDWARE));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class z2 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public z2(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (Intrinsics.areEqual(this.this$0.b.l6("is_region_cn", false), Boolean.TRUE) && csd.b(27)) {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                if (m51.c(context, (String) y11.f.n.getValue()) >= 900000) {
                    z = true;
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class z3 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportCollageLivePhoto] has enabled live photo collage for Livephoto from debug command";
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportCollageLivePhoto] not support olive, ignore";
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z) {
                super(0);
                this.$it = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[isSupportCollageLivePhoto] support:" + this.$it;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public z3(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            if (fo7.h("debug.gallery.collage.livephoto", false)) {
                kg8.c("OtherSystemStorage", 3, a.INSTANCE);
                z = true;
            } else if (!this.this$0.v2()) {
                kg8.x("OtherSystemStorage", 3, b.INSTANCE);
                return Boolean.FALSE;
            } else {
                jle jle = this.this$0;
                Context context = jle.f5946a;
                z = ls7.a(new ls7(context, jle.b, null, null, new u21(context, "os.graphic.gallery.collage.livephoto", false), 44));
                kg8.x("OtherSystemStorage", 3, new c(z));
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class z4 extends Lambda implements Function0<Boolean> {
        public static final z4 INSTANCE = new z4();

        public z4() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            hic.f5087a.getClass();
            return Boolean.valueOf(hic.a(8192));
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class z5 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public z5(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        public static final boolean invoke$lambda$0(jle jle) {
            Intrinsics.checkNotNullParameter(jle, "this$0");
            jle.getClass();
            if (CollectionsKt.contains((List) vp4.k.getValue(), jle.b.R6("board_platform", "")) || ((Boolean) jle.p3.getValue()).booleanValue() || (PerformanceLevelUtils.a() != PerformanceLevelUtils.PerformanceLevel.MIDDLE && PerformanceLevelUtils.a() != PerformanceLevelUtils.PerformanceLevel.HIGH)) {
                return false;
            }
            return true;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            int intValue = bi8.f2380a ? ((Number) ci8.S0.getValue()).intValue() : 0;
            if (intValue != -1) {
                z = true;
                if (intValue != 1) {
                    jle jle = this.this$0;
                    z = ls7.a(new ls7(jle.f5946a, jle.b, new yj2(jle), null, null, 56));
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class z6 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ jle this$0;

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(jle jle) {
                super(0);
                this.this$0 = jle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.b.R6("cpu_info_part_number", null);
            }
        }

        /* compiled from: OtherSystemStorage.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ jle this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(jle jle) {
                super(0);
                this.this$0 = jle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.b.R6("cpu_info", null);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public z6(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (h01.e()) {
                Boolean l6 = this.this$0.b.l6("is_oneplus_brand", false);
                if (l6 != null ? l6.booleanValue() : false) {
                    String[] strArr = vp4.f11365a;
                    if (!CollectionsKt.contains((List) vp4.t.getValue(), an2.a(new a(this.this$0), new b(this.this$0)))) {
                        z = true;
                    }
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class z7 extends Lambda implements Function0<String> {
        final /* synthetic */ jle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public z7(jle jle) {
            super(0);
            this.this$0 = jle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(R$string.app_feature_disable_phone_clone, this.this$0.f5946a);
        }
    }

    /* compiled from: OtherSystemStorage.kt */
    /* loaded from: classes9.dex */
    public static final class z8 extends Lambda implements Function0<MediaCodecInfo[]> {
        public static final z8 INSTANCE = new z8();

        public z8() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final MediaCodecInfo[] invoke() {
            return new MediaCodecList(0).getCodecInfos();
        }
    }

    public jle(Context context, m7a m7a) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(m7a, "configAbility");
        this.f5946a = context;
        this.b = m7a;
    }

    public static boolean Y0() {
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (fhe.a(context, "oplus.software.pms_sellmode")) {
            return true;
        }
        Context context3 = zt4.f13129a;
        if (context3 != null) {
            context2 = context3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        return context2.getPackageManager().hasSystemFeature("oppo.specialversion.exp.sellmode");
    }

    public static boolean a0() {
        try {
            Result.Companion companion = Result.Companion;
            return xge.a();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c10 = vp1.c(th);
            if (c10 == null) {
                return false;
            }
            jq.a("isGalleryShareDisabled error, ", c10, "OtherSystemStorage", null);
            return false;
        }
    }

    public static final boolean m(jle jle, Context context, String str) {
        jle.getClass();
        return AppFeatureProviderUtils.e(context.getContentResolver(), str);
    }

    public static final boolean n(jle jle, Context context, String str, String str2) {
        jle.getClass();
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null || (!fhe.a(context, str) && !packageManager.hasSystemFeature(str2))) {
            return false;
        }
        return true;
    }

    public static final boolean o(jle jle) {
        jle.getClass();
        try {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            if (Settings.System.getInt(context.getContentResolver(), "system_material_blur_enable", 0) == 1) {
                return true;
            }
            return false;
        } catch (Exception e10) {
            kg8.m("OtherSystemStorage", 3, e10, ole.INSTANCE);
            return false;
        }
    }

    public final boolean A() {
        return ((Boolean) this.p0.getValue()).booleanValue();
    }

    public final boolean A0() {
        boolean z9;
        Boolean k9;
        if (bi8.V()) {
            z9 = yij.e;
        } else {
            ev0.j.getClass();
            ev0.b bVar = ev0.l;
            if (bVar == null || (k9 = bVar.k()) == null) {
                z9 = false;
            } else {
                z9 = k9.booleanValue();
            }
        }
        if (!E1() || !z9) {
            return false;
        }
        return true;
    }

    public final boolean A1() {
        return ((Boolean) this.z2.getValue()).booleanValue();
    }

    public final boolean A2() {
        return ((Boolean) this.X2.getValue()).booleanValue();
    }

    public final boolean B() {
        return ((Boolean) this.y1.getValue()).booleanValue();
    }

    public final boolean B0() {
        return ((Boolean) this.B2.getValue()).booleanValue();
    }

    public final boolean B1() {
        if (!((Boolean) this.F1.getValue()).booleanValue()) {
            kg8.s("OtherSystemStorage", 3, null, l3.INSTANCE, 4);
            return false;
        } else if (!Z1()) {
            kg8.s("OtherSystemStorage", 3, null, m3.INSTANCE, 4);
            return false;
        } else if (!F0("ai_lighting_detect_state")) {
            kg8.s("OtherSystemStorage", 3, null, n3.INSTANCE, 4);
            return false;
        } else if (Q() || Intrinsics.areEqual(this.b.l6("is_authorize_access_ai_lighting", false), Boolean.TRUE)) {
            kg8.c("OtherSystemStorage", 3, p3.INSTANCE);
            return true;
        } else {
            kg8.s("OtherSystemStorage", 3, null, o3.INSTANCE, 4);
            return false;
        }
    }

    public final boolean B2() {
        return ((Boolean) this.u2.getValue()).booleanValue();
    }

    public final boolean C() {
        return ((Boolean) this.l2.getValue()).booleanValue();
    }

    public final boolean C0() {
        PackageManager packageManager = this.f5946a.getPackageManager();
        if (packageManager == null || packageManager.getApplicationEnabledSetting("com.coloros.oshare") != 2) {
            return false;
        }
        return true;
    }

    public final boolean C1() {
        if (!csd.b(34) || m51.c(this.f5946a, "com.oplus.encryption") < 150040000) {
            return false;
        }
        return true;
    }

    public final boolean C2() {
        return ((Boolean) this.w2.getValue()).booleanValue();
    }

    public final boolean D() {
        return ((Boolean) this.o1.getValue()).booleanValue();
    }

    public final boolean D0() {
        return ((Boolean) this.t1.getValue()).booleanValue();
    }

    public final boolean D1() {
        return ((Boolean) this.d3.getValue()).booleanValue();
    }

    public final boolean D2() {
        return ((Boolean) this.r2.getValue()).booleanValue();
    }

    public final boolean E() {
        return ((Boolean) this.W.getValue()).booleanValue();
    }

    public final boolean E0() {
        return ((Boolean) this.H2.getValue()).booleanValue();
    }

    public final boolean E1() {
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        Boolean h9;
        if (bi8.V()) {
            kg8.c("OtherSystemStorage", 3, r3.INSTANCE);
            int i9 = yij.f12569a;
            if (i9 == 1) {
                return true;
            }
            if (i9 == 2) {
                return false;
            }
        }
        boolean b10 = csd.b(30);
        Boolean l62 = this.b.l6("is_region_cn", false);
        if (l62 != null) {
            z9 = l62.booleanValue();
        } else {
            z9 = false;
        }
        Context context = this.f5946a;
        if (!z9 || !xxb.d(context)) {
            z10 = false;
        } else {
            z10 = true;
        }
        ev0.j.getClass();
        ev0.b bVar = ev0.l;
        if (bVar == null || (h9 = bVar.h()) == null) {
            z11 = false;
        } else {
            z11 = h9.booleanValue();
        }
        boolean a10 = ls7.a(new ls7(context, this.b, new haa(b10, z10) { // from class: com.oplus.aiunit.vision.hle

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ boolean f5129a;
            public final /* synthetic */ boolean b;

            {
                this.f5129a = r1;
                this.b = r2;
            }

            @Override // com.oplus.aiunit.vision.haa
            public final boolean check() {
                if (!this.f5129a || !this.b) {
                    return false;
                }
                return true;
            }
        }, new amb(new t3(z11)), new u21(context, "os.graphic.gallery.search.andes_search", true), 32));
        if (!a10 || O0()) {
            z12 = false;
        } else {
            z12 = true;
        }
        kg8.c("OtherSystemStorage", 3, new s3(z12, a10, b10, z10, z11, this));
        return z12;
    }

    public final boolean E2() {
        if (!z()) {
            kg8.G(3, "OtherSystemStorage", "[isSupportPasserbyRecommend] isSupport:false, because don't support ai eliminate");
            return false;
        }
        m7a m7a = this.b;
        Boolean l62 = m7a.l6("is_support_passers_eliminate", false);
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(l62, bool)) {
            kg8.G(3, "OtherSystemStorage", "[isSupportPasserbyRecommend] isSupport:false, because don't support passerby eliminate");
            return false;
        } else if (!Z1()) {
            kg8.G(3, "OtherSystemStorage", "[isSupportPasserbyRecommend] isSupport:false because don't support flawRecommend");
            return false;
        } else if (!F0("ai_eliminate_inpainting_state")) {
            kg8.G(3, "OtherSystemStorage", "[isSupportPasserbyRecommend] inpainting plugin unavailable");
            return false;
        } else if (!F0("passerby_eliminate_detect_state")) {
            kg8.G(3, "OtherSystemStorage", "[isSupportPasserbyRecommend] detect plugin unavailable");
            return false;
        } else if (!F0("ai_eliminate_detect_state")) {
            kg8.G(3, "OtherSystemStorage", "[isSupportPasserbyRecommend] eliminate plugin unavailable");
            return false;
        } else if (Q() || Intrinsics.areEqual(m7a.l6("is_authorize_access_ai_eliminate", false), bool)) {
            kg8.b("OtherSystemStorage", 3, "[isSupportPasserbyRecommend] isSupport:true");
            return true;
        } else {
            kg8.G(3, "OtherSystemStorage", "[isSupportPasserbyRecommend] isSupport:false, because don't agree gallery export privacy");
            return false;
        }
    }

    public final boolean F() {
        return ((Boolean) this.K0.getValue()).booleanValue();
    }

    public final boolean F0(String str) {
        boolean z9;
        boolean z10;
        boolean z11;
        Integer d42 = this.b.d4(0, str);
        if ((d42 != null && d42.intValue() == 1) || (d42 != null && d42.intValue() == 2)) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (!z9 && (d42 == null || d42.intValue() != 3)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10 && (d42 == null || d42.intValue() != 5)) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z11 && (d42 == null || d42.intValue() != 4)) {
            return false;
        }
        return true;
    }

    public final boolean F1() {
        return ((Boolean) this.R1.getValue()).booleanValue();
    }

    public final boolean F2() {
        return ((Boolean) this.C3.getValue()).booleanValue();
    }

    public final boolean G() {
        return ((Boolean) this.Z0.getValue()).booleanValue();
    }

    public final boolean G0() {
        return ((Boolean) this.B0.getValue()).booleanValue();
    }

    public final boolean G1() {
        if (Intrinsics.areEqual(this.b.l6("is_realme_brand", false), Boolean.TRUE)) {
            return false;
        }
        Context context = this.f5946a;
        boolean a10 = ls7.a(new ls7(context, this.b, new f8d(), null, new u21(context, "os.graphic.gallery.photoeditor.auto_correction", true), 40));
        kg8.c("OtherSystemStorage", 3, new v3(a10, this));
        return a10;
    }

    public final boolean G2() {
        return ((Boolean) this.t2.getValue()).booleanValue();
    }

    public final boolean H() {
        return ((Boolean) this.U0.getValue()).booleanValue();
    }

    public final boolean H0() {
        return ((Boolean) this.R0.getValue()).booleanValue();
    }

    public final boolean H1() {
        return ((Boolean) this.x1.getValue()).booleanValue();
    }

    public final boolean H2() {
        return ((Boolean) this.s2.getValue()).booleanValue();
    }

    public final boolean I() {
        return ((Boolean) this.m1.getValue()).booleanValue();
    }

    public final boolean I0() {
        return ((Boolean) this.d0.getValue()).booleanValue();
    }

    public final boolean I1() {
        return ((Boolean) this.k1.getValue()).booleanValue();
    }

    public final boolean I2() {
        return ((Boolean) this.u0.getValue()).booleanValue();
    }

    public final boolean J() {
        return ((Boolean) this.V0.getValue()).booleanValue();
    }

    public final boolean J0() {
        return ((Boolean) this.m0.getValue()).booleanValue();
    }

    public final boolean J1() {
        return ((Boolean) this.c0.getValue()).booleanValue();
    }

    public final boolean J2() {
        return ((Boolean) this.N2.getValue()).booleanValue();
    }

    public final boolean K() {
        if (!xxb.d(this.f5946a) || !L0() || !E1()) {
            return false;
        }
        return true;
    }

    public final boolean K0() {
        return ((Boolean) this.T1.getValue()).booleanValue();
    }

    public final boolean K1() {
        return ((Boolean) this.L3.getValue()).booleanValue();
    }

    public final boolean K2() {
        return ((Boolean) this.t0.getValue()).booleanValue();
    }

    public final boolean L() {
        return ((Boolean) this.k0.getValue()).booleanValue();
    }

    public final boolean L0() {
        boolean z9;
        boolean z10;
        boolean z11;
        Boolean h9;
        Boolean i9;
        if (bi8.V()) {
            z9 = yij.f;
        } else {
            ev0.j.getClass();
            ev0.b bVar = ev0.l;
            if (bVar == null || (i9 = bVar.i()) == null) {
                z9 = true;
            } else {
                z9 = i9.booleanValue();
            }
        }
        boolean b10 = csd.b(34);
        if (z9) {
            if (bi8.V()) {
                kg8.c("OtherSystemStorage", 3, ule.INSTANCE);
                int i10 = yij.f12569a;
                if (i10 == 1) {
                    z10 = true;
                } else if (i10 == 2) {
                    z10 = false;
                }
                if (z10 && W0() && b10) {
                    return true;
                }
            }
            boolean b11 = csd.b(30);
            ev0.j.getClass();
            ev0.b bVar2 = ev0.l;
            if (bVar2 == null || (h9 = bVar2.h()) == null) {
                z11 = false;
            } else {
                z11 = h9.booleanValue();
            }
            m7a m7a = this.b;
            Context context = this.f5946a;
            boolean a10 = ls7.a(new ls7(context, m7a, new haa(b11, this) { // from class: com.oplus.aiunit.vision.ile

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ boolean f5542a;
                public final /* synthetic */ jle b;

                {
                    this.f5542a = r1;
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.haa
                public final boolean check() {
                    jle jle = this.b;
                    Intrinsics.checkNotNullParameter(jle, "this$0");
                    if (!this.f5542a || !jle.W0()) {
                        return false;
                    }
                    return true;
                }
            }, new amb(new wle(z11)), new u21(context, "os.graphic.gallery.search.andes_search", true), 32));
            if (!a10 || O0()) {
                z10 = false;
            } else {
                z10 = true;
            }
            kg8.c("OtherSystemStorage", 3, new vle(z10, a10, b11, this, z11));
            if (z10) {
                return true;
            }
        }
        return false;
    }

    public final boolean L1() {
        return ((Boolean) this.M3.getValue()).booleanValue();
    }

    public final boolean L2() {
        return ((Boolean) this.M2.getValue()).booleanValue();
    }

    public final boolean M() {
        return ((Boolean) this.h1.getValue()).booleanValue();
    }

    public final boolean M0() {
        return ((Boolean) this.o0.getValue()).booleanValue();
    }

    public final boolean M1() {
        return ((Boolean) this.P1.getValue()).booleanValue();
    }

    public final boolean M2() {
        return ((Boolean) this.g3.getValue()).booleanValue();
    }

    public final boolean N() {
        boolean z9;
        boolean z10;
        boolean b10 = csd.b(37);
        boolean z11 = true;
        m7a m7a = this.b;
        if (!b10) {
            long currentTimeMillis = System.currentTimeMillis();
            Boolean l62 = m7a.l6("is_support_ai_eliminate_segmentation", false);
            if (l62 != null) {
                z9 = l62.booleanValue();
            } else {
                z9 = false;
            }
            Boolean l63 = m7a.l6("is_support_ai_eliminate_inpainting", false);
            if (l63 != null) {
                z10 = l63.booleanValue();
            } else {
                z10 = false;
            }
            if (!z9 || !z10) {
                z11 = false;
            }
            kg8.i("OtherSystemStorage", new y(z9, z10, z11, currentTimeMillis), 2);
            return z11;
        } else if (!Intrinsics.areEqual(m7a.l6("is_realme_brand", false), Boolean.TRUE)) {
            return true;
        } else {
            Lazy lazy = yb.f12477a;
            Intrinsics.checkNotNullParameter(m7a, "configAbility");
            return CollectionsKt.contains((List) vp4.G.getValue(), m7a.R6("phone_model", ""));
        }
    }

    public final boolean N0() {
        return ((Boolean) this.c1.getValue()).booleanValue();
    }

    public final boolean N1() {
        if (!((Boolean) this.D1.getValue()).booleanValue()) {
            kg8.e("OtherSystemStorage", "[isSupportDeReflectionRecommend] isSupport:false, because device is not support", null);
            return false;
        } else if (!Z1()) {
            kg8.o("OtherSystemStorage", "[isSupportDeReflectionRecommend] isSupport:false because don't support flawRecommend", null);
            return false;
        } else if (!F0("ai_repair_de_reflection_detect_state")) {
            kg8.e("OtherSystemStorage", "[isSupportDeReflectionRecommend] plugin unavailable", null);
            return false;
        } else if (Q() || Intrinsics.areEqual(this.b.l6("is_authorize_access_ai_de_reflection", false), Boolean.TRUE)) {
            kg8.e("OtherSystemStorage", "[isSupportDeReflectionRecommend] isSupport:true", null);
            return true;
        } else {
            kg8.e("OtherSystemStorage", "[isSupportDeReflectionRecommend] isSupport:false, because don't agree gallery export privacy", null);
            return false;
        }
    }

    public final boolean N2() {
        return ((Boolean) this.C2.getValue()).booleanValue();
    }

    public final boolean O() {
        return ((Boolean) this.N0.getValue()).booleanValue();
    }

    public final boolean O0() {
        return ((Boolean) this.c3.getValue()).booleanValue();
    }

    public final boolean O1() {
        if (!((Boolean) this.I1.getValue()).booleanValue()) {
            kg8.e("OtherSystemStorage", "[isSupportDeblurRecommend] isSupport:false, because device is not support", null);
            return false;
        } else if (!Z1()) {
            kg8.e("OtherSystemStorage", "[isSupportDeblurRecommend] isSupport:false because don't support flawRecommend", null);
            return false;
        } else if (!F0("ai_repair_de_blur_detect_state") && !((Boolean) this.H1.getValue()).booleanValue()) {
            kg8.e("OtherSystemStorage", "[isSupportDeblurRecommend] plugin unavailable", null);
            return false;
        } else if (Q() || Intrinsics.areEqual(this.b.l6("is_authorize_access_ai_de_blur", false), Boolean.TRUE)) {
            kg8.e("OtherSystemStorage", "[isSupportDeblurRecommend] isSupport:true", null);
            return true;
        } else {
            kg8.e("OtherSystemStorage", "[isSupportDeblurRecommend] isSupport:false, because don't agree gallery export privacy", null);
            return false;
        }
    }

    public final boolean O2() {
        return ((Boolean) this.v2.getValue()).booleanValue();
    }

    public final boolean P() {
        return ((Boolean) this.L0.getValue()).booleanValue();
    }

    public final boolean P0() {
        return ((Boolean) this.b3.getValue()).booleanValue();
    }

    public final boolean P1() {
        return ((Boolean) this.l3.getValue()).booleanValue();
    }

    public final boolean P2() {
        return ((Boolean) this.O2.getValue()).booleanValue();
    }

    public final boolean Q() {
        return ((Boolean) this.i3.getValue()).booleanValue();
    }

    public final boolean Q0() {
        return ((Boolean) this.a3.getValue()).booleanValue();
    }

    public final boolean Q1() {
        return ((Boolean) this.m3.getValue()).booleanValue();
    }

    public final boolean Q2() {
        return ((Boolean) this.E1.getValue()).booleanValue();
    }

    public final boolean R() {
        return ((Boolean) this.Q0.getValue()).booleanValue();
    }

    public final boolean R0() {
        return ((Boolean) this.h2.getValue()).booleanValue();
    }

    public final boolean R1() {
        return ((Boolean) this.w0.getValue()).booleanValue();
    }

    public final boolean R2() {
        return ((Boolean) this.h3.getValue()).booleanValue();
    }

    public final boolean S() {
        return ((Boolean) this.V.getValue()).booleanValue();
    }

    public final boolean S0() {
        return ((Boolean) this.i1.getValue()).booleanValue();
    }

    public final boolean S1() {
        return ((Boolean) this.W1.getValue()).booleanValue();
    }

    public final boolean S2() {
        return ((Boolean) this.c2.getValue()).booleanValue();
    }

    public final boolean T() {
        return ((Boolean) this.o3.getValue()).booleanValue();
    }

    public final boolean T0() {
        return ((Boolean) this.Q1.getValue()).booleanValue();
    }

    public final boolean T1() {
        return ((Boolean) this.X1.getValue()).booleanValue();
    }

    public final boolean T2() {
        return ((Boolean) this.z3.getValue()).booleanValue();
    }

    public final boolean U() {
        return ((Boolean) this.r3.getValue()).booleanValue();
    }

    public final boolean U0() {
        return ((Boolean) this.l1.getValue()).booleanValue();
    }

    public final boolean U1() {
        return ((Boolean) this.Y1.getValue()).booleanValue();
    }

    public final boolean U2() {
        return ((Boolean) this.x0.getValue()).booleanValue();
    }

    public final boolean V() {
        return xxb.h(this.f5946a);
    }

    public final boolean V0() {
        return ((Boolean) this.I0.getValue()).booleanValue();
    }

    public final boolean V1() {
        return ((Boolean) this.M1.getValue()).booleanValue();
    }

    public final boolean V2() {
        return ((Boolean) this.f3.getValue()).booleanValue();
    }

    public final boolean W() {
        return ((Boolean) this.j2.getValue()).booleanValue();
    }

    public final boolean W0() {
        return ((Boolean) this.A.getValue()).booleanValue();
    }

    public final boolean W1() {
        return ((Boolean) this.i0.getValue()).booleanValue();
    }

    public final boolean W2() {
        return ((Boolean) this.e3.getValue()).booleanValue();
    }

    public final boolean X() {
        return ((Boolean) this.k2.getValue()).booleanValue();
    }

    public final boolean X0() {
        return vge.a(this.f5946a);
    }

    public final boolean X1() {
        return ((Boolean) this.f0.getValue()).booleanValue();
    }

    public final boolean X2() {
        return ((Boolean) this.x3.getValue()).booleanValue();
    }

    public final boolean Y() {
        return ((Boolean) this.q1.getValue()).booleanValue();
    }

    public final boolean Y1() {
        return ((Boolean) this.T2.getValue()).booleanValue();
    }

    public final boolean Y2() {
        return ((Boolean) this.R2.getValue()).booleanValue();
    }

    public final Boolean Z() {
        return (Boolean) this.A1.getValue();
    }

    public final boolean Z0() {
        if (AppFeatureProviderUtils.b(this.f5946a.getContentResolver(), (String) this.x.getValue(), 0) == 1) {
            return true;
        }
        return false;
    }

    public final boolean Z1() {
        if (!((Boolean) this.N1.getValue()).booleanValue()) {
            kg8.e("OtherSystemStorage", "[isSupportFlawRecommend] isSupport:false because device not support", null);
            return false;
        } else if (Q() && !tcd.a("authorize_request_server_update_and_download", false)) {
            kg8.c("OtherSystemStorage", 3, o4.INSTANCE);
            return false;
        } else if (!tcd.a("use_open_network", false)) {
            kg8.c("OtherSystemStorage", 3, p4.INSTANCE);
            return false;
        } else if (!F0("flaw_recognize_detect_state")) {
            kg8.c("OtherSystemStorage", 3, q4.INSTANCE);
            return false;
        } else {
            kg8.e("OtherSystemStorage", "[isSupportFlawRecommend] support:true", null);
            return true;
        }
    }

    public final boolean Z2() {
        return ((Boolean) this.y3.getValue()).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.dna
    public final void a(rq4 rq4, l7a l7a) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Intrinsics.checkNotNullParameter(l7a, "listener");
        throw new UnsupportedOperationException("Not support for this config:" + rq4.f9574a);
    }

    public final boolean a1() {
        return ((Boolean) this.f2.getValue()).booleanValue();
    }

    public final boolean a2() {
        return ((Boolean) this.N.getValue()).booleanValue();
    }

    public final boolean a3() {
        return ((Boolean) this.U2.getValue()).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Object b(Object obj, rq4 rq4) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        String str = rq4.f9574a;
        if (Intrinsics.areEqual(str, "cloud_hassel_devices")) {
            return (List) this.I2.getValue();
        }
        if (Intrinsics.areEqual(str, "local_lumo_devices")) {
            return (List) this.J2.getValue();
        }
        return null;
    }

    public final boolean b0() {
        return ((Boolean) this.l0.getValue()).booleanValue();
    }

    public final boolean b1() {
        return ((Boolean) this.G2.getValue()).booleanValue();
    }

    public final boolean b2() {
        boolean z9;
        if (bi8.f2380a) {
            z9 = ((Boolean) ci8.v1.getValue()).booleanValue();
        } else {
            z9 = false;
        }
        if (z9) {
            kg8.c("OtherSystemStorage", 3, t4.INSTANCE);
            return true;
        }
        boolean a10 = ls7.a(new ls7(this.f5946a, this.b, new nok(this), null, null, 56));
        kg8.c("OtherSystemStorage", 3, new u4(a10, this));
        return a10;
    }

    public final boolean b3() {
        return ((Boolean) this.Z2.getValue()).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.dna
    public final String c(rq4 rq4, String str) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        String str2 = rq4.f9574a;
        int hashCode = str2.hashCode();
        Context context = this.f5946a;
        switch (hashCode) {
            case -713600744:
                if (str2.equals("phone_model")) {
                    return Build.MODEL;
                }
                break;
            case -94036739:
                if (str2.equals("feature_aihd_url")) {
                    return AppFeatureProviderUtils.c(context.getContentResolver(), (String) this.q.getValue());
                }
                break;
            case 1597052781:
                if (str2.equals("sticker_url")) {
                    return AppFeatureProviderUtils.c(context.getContentResolver(), (String) this.o.getValue());
                }
                break;
            case 1656016353:
                if (str2.equals("video_editor_url")) {
                    return AppFeatureProviderUtils.c(context.getContentResolver(), (String) this.p.getValue());
                }
                break;
            case 1731908408:
                if (str2.equals("olive_cover_proxdr_component_init_component_dir")) {
                    return (String) this.F2.getValue();
                }
                break;
        }
        return null;
    }

    public final boolean c0() {
        return ((Boolean) this.D0.getValue()).booleanValue();
    }

    public final boolean c1() {
        return ((Boolean) this.D2.getValue()).booleanValue();
    }

    public final boolean c2() {
        return ((Boolean) this.o2.getValue()).booleanValue();
    }

    public final boolean c3() {
        return ((Boolean) this.j0.getValue()).booleanValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0076 A[LOOP:0: B:16:0x0046->B:30:0x0076, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x007a A[EDGE_INSN: B:36:0x007a->B:32:0x007a ?: BREAK  , SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.dna
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d(com.oplus.aiunit.vision.rq4 r11, com.oplus.aiunit.vision.iq4.a r12, java.lang.Object r13) {
        /*
            r10 = this;
            java.lang.String r13 = "configNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r13)
            java.lang.String r13 = "args"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r13)
            java.lang.String r11 = r11.f9574a
            java.lang.String r13 = "platform_codec_capability_query"
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r13)
            r13 = 0
            if (r11 == 0) goto L_0x0080
            kotlin.Lazy r10 = r10.v3
            java.lang.Object r11 = r10.getValue()
            android.media.MediaCodecInfo[] r11 = (android.media.MediaCodecInfo[]) r11
            r0 = 1
            r1 = 0
            if (r11 == 0) goto L_0x002d
            int r11 = r11.length
            if (r11 != 0) goto L_0x0027
            r11 = r0
            goto L_0x0028
        L_0x0027:
            r11 = r1
        L_0x0028:
            if (r11 == 0) goto L_0x002b
            goto L_0x002d
        L_0x002b:
            r11 = r1
            goto L_0x002e
        L_0x002d:
            r11 = r0
        L_0x002e:
            if (r11 == 0) goto L_0x0039
            com.oplus.aiunit.vision.kle r10 = com.oplus.aiunit.vision.kle.INSTANCE
            java.lang.String r11 = "OtherSystemStorage"
            r12 = 3
            com.oplus.aiunit.vision.kg8.H(r11, r12, r10)
            goto L_0x0080
        L_0x0039:
            java.lang.Object r10 = r10.getValue()
            android.media.MediaCodecInfo[] r10 = (android.media.MediaCodecInfo[]) r10
            java.lang.String r11 = "<get-mediaCodecInfos>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r11)
            int r11 = r10.length
            r2 = r1
        L_0x0046:
            java.lang.String r3 = r12.f5601a
            if (r2 >= r11) goto L_0x0079
            r4 = r10[r2]
            boolean r5 = r4.isEncoder()
            boolean r6 = r12.b
            if (r5 != r6) goto L_0x0072
            java.lang.String[] r5 = r4.getSupportedTypes()
            java.lang.String r6 = "getSupportedTypes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            int r6 = r5.length
            r7 = r1
        L_0x005f:
            if (r7 >= r6) goto L_0x006d
            r8 = r5[r7]
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r3)
            if (r9 == 0) goto L_0x006a
            goto L_0x006e
        L_0x006a:
            int r7 = r7 + 1
            goto L_0x005f
        L_0x006d:
            r8 = r13
        L_0x006e:
            if (r8 == 0) goto L_0x0072
            r5 = r0
            goto L_0x0073
        L_0x0072:
            r5 = r1
        L_0x0073:
            if (r5 == 0) goto L_0x0076
            goto L_0x007a
        L_0x0076:
            int r2 = r2 + 1
            goto L_0x0046
        L_0x0079:
            r4 = r13
        L_0x007a:
            if (r4 == 0) goto L_0x0080
            android.media.MediaCodecInfo$CodecCapabilities r13 = r4.getCapabilitiesForType(r3)
        L_0x0080:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jle.d(com.oplus.aiunit.vision.rq4, com.oplus.aiunit.vision.iq4$a, java.lang.Object):java.lang.Object");
    }

    public final boolean d0() {
        return ((Boolean) this.W0.getValue()).booleanValue();
    }

    public final boolean d1() {
        return ((Boolean) this.E2.getValue()).booleanValue();
    }

    public final boolean d2() {
        return ((Boolean) this.n2.getValue()).booleanValue();
    }

    public final boolean d3() {
        return ((Boolean) this.F3.getValue()).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.dna
    public final void e(Set<rq4> set) {
        Intrinsics.checkNotNullParameter(set, "configNodeSet");
        throw new UnsupportedOperationException("Not support for these configs:" + set);
    }

    public final boolean e0() {
        return ((Boolean) this.M0.getValue()).booleanValue();
    }

    public final boolean e1() {
        return ((Boolean) this.g1.getValue()).booleanValue();
    }

    public final boolean e2() {
        return ((Boolean) this.X0.getValue()).booleanValue();
    }

    public final boolean e3() {
        return ((Boolean) this.J3.getValue()).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.dna
    public final boolean f(rq4 rq4) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        throw new UnsupportedOperationException("No meaning to call contains for other type config:" + rq4.f9574a);
    }

    public final boolean f0() {
        Lazy lazy = this.K3;
        Boolean l62 = this.b.l6("local_hdr_switch", !((Boolean) lazy.getValue()).booleanValue());
        if (l62 != null) {
            return l62.booleanValue();
        }
        if (!((Boolean) lazy.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    public final boolean f1() {
        return ((Boolean) this.S.getValue()).booleanValue();
    }

    public final boolean f2() {
        return ((Boolean) this.a2.getValue()).booleanValue();
    }

    public final boolean f3() {
        return ((Boolean) this.w3.getValue()).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Boolean g(rq4 rq4, boolean z9) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        String a10 = rq4.a();
        int hashCode = a10.hashCode();
        Lazy lazy = this.A2;
        m7a m7a = this.b;
        Lazy lazy2 = this.V2;
        Lazy lazy3 = this.V1;
        Lazy lazy4 = this.U1;
        Context context = this.f5946a;
        boolean z10 = false;
        switch (hashCode) {
            case -2145791915:
                if (a10.equals("feature_is_quick_anim_duration_shot")) {
                    return Boolean.valueOf(S0());
                }
                break;
            case -2134251323:
                if (a10.equals("feature_is_support_dereflection_recommend")) {
                    return Boolean.valueOf(N1());
                }
                break;
            case -2111858050:
                if (a10.equals("feature_is_support_andes_search")) {
                    return Boolean.valueOf(E1());
                }
                break;
            case -2100593373:
                if (a10.equals("feature_is_support_local_hdr_edit")) {
                    return Boolean.valueOf(p0());
                }
                break;
            case -2100434167:
                if (a10.equals("feature_is_support_intelli_func_recommend")) {
                    return Boolean.valueOf(((Boolean) this.N1.getValue()).booleanValue());
                }
                break;
            case -2100285755:
                if (a10.equals("feature_is_support_local_hdr_only")) {
                    return Boolean.valueOf(((Boolean) this.E0.getValue()).booleanValue());
                }
                break;
            case -2099673705:
                if (a10.equals("is_support_hlg_encode")) {
                    return Boolean.valueOf(j2());
                }
                break;
            case -2046242384:
                if (a10.equals("is_product_light_high")) {
                    return Boolean.valueOf(P0());
                }
                break;
            case -2011020642:
                if (a10.equals("feature_is_support_portraitblur")) {
                    return Boolean.valueOf(H0());
                }
                break;
            case -2005666426:
                if (a10.equals("is_product_light_low")) {
                    return Boolean.valueOf(Q0());
                }
                break;
            case -2000949180:
                if (a10.equals("feature_is_sell_mode")) {
                    return Boolean.valueOf(Y0());
                }
                break;
            case -1946208029:
                if (a10.equals("feature_is_support_super_encryption")) {
                    return Boolean.valueOf(U2());
                }
                break;
            case -1937738041:
                if (a10.equals("feature_is_support_ai_best_take")) {
                    return Boolean.valueOf(p1());
                }
                break;
            case -1925483178:
                if (a10.equals("feature_is_support_study_classify")) {
                    return Boolean.valueOf(T2());
                }
                break;
            case -1918465939:
                if (a10.equals("feature_is_support_travel_classify")) {
                    return Boolean.valueOf(((Boolean) this.B3.getValue()).booleanValue());
                }
                break;
            case -1884020142:
                if (a10.equals("feature_is_support_auto_correction")) {
                    return Boolean.valueOf(G1());
                }
                break;
            case -1880868628:
                if (a10.equals("feature_is_support_authorizing_on_secondary_display")) {
                    return Boolean.valueOf(F1());
                }
                break;
            case -1871148238:
                if (a10.equals("is_support_backlight_optimize")) {
                    return Boolean.valueOf(y(q()));
                }
                break;
            case -1848207139:
                if (a10.equals("is_primary_user")) {
                    return Boolean.valueOf(K0());
                }
                break;
            case -1846939807:
                if (a10.equals("is_support_auto_brightness_animation")) {
                    return Boolean.valueOf(y(v()));
                }
                break;
            case -1813800093:
                if (a10.equals("feature_is_support_ai_graffiti")) {
                    return Boolean.valueOf(x1());
                }
                break;
            case -1810486537:
                if (a10.equals("feature_is_support_google_cloud_local")) {
                    return Boolean.valueOf(((Boolean) lazy2.getValue()).booleanValue());
                }
                break;
            case -1788977646:
                if (a10.equals("is_support_velocitytracker_strategy_impulse")) {
                    return Boolean.valueOf(b3());
                }
                break;
            case -1781685335:
                if (a10.equals("feature_is_support_backlight_optimize")) {
                    return Boolean.valueOf(C());
                }
                break;
            case -1780558658:
                if (a10.equals("feature_is_func_decrypt")) {
                    return Z();
                }
                break;
            case -1766508219:
                if (a10.equals("is_fold_remap_display_enabled")) {
                    if (W() && !X()) {
                        z10 = true;
                    }
                    return Boolean.valueOf(z10);
                }
                break;
            case -1741764160:
                if (a10.equals("feature_is_support_pet_classify")) {
                    return Boolean.valueOf(F2());
                }
                break;
            case -1724837790:
                if (a10.equals("is_display_support_wcg_v2")) {
                    return Boolean.valueOf(y(t()));
                }
                break;
            case -1710415866:
                if (a10.equals("feature_is_support_show_security_share")) {
                    return Boolean.valueOf(R2());
                }
                break;
            case -1696846458:
                if (a10.equals("feature_is_support_local_hdr")) {
                    return Boolean.valueOf(q0());
                }
                break;
            case -1695512102:
                if (a10.equals("feature_is_support_olive_heif")) {
                    return Boolean.valueOf(B2());
                }
                break;
            case -1663473718:
                if (a10.equals("feature_is_support_system_settings_display_insertion")) {
                    return Boolean.valueOf(V2());
                }
                break;
            case -1656332459:
                if (a10.equals("is_support_transition_render_anim")) {
                    return Boolean.valueOf(L2());
                }
                break;
            case -1651630356:
                if (a10.equals("is_single_4k_dolby_codec_device")) {
                    return Boolean.valueOf(c1());
                }
                break;
            case -1622952949:
                if (a10.equals("feature_is_support_multi_4k_video_player")) {
                    return Boolean.valueOf(u2());
                }
                break;
            case -1613486047:
                if (a10.equals("feature_is_support_super_text_v1_convert_word_doc")) {
                    return Boolean.valueOf(j1());
                }
                break;
            case -1542209801:
                if (a10.equals("feature_is_support_camera_proxdr")) {
                    return Boolean.valueOf(J());
                }
                break;
            case -1537390368:
                if (a10.equals("feature_is_support_eliminate_pen")) {
                    return Boolean.valueOf(S());
                }
                break;
            case -1534036322:
                if (a10.equals("feature_is_support_olive_cover_frame_enhancer")) {
                    return Boolean.valueOf(x2());
                }
                break;
            case -1516816040:
                if (a10.equals("feature_is_support_english_label_graph")) {
                    return Boolean.valueOf(V());
                }
                break;
            case -1499259775:
                if (a10.equals("feature_is_support_hassel_watermark")) {
                    return Boolean.valueOf(d0());
                }
                break;
            case -1482387787:
                if (a10.equals("feature_is_support_ipu_rear_blur")) {
                    return Boolean.valueOf(j0());
                }
                break;
            case -1440542078:
                if (a10.equals("is_user_unlocked")) {
                    return Boolean.valueOf(l3());
                }
                break;
            case -1388304230:
                if (a10.equals("feature_is_support_ac_verify")) {
                    return Boolean.valueOf(s1());
                }
                break;
            case -1294441823:
                if (a10.equals("is_single_codec_device")) {
                    return Boolean.valueOf(CollectionsKt.contains((List) vp4.k.getValue(), m7a.R6("board_platform", "")));
                }
                break;
            case -1243738988:
                if (a10.equals("get_translate_supported")) {
                    return Boolean.valueOf(j3());
                }
                break;
            case -1240622020:
                if (a10.equals("feature_is_support_show_ai_logo")) {
                    return Boolean.valueOf(Q2());
                }
                break;
            case -1236758335:
                if (a10.equals("is_region_cn")) {
                    return Boolean.valueOf(Q());
                }
                break;
            case -1226444211:
                if (a10.equals("feature_is_open_image_brightness_enhance")) {
                    return Boolean.valueOf(D1());
                }
                break;
            case -1204453157:
                if (a10.equals("feature_is_support_10bit_decode")) {
                    return Boolean.valueOf(v0());
                }
                break;
            case -1185197381:
                if (a10.equals("feature_is_support_lns_for_olive")) {
                    return Boolean.valueOf(o2());
                }
                break;
            case -1184693970:
                if (a10.equals("is_enable_image_region_decode")) {
                    return Boolean.valueOf(T());
                }
                break;
            case -1177588602:
                if (a10.equals("feature_is_support_quick_photo_delete")) {
                    return Boolean.valueOf(T0());
                }
                break;
            case -1147821709:
                if (a10.equals("feature_is_support_ai_deglare")) {
                    return Boolean.valueOf(r1());
                }
                break;
            case -1138167034:
                if (a10.equals("feature_is_support_user_custom_oshare")) {
                    return Boolean.valueOf(!C0());
                }
                break;
            case -1118963388:
                if (a10.equals("feature_is_support_street_watermark")) {
                    return Boolean.valueOf(e1());
                }
                break;
            case -1112053758:
                if (a10.equals("feature_is_support_olive_slide_play")) {
                    return Boolean.valueOf(D2());
                }
                break;
            case -1103596496:
                if (a10.equals("feature_is_support_multimodal")) {
                    return Boolean.valueOf(x0());
                }
                break;
            case -1039827665:
                if (a10.equals("feature_is_support_ai_composition")) {
                    return Boolean.valueOf(v1());
                }
                break;
            case -992362137:
                if (a10.equals("feature_is_support_collage_live_photo")) {
                    return Boolean.valueOf(K1());
                }
                break;
            case -982646537:
                if (a10.equals("feature_is_support_ipu_watermark")) {
                    return Boolean.valueOf(k0());
                }
                break;
            case -957274187:
                if (a10.equals("feature_is_support_save_olive")) {
                    return Boolean.valueOf(O2());
                }
                break;
            case -953794796:
                if (a10.equals("feature_is_support_dolby_video_hardware_decoder")) {
                    return Boolean.valueOf(W1());
                }
                break;
            case -938055134:
                if (a10.equals("get_media_store_camera_quick_uri")) {
                    return Boolean.valueOf(s2());
                }
                break;
            case -914566612:
                if (a10.equals("feature_is_support_hdr_combine_display_edit")) {
                    return Boolean.valueOf(c0());
                }
                break;
            case -913242713:
                if (a10.equals("feature_is_support_ai_lighting")) {
                    return Boolean.valueOf(((Boolean) this.F1.getValue()).booleanValue());
                }
                break;
            case -887543574:
                if (a10.equals("feature_is_support_one_touch_share")) {
                    return Boolean.valueOf(B0());
                }
                break;
            case -880559460:
                if (a10.equals("feature_is_support_dealy_100_hide_seamless_transition")) {
                    return Boolean.valueOf(P1());
                }
                break;
            case -862000348:
                if (a10.equals("local_hdr_switch_read")) {
                    return Boolean.valueOf(f0());
                }
                break;
            case -830184347:
                if (a10.equals("is_support_hdr10_encode")) {
                    return Boolean.valueOf(f2());
                }
                break;
            case -819553980:
                if (a10.equals("feature_is_support_quick_photo_public")) {
                    return Boolean.valueOf(U0());
                }
                break;
            case -807301246:
                if (a10.equals("is_qualcomm_platform")) {
                    return Boolean.valueOf(R0());
                }
                break;
            case -781291520:
                if (a10.equals("is_show_special_company_name")) {
                    return Boolean.valueOf(a1());
                }
                break;
            case -767704330:
                if (a10.equals("is_use_fold_ptc_nfc_anim")) {
                    return Boolean.valueOf(Z0());
                }
                break;
            case -753561079:
                if (a10.equals("feature_is_support_photo_editor_frame_watermark")) {
                    return Boolean.valueOf(Y());
                }
                break;
            case -733359361:
                if (a10.equals("feature_is_support_project_save")) {
                    return Boolean.valueOf(M2());
                }
                break;
            case -730743824:
                if (a10.equals("feature_is_support_olive_sdr_to_hdr")) {
                    return Boolean.valueOf(C2());
                }
                break;
            case -722285645:
                if (a10.equals("feature_is_support_120fps_encode_platform")) {
                    return Boolean.valueOf(m1());
                }
                break;
            case -706828454:
                if (a10.equals("feature_is_support_hdr")) {
                    return Boolean.valueOf(d2());
                }
                break;
            case -706824299:
                if (a10.equals("feature_is_support_lns")) {
                    if (o0() || p2()) {
                        z10 = true;
                    }
                    return Boolean.valueOf(z10);
                }
                break;
            case -666015832:
                if (a10.equals("feature_is_support_google_lens")) {
                    return Boolean.valueOf(a2());
                }
                break;
            case -660987443:
                if (a10.equals("get_super_text_v2_supported_suspend")) {
                    return l1();
                }
                break;
            case -650613441:
                if (a10.equals("feature_is_support_olive")) {
                    return Boolean.valueOf(v2());
                }
                break;
            case -644711378:
                if (a10.equals("feature_is_support_aihd_page")) {
                    return Boolean.valueOf(A1());
                }
                break;
            case -625859014:
                if (a10.equals("feature_ai_best_take_is_secret")) {
                    return Boolean.valueOf(g28.a());
                }
                break;
            case -566931205:
                if (a10.equals("feature_is_support_travel_cover_selection")) {
                    return Boolean.valueOf(Z2());
                }
                break;
            case -560521289:
                if (a10.equals("feature_is_support_video_classify_run_on_cpu")) {
                    return Boolean.valueOf(c3());
                }
                break;
            case -542909366:
                if (a10.equals("feature_is_support_caption")) {
                    return Boolean.valueOf(K());
                }
                break;
            case -542234445:
                if (a10.equals("feature_is_support_hdr_image_only_dimming")) {
                    return Boolean.valueOf(m2());
                }
                break;
            case -501691816:
                if (a10.equals("is_support_use_operate_rate")) {
                    return Boolean.valueOf(a3());
                }
                break;
            case -483931695:
                if (a10.equals("is_interactive_segment_support")) {
                    return Boolean.valueOf(l0());
                }
                break;
            case -463198154:
                if (a10.equals("feature_is_support_camera_jpeg_exif_thumbnail")) {
                    return Boolean.valueOf(H());
                }
                break;
            case -434831372:
                if (a10.equals("is_support_tile_level_optimization")) {
                    return Boolean.valueOf(Y2());
                }
                break;
            case -423653140:
                if (a10.equals("feature_is_support_color_watermark")) {
                    return Boolean.valueOf(M());
                }
                break;
            case -417338597:
                if (a10.equals("is_tablet")) {
                    return Boolean.valueOf(g3());
                }
                break;
            case -397165507:
                if (a10.equals("feature_is_support_video_extract_olive")) {
                    return Boolean.valueOf(d3());
                }
                break;
            case -344328972:
                if (a10.equals("video_auto_play_default_value")) {
                    return Boolean.valueOf(x());
                }
                break;
            case -340974227:
                if (a10.equals("feature_is_support_dealy_1500_hide_seamless_transition")) {
                    return Boolean.valueOf(Q1());
                }
                break;
            case -332919466:
                if (a10.equals("feature_is_support_theme_classify")) {
                    return Boolean.valueOf(X2());
                }
                break;
            case -319277431:
                if (a10.equals("is_support_high_brightness")) {
                    return Boolean.valueOf(y(w()));
                }
                break;
            case -317979684:
                if (a10.equals("feature_is_support_edr_listener")) {
                    return Boolean.valueOf(Y1());
                }
                break;
            case -298431240:
                if (a10.equals("is_fold_remap_display_disabled")) {
                    return Boolean.valueOf(X());
                }
                break;
            case -249179775:
                if (a10.equals("feature_is_support_google_pass_scan")) {
                    return Boolean.valueOf(b2());
                }
                break;
            case -224602983:
                if (a10.equals("feature_is_support_lonely_planet_watermark")) {
                    return Boolean.valueOf(s0());
                }
                break;
            case -174053250:
                if (a10.equals("is_container_user")) {
                    return Boolean.valueOf(((Boolean) lazy4.getValue()).booleanValue());
                }
                break;
            case -160586113:
                if (a10.equals("is_support_render_spring_anim")) {
                    return Boolean.valueOf(J2());
                }
                break;
            case -152898236:
                if (a10.equals("feature_is_support_ai_best_take_recommend")) {
                    return Boolean.valueOf(q1());
                }
                break;
            case -84473721:
                if (a10.equals("feature_is_support_ai_dereflection")) {
                    return Boolean.valueOf(((Boolean) this.D1.getValue()).booleanValue());
                }
                break;
            case -78964429:
                if (a10.equals("feature_is_support_blurring")) {
                    return Boolean.valueOf(E());
                }
                break;
            case -75360235:
                if (a10.equals("feature_is_support_ocrembedding")) {
                    return Boolean.valueOf(A0());
                }
                break;
            case -52899790:
                if (a10.equals("feature_is_support_200m_edit")) {
                    return Boolean.valueOf(n1());
                }
                break;
            case -41170574:
                if (a10.equals("feature_is_support_high_brightness")) {
                    return Boolean.valueOf(i2());
                }
                break;
            case -37174845:
                if (a10.equals("feature_is_support_ai_deblur")) {
                    return Boolean.valueOf(((Boolean) this.I1.getValue()).booleanValue());
                }
                break;
            case -33461485:
                if (a10.equals("is_light_os_anim_level")) {
                    return Boolean.valueOf(n0());
                }
                break;
            case -28571250:
                if (a10.equals("is_children_mode")) {
                    return Boolean.valueOf(((Boolean) lazy3.getValue()).booleanValue());
                }
                break;
            case -20113502:
                if (a10.equals("feature_is_support_rm_image_quality_enhance")) {
                    if (((Boolean) this.x2.getValue()).booleanValue() || ((Boolean) lazy.getValue()).booleanValue()) {
                        z10 = true;
                    }
                    return Boolean.valueOf(z10);
                }
                break;
            case 534361:
                if (a10.equals("feature_is_support_hassel_device")) {
                    return Boolean.valueOf(e2());
                }
                break;
            case 24082643:
                if (a10.equals("feature_is_support_ai_filter")) {
                    return Boolean.valueOf(w1());
                }
                break;
            case 29003328:
                if (a10.equals("feature_is_support_auto_hdr_brighten")) {
                    return Boolean.valueOf(e0());
                }
                break;
            case 48537085:
                if (a10.equals("feature_is_p010_model_platform")) {
                    return Boolean.valueOf(D0());
                }
                break;
            case 61646006:
                if (a10.equals("feature_is_support_recycle_album_passwd")) {
                    return Boolean.valueOf(N2());
                }
                break;
            case 62590119:
                if (a10.equals("feature_is_support_label_graph")) {
                    return Boolean.valueOf(m0());
                }
                break;
            case 64703861:
                if (a10.equals("is_support_image_edr_rate")) {
                    return Boolean.valueOf(t1());
                }
                break;
            case 68154087:
                if (a10.equals("feature_is_support_ai_eliminate")) {
                    return Boolean.valueOf(z());
                }
                break;
            case 86403114:
                if (a10.equals("feature_is_support_uhdr_transform")) {
                    return Boolean.valueOf(((Boolean) this.F0.getValue()).booleanValue());
                }
                break;
            case 99107697:
                if (a10.equals("is_product_light")) {
                    return Boolean.valueOf(O0());
                }
                break;
            case 114559329:
                if (a10.equals("feature_privacy_is_support_caption")) {
                    return Boolean.valueOf(L0());
                }
                break;
            case 129358183:
                if (a10.equals("is_multi_display")) {
                    if (W() && X()) {
                        z10 = true;
                    }
                    return Boolean.valueOf(z10);
                }
                break;
            case 172537105:
                if (a10.equals("is_support_brighten_uniformity")) {
                    return Boolean.valueOf(J1());
                }
                break;
            case 206149531:
                if (a10.equals("feature_is_support_photo_editor_watermark")) {
                    return Boolean.valueOf(((Boolean) this.a1.getValue()).booleanValue());
                }
                break;
            case 230227769:
                if (a10.equals("feature_is_support_photo_page_light_theme")) {
                    return Boolean.valueOf(I2());
                }
                break;
            case 305223147:
                if (a10.equals("feature_is_support_system_setting_search")) {
                    return Boolean.valueOf(W2());
                }
                break;
            case 333579614:
                if (a10.equals("feature_is_pre_transition_disabled")) {
                    return Boolean.valueOf(I0());
                }
                break;
            case 352185309:
                if (a10.equals("feature_is_support_auto_hdr_vision_brighten")) {
                    return Boolean.valueOf(g0());
                }
                break;
            case 362303953:
                if (a10.equals("feature_is_support_privacy_watermark")) {
                    return Boolean.valueOf(N0());
                }
                break;
            case 386616835:
                if (a10.equals("feature_is_support_portrait_blur_hdr_edit")) {
                    return Boolean.valueOf(G0());
                }
                break;
            case 413599843:
                if (a10.equals("feature_is_camera_review_rotate_supported")) {
                    return Boolean.valueOf(I());
                }
                break;
            case 416030607:
                if (a10.equals("feature_is_support_super_text_v1_convert_ppt_doc")) {
                    return Boolean.valueOf(i1());
                }
                break;
            case 424673662:
                if (a10.equals("feature_is_support_cast_presentation")) {
                    return Boolean.valueOf(J0());
                }
                break;
            case 443754723:
                if (a10.equals("feature_is_open_edit_25M_level")) {
                    return Boolean.valueOf(o1());
                }
                break;
            case 450021961:
                if (a10.equals("feature_is_tilt_shift_blur_supported")) {
                    return Boolean.valueOf(h3());
                }
                break;
            case 472013126:
                if (a10.equals("feature_is_support_dolby_brighten")) {
                    return Boolean.valueOf(P());
                }
                break;
            case 493339557:
                if (a10.equals("feature_is_support_collage_popout")) {
                    return Boolean.valueOf(L1());
                }
                break;
            case 505992280:
                if (a10.equals("feature_is_device_support_ai_eliminate")) {
                    return Boolean.valueOf(N());
                }
                break;
            case 508764195:
                if (a10.equals("feature_is_support_ai_face_hd")) {
                    return Boolean.valueOf(((Boolean) lazy.getValue()).booleanValue());
                }
                break;
            case 519746677:
                if (a10.equals("feature_is_support_cshot_continuation")) {
                    return Boolean.valueOf(M1());
                }
                break;
            case 520725468:
                if (a10.equals("feature_is_support_portrait_blur_after_os16")) {
                    return Boolean.valueOf(((Boolean) this.T0.getValue()).booleanValue());
                }
                break;
            case 530546483:
                if (a10.equals("feature_is_support_spring_festival_watermark")) {
                    return Boolean.FALSE;
                }
                break;
            case 576248739:
                if (a10.equals("is_mtk_platform")) {
                    return Boolean.valueOf(w0());
                }
                break;
            case 578714030:
                if (a10.equals("feature_is_support_map_page")) {
                    return Boolean.valueOf(u0());
                }
                break;
            case 583674075:
                if (a10.equals("is_softbank")) {
                    return Boolean.valueOf(Intrinsics.areEqual(m7a.R6("operator", null), "SOFTBANK"));
                }
                break;
            case 658423070:
                if (a10.equals("feature_is_support_auto_dolby_brighten")) {
                    return Boolean.valueOf(O());
                }
                break;
            case 733846946:
                if (a10.equals("feature_is_support_video_wallpaper")) {
                    return Boolean.valueOf(e3());
                }
                break;
            case 767814870:
                if (a10.equals("feature_is_support_group_photo")) {
                    return Boolean.valueOf(c2());
                }
                break;
            case 774335851:
                if (a10.equals("feature_is_support_privacy_protection_assistant")) {
                    return Boolean.valueOf(M0());
                }
                break;
            case 775792821:
                if (a10.equals("feature_is_support_hdr_vision_brighten")) {
                    return Boolean.valueOf(h0());
                }
                break;
            case 776197349:
                if (a10.equals("is_single_surfaceview_device")) {
                    return Boolean.valueOf(((Boolean) this.p3.getValue()).booleanValue());
                }
                break;
            case 809821628:
                if (a10.equals("feature_is_support_user_custom_gallery_share")) {
                    return Boolean.valueOf(!a0());
                }
                break;
            case 820243659:
                if (a10.equals("feature_is_support_google_cloud")) {
                    return Boolean.valueOf(((Boolean) lazy2.getValue()).booleanValue());
                }
                break;
            case 824303479:
                if (a10.equals("feature_is_support_rm_ai_deblur")) {
                    return Boolean.valueOf(((Boolean) this.H1.getValue()).booleanValue());
                }
                break;
            case 864337199:
                if (a10.equals("feature_is_support_lns_dot_matrix_effect")) {
                    return Boolean.valueOf(X1());
                }
                break;
            case 881139388:
                if (a10.equals("feature_is_low_performance_device")) {
                    return Boolean.valueOf(t0());
                }
                break;
            case 902910429:
                if (a10.equals("feature_is_support_raw_edit")) {
                    return Boolean.valueOf(V0());
                }
                break;
            case 927602045:
                if (a10.equals("feature_is_support_beauty_entrance")) {
                    return Boolean.valueOf(H1());
                }
                break;
            case 961666375:
                if (a10.equals("feature_is_support_ultra_hdr")) {
                    return Boolean.valueOf(k3());
                }
                break;
            case 968321235:
                if (a10.equals("feature_is_support_senior_picked")) {
                    return Boolean.valueOf(P2());
                }
                break;
            case 970120911:
                if (a10.equals("feature_is_support_user_custom_safe_box")) {
                    return Boolean.valueOf(!X0());
                }
                break;
            case 1027870181:
                if (a10.equals("feature_is_support_safe_box_album")) {
                    if (K0() && !((Boolean) lazy4.getValue()).booleanValue() && !((Boolean) lazy3.getValue()).booleanValue()) {
                        z10 = true;
                    }
                    return Boolean.valueOf(z10);
                }
                break;
            case 1030606319:
                if (a10.equals("feature_is_support_border_caption")) {
                    return Boolean.valueOf(I1());
                }
                break;
            case 1057136713:
                if (a10.equals("feature_is_support_edit_video_hdr_brighten")) {
                    return Boolean.valueOf(R());
                }
                break;
            case 1086371452:
                if (a10.equals("anim_quick_short")) {
                    return Boolean.valueOf(E0());
                }
                break;
            case 1087598653:
                if (a10.equals("feature_is_support_gif_synthesis")) {
                    return Boolean.valueOf(b0());
                }
                break;
            case 1097781781:
                if (a10.equals("feature_is_system_support_120_fps_playback")) {
                    return Boolean.valueOf(f3());
                }
                break;
            case 1117711297:
                if (a10.equals("feature_is_support_deblur_recommend")) {
                    return Boolean.valueOf(O1());
                }
                break;
            case 1127640100:
                if (a10.equals("feature_is_support_ai_lighting_recommend")) {
                    return Boolean.valueOf(B1());
                }
                break;
            case 1147411851:
                if (a10.equals("is_support_hdr10plus_encode")) {
                    return Boolean.valueOf(g2());
                }
                break;
            case 1169645995:
                if (a10.equals("feature_is_support_image_quality_enhance_recommend")) {
                    return Boolean.valueOf(k2());
                }
                break;
            case 1178656414:
                if (a10.equals("feature_is_enable_menu_inflate_postpone")) {
                    return Boolean.valueOf(U());
                }
                break;
            case 1218817913:
                if (a10.equals("feature_is_immersive_presentation_supported")) {
                    return Boolean.valueOf(((Boolean) this.n1.getValue()).booleanValue());
                }
                break;
            case 1263530636:
                if (a10.equals("feature_is_support_uhdr_edit")) {
                    return Boolean.valueOf(((Boolean) this.G0.getValue()).booleanValue());
                }
                break;
            case 1264285897:
                if (a10.equals("feature_is_support_ipu_beauty")) {
                    return Boolean.valueOf(((Boolean) this.w1.getValue()).booleanValue());
                }
                break;
            case 1270234886:
                if (a10.equals("feature_is_support_photo_thumb_line")) {
                    return Boolean.valueOf(K2());
                }
                break;
            case 1314746350:
                if (a10.equals("feature_is_support_multi_4k_live_player")) {
                    return Boolean.valueOf(t2());
                }
                break;
            case 1345252049:
                if (a10.equals("feature_is_support_photo_page_hdr_video_olive_self_transform")) {
                    return Boolean.valueOf(G2());
                }
                break;
            case 1355670741:
                if (a10.equals("feature_is_support_flaw_recommend")) {
                    return Boolean.valueOf(Z1());
                }
                break;
            case 1372091051:
                if (a10.equals("get_super_text_v1_ocr_supported_suspend")) {
                    return Boolean.valueOf(k1());
                }
                break;
            case 1377839254:
                if (a10.equals("feature_is_support_local_anti_spam")) {
                    return Boolean.valueOf(q2());
                }
                break;
            case 1382822853:
                if (a10.equals("feature_is_support_ipu_filter")) {
                    return Boolean.valueOf(l2());
                }
                break;
            case 1390184404:
                if (a10.equals("feature_is_support_photo_page_hdr_video_olive_transform")) {
                    return Boolean.valueOf(H2());
                }
                break;
            case 1397105637:
                if (a10.equals("feature_is_support_brighten_compare")) {
                    return Boolean.valueOf(F());
                }
                break;
            case 1426219781:
                if (a10.equals("feature_is_support_album_safe_box")) {
                    if (K0() && !((Boolean) lazy4.getValue()).booleanValue() && !((Boolean) lazy3.getValue()).booleanValue() && C1()) {
                        z10 = true;
                    }
                    return Boolean.valueOf(z10);
                }
                break;
            case 1435208491:
                if (a10.equals("feature_is_camera_config_new_project")) {
                    return Boolean.valueOf(G());
                }
                break;
            case 1452989050:
                if (a10.equals("feature_is_support_timeline_page_multi_view_switch")) {
                    return Boolean.valueOf(i3());
                }
                break;
            case 1462579285:
                if (a10.equals("feature_is_support_ai_lighting_recommend_introduction")) {
                    return Boolean.valueOf(y1());
                }
                break;
            case 1467917557:
                if (a10.equals("is_support_olive_edr_rate")) {
                    return Boolean.valueOf(u1());
                }
                break;
            case 1471701752:
                if (a10.equals("get_super_text_v3_jump_ocr_scanner_supported")) {
                    return Boolean.valueOf(f1());
                }
                break;
            case 1489314779:
                if (a10.equals("feature_is_background_blur_supported")) {
                    return Boolean.valueOf(D());
                }
                break;
            case 1509176602:
                if (a10.equals("is_support_dolby_decode")) {
                    return Boolean.valueOf(S1());
                }
                break;
            case 1531321856:
                if (a10.equals("is_multi_system_user")) {
                    return Boolean.valueOf(y0());
                }
                break;
            case 1546117442:
                if (a10.equals("is_support_dolby_encode")) {
                    return Boolean.valueOf(T1());
                }
                break;
            case 1596885369:
                if (a10.equals("feature_is_support_portrait_blur_before_os16")) {
                    return Boolean.valueOf(((Boolean) this.S0.getValue()).booleanValue());
                }
                break;
            case 1599338122:
                if (a10.equals("feature_is_support_ipu_front_blur")) {
                    return Boolean.valueOf(i0());
                }
                break;
            case 1601546762:
                if (a10.equals("feature_is_support_cast_adaption")) {
                    return Boolean.valueOf(L());
                }
                break;
            case 1611413722:
                if (a10.equals("feature_is_support_super_text_v1_convert_doc")) {
                    return Boolean.valueOf(g1());
                }
                break;
            case 1615122798:
                if (a10.equals("feature_is_support_passerby_recommend")) {
                    return Boolean.valueOf(E2());
                }
                break;
            case 1629834980:
                if (a10.equals("feature_is_support_ocs_auth")) {
                    return Boolean.valueOf(w2());
                }
                break;
            case 1635948348:
                if (a10.equals("feature_is_support_local_hdr_on_sub_display")) {
                    return Boolean.valueOf(r0());
                }
                break;
            case 1639999912:
                if (a10.equals("feature_is_support_expression_opt")) {
                    return Boolean.valueOf(B());
                }
                break;
            case 1673589242:
                if (a10.equals("is_support_dolby_encode_accelerate")) {
                    return Boolean.valueOf(U1());
                }
                break;
            case 1710399218:
                if (a10.equals("feature_is_support_olive_hdr_video")) {
                    return Boolean.valueOf(A2());
                }
                break;
            case 1735372289:
                if (a10.equals("feature_is_support_disable_local_hdr_layer")) {
                    return Boolean.valueOf(R1());
                }
                break;
            case 1739411981:
                if (a10.equals("is_support_dolby_gpu_decode")) {
                    return Boolean.valueOf(V1());
                }
                break;
            case 1742936037:
                if (a10.equals("is_single_4k_codec_device")) {
                    return Boolean.valueOf(b1());
                }
                break;
            case 1775927728:
                if (a10.equals("feature_is_support_live_photo_slow_motion")) {
                    return Boolean.valueOf(n2());
                }
                break;
            case 1813732140:
                if (a10.equals("feature_is_support_lumo_watermark")) {
                    return Boolean.valueOf(r2());
                }
                break;
            case 1838968812:
                if (a10.equals("feature_is_support_olive_frame_fillter")) {
                    return Boolean.valueOf(z2());
                }
                break;
            case 1945855383:
                if (a10.equals("feature_is_new_date_taken_parse_enabled")) {
                    return Boolean.valueOf(z0());
                }
                break;
            case 1954428596:
                if (a10.equals("feature_is_support_side_pane")) {
                    return Boolean.valueOf(S2());
                }
                break;
            case 1974236345:
                if (a10.equals("feature_is_support_watermark_master")) {
                    return Boolean.valueOf(z1());
                }
                break;
            case 1989769147:
                if (a10.equals("feature_is_phone_clone_disabled")) {
                    return Boolean.valueOf(AppFeatureProviderUtils.e(context.getContentResolver(), u()));
                }
                break;
            case 2000021654:
                if (a10.equals("single_dolby_codec_devices")) {
                    return Boolean.valueOf(d1());
                }
                break;
            case 2029226893:
                if (a10.equals("feature_is_support_olive_extract_uhdr_frame")) {
                    return Boolean.valueOf(y2());
                }
                break;
            case 2053803883:
                if (a10.equals("feature_is_support_health_classify")) {
                    return Boolean.valueOf(h2());
                }
                break;
            case 2081750079:
                if (a10.equals("is_cmcc")) {
                    String s9 = s();
                    r();
                    return Boolean.valueOf(AppFeatureProviderUtils.e(context.getContentResolver(), s9));
                }
                break;
            case 2081841654:
                if (a10.equals("is_fold")) {
                    return Boolean.valueOf(W());
                }
                break;
            case 2083713193:
                if (a10.equals("feature_is_support_ai_id_photo")) {
                    return Boolean.valueOf(A());
                }
                break;
            case 2098653166:
                if (a10.equals("feature_is_support_image_quality_enhance")) {
                    return Boolean.valueOf(((Boolean) this.z1.getValue()).booleanValue());
                }
                break;
            case 2109195730:
                if (a10.equals("feature_is_support_super_text_v1_convert_excel_doc")) {
                    return Boolean.valueOf(h1());
                }
                break;
        }
        return null;
    }

    public final boolean g0() {
        return ((Boolean) this.P0.getValue()).booleanValue();
    }

    public final boolean g1() {
        return ((Boolean) this.X.getValue()).booleanValue();
    }

    public final boolean g2() {
        return ((Boolean) this.b2.getValue()).booleanValue();
    }

    public final boolean g3() {
        return ((Boolean) this.i2.getValue()).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Long h(rq4 rq4, long j9) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        String str = rq4.f9574a;
        switch (str.hashCode()) {
            case -1987933653:
                if (str.equals("lns_short_long_press_time_out_in_ms")) {
                    return Long.valueOf(((Number) this.s0.getValue()).longValue());
                }
                break;
            case -1564132428:
                if (str.equals("video_screen_burn_in_warn_duration")) {
                    return 60000L;
                }
                break;
            case -1368773909:
                if (str.equals("olive_clip_play_position_max_limit_in_ms")) {
                    return Long.valueOf(((Number) this.q0.getValue()).longValue());
                }
                break;
            case -534745130:
                if (str.equals("popout_olive_duration_limit")) {
                    return 10000000L;
                }
                break;
            case -106136168:
                if (str.equals("olive_played_threshold_time_for_lns_show_in_ms")) {
                    return Long.valueOf(((Number) this.r0.getValue()).longValue());
                }
                break;
            case 168383188:
                if (str.equals("image_screen_burn_in_warn_duration")) {
                    return 300000L;
                }
                break;
        }
        return null;
    }

    public final boolean h0() {
        return ((Boolean) this.O0.getValue()).booleanValue();
    }

    public final boolean h1() {
        return ((Boolean) this.b0.getValue()).booleanValue();
    }

    public final boolean h2() {
        return ((Boolean) this.A3.getValue()).booleanValue();
    }

    public final boolean h3() {
        return ((Boolean) this.p1.getValue()).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.dna
    public final Integer i(rq4 rq4, int i9) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        String str = rq4.f9574a;
        switch (str.hashCode()) {
            case -1169078595:
                if (str.equals("popout_over_time_duration")) {
                    return 6000;
                }
                break;
            case -1075262664:
                if (str.equals("editor_olive_to_gif_max_duration")) {
                    return 10;
                }
                break;
            case -971815119:
                if (str.equals("collage_support_export_limit_resolution_on_8g_memory")) {
                    return Integer.valueOf((int) BmLocated.HALF_LEFT_BOTTOM);
                }
                break;
            case -970467940:
                if (str.equals("popout_photo_count_limit")) {
                    return 3;
                }
                break;
            case -967434768:
                if (str.equals("collage_support_export_limit_resolution_on_other_memory")) {
                    return 2560;
                }
                break;
            case -737907734:
                if (str.equals("collage_export_join_image_limit_resolution")) {
                    return Integer.MAX_VALUE;
                }
                break;
            case -506336353:
                if (str.equals("video_editor_olive_save_max_duration")) {
                    return 3;
                }
                break;
            case -347457567:
                if (str.equals("default_tile_max_count")) {
                    return Integer.valueOf(((Number) this.q3.getValue()).intValue());
                }
                break;
            case -228638443:
                if (str.equals("brighten_version_dolby")) {
                    return Integer.valueOf(((Number) this.z0.getValue()).intValue());
                }
                break;
            case -155201519:
                if (str.equals("synthesis_count_olive_threshold_max")) {
                    return 70;
                }
                break;
            case -81920737:
                if (str.equals("api_level")) {
                    return Integer.valueOf(Build.VERSION.SDK_INT);
                }
                break;
            case 63621471:
                if (str.equals("brighten_version_local_hdr")) {
                    return Integer.valueOf(p());
                }
                break;
            case 63949274:
                if (str.equals("collage_support_export_limit_resolution_on_12g_memory")) {
                    return 8192;
                }
                break;
            case 394020177:
                if (str.equals("popout_scale_percentage")) {
                    return 100;
                }
                break;
            case 463423180:
                if (str.equals("popout_photo_size_limit")) {
                    return 512;
                }
                break;
            case 508645214:
                if (str.equals("collage_export_join_image_resolution_ratio_threshold")) {
                    return 4;
                }
                break;
            case 530354668:
                if (str.equals("collage_support_edit_max_olive_duration")) {
                    return 10000;
                }
                break;
            case 1245763337:
                if (str.equals("photo_view_default_present_type")) {
                    return Integer.valueOf(((Number) this.D3.getValue()).intValue());
                }
                break;
            case 1255498313:
                if (str.equals("sticker_quantity_limit")) {
                    return Integer.valueOf(((Number) this.L2.getValue()).intValue());
                }
                break;
            case 1356378804:
                if (str.equals("popout_olive_frame_rate_limit")) {
                    return 15;
                }
                break;
            case 1675505101:
                if (str.equals("feature_big_cache_mode_level")) {
                    return Integer.valueOf(((Number) this.K2.getValue()).intValue());
                }
                break;
            case 1930714990:
                if (str.equals("popout_olive_resolution_limit")) {
                    return 720;
                }
                break;
            case 1963035437:
                if (str.equals("collage_support_export_limit_resolution_on_4g_memory")) {
                    return 4096;
                }
                break;
            case 2137040792:
                if (str.equals("popout_photo_ratio_limit")) {
                    return 3;
                }
                break;
        }
        return null;
    }

    public final boolean i0() {
        return ((Boolean) this.f1.getValue()).booleanValue();
    }

    public final boolean i1() {
        return ((Boolean) this.Y.getValue()).booleanValue();
    }

    public final boolean i2() {
        return ((Boolean) this.m2.getValue()).booleanValue();
    }

    public final boolean i3() {
        return ((Boolean) this.U.getValue()).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.dna
    public final void j(rq4 rq4, l7a l7a) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        Intrinsics.checkNotNullParameter(l7a, "listener");
        throw new UnsupportedOperationException("Not support for this config:" + rq4.f9574a);
    }

    public final boolean j0() {
        return ((Boolean) this.e1.getValue()).booleanValue();
    }

    public final boolean j1() {
        return ((Boolean) this.Z.getValue()).booleanValue();
    }

    public final boolean j2() {
        return ((Boolean) this.Z1.getValue()).booleanValue();
    }

    public final boolean j3() {
        return ((Boolean) this.P.getValue()).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.dna
    public final void k(Object obj, rq4 rq4) {
        Intrinsics.checkNotNullParameter(rq4, "configNode");
        throw new UnsupportedOperationException("Not support for this config:" + rq4.f9574a);
    }

    public final boolean k0() {
        return ((Boolean) this.d1.getValue()).booleanValue();
    }

    public final boolean k1() {
        return ((Boolean) this.R.getValue()).booleanValue();
    }

    public final boolean k2() {
        boolean z9;
        long currentTimeMillis = System.currentTimeMillis();
        if (bi8.f2380a) {
            z9 = ((Boolean) ci8.G2.getValue()).booleanValue();
        } else {
            z9 = false;
        }
        if (z9) {
            kg8.e("OtherSystemStorage", "[isSupportImageQualityEnhanceRecommend] is support from debug command", null);
            return true;
        }
        m7a m7a = this.b;
        Boolean l62 = m7a.l6("is_realme_brand", false);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(l62, bool)) {
            if (!((Boolean) this.x2.getValue()).booleanValue()) {
                kg8.e("OtherSystemStorage", "[isSupportImageQualityEnhanceRecommend] isSupport:false, because device is not support", null);
                return false;
            }
        } else if (!((Boolean) this.z1.getValue()).booleanValue()) {
            kg8.e("OtherSystemStorage", "[isSupportImageQualityEnhanceRecommend] isSupport:false, because device is not support", null);
            return false;
        } else if (!F0("image_quality_enhance_detect_state")) {
            kg8.e("OtherSystemStorage", "[isSupportImageQualityEnhanceRecommend] plugin unavailable", null);
            return false;
        }
        if (!Z1()) {
            kg8.e("OtherSystemStorage", "[isSupportImageQualityEnhanceRecommend] isSupport:false because don't support flawRecommend", null);
            return false;
        } else if (Q() || Intrinsics.areEqual(m7a.l6("is_authorize_access_image_quality_enhance", false), bool)) {
            xn.c(currentTimeMillis, new StringBuilder("[isSupportImageQualityEnhanceRecommend] support:true. cost time: "), "OtherSystemStorage", null);
            return true;
        } else {
            kg8.e("OtherSystemStorage", "[isSupportImageQualityEnhanceRecommend] isSupport:false, because don't agree gallery export privacy", null);
            return false;
        }
    }

    public final boolean k3() {
        return ((Boolean) this.C0.getValue()).booleanValue();
    }

    public final boolean l0() {
        return ((Boolean) this.O1.getValue()).booleanValue();
    }

    public final Boolean l1() {
        if (this.Q == null) {
            try {
                Object unused = BuildersKt__BuildersKt.runBlocking$default(null, new s2(this, null), 1, null);
            } catch (TimeoutCancellationException e10) {
                kg8.o("OtherSystemStorage", "isSuperTextV2Supported get failed, " + e10.getMessage(), null);
            }
        }
        return this.Q;
    }

    public final boolean l2() {
        return ((Boolean) this.v1.getValue()).booleanValue();
    }

    public final boolean l3() {
        return ((Boolean) this.d2.getValue()).booleanValue();
    }

    public final boolean m0() {
        return xxb.d(this.f5946a);
    }

    public final boolean m1() {
        return ((Boolean) this.u1.getValue()).booleanValue();
    }

    public final boolean m2() {
        return ((Boolean) this.S2.getValue()).booleanValue();
    }

    public final boolean n0() {
        return ((Boolean) this.N3.getValue()).booleanValue();
    }

    public final boolean n1() {
        return ((Boolean) this.r1.getValue()).booleanValue();
    }

    public final boolean n2() {
        return ((Boolean) this.G1.getValue()).booleanValue();
    }

    public final boolean o0() {
        return ((Boolean) this.e0.getValue()).booleanValue();
    }

    public final boolean o1() {
        return ((Boolean) this.s1.getValue()).booleanValue();
    }

    public final boolean o2() {
        return ((Boolean) this.h0.getValue()).booleanValue();
    }

    public final int p() {
        return ((Number) this.y0.getValue()).intValue();
    }

    public final boolean p0() {
        return ((Boolean) this.H0.getValue()).booleanValue();
    }

    public final boolean p1() {
        if (((Boolean) bi8.c.getValue()).booleanValue()) {
            kg8.e("OtherSystemStorage", "[isSupportAIBestTake] is support from debug command", null);
            return true;
        }
        m7a m7a = this.b;
        boolean z9 = false;
        if (Intrinsics.areEqual(m7a.l6("is_realme_brand", false), Boolean.TRUE)) {
            return ((Boolean) this.L1.getValue()).booleanValue();
        }
        Lazy lazy = yb.f12477a;
        Intrinsics.checkNotNullParameter(m7a, "configAbility");
        if (csd.b(36) && yb.b(m7a, (List) vp4.A.getValue())) {
            z9 = true;
        }
        if (z9) {
            return true;
        }
        return ((Boolean) this.K1.getValue()).booleanValue();
    }

    public final boolean p2() {
        return ((Boolean) this.g0.getValue()).booleanValue();
    }

    public final String q() {
        return (String) this.d.getValue();
    }

    public final boolean q0() {
        return ((Boolean) this.A0.getValue()).booleanValue();
    }

    public final boolean q1() {
        if (!p1()) {
            kg8.e("OtherSystemStorage", "[isSupportAIBestTakeRecommend] isSupport:false, because device is not support", null);
            return false;
        } else if (!((Boolean) this.N1.getValue()).booleanValue()) {
            kg8.e("OtherSystemStorage", "[isSupportAIBestTakeRecommend] isSupport:false, because not support intellifunc recommend", null);
            return false;
        } else if (Q() && !tcd.a("authorize_request_server_update_and_download", false)) {
            kg8.c("OtherSystemStorage", 3, w2.INSTANCE);
            return false;
        } else if (!tcd.a("use_open_network", false)) {
            kg8.c("OtherSystemStorage", 3, x2.INSTANCE);
            return false;
        } else if (!F0("ai_best_take_detect_state")) {
            kg8.e("OtherSystemStorage", "[isSupportAIBestTakeRecommend] is not support PluginRecommendAvailable", null);
            return false;
        } else {
            m7a m7a = this.b;
            if (!Intrinsics.areEqual(m7a.l6("is_agree_ai_unit_privacy", false), Boolean.TRUE)) {
                kg8.e("OtherSystemStorage", "[isSupportAIBestTakeRecommend] is not support AGREE_AI_UNIT_PRIVACY", null);
                return false;
            }
            kg8.e("OtherSystemStorage", "[isSupportAIBestTakeRecommend] isSupport:true, IS_AGREE_AI_UNIT_PRIVACY:" + m7a.l6("is_agree_ai_unit_privacy", false), null);
            return true;
        }
    }

    public final boolean q2() {
        return ((Boolean) this.B1.getValue()).booleanValue();
    }

    public final String r() {
        return (String) this.k.getValue();
    }

    public final boolean r0() {
        return ((Boolean) this.J0.getValue()).booleanValue();
    }

    public final boolean r1() {
        return ((Boolean) this.s3.getValue()).booleanValue();
    }

    public final boolean r2() {
        return ((Boolean) this.Y2.getValue()).booleanValue();
    }

    public final String s() {
        return (String) this.j.getValue();
    }

    public final boolean s0() {
        return ((Boolean) this.Y0.getValue()).booleanValue();
    }

    public final boolean s1() {
        return ((Boolean) this.M.getValue()).booleanValue();
    }

    public final boolean s2() {
        return ((Boolean) this.n3.getValue()).booleanValue();
    }

    public final String t() {
        return (String) this.c.getValue();
    }

    public final boolean t0() {
        return ((Boolean) this.u3.getValue()).booleanValue();
    }

    public final boolean t1() {
        return ((Boolean) this.j3.getValue()).booleanValue();
    }

    public final boolean t2() {
        return ((Boolean) this.H3.getValue()).booleanValue();
    }

    public final String u() {
        return (String) this.i.getValue();
    }

    public final boolean u0() {
        return ((Boolean) this.n0.getValue()).booleanValue();
    }

    public final boolean u1() {
        return ((Boolean) this.k3.getValue()).booleanValue();
    }

    public final boolean u2() {
        return ((Boolean) this.I3.getValue()).booleanValue();
    }

    public final String v() {
        return (String) this.h.getValue();
    }

    public final boolean v0() {
        return ((Boolean) this.O.getValue()).booleanValue();
    }

    public final boolean v1() {
        Context context = this.f5946a;
        boolean a10 = ls7.a(new ls7(context, this.b, new mok(this, 4), null, new u21(context, "os.graphic.gallery.photoeditor.ai_composition", true), 40));
        kg8.c("OtherSystemStorage", 3, new c3(a10, this));
        return a10;
    }

    public final boolean v2() {
        return ((Boolean) this.W2.getValue()).booleanValue();
    }

    public final String w() {
        return (String) this.f.getValue();
    }

    public final boolean w0() {
        return ((Boolean) this.g2.getValue()).booleanValue();
    }

    public final boolean w1() {
        return ((Boolean) this.S1.getValue()).booleanValue();
    }

    public final boolean w2() {
        return ((Boolean) this.j1.getValue()).booleanValue();
    }

    public final boolean x() {
        return ((Boolean) this.t3.getValue()).booleanValue();
    }

    public final boolean x0() {
        boolean z9;
        Boolean j9;
        if (bi8.V()) {
            z9 = yij.b;
        } else {
            ev0.j.getClass();
            ev0.b bVar = ev0.l;
            if (bVar == null || (j9 = bVar.j()) == null) {
                z9 = false;
            } else {
                z9 = j9.booleanValue();
            }
        }
        if (!E1() || !z9) {
            return false;
        }
        return true;
    }

    public final boolean x1() {
        return ((Boolean) this.y2.getValue()).booleanValue();
    }

    public final boolean x2() {
        return ((Boolean) this.p2.getValue()).booleanValue();
    }

    public final boolean y(String str) {
        return this.f5946a.getPackageManager().hasSystemFeature(str);
    }

    public final boolean y0() {
        return ((Boolean) this.e2.getValue()).booleanValue();
    }

    public final boolean y1() {
        return ((Boolean) this.C1.getValue()).booleanValue();
    }

    public final boolean y2() {
        return ((Boolean) this.E3.getValue()).booleanValue();
    }

    public final boolean z() {
        boolean z9;
        boolean z10;
        boolean z11;
        m7a m7a = this.b;
        boolean z12 = false;
        Boolean l62 = m7a.l6("feature_is_device_support_ai_eliminate", false);
        if (l62 != null) {
            z9 = l62.booleanValue();
        } else {
            z9 = false;
        }
        Integer d42 = m7a.d4(0, "ai_eliminate_detect_state");
        if ((d42 != null && d42.intValue() == 8) || ((d42 != null && d42.intValue() == 9) || (d42 != null && d42.intValue() == 10))) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (d42 != null && d42.intValue() == 12) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z9 && !z10 && !z11) {
            z12 = true;
        }
        kg8.i("OtherSystemStorage", new j(z12, z9, z10, z11), 2);
        return z12;
    }

    public final boolean z0() {
        return ((Boolean) this.a0.getValue()).booleanValue();
    }

    public final boolean z1() {
        return ((Boolean) this.b1.getValue()).booleanValue();
    }

    public final boolean z2() {
        return ((Boolean) this.q2.getValue()).booleanValue();
    }
}
