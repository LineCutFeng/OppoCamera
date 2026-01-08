package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AssetFrameAccessor.kt */
/* loaded from: classes9.dex */
public final class j71 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ String $cacheKey;
    final /* synthetic */ int $supportCache;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j71(String str, Bitmap bitmap, int i) {
        super(0);
        this.$cacheKey = str;
        this.$bitmap = bitmap;
        this.$supportCache = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "saveBitmapToCache, cacheKey:" + this.$cacheKey + " bitmap:" + this.$bitmap + " supportCache:" + this.$supportCache;
    }
}
