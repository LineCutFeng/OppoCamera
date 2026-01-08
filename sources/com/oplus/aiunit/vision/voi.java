package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ReleaseCShotHelper.kt */
/* loaded from: classes8.dex */
public final class voi extends Lambda implements Function0<String> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ cq1 $imageInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public voi(cq1 cq1, String str) {
        super(0);
        this.$imageInfo = cq1;
        this.$filePath = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[moveReleaseFilesByMediaStore] skip,no file! mediaId:" + this.$imageInfo.b + FileHighlighter.PARAMS_DIVIDER + hma.l(this.$filePath);
    }
}
