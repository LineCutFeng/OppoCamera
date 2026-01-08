package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterSection.kt */
/* loaded from: classes10.dex */
public final class mtn extends Lambda implements Function0<String> {
    final /* synthetic */ List<sl6> $privacyWatermarkMenuData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mtn(List<sl6> list) {
        super(0);
        this.$privacyWatermarkMenuData = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "initPrivacyWatermarkListView " + this.$privacyWatermarkMenuData;
    }
}
