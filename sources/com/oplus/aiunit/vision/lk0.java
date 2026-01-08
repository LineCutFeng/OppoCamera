package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class lk0 extends Lambda implements Function0<String> {
    final /* synthetic */ Integer $albumId;
    final /* synthetic */ Boolean $moveToNext;
    final /* synthetic */ int $rowCount;
    final /* synthetic */ long $time;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lk0(Boolean bool, int i, Integer num, long j) {
        super(0);
        this.$moveToNext = bool;
        this.$rowCount = i;
        this.$albumId = num;
        this.$time = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("hasExceptionBucketPath:next=");
        sb.append(this.$moveToNext);
        sb.append(" row=");
        sb.append(this.$rowCount);
        sb.append(" dirtyAlbumId=");
        sb.append(this.$albumId);
        sb.append(" cost=");
        long j = this.$time;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
