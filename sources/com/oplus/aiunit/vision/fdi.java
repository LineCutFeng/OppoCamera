package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: QuickImageMapManager.kt */
/* loaded from: classes8.dex */
public final class fdi extends Lambda implements Function0<String> {
    final /* synthetic */ yp7 $dstImageInfo;
    final /* synthetic */ yp7 $srcImageInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fdi(yp7 yp7, yp7 yp72) {
        super(0);
        this.$srcImageInfo = yp7;
        this.$dstImageInfo = yp72;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<migrateSrc2Dst> failed! return false! srcMediaId=");
        sb.append(this.$srcImageInfo.f12656a);
        sb.append(", srcFilePath=");
        que que = que.b;
        xr4.c(que, this.$srcImageInfo.b, sb, ", dstMediaId=");
        sb.append(this.$dstImageInfo.f12656a);
        sb.append(", dstFilePath=");
        return q62.a(que, this.$dstImageInfo.b, sb);
    }
}
