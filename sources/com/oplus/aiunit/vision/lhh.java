package com.oplus.aiunit.vision;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PoolConfig.kt */
/* loaded from: classes9.dex */
public final class lhh {

    /* renamed from: a  reason: collision with root package name */
    public final String f6773a;
    public final long b;
    public final long c;
    public final long d;
    public final float e;
    public final int f;

    /* compiled from: PoolConfig.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkConfigValid] config invalid, totalMaxSize should be greater than 0";
        }
    }

    /* compiled from: PoolConfig.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkConfigValid] config invalid, idleMaxSize should be greater than or equal to 0";
        }
    }

    /* compiled from: PoolConfig.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkConfigValid] config invalid, idleMaxSize should be less than totalMaxSize";
        }
    }

    /* compiled from: PoolConfig.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkConfigValid] config invalid, maxReuseMultiple should be greater than or equal to 1.0";
        }
    }

    public /* synthetic */ lhh(String str, long j) {
        this(str, j, Long.MAX_VALUE, 0, 2.0f, 0);
    }

    public final boolean a() {
        long j = this.b;
        if (j <= 0) {
            kg8.s("PoolConfig", 3, null, a.INSTANCE, 4);
            return false;
        }
        long j2 = this.d;
        if (j2 < 0) {
            kg8.s("PoolConfig", 3, null, b.INSTANCE, 4);
            return false;
        } else if (j2 > j) {
            kg8.s("PoolConfig", 3, null, c.INSTANCE, 4);
            return false;
        } else if (this.e >= 1.0f) {
            return true;
        } else {
            kg8.s("PoolConfig", 3, null, d.INSTANCE, 4);
            return false;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lhh)) {
            return false;
        }
        lhh lhh = (lhh) obj;
        if (Intrinsics.areEqual(this.f6773a, lhh.f6773a) && this.b == lhh.b && this.c == lhh.c && this.d == lhh.d && Float.compare(this.e, lhh.e) == 0 && this.f == lhh.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + ym4.a(this.e, u8b.a(this.d, u8b.a(this.c, u8b.a(this.b, this.f6773a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PoolConfig(tag=");
        sb.append(this.f6773a);
        sb.append(", totalMaxSize=");
        sb.append(this.b);
        sb.append(", singleMaxSize=");
        sb.append(this.c);
        sb.append(", idleMaxSize=");
        sb.append(this.d);
        sb.append(", maxReuseMultiple=");
        sb.append(this.e);
        sb.append(", idleDurationThreshold=");
        return kj1.a(sb, this.f, ')');
    }

    public lhh(String str, long j, long j2, long j3, float f, int i) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        this.f6773a = str;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = f;
        this.f = i;
    }
}
