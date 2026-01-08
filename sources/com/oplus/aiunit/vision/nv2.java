package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.cache.ICacheable;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CacheRouter.kt */
/* loaded from: classes9.dex */
public final class nv2 extends Lambda implements Function0<nei> {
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
            o7a d = this.this$0.d();
            b.getClass();
            if (!ov2.b(cu2, d, j)) {
                ov2 b2 = this.this$0.b();
                cu2 cu22 = this.$cacheConfig;
                o7a d2 = this.this$0.d();
                b2.getClass();
                if (!ov2.a(cu22, d2)) {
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
        final /* synthetic */ mv2 this$0;

        /* compiled from: CacheRouter.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.editingability.cache.control.CacheRouter$ramCache$2$2$1$1", f = "CacheRouter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nCacheRouter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheRouter.kt\ncom/oplus/gallery/framework/editingability/cache/control/CacheRouter$ramCache$2$2$1$1\n+ 2 -JvmPlatform.kt\nokio/_JvmPlatformKt\n*L\n1#1,291:1\n33#2:292\n*S KotlinDebug\n*F\n+ 1 CacheRouter.kt\ncom/oplus/gallery/framework/editingability/cache/control/CacheRouter$ramCache$2$2$1$1\n*L\n69#1:292\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ICacheable $content;
            final /* synthetic */ String $key;
            int label;
            final /* synthetic */ mv2 this$0;

            /* compiled from: CacheRouter.kt */
            /* renamed from: com.oplus.aiunit.vision.nv2$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0360a extends Lambda implements Function0<String> {
                final /* synthetic */ ICacheable $content;
                final /* synthetic */ String $key;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0360a(String str, ICacheable iCacheable) {
                    super(0);
                    this.$key = str;
                    this.$content = iCacheable;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "ramCache, content(" + this.$key + "):" + this.$content + " move from ram cache to disk cache.";
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(mv2 mv2, String str, ICacheable iCacheable, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = mv2;
                this.$key = str;
                this.$content = iCacheable;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$key, this.$content, continuation);
            }

            /* JADX INFO: finally extract failed */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Unit unit;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    f96.a(kg8.f6299a, "Cache#CacheRouter", new C0360a(this.$key, this.$content));
                    mv2.a(this.this$0, this.$key, this.$content);
                    ReentrantLock contentLock = this.$content.getContentLock();
                    if (contentLock != null) {
                        ICacheable iCacheable = this.$content;
                        contentLock.lock();
                        try {
                            iCacheable.recycle();
                            Unit unit2 = Unit.INSTANCE;
                            contentLock.unlock();
                            unit = Unit.INSTANCE;
                        } catch (Throwable th) {
                            contentLock.unlock();
                            throw th;
                        }
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        this.$content.recycle();
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: CacheRouter.kt */
        /* renamed from: com.oplus.aiunit.vision.nv2$b$b  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0361b extends Lambda implements Function0<String> {
            final /* synthetic */ ICacheable $content;
            final /* synthetic */ String $key;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0361b(String str, ICacheable iCacheable) {
                super(0);
                this.$key = str;
                this.$content = iCacheable;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "ramCache, content(" + this.$key + "):" + this.$content + " trimmed from ram cache.";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(mv2 mv2) {
            super(1);
            this.this$0 = mv2;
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
            ICacheable h = this.this$0.d().h(str);
            if (h != null) {
                mv2 mv2 = this.this$0;
                mv2.b().getClass();
                Intrinsics.checkNotNullParameter(h, "cache");
                if (!h.supportCache(2) || mv2.c().c(str)) {
                    f96.a(kg8.f6299a, "Cache#CacheRouter", new C0361b(str, h));
                    mv2.d().b(str, true);
                    return;
                }
                Job unused = BuildersKt__Builders_commonKt.launch$default(mv2.f7343a, Dispatchers.getIO(), null, new a(mv2, str, h, null), 2, null);
                mv2.d().b(str, false);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.sv2, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nv2(Function1<? super sv2, Unit> function1, mv2 mv2, cu2 cu2) {
        super(0);
        this.$onCacheSpaceInfo = function1;
        this.this$0 = mv2;
        this.$cacheConfig = cu2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final nei invoke() {
        return new nei(this.$onCacheSpaceInfo, new a(this.this$0, this.$cacheConfig), new b(this.this$0));
    }
}
