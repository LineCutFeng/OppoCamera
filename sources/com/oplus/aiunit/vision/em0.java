package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetSyncUtil.kt */
/* loaded from: classes9.dex */
public final class em0 extends Lambda implements Function0<String> {
    final /* synthetic */ String $albumName;
    final /* synthetic */ String $bucketPathsJson;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public em0(String str, String str2) {
        super(0);
        this.$albumName = str;
        this.$bucketPathsJson = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getBucketPaths:");
        sb.append(this.$albumName);
        sb.append(" ;");
        return q15.a(sb, this.$bucketPathsJson, ';');
    }
}
