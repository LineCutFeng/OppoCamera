package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.qx9;
import com.oplus.aiunit.vision.xp5;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okhttp3.httpdns.IpInfo;

/* compiled from: AllnetDnsSub.kt */
/* loaded from: classes6.dex */
public final class tp0 {
    public int b;
    public boolean c;
    public long e;
    public final String k;
    public final wb7 l;
    public final wh5 m;
    public final w0a n;

    /* renamed from: a  reason: collision with root package name */
    public final Object f10451a = new Object();
    public final LinkedHashMap d = new LinkedHashMap();
    public final Lazy f = LazyKt.lazy(new e(this));
    public final Lazy g = LazyKt.lazy(new d(this));
    public final Lazy h = LazyKt.lazy(new b(this));
    public final Lazy i = LazyKt.lazy(c.INSTANCE);
    public final Lazy j = LazyKt.lazy(new f(this));

    /* compiled from: AllnetDnsSub.kt */
    /* loaded from: classes6.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public int f10452a;
        public String b;
        public int c;
        public final List<IpInfo> d;
        public boolean e;
        public boolean f;
        public boolean g;

        public a() {
            this(null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f10452a == aVar.f10452a && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c && Intrinsics.areEqual(this.d, aVar.d) && this.e == aVar.e && this.f == aVar.f && this.g == aVar.g) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2 = this.f10452a * 31;
            String str = this.b;
            int i3 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i4 = (((i2 + i) * 31) + this.c) * 31;
            List<IpInfo> list = this.d;
            if (list != null) {
                i3 = list.hashCode();
            }
            int i5 = (i4 + i3) * 31;
            boolean z = this.e;
            int i6 = 1;
            if (z) {
                z = true;
            }
            int i7 = z ? 1 : 0;
            int i8 = z ? 1 : 0;
            int i9 = z ? 1 : 0;
            int i10 = (i5 + i7) * 31;
            boolean z2 = this.f;
            if (z2) {
                z2 = true;
            }
            int i11 = z2 ? 1 : 0;
            int i12 = z2 ? 1 : 0;
            int i13 = z2 ? 1 : 0;
            int i14 = (i10 + i11) * 31;
            boolean z3 = this.g;
            if (!z3) {
                i6 = z3 ? 1 : 0;
            }
            return i14 + i6;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ExtDnsResult(ret=");
            sb.append(this.f10452a);
            sb.append(", msg=");
            sb.append(this.b);
            sb.append(", version=");
            sb.append(this.c);
            sb.append(", list=");
            sb.append(this.d);
            sb.append(", white=");
            sb.append(this.e);
            sb.append(", black=");
            sb.append(this.f);
            sb.append(", ecFilter=");
            return c21.b(sb, this.g, ")");
        }

        public a(Object obj) {
            ArrayList arrayList = new ArrayList();
            Intrinsics.checkNotNullParameter(arrayList, "list");
            this.f10452a = -1;
            this.b = null;
            this.c = 0;
            this.d = arrayList;
            this.e = false;
            this.f = false;
            this.g = false;
        }
    }

    /* compiled from: AllnetDnsSub.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<l8a> {
        final /* synthetic */ tp0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(tp0 tp0) {
            super(0);
            this.this$0 = tp0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final l8a invoke() {
            return this.this$0.m.f;
        }
    }

    /* compiled from: AllnetDnsSub.kt */
    /* loaded from: classes6.dex */
    public static final class c extends Lambda implements Function0<cpa> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final cpa invoke() {
            qx9.k.getClass();
            return (cpa) qx9.c.b(cpa.class);
        }
    }

    /* compiled from: AllnetDnsSub.kt */
    /* loaded from: classes6.dex */
    public static final class d extends Lambda implements Function0<ExecutorService> {
        final /* synthetic */ tp0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(tp0 tp0) {
            super(0);
            this.this$0 = tp0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorService invoke() {
            return this.this$0.m.g;
        }
    }

    /* compiled from: AllnetDnsSub.kt */
    /* loaded from: classes6.dex */
    public static final class e extends Lambda implements Function0<j0c> {
        final /* synthetic */ tp0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(tp0 tp0) {
            super(0);
            this.this$0 = tp0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final j0c invoke() {
            return this.this$0.m.d;
        }
    }

    /* compiled from: AllnetDnsSub.kt */
    /* loaded from: classes6.dex */
    public static final class f extends Lambda implements Function0<pp5> {
        final /* synthetic */ tp0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(tp0 tp0) {
            super(0);
            this.this$0 = tp0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final pp5 invoke() {
            tp0 tp0 = this.this$0;
            wb7 wb7 = tp0.l;
            j0c b = tp0.b();
            wb7 wb72 = this.this$0.l;
            Intrinsics.checkNotNullParameter(wb72, "env");
            Intrinsics.checkNotNullParameter(wb72, "env");
            xp5.a aVar = new xp5.a();
            tp5 tp5 = tp5.INSTANCE;
            Intrinsics.checkNotNullParameter(tp5, "hostListCall");
            aVar.c = tp5;
            up5 up5 = new up5(wb72);
            Intrinsics.checkNotNullParameter(up5, "lastHost");
            aVar.b = up5;
            vp5 vp5 = vp5.INSTANCE;
            Intrinsics.checkNotNullParameter(vp5, "lastHost");
            aVar.f12215a = vp5;
            wp5 wp5 = new wp5(wb72);
            Intrinsics.checkNotNullParameter(wp5, "retryIpList");
            aVar.d = wp5;
            return new pp5(wb7, b, null, new xp5(wb72, aVar), this.this$0.m);
        }
    }

    public tp0(String str, wb7 wb7, wh5 wh5, w0a w0a) {
        Intrinsics.checkNotNullParameter(str, "host");
        Intrinsics.checkNotNullParameter(wb7, "env");
        Intrinsics.checkNotNullParameter(wh5, "deviceResource");
        Intrinsics.checkNotNullParameter(w0a, "database");
        this.k = str;
        this.l = wb7;
        this.m = wh5;
        this.n = w0a;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:83:0x00ac */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v23, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List a(java.lang.String r20, java.lang.String r21, java.lang.String r22, boolean r23) {
        /*
        // Method dump skipped, instructions count: 726
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tp0.a(java.lang.String, java.lang.String, java.lang.String, boolean):java.util.List");
    }

    public final j0c b() {
        return (j0c) this.f.getValue();
    }

    public final boolean c() {
        boolean z;
        synchronized (this.f10451a) {
            if (this.b > 0) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }
}
