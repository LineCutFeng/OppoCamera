package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PetScanner.kt */
/* loaded from: classes9.dex */
public final class p5f extends Lambda implements Function0<String> {
    final /* synthetic */ List<v3f> $allUpdateList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p5f(List<v3f> list) {
        super(0);
        this.$allUpdateList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$allUpdateList, new StringBuilder("updateDefaultCover, start. allUpdateList.size = "));
    }
}
