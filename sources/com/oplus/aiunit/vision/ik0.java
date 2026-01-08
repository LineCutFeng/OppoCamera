package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class ik0 extends Lambda implements Function0<String> {
    final /* synthetic */ Integer $count;
    final /* synthetic */ Boolean $moveToNext;
    final /* synthetic */ int $rowCount;
    final /* synthetic */ long $time;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ik0(Boolean bool, int i, Integer num, long j) {
        super(0);
        this.$moveToNext = bool;
        this.$rowCount = i;
        this.$count = num;
        this.$time = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("hasDuplicateAlbum:next=");
        sb.append(this.$moveToNext);
        sb.append(" rowCount=");
        sb.append(this.$rowCount);
        sb.append(" duplicateCount=");
        sb.append(this.$count);
        sb.append(" cost=");
        long j = this.$time;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
