package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ReleaseCShotHelper.kt */
/* loaded from: classes8.dex */
public final class lh7 extends Lambda implements Function0<String> {
    final /* synthetic */ List<cq1> $selectFileImageInfos;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lh7(List<cq1> list) {
        super(0);
        this.$selectFileImageInfos = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$selectFileImageInfos, new StringBuilder("[copySelectFiles] selectedFiles size = "));
    }
}
