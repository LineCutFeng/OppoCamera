package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class vzi extends Lambda implements Function0<String> {
    final /* synthetic */ String $cornerIconId;
    final /* synthetic */ tzi $cornerMark;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vzi(String str, tzi tzi) {
        super(0);
        this.$cornerIconId = str;
        this.$cornerMark = tzi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("checkCornerMarkDataAllDownloaded, cornerIconId:");
        sb.append(this.$cornerIconId);
        sb.append(", cornerFilepath:");
        return vdo.a(sb, this.$cornerMark.c, " not all downloaded");
    }
}
