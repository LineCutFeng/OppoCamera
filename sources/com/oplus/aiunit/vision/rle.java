package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.jle;
import com.oplus.tbl.exoplayer2.upstream.DataSpec;
import com.oplus.tbl.exoplayer2.upstream.cache.CacheKeyFactory;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class rle implements haa, CacheKeyFactory {
    @Override // com.oplus.tbl.exoplayer2.upstream.cache.CacheKeyFactory
    public final String buildCacheKey(DataSpec dataSpec) {
        return CacheKeyFactory.a(dataSpec);
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.y0.invoke$lambda$0();
    }
}
