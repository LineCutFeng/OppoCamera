package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.l62;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BlockCacheService.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.cache.diskcache.BlockCacheService$pause$1", f = "BlockCacheService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nBlockCacheService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockCacheService.kt\ncom/oplus/gallery/business_lib/cache/diskcache/BlockCacheService$pause$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,731:1\n1855#2,2:732\n*S KotlinDebug\n*F\n+ 1 BlockCacheService.kt\ncom/oplus/gallery/business_lib/cache/diskcache/BlockCacheService$pause$1\n*L\n570#1:732,2\n*E\n"})
/* loaded from: classes8.dex */
public final class o62 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ l62 this$0;

    /* compiled from: BlockCacheService.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ l62 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(l62 l62) {
            super(0);
            this.this$0 = l62;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "pause block cache, type: " + this.this$0.i() + ", bitmapBlockCache: " + this.this$0.g;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o62(l62 l62, Continuation<? super o62> continuation) {
        super(2, continuation);
        this.this$0 = l62;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new o62(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            kg8.z("BlockCacheService", null, new a(this.this$0));
            l62 l62 = this.this$0;
            Bitmap bitmap = l62.g.get(Boxing.boxInt(l62.p));
            this.this$0.g.evictAll();
            if (bitmap != null) {
                l62 l622 = this.this$0;
                l622.g.put(Boxing.boxInt(l622.p), bitmap);
            }
            l62 l623 = this.this$0;
            synchronized (l623.h) {
                for (Integer num : l623.h.snapshot().keySet()) {
                    l62.b bVar = l623.h;
                    bVar.put(num, bVar.get(num));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((o62) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
