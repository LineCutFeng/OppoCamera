package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ReleaseCShotHelper.kt */
/* loaded from: classes8.dex */
public final class moi extends Lambda implements Function0<String> {
    final /* synthetic */ List<cq1> $releaseFiles;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public moi(List<cq1> list) {
        super(0);
        this.$releaseFiles = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$releaseFiles, new StringBuilder("buildReleaseFilesOperationForLocalMedia, selectedFiles size = "));
    }
}
