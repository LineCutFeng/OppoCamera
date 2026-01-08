package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.g5a;
import com.oplus.aiunit.vision.yq4;
import com.oplus.gallery.business_lib.cache.CacheType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TileCache.kt */
/* loaded from: classes9.dex */
public final class g7m implements g5a.f {
    public g7m(yq4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "configStrategy");
    }

    @Override // com.oplus.aiunit.vision.g5a.f
    public final void a(lu2 lu2, zu2 zu2) {
        Intrinsics.checkNotNullParameter(lu2, "key");
        Intrinsics.checkNotNullParameter(zu2, "options");
        if (e8k.b(zu2.b)) {
            CacheType cacheType = CacheType.TILE_BLOB_CACHE;
            Intrinsics.checkNotNullParameter(lu2, "key");
            Intrinsics.checkNotNullParameter(cacheType, "cacheType");
            if (!(lu2 instanceof h7m)) {
                kg8.o("TileCache", "CacheKey is not TileCacheKey.", null);
                kg8.o("TileCache", "CacheKey is null when getBitmap for tile.", null);
                return;
            }
            h7m h7m = (h7m) lu2;
            Intrinsics.checkNotNullParameter(null, "filePath");
            Intrinsics.checkNotNullParameter(cacheType, "type");
            Intrinsics.checkNotNullParameter(null, "tile");
            throw null;
        }
    }
}
