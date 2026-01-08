package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AllocatingStrategy.kt */
/* loaded from: classes9.dex */
public final class aq0 {

    /* renamed from: a  reason: collision with root package name */
    public final n54 f2024a;
    public final Lazy b = LazyKt.lazy(b.INSTANCE);
    public final Lazy c = LazyKt.lazy(c.INSTANCE);
    public final Lazy d = LazyKt.lazy(e.INSTANCE);
    public final Lazy e = LazyKt.lazy(f.INSTANCE);
    public final Lazy f = LazyKt.lazy(a.INSTANCE);
    public final Lazy g = LazyKt.lazy(d.INSTANCE);

    /* compiled from: AllocatingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<b74> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final b74 invoke() {
            b74 b74 = new b74(0);
            b74.c = 0;
            b74.f2235a = 0;
            return b74;
        }
    }

    /* compiled from: AllocatingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<b74> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final b74 invoke() {
            return new b74(0);
        }
    }

    /* compiled from: AllocatingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<b74> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final b74 invoke() {
            return new b74(0);
        }
    }

    /* compiled from: AllocatingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<b74> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final b74 invoke() {
            b74 b74 = new b74(0);
            b74.c = 0;
            b74.f2235a = 0;
            return b74;
        }
    }

    /* compiled from: AllocatingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<b74> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final b74 invoke() {
            return new b74(0);
        }
    }

    /* compiled from: AllocatingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<b74> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final b74 invoke() {
            return new b74(0);
        }
    }

    public aq0(n54 n54) {
        Intrinsics.checkNotNullParameter(n54, "config");
        this.f2024a = n54;
    }

    public final b74 a() {
        return (b74) this.b.getValue();
    }

    public final boolean b(String str) {
        Intrinsics.checkNotNullParameter(str, "mimeType");
        boolean j = t0d.j(str);
        n54 n54 = this.f2024a;
        if (!j ? ((b74) this.d.getValue()).c + ((b74) this.e.getValue()).c < n54.c : a().c + ((b74) this.c.getValue()).c < n54.f7439a) {
            return false;
        }
        return true;
    }

    public final boolean c(String str) {
        Intrinsics.checkNotNullParameter(str, "mimeType");
        boolean j = t0d.j(str);
        n54 n54 = this.f2024a;
        if (!j ? ((b74) this.d.getValue()).f2235a + ((b74) this.e.getValue()).f2235a < n54.d : a().f2235a + ((b74) this.c.getValue()).f2235a < n54.b) {
            return false;
        }
        return true;
    }
}
