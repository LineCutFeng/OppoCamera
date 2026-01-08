package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class h0j extends Lambda implements Function0<String> {
    final /* synthetic */ f3j $descriptionTransFileEntity;
    final /* synthetic */ v1j $guidePop;
    final /* synthetic */ String $guidePopId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h0j(String str, v1j v1j, f3j f3j) {
        super(0);
        this.$guidePopId = str;
        this.$guidePop = v1j;
        this.$descriptionTransFileEntity = f3j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("checkGuidePopupDataAllDownloaded, guidePopId:");
        sb.append(this.$guidePopId);
        sb.append(", descriptionTextId:");
        sb.append(this.$guidePop.f);
        sb.append(", descriptionTextTransFilePath:");
        return vdo.a(sb, this.$descriptionTransFileEntity.f, " file not exists");
    }
}
