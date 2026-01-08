package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheRouter.kt */
/* loaded from: classes9.dex */
public final class ev2 extends Lambda implements Function0<xk5> {
    final /* synthetic */ cu2 $cacheConfig;
    final /* synthetic */ Function1<sv2, Unit> $onCacheSpaceInfo;
    final /* synthetic */ mv2 this$0;

    /* compiled from: CacheRouter.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<Long, Boolean> {
        final /* synthetic */ cu2 $cacheConfig;
        final /* synthetic */ mv2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(mv2 mv2, cu2 cu2) {
            super(1);
            this.this$0 = mv2;
            this.$cacheConfig = cu2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
            return invoke(l.longValue());
        }

        public final Boolean invoke(long j) {
            boolean z;
            ov2 b = this.this$0.b();
            cu2 cu2 = this.$cacheConfig;
            o7a c = this.this$0.c();
            b.getClass();
            if (!ov2.b(cu2, c, j)) {
                ov2 b2 = this.this$0.b();
                cu2 cu22 = this.$cacheConfig;
                o7a c2 = this.this$0.c();
                b2.getClass();
                if (!ov2.a(cu22, c2)) {
                    z = false;
                    return Boolean.valueOf(z);
                }
            }
            z = true;
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: CacheRouter.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function1<String, Unit> {
        public static final b INSTANCE = new b();

        /* compiled from: CacheRouter.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ String $key;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(0);
                this.$key = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return vdo.a(new StringBuilder("diskCache, content("), this.$key, ") trimmed from disk cache.");
            }
        }

        public b() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke(str);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "key");
            f96.a(kg8.f6299a, "Cache#CacheRouter", new a(str));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.sv2, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ev2(Function1<? super sv2, Unit> function1, mv2 mv2, cu2 cu2) {
        super(0);
        this.$onCacheSpaceInfo = function1;
        this.this$0 = mv2;
        this.$cacheConfig = cu2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final xk5 invoke() {
        return new xk5(this.$onCacheSpaceInfo, new a(this.this$0, this.$cacheConfig), b.INSTANCE);
    }
}
