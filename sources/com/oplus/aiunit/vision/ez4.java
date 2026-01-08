package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CropSelector.kt */
/* loaded from: classes10.dex */
public final class ez4 extends Lambda implements Function0<String> {
    final /* synthetic */ List<kz4> $viewDataList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ez4(List<kz4> list) {
        super(0);
        this.$viewDataList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$viewDataList, new StringBuilder("initView. data size="));
    }
}
