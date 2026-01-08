package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: TravelDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class nzm extends Lambda implements Function0<String> {
    final /* synthetic */ String $newPath;
    final /* synthetic */ Ref.IntRef $newResult;
    final /* synthetic */ String $oldPath;
    final /* synthetic */ Ref.IntRef $oldResult;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nzm(String str, String str2, Ref.IntRef intRef, Ref.IntRef intRef2, long j) {
        super(0);
        this.$oldPath = str;
        this.$newPath = str2;
        this.$oldResult = intRef;
        this.$newResult = intRef2;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("replaceTravelAlbumDefaultCover, oldId:");
        sb.append(this.$oldPath);
        sb.append(":, newId:");
        sb.append(this.$newPath);
        sb.append(" oldResult: ");
        sb.append(this.$oldResult.element);
        sb.append(", newResult: ");
        sb.append(this.$newResult.element);
        sb.append(", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
