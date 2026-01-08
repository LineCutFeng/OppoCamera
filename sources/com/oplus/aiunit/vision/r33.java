package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionScanner.kt */
/* loaded from: classes9.dex */
public final class r33 extends Lambda implements Function0<String> {
    final /* synthetic */ List<d13> $subList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r33(List<d13> list) {
        super(0);
        this.$subList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$subList, new StringBuilder("convertImageToVector, size = "));
    }
}
