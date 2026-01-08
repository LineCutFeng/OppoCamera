package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.oplus.aiunit.vision.j62;
import com.oplus.gallery.foundation.cache.diskcache.Block;
import com.oplus.gallery.foundation.cache.diskcache.Item;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: XqipBlockCacheService.kt */
/* loaded from: classes8.dex */
public final class l7o extends Lambda implements Function0<Unit> {
    final /* synthetic */ Block $block;
    final /* synthetic */ Bitmap $blockBitmap;
    final /* synthetic */ abb $cacheKey;
    final /* synthetic */ Item $item;
    final /* synthetic */ boolean $readFromMem;
    final /* synthetic */ Ref.ObjectRef<Bitmap> $resultItemBitmap;
    final /* synthetic */ k7o this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l7o(Bitmap bitmap, abb abb, Ref.ObjectRef<Bitmap> objectRef, k7o k7o, Item item, Block block, boolean z) {
        super(0);
        this.$blockBitmap = bitmap;
        this.$cacheKey = abb;
        this.$resultItemBitmap = objectRef;
        this.this$0 = k7o;
        this.$item = item;
        this.$block = block;
        this.$readFromMem = z;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r9v3, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r9v4, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r9v9, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        T t;
        if (this.$blockBitmap.isRecycled()) {
            kg8.G(5, "XqipBlockCacheService", "getItemBitmap, isRecycled=" + this.$blockBitmap.isRecycled() + ", cacheKey=" + this.$cacheKey);
            return;
        }
        Ref.ObjectRef<Bitmap> objectRef = this.$resultItemBitmap;
        k7o k7o = this.this$0;
        Item item = this.$item;
        Bitmap bitmap = this.$blockBitmap;
        boolean isSupportLossLess = this.$block.isSupportLossLess();
        k7o.getClass();
        int indexInBlock = item.getIndexInBlock();
        j62.a aVar = k7o.s;
        int i = indexInBlock / aVar.f;
        int indexInBlock2 = item.getIndexInBlock() % aVar.f;
        kca kca = k7o.t;
        if (kca != null) {
            Bitmap a2 = kca.a(k7o.c(isSupportLossLess));
            int i2 = aVar.b;
            int i3 = indexInBlock2 * i2;
            int i4 = aVar.c;
            int i5 = i * i4;
            w52.h(bitmap, a2, new Rect(i3, i5, i2 + i3, i4 + i5), new Rect(0, 0, i2, i4));
            t = a2;
        } else {
            t = 0;
        }
        objectRef.element = t;
    }
}
