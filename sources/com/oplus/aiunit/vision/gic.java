package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.cache.CacheType;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* compiled from: MediaCacheKey.kt */
@Deprecated(message = "过时了，后续不对业务开放，仅业务内部使用，待改造", replaceWith = @ReplaceWith(expression = "使用缓存能力 ICachingAbility 替代", imports = {}))
/* loaded from: classes8.dex */
public interface gic {
    CacheType a();

    String b();

    byte[] c();
}
