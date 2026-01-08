package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class j0j extends Lambda implements Function0<String> {
    final /* synthetic */ f3j $confirmTransFileEntity;
    final /* synthetic */ v1j $guidePop;
    final /* synthetic */ String $guidePopId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j0j(String str, v1j v1j, f3j f3j) {
        super(0);
        this.$guidePopId = str;
        this.$guidePop = v1j;
        this.$confirmTransFileEntity = f3j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("checkGuidePopupDataAllDownloaded, guidePopId:");
        sb.append(this.$guidePopId);
        sb.append(", confirmTextId:");
        sb.append(this.$guidePop.g);
        sb.append(", confirmTextTransFilePath:");
        return vdo.a(sb, this.$confirmTransFileEntity.f, " file not exists");
    }
}
