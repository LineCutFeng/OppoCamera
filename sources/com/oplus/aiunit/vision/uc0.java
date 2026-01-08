package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumCacheOperationTask.kt */
/* loaded from: classes9.dex */
public final class uc0 extends Lambda implements Function0<String> {
    final /* synthetic */ List<String> $bucketPaths;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uc0(List<String> list) {
        super(0);
        this.$bucketPaths = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$bucketPaths, new StringBuilder("queryExistedAlbumByBatch cannot open cache database size="));
    }
}
