package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: NetworkTrafficStrategy.kt */
/* loaded from: classes9.dex */
public class nm4 implements lom {
    public static final Lazy<Long> f = LazyKt.lazy(a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final Context f7651a;
    public final String b;
    public final long c;
    public final boolean d;
    public final String e;

    /* compiled from: NetworkTrafficStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Long> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Long.valueOf(m51.b(context));
        }
    }

    /* compiled from: NetworkTrafficStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class b {
        public static final long a() {
            Lazy<Long> lazy = nm4.f;
            return nm4.f.getValue().longValue();
        }
    }

    /* compiled from: NetworkTrafficStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isApkUpdate;
        final /* synthetic */ long $spVersionCode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, long j) {
            super(0);
            this.$isApkUpdate = z;
            this.$spVersionCode = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("isRequestAllowed, result=");
            sb.append(this.$isApkUpdate);
            sb.append(", appVersionCode=");
            Lazy<Long> lazy = nm4.f;
            sb.append(b.a());
            sb.append(", spVersionCode=");
            sb.append(this.$spVersionCode);
            return sb.toString();
        }
    }

    /* compiled from: NetworkTrafficStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ long $lastTime;
        final /* synthetic */ boolean $result;
        final /* synthetic */ nm4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z, nm4 nm4, long j) {
            super(0);
            this.$result = z;
            this.this$0 = nm4;
            this.$lastTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isRequestAllow, result=" + this.$result + ", timeKey=" + this.this$0.b + ", lastTime=" + uam.j(this.$lastTime) + ", timeInterval=" + (this.this$0.c / ((long) 3600000));
        }
    }

    /* compiled from: NetworkTrafficStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ long $newTime;
        final /* synthetic */ nm4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(nm4 nm4, long j) {
            super(0);
            this.this$0 = nm4;
            this.$newTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("updateRequestInfo, timeKey=");
            sb.append(this.this$0.b);
            sb.append(", newTime=");
            sb.append(uam.j(this.$newTime));
            sb.append(", apkVersionKey=");
            sb.append(this.this$0.e);
            sb.append(", version=");
            Lazy<Long> lazy = nm4.f;
            sb.append(b.a());
            return sb.toString();
        }
    }

    static {
        new b();
    }

    public nm4(Context context, String str, long j, boolean z, String str2, int i) {
        j = (i & 4) != 0 ? 259200000 : j;
        z = (i & 8) != 0 ? false : z;
        str2 = (i & 16) != 0 ? "" : str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "timeKey");
        Intrinsics.checkNotNullParameter(str2, "apkVersionKey");
        this.f7651a = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.e = str2;
    }

    @Override // com.oplus.aiunit.vision.lom
    public final void a(long j) {
        boolean z = this.d;
        Context context = this.f7651a;
        if (z) {
            r8j.k(context, null, this.e, b.a());
        }
        r8j.k(context, null, this.b, j);
        kg8.c("NetworkRequestTrafficStrategy", 5, new e(this, j));
    }

    @Override // com.oplus.aiunit.vision.lom
    public boolean b() {
        boolean z;
        boolean z2 = this.d;
        boolean z3 = false;
        Context context = this.f7651a;
        if (z2) {
            long e2 = r8j.e(context, null, this.e, -1);
            if (b.a() != e2) {
                z = true;
            } else {
                z = false;
            }
            kg8.c("NetworkRequestTrafficStrategy", 5, new c(z, e2));
            if (z) {
                return true;
            }
        }
        long e3 = r8j.e(context, null, this.b, -1);
        if (System.currentTimeMillis() - e3 > this.c) {
            z3 = true;
        }
        kg8.c("NetworkRequestTrafficStrategy", 5, new d(z3, this, e3));
        return z3;
    }
}
