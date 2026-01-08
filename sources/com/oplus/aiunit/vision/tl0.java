package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class tl0 extends Lambda implements Function0<String> {
    final /* synthetic */ Integer $albumId;
    final /* synthetic */ String $albumPath;
    final /* synthetic */ String $bucketPaths;
    final /* synthetic */ Integer $count;
    final /* synthetic */ String $entrance;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tl0(String str, Integer num, Integer num2, String str2, String str3) {
        super(0);
        this.$entrance = str;
        this.$albumId = num;
        this.$count = num2;
        this.$albumPath = str2;
        this.$bucketPaths = str3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("startFullSyncByDirty ");
        sb.append(this.$entrance);
        sb.append(",albumId=");
        sb.append(this.$albumId);
        sb.append(",count=");
        sb.append(this.$count);
        sb.append(' ');
        que que = que.b;
        sb.append(que.a(this.$albumPath));
        sb.append(' ');
        return q62.a(que, this.$bucketPaths, sb);
    }
}
