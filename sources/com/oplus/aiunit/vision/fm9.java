package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.tblplayer.monitor.ErrorCode;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HEIF2JpegCacheCleanUpStrategy.kt */
/* loaded from: classes9.dex */
public final class fm9 extends qn1 {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f4206a = LazyKt.lazy(new e(this));
    public final Lazy b = LazyKt.lazy(c.INSTANCE);
    public final Lazy c = LazyKt.lazy(d.INSTANCE);
    public final Lazy d = LazyKt.lazy(a.INSTANCE);
    public final Lazy e = LazyKt.lazy(b.INSTANCE);

    /* compiled from: HEIF2JpegCacheCleanUpStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Long> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            Set<String> set = bx9.f2574a;
            return Long.valueOf((long) 86400000);
        }
    }

    /* compiled from: HEIF2JpegCacheCleanUpStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Long> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            Set<String> set = bx9.f2574a;
            return Long.valueOf((long) 209715200);
        }
    }

    /* compiled from: HEIF2JpegCacheCleanUpStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Long> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            Set<String> set = bx9.f2574a;
            return Long.valueOf((long) ErrorCode.REASON_RD_VIDEO);
        }
    }

    /* compiled from: HEIF2JpegCacheCleanUpStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Set<String> set = bx9.f2574a;
            return 40;
        }
    }

    /* compiled from: HEIF2JpegCacheCleanUpStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<tt7> {
        final /* synthetic */ fm9 this$0;

        /* compiled from: HEIF2JpegCacheCleanUpStrategy.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[targetCacheDir] OplusEnvironment.getInternalPath() return null, invalid path!";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(fm9 fm9) {
            super(0);
            this.this$0 = fm9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final tt7 invoke() {
            String g = OplusEnvironment.g();
            if (g != null) {
                StringBuilder a2 = wdo.a(g);
                a2.append(j21.a());
                return new tt7(a2.toString());
            }
            this.this$0.getClass();
            kg8.s("HEIF2JpegCacheCleanUpStrategy", 3, null, a.INSTANCE, 4);
            return new tt7("");
        }
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final long d() {
        return ((Number) this.d.getValue()).longValue();
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final long e() {
        return ((Number) this.e.getValue()).longValue();
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final long f() {
        return ((Number) this.b.getValue()).longValue();
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final int g() {
        return ((Number) this.c.getValue()).intValue();
    }

    @Override // com.oplus.aiunit.vision.d5a
    public final String getTag() {
        return "HEIF2JpegCacheCleanUpStrategy";
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final tt7 i() {
        return (tt7) this.f4206a.getValue();
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final void h() {
    }
}
