package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoFileOperator.kt */
/* loaded from: classes9.dex */
public final class ac9 extends Lambda implements Function0<String> {
    final /* synthetic */ List<in7> $faceList;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ac9(List<in7> list, long j) {
        super(0);
        this.$faceList = list;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[parseFaceListData] parseResult: faceList:");
        sb.append(this.$faceList);
        sb.append(". cost=");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, " ms.");
    }
}
