package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ReleaseCShotHelper.kt */
/* loaded from: classes8.dex */
public final class woi extends Lambda implements Function0<String> {
    final /* synthetic */ bw7 $fileResponse;
    final /* synthetic */ cq1 $imageInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public woi(bw7 bw7, cq1 cq1) {
        super(0);
        this.$fileResponse = bw7;
        this.$imageInfo = cq1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[moveReleaseFilesByMediaStore] move success=");
        bw7 bw7 = this.$fileResponse;
        String str = null;
        sb.append(bw7 != null ? Boolean.valueOf(bw7.f2552a) : null);
        sb.append(",err=");
        bw7 bw72 = this.$fileResponse;
        if (bw72 != null) {
            str = bw72.b;
        }
        sb.append(str);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        sb.append(hma.l(this.$imageInfo.f));
        return sb.toString();
    }
}
