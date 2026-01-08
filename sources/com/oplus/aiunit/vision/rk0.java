package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class rk0 extends Lambda implements Function0<String> {
    final /* synthetic */ String $bucketPaths;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rk0(String str) {
        super(0);
        this.$bucketPaths = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "jsonToBucketPathList convert json err : " + this.$bucketPaths;
    }
}
