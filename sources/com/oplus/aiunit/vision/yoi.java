package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ReleaseCShotHelper.kt */
/* loaded from: classes8.dex */
public final class yoi extends Lambda implements Function0<String> {
    final /* synthetic */ List<cq1> $moveSuccessFiles;
    final /* synthetic */ List<cq1> $releaseFiles;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yoi(List<cq1> list, List<cq1> list2) {
        super(0);
        this.$releaseFiles = list;
        this.$moveSuccessFiles = list2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[moveReleaseFilesByMediaStore] end ");
        nd5.a(this.$releaseFiles, sb, "->");
        return dic.a(this.$moveSuccessFiles, sb);
    }
}
