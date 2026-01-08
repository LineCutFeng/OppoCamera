package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.zz7;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FilterRecommendHelper.kt */
/* loaded from: classes10.dex */
public final class a08 extends Lambda implements Function0<String> {
    final /* synthetic */ List<zz7.b> $filterList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a08(List<zz7.b> list) {
        super(0);
        this.$filterList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "filterList: " + this.$filterList;
    }
}
