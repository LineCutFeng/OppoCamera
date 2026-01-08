package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class e0j extends Lambda implements Function0<String> {
    final /* synthetic */ v1j $guidePop;
    final /* synthetic */ String $guidePopId;
    final /* synthetic */ e3j $guidePopMetadata;
    final /* synthetic */ f3j $titleTransFileEntity;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e0j(String str, v1j v1j, f3j f3j, e3j e3j) {
        super(0);
        this.$guidePopId = str;
        this.$guidePop = v1j;
        this.$titleTransFileEntity = f3j;
        this.$guidePopMetadata = e3j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("checkGuidePopupDataAllDownloaded, guidePopId:");
        sb.append(this.$guidePopId);
        sb.append(", titleTextId:");
        sb.append(this.$guidePop.e);
        sb.append(", md5 not match, local:");
        sb.append(this.$titleTransFileEntity.e);
        sb.append(", remote:");
        q1j f = this.$guidePopMetadata.f();
        sb.append(f != null ? f.b() : null);
        return sb.toString();
    }
}
