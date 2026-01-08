package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class r0j extends Lambda implements Function0<String> {
    final /* synthetic */ f3j $desTransFileEntity;
    final /* synthetic */ String $styleId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r0j(String str, f3j f3j) {
        super(0);
        this.$styleId = str;
        this.$desTransFileEntity = f3j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("checkStyleTransFileIsDownload, styleId:");
        sb.append(this.$styleId);
        sb.append(", desTransFileEntityPath:");
        return vdo.a(sb, this.$desTransFileEntity.f, " file not exists");
    }
}
