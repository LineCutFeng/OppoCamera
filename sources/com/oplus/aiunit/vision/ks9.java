package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.videoeditor.requestconverter.utils.TextUtil;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrOliveCacheCleanUpStrategy.kt */
/* loaded from: classes9.dex */
public final class ks9 extends qn1 {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f6449a = LazyKt.lazy(new e(this));
    public final Lazy b = LazyKt.lazy(c.INSTANCE);
    public final Lazy c = LazyKt.lazy(d.INSTANCE);
    public final Lazy d = LazyKt.lazy(a.INSTANCE);
    public final Lazy e = LazyKt.lazy(b.INSTANCE);

    /* compiled from: HdrOliveCacheCleanUpStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Long> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf((long) TextUtil.ONE_DAY);
        }
    }

    /* compiled from: HdrOliveCacheCleanUpStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Long> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return 209715200L;
        }
    }

    /* compiled from: HdrOliveCacheCleanUpStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Long> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return 300000L;
        }
    }

    /* compiled from: HdrOliveCacheCleanUpStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return 10;
        }
    }

    /* compiled from: HdrOliveCacheCleanUpStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<tt7> {
        final /* synthetic */ ks9 this$0;

        /* compiled from: HdrOliveCacheCleanUpStrategy.kt */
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
        public e(ks9 ks9) {
            super(0);
            this.this$0 = ks9;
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
            kg8.u("OLiveCacheCleanUpStrategy", null, a.INSTANCE, 2);
            return new tt7("");
        }
    }

    @Override // com.oplus.aiunit.vision.qn1, com.oplus.aiunit.vision.d5a
    public final boolean a(tt7 tt7, long j, int i) {
        Intrinsics.checkNotNullParameter(tt7, "fileToCheck");
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (context.getExternalFilesDir("hdrshare") == null || !super.a(tt7, j, i)) {
            return false;
        }
        return true;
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
        return "OLiveCacheCleanUpStrategy";
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final tt7 i() {
        return (tt7) this.f6449a.getValue();
    }

    @Override // com.oplus.aiunit.vision.qn1
    public final void h() {
    }
}
