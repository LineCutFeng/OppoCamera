package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.cache.ICacheable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheRouter.kt */
/* loaded from: classes9.dex */
public final class mv2 {

    /* renamed from: a  reason: collision with root package name */
    public final v86 f7343a;
    public final cu2 b;
    public final Lazy d;
    public final Lazy e;
    public final Lazy c = LazyKt.lazy(cv2.INSTANCE);
    public final ku2 f = new ku2(d(), c());

    /* compiled from: CacheRouter.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $trimmedCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$trimmedCount = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "putRamContent, cache full, trimmed count:" + this.$trimmedCount;
        }
    }

    /* compiled from: CacheRouter.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ ICacheable $content;
        final /* synthetic */ String $key;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, ICacheable iCacheable) {
            super(0);
            this.$key = str;
            this.$content = iCacheable;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "putRamContent, content(" + this.$key + "):" + this.$content;
        }
    }

    public mv2(cu2 cu2, v86 v86, p96 p96) {
        Intrinsics.checkNotNullParameter(cu2, "cacheConfig");
        Intrinsics.checkNotNullParameter(p96, "onCacheSpaceInfo");
        Intrinsics.checkNotNullParameter(v86, "editingCoroutineScope");
        this.f7343a = v86;
        this.b = cu2;
        this.d = LazyKt.lazy(new nv2(p96, this, cu2));
        this.e = LazyKt.lazy(new ev2(p96, this, cu2));
    }

    public static final void a(mv2 mv2, String str, ICacheable iCacheable) {
        ov2 b2 = mv2.b();
        o7a c = mv2.c();
        b2.getClass();
        if (ov2.a(mv2.b, c)) {
            int g = mv2.c().g(0);
            if (bi8.t()) {
                f96.a(kg8.f6299a, "Cache#CacheRouter", new kv2(g));
            }
        }
        mv2.c().i(str, iCacheable);
        if (bi8.t()) {
            f96.a(kg8.f6299a, "Cache#CacheRouter", new lv2(str, iCacheable));
        }
    }

    public final ov2 b() {
        return (ov2) this.c.getValue();
    }

    public final o7a c() {
        return (o7a) this.e.getValue();
    }

    public final o7a d() {
        return (o7a) this.d.getValue();
    }

    public final boolean e(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        if (d().c(str) || c().c(str)) {
            return true;
        }
        return false;
    }

    public final void f(String str, ICacheable iCacheable) {
        ov2 b2 = b();
        o7a d = d();
        b2.getClass();
        if (ov2.a(this.b, d)) {
            int g = d().g(iCacheable.getContentSize());
            if (bi8.t()) {
                f96.a(kg8.f6299a, "Cache#CacheRouter", new a(g));
            }
        }
        d().i(str, iCacheable);
        if (bi8.t()) {
            f96.a(kg8.f6299a, "Cache#CacheRouter", new b(str, iCacheable));
        }
    }
}
