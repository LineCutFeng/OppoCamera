package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.j62;
import com.oplus.gallery.foundation.cache.diskcache.Block;
import com.oplus.gallery.foundation.cache.diskcache.BlockCache;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: XqipBlockCacheService.kt */
@SourceDebugExtension({"SMAP\nXqipBlockCacheService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XqipBlockCacheService.kt\ncom/oplus/gallery/business_lib/cache/diskcache/XqipBlockCacheService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,168:1\n1#2:169\n1855#3,2:170\n*S KotlinDebug\n*F\n+ 1 XqipBlockCacheService.kt\ncom/oplus/gallery/business_lib/cache/diskcache/XqipBlockCacheService\n*L\n79#1:170,2\n*E\n"})
/* loaded from: classes8.dex */
public final class k7o extends l62 {
    public final j62.a s;
    public kca t;

    /* compiled from: XqipBlockCacheService.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ abb $cacheKey;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(abb abb) {
            super(0);
            this.$cacheKey = abb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getBlockData block is null, cacheKey: " + this.$cacheKey;
        }
    }

    /* compiled from: XqipBlockCacheService.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $blockKey;
        final /* synthetic */ abb $cacheKey;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, abb abb) {
            super(0);
            this.$blockKey = i;
            this.$cacheKey = abb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getBlockData remove the block, blockKey: " + this.$blockKey + ", cacheKey: " + this.$cacheKey;
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public k7o(android.content.Context r7, com.oplus.aiunit.vision.j62.d r8) {
        /*
            r6 = this;
            int r4 = r8.d
            int r5 = r8.i
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "cacheType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r4
            r0.<init>(r1, r2, r3, r4, r5)
            r6.s = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k7o.<init>(android.content.Context, com.oplus.aiunit.vision.j62$d):void");
    }

    @Override // com.oplus.aiunit.vision.l62
    public final Bitmap.Config c(boolean z) {
        if (z) {
            return Bitmap.Config.ARGB_8888;
        }
        return Bitmap.Config.RGB_565;
    }

    @Override // com.oplus.aiunit.vision.l62
    public final synchronized BlockCache f(abb abb) {
        BlockCache blockCache;
        Intrinsics.checkNotNullParameter(abb, "cacheKey");
        if (abb.d != -1) {
            return super.f(abb);
        }
        Pair<Block, Bitmap> s = s(abb, false);
        if (s != null) {
            blockCache = new BlockCache(s.getFirst(), s.getSecond());
        } else {
            blockCache = null;
        }
        return blockCache;
    }

    @Override // com.oplus.aiunit.vision.l62
    public final j62.a i() {
        return this.s;
    }

    public final Pair<Block, Bitmap> s(abb abb, boolean z) {
        Bitmap bitmap;
        if (!this.m.get() && z) {
            return null;
        }
        Pair<Integer, Block> block = h().getBlock(abb.b, abb.c);
        if (block == null) {
            kg8.i("XqipBlockCacheService", new a(abb), 2);
            return null;
        }
        int intValue = block.component1().intValue();
        Block component2 = block.component2();
        if (z) {
            bitmap = this.g.get(Integer.valueOf(intValue));
        } else {
            Bitmap d = d(this.s, intValue, component2, true);
            if (d == null) {
                h().removeBlock(abb.b, intValue);
                kg8.P("XqipBlockCacheService", null, new b(intValue, abb), 2);
                bitmap = null;
            } else {
                bitmap = d;
            }
        }
        if (bitmap != null) {
            return new Pair<>(component2, bitmap);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.l62
    public final void j() {
    }
}
