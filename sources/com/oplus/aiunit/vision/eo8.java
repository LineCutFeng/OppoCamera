package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.yn8;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryScanPersonPetProviderHelper.kt */
/* loaded from: classes9.dex */
public final class eo8 extends Lambda implements Function0<String> {
    final /* synthetic */ List<yn8.c> $finalGroupDataInfoList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eo8(List<yn8.c> list) {
        super(0);
        this.$finalGroupDataInfoList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("createPersonPetGroup, finalGroupDataInfoList.size=");
        List<yn8.c> list = this.$finalGroupDataInfoList;
        sb.append(list != null ? Integer.valueOf(list.size()) : null);
        return sb.toString();
    }
}
