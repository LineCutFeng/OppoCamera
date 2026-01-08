package com.oplus.tbl.exoplayer2.upstream.cache;

import com.oplus.aiunit.vision.rle;
import com.oplus.tbl.exoplayer2.upstream.DataSpec;

/* loaded from: classes5.dex */
public interface CacheKeyFactory {
    public static final CacheKeyFactory DEFAULT = new rle();

    static /* synthetic */ String lambda$static$0(DataSpec dataSpec) {
        String str = dataSpec.key;
        if (str != null) {
            return str;
        }
        return dataSpec.uri.toString();
    }

    String buildCacheKey(DataSpec dataSpec);
}
