package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import com.heytap.okhttp.extension.hubble.HubbleEntity;
import com.heytap.okhttp.extension.track.bean.CallStage;
import com.oplus.aiunit.vision.glm;
import com.oplus.aiunit.vision.qx9;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CallTrackHelper.kt */
/* loaded from: classes6.dex */
public final class vw2 {
    public final ArrayList A;
    public final ArrayList B;
    public final ArrayList C;
    public final ArrayList D;
    public final ArrayList E;
    public final ArrayList F;
    public final ArrayList G;
    public int H;
    public int I;
    public int J;
    public int K;
    public final ArrayList L;
    public final ArrayList M;
    public gr4 N;
    public hr4 O;
    public String P;
    public y4j Q;
    public String R;
    public int S;
    public String T;
    public String U;
    public final l1a V;

    /* renamed from: a  reason: collision with root package name */
    public final j0c f11444a;
    public final elm b;
    public final h7l c;
    public final sh5 d;
    public final Lazy e;
    public final String f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;
    public long m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public String y;
    public Integer z;

    /* compiled from: CallTrackHelper.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<l3a> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final l3a invoke() {
            qx9.k.getClass();
            return (l3a) qx9.c.b(l3a.class);
        }
    }

    public vw2(l1a l1a) {
        boolean z;
        elm dld;
        Intrinsics.checkNotNullParameter(l1a, "statHelper");
        this.V = l1a;
        j0c j0c = l1a.b;
        this.f11444a = j0c;
        Context context = l1a.c;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(j0c, "logger");
        a8l a8l = l1a.f6581a;
        if (a8l != null) {
            dld = new o15(context, a8l, j0c);
        } else {
            try {
                glm.v.getClass();
                glm.b.b();
                z = true;
            } catch (Throwable unused) {
                z = false;
            }
            if (z) {
                dld = new can(j0c);
            } else if (jom.b()) {
                dld = new ban(j0c);
            } else if (jom.a(context)) {
                dld = new aan(context, j0c);
            } else {
                dld = new dld();
            }
        }
        this.b = dld;
        l1a l1a2 = this.V;
        this.c = l1a2.g;
        this.d = l1a2.j;
        this.e = LazyKt.lazy(a.INSTANCE);
        this.f = "CallTrackHelper";
        this.z = -1;
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.C = new ArrayList();
        this.D = new ArrayList();
        this.E = new ArrayList();
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.K = -1;
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.P = "";
        this.R = CallStage.UNKNWON.value();
        this.S = 1;
        this.T = "";
        this.U = "";
    }

    public final void a() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Boolean bool;
        String str9;
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putInt;
        Function0<String> function0;
        h7l h7l = this.c;
        if (h7l.a()) {
            String valueOf = String.valueOf(this.h);
            elm elm = this.b;
            elm.a("dns_time", valueOf);
            elm.a("connect_time", String.valueOf(this.j));
            String obj = this.G.toString();
            String str10 = null;
            if (obj != null) {
                str = vxb.k(obj);
            } else {
                str = null;
            }
            elm.a("connect_time_list", str);
            elm.a("tls_time", String.valueOf(this.x));
            String obj2 = this.F.toString();
            if (obj2 != null) {
                str2 = vxb.k(obj2);
            } else {
                str2 = null;
            }
            elm.a("tls_time_list", str2);
            elm.a("write_header_time", String.valueOf(this.s));
            String obj3 = this.A.toString();
            if (obj3 != null) {
                str3 = vxb.k(obj3);
            } else {
                str3 = null;
            }
            elm.a("write_header_time_list", str3);
            elm.a("write_body_time", String.valueOf(this.t));
            String obj4 = this.B.toString();
            if (obj4 != null) {
                str4 = vxb.k(obj4);
            } else {
                str4 = null;
            }
            elm.a("write_body_time_list", str4);
            elm.a("request_time", String.valueOf(this.w));
            String obj5 = this.E.toString();
            if (obj5 != null) {
                str5 = vxb.k(obj5);
            } else {
                str5 = null;
            }
            elm.a("request_time_list", str5);
            elm.a("read_header_time", String.valueOf(this.u));
            String obj6 = this.C.toString();
            if (obj6 != null) {
                str6 = vxb.k(obj6);
            } else {
                str6 = null;
            }
            elm.a("read_header_time_list", str6);
            elm.a("read_body_time", String.valueOf(this.v));
            String obj7 = this.D.toString();
            if (obj7 != null) {
                str7 = vxb.k(obj7);
            } else {
                str7 = null;
            }
            elm.a("read_body_time_list", str7);
            elm.a(HubbleEntity.COLUMN_DEST_IP, this.T);
            elm.a("protocol", this.U);
            String obj8 = this.L.toString();
            if (obj8 != null) {
                str8 = vxb.k(obj8);
            } else {
                str8 = null;
            }
            elm.a("conn_extra", str8);
            elm.a("is_race", String.valueOf(false));
            elm.a("total_failed_ip_count", String.valueOf(this.I));
            elm.a("total_conn_count", String.valueOf(this.J));
            elm.a("retry_count", String.valueOf(this.K));
            gr4 gr4 = this.N;
            if (gr4 != null) {
                bool = Boolean.valueOf(gr4.j);
            } else {
                bool = null;
            }
            elm.a("is_reuse", String.valueOf(bool));
            elm.a("tls_version", this.y);
            sh5 sh5 = this.d;
            if (sh5 == null || (function0 = sh5.b) == null) {
                str9 = null;
            } else {
                str9 = function0.invoke();
            }
            elm.a("tap_glsb_key", str9);
            gr4 gr42 = this.N;
            if (gr42 == null || !gr42.j) {
                Integer num = this.z;
                if (num != null) {
                    str10 = String.valueOf(num.intValue());
                }
                elm.a("tls_resume", str10);
            }
            SharedPreferences sharedPreferences = h7l.g;
            if (!(sharedPreferences == null || (edit = sharedPreferences.edit()) == null || (putInt = edit.putInt((String) h7l.d.getValue(), h7l.e)) == null)) {
                putInt.apply();
            }
            elm.c();
        }
    }
}
