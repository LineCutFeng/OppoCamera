package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumCacheOperationTask.kt */
/* loaded from: classes9.dex */
public final class xc0 extends Lambda implements Function0<String> {
    final /* synthetic */ String $sql;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xc0(String str) {
        super(0);
        this.$sql = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "queryExistedAlbumByBatch query Exception " + this.$sql;
    }
}
