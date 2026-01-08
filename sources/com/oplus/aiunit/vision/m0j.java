package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class m0j extends Lambda implements Function0<String> {
    final /* synthetic */ p2j $style;
    final /* synthetic */ String $styleId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m0j(String str, p2j p2j) {
        super(0);
        this.$styleId = str;
        this.$style = p2j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("checkStyleDataAllDownloaded, styleId:");
        sb.append(this.$styleId);
        sb.append(", jsonMd5:");
        return vdo.a(sb, this.$style.g, " not found in resource table");
    }
}
