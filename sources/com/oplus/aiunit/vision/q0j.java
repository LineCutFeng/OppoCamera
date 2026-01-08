package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class q0j extends Lambda implements Function0<String> {
    final /* synthetic */ String $desTextMd5;
    final /* synthetic */ f3j $desTransFileEntity;
    final /* synthetic */ String $styleId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q0j(String str, String str2, f3j f3j) {
        super(0);
        this.$styleId = str;
        this.$desTextMd5 = str2;
        this.$desTransFileEntity = f3j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("checkStyleTransFileIsDownload, styleId:");
        sb.append(this.$styleId);
        sb.append(", desTextMd5");
        sb.append(this.$desTextMd5);
        sb.append(", resMd5 ");
        return vdo.a(sb, this.$desTransFileEntity.e, " description md5 not match ");
    }
}
