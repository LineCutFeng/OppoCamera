package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.yn8;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryScanPersonPetProviderHelper.kt */
/* loaded from: classes9.dex */
public final class vq8 extends Lambda implements Function0<String> {
    final /* synthetic */ List<yn8.c> $existPersonPetGroupDataInfoList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vq8(List<yn8.c> list) {
        super(0);
        this.$existPersonPetGroupDataInfoList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$existPersonPetGroupDataInfoList, new StringBuilder("updatePersonPetGroupData, existPersonPetGroupDataInfoList.size="));
    }
}
