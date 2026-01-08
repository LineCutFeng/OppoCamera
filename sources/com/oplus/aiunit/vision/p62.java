package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.j62;
import com.oplus.gallery.foundation.cache.diskcache.Block;
import com.oplus.gallery.foundation.cache.diskcache.BlockCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BlockCacheService.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.cache.diskcache.BlockCacheService$save$1", f = "BlockCacheService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class p62 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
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
            return "save block cache, type: " + this.this$0.i();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p62(l62 l62, Continuation<? super p62> continuation) {
        super(2, continuation);
        this.this$0 = l62;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new p62(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            kg8.z("BlockCacheService", null, new a(this.this$0));
            l62 l62 = this.this$0;
            synchronized (l62.h) {
                for (Integer num : l62.h.snapshot().keySet()) {
                    if (l62.i.contains(num)) {
                        BlockCache.BlockCacheInfo h = l62.h();
                        Intrinsics.checkNotNull(num);
                        Block block = h.getBlock(num.intValue());
                        if (block != null) {
                            j62.a i = l62.i();
                            int intValue = num.intValue();
                            Bitmap bitmap = l62.h.get(num);
                            Intrinsics.checkNotNullExpressionValue(bitmap, "get(...)");
                            if (l62.n(i, block, intValue, bitmap)) {
                                ((BlockCache.BlockCacheInfo) l62.o.getValue()).addBlock(block.getDateKey(), num.intValue(), block);
                                kg8.b("BlockCacheService", 5, "saveAllBitmapAndMappingTask.saveBitmapToDisk, type: " + l62.i() + ", blockKey: " + num);
                            }
                        }
                    }
                }
                l62.h.evictAll();
                l62.i.clear();
                BlockCache.a aVar = BlockCache.c;
                int i2 = l62.i().f5768a;
                aVar.getClass();
                BlockCache.a.e(l62.f6638a, (BlockCache.BlockCacheInfo) l62.o.getValue(), i2);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((p62) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
