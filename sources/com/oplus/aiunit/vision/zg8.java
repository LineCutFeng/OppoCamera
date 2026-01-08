package com.oplus.aiunit.vision;

import com.oplus.aiuint.open.bestface.plugin.GroupPhotoFace;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GPExpressionOptEngine.kt */
/* loaded from: classes9.dex */
public final class zg8 extends Lambda implements Function0<String> {
    final /* synthetic */ List<GroupPhotoFace> $bestEyeRequestList;
    final /* synthetic */ long $start;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zg8(long j, List<GroupPhotoFace> list) {
        super(0);
        this.$start = j;
        this.$bestEyeRequestList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<collectBestTakeList> cost time=");
        long j = this.$start;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, " bestEyeRequestList.size=");
        return dic.a(this.$bestEyeRequestList, sb);
    }
}
