package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: CacheOperation.kt */
/* loaded from: classes9.dex */
public abstract class yu2 {

    /* renamed from: a  reason: collision with root package name */
    public final int f12716a;

    /* compiled from: CacheOperation.kt */
    /* loaded from: classes9.dex */
    public static final class a extends yu2 {
    }

    /* compiled from: CacheOperation.kt */
    /* loaded from: classes9.dex */
    public static final class b extends yu2 {
        public static final b b = new b();

        public b() {
            super(0);
        }
    }

    /* compiled from: CacheOperation.kt */
    /* loaded from: classes9.dex */
    public static final class c extends yu2 {
        public static final c b = new c();

        public c() {
            super(3);
        }
    }

    /* compiled from: CacheOperation.kt */
    /* loaded from: classes9.dex */
    public static final class d extends yu2 {
        public static final d b = new d();

        public d() {
            super(2);
        }
    }

    /* compiled from: CacheOperation.kt */
    /* loaded from: classes9.dex */
    public static final class e extends yu2 {
        public static final e b = new e();

        public e() {
            super(1);
        }
    }

    /* compiled from: CacheOperation.kt */
    /* loaded from: classes9.dex */
    public static final class f extends yu2 {
        public static final f b = new f();

        public f() {
            super(15);
        }
    }

    /* compiled from: CacheOperation.kt */
    /* loaded from: classes9.dex */
    public static final class g extends yu2 {
        public static final g b = new g();

        public g() {
            super(10);
        }
    }

    /* compiled from: CacheOperation.kt */
    /* loaded from: classes9.dex */
    public static final class h extends yu2 {
        public static final h b = new h();

        public h() {
            super(12);
        }
    }

    /* compiled from: CacheOperation.kt */
    /* loaded from: classes9.dex */
    public static final class i extends yu2 {
        public static final i b = new i();

        public i() {
            super(8);
        }
    }

    /* compiled from: CacheOperation.kt */
    /* loaded from: classes9.dex */
    public static final class j extends yu2 {
        public static final j b = new j();

        public j() {
            super(4);
        }
    }

    public yu2(int i2) {
        this.f12716a = i2;
    }

    public final boolean a(yu2 yu2) {
        Intrinsics.checkNotNullParameter(yu2, "other");
        int i2 = this.f12716a;
        int i3 = yu2.f12716a;
        if ((i2 & i3) == i3) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (a(e.b)) {
            sb.append("-rm");
        }
        if (a(j.b)) {
            sb.append("-wm");
        }
        if (a(d.b)) {
            sb.append("-rd");
        }
        if (a(i.b)) {
            sb.append("-wd");
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }
}
