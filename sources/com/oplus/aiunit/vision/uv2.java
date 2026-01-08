package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.bsc;
import com.oplus.aiunit.vision.g5a;
import com.oplus.aiunit.vision.yq4;
import com.oplus.tbl.exoplayer2.upstream.cache.CacheDataSink;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CachingAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class uv2 extends fl implements g5a {
    public final Context b;
    public final yq4.a c = yq4.f12669a;
    public final bsc d = new bsc(new c(), 6);
    public final uv2 e = this;
    public final Lazy f = LazyKt.lazy(new g(this));
    public final Lazy g = LazyKt.lazy(new d(this));
    public final Lazy h = LazyKt.lazy(new h(this));
    public final Lazy i = LazyKt.lazy(b.INSTANCE);
    public final Lazy j = LazyKt.lazy(e.INSTANCE);
    public final Lazy k = LazyKt.lazy(a.INSTANCE);
    public final Lazy l = LazyKt.lazy(new i(this));
    public final Lazy m = LazyKt.lazy(f.INSTANCE);

    /* compiled from: CachingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<m15> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final m15 invoke() {
            return new m15();
        }
    }

    /* compiled from: CachingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<cw8> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final cw8 invoke() {
            return new cw8();
        }
    }

    /* compiled from: CachingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class c implements bsc.d, FunctionAdapter {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.bsc.d
        public final void a(Object obj, String str) {
            Intrinsics.checkNotNullParameter(str, "p0");
            uv2.this.getClass();
            if (obj instanceof Bitmap) {
                w42.g((Bitmap) obj);
            }
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof bsc.d) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(2, uv2.this, uv2.class, "onCacheRemoved", "onCacheRemoved(Ljava/lang/String;Ljava/lang/Object;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* compiled from: CachingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<fgj> {
        final /* synthetic */ uv2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(uv2 uv2) {
            super(0);
            this.this$0 = uv2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final fgj invoke() {
            uv2 uv2 = this.this$0;
            return new fgj(uv2.c, uv2.d);
        }
    }

    /* compiled from: CachingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<ail> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ail invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return new ail(context);
        }
    }

    /* compiled from: CachingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<gvl> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final gvl invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return new gvl(context);
        }
    }

    /* compiled from: CachingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<z4m> {
        final /* synthetic */ uv2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(uv2 uv2) {
            super(0);
            this.this$0 = uv2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final z4m invoke() {
            return new z4m(this.this$0.c);
        }
    }

    /* compiled from: CachingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<g7m> {
        final /* synthetic */ uv2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(uv2 uv2) {
            super(0);
            this.this$0 = uv2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final g7m invoke() {
            return new g7m(this.this$0.c);
        }
    }

    /* compiled from: CachingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<com.oplus.gallery.framework.abilities.caching.xqip.i> {
        final /* synthetic */ uv2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(uv2 uv2) {
            super(0);
            this.this$0 = uv2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final com.oplus.gallery.framework.abilities.caching.xqip.i invoke() {
            return new com.oplus.gallery.framework.abilities.caching.xqip.i(this.this$0.b, this.this$0.U0());
        }
    }

    public uv2(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.g5a
    public final g5a.f B8() {
        return (g5a.f) this.h.getValue();
    }

    @Override // com.oplus.aiunit.vision.g5a
    public final g5a.b F3() {
        return (g5a.b) this.g.getValue();
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        long j;
        long j2;
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        int e2 = m6m.e(m6m.d(Integer.MAX_VALUE));
        CopyOnWriteArrayList<lhh> copyOnWriteArrayList = w42.f11548a;
        long j3 = (long) (((float) ((long) (e2 * e2 * 4))) * 1.1f);
        int i2 = ogj.f;
        int e3 = m6m.e(m6m.a(i2, i2));
        long j4 = (long) (((float) ((long) (e3 * e3 * 4))) * 3.0f);
        int i3 = m6m.g;
        long j5 = (long) (i3 * i3 * 4);
        long j6 = ((long) 256) * j3;
        long j7 = ((long) 7) * j4;
        long j8 = (long) 3;
        long j9 = j8 * j5;
        long j10 = tt.c().totalMem;
        if (j10 < 8589934592L) {
            float f2 = ((float) j10) / ((float) 8589934592L);
            j = (long) (((float) j6) * f2);
            j2 = (long) (((float) j7) * f2);
        } else {
            j2 = j7;
            j = j6;
        }
        List listOf = CollectionsKt.listOf((Object[]) new lhh[]{new lhh("small", j, j3, ((long) 12) * j3, 8.0f, 20000), new lhh("middle", j2, j4, j4, 4.0f, 20000), new lhh("large", j9, j5, 0, 2.0f, 20000)});
        Intrinsics.checkNotNullParameter(listOf, "configs");
        if (listOf.isEmpty()) {
            kg8.H("BitmapPools", 3, z42.INSTANCE);
        } else {
            w42.f11548a.addAll(listOf);
        }
        int e4 = m6m.e(m6m.d(Integer.MAX_VALUE));
        long j11 = (long) (((float) ((long) (e4 * e4 * 4))) * 1.1f);
        long j12 = (long) 2;
        List listOf2 = CollectionsKt.listOf((Object[]) new lhh[]{new lhh("small", ((long) 20) * j11, j11, ((long) 10) * j11, 8.0f, 20000), new lhh("middle", j8 * CacheDataSink.DEFAULT_FRAGMENT_SIZE, CacheDataSink.DEFAULT_FRAGMENT_SIZE, j12 * CacheDataSink.DEFAULT_FRAGMENT_SIZE, 4.0f, 20000), new lhh("large", j12 * 10485760, 10485760, 0, 2.0f, 20000)});
        Lazy lazy = bi2.f2377a;
        Intrinsics.checkNotNullParameter(listOf2, "configs");
        if (listOf2.isEmpty()) {
            kg8.H("BytesBufferPool", 3, fi2.INSTANCE);
        } else {
            bi2.c.addAll(listOf2);
        }
        P5().clear();
    }

    @Override // com.oplus.aiunit.vision.g5a
    public final g5a.d P5() {
        return (g5a.d) this.m.getValue();
    }

    @Override // com.oplus.aiunit.vision.g5a
    public final g5a.g W0() {
        return (g5a.g) this.l.getValue();
    }

    @Override // com.oplus.aiunit.vision.g5a
    public final g5a.a g6() {
        return (g5a.a) this.k.getValue();
    }

    @Override // com.oplus.aiunit.vision.g5a
    public final g5a.c k1() {
        return (g5a.c) this.j.getValue();
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.g5a
    public final g5a.e n8() {
        return (g5a.e) this.f.getValue();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
