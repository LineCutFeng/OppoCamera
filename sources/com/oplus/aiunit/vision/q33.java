package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionScanner.kt */
/* loaded from: classes9.dex */
public final class q33 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isAdd;
    final /* synthetic */ List<d13> $subList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q33(List<d13> list, boolean z) {
        super(0);
        this.$subList = list;
        this.$isAdd = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("convertImageToCaption, size = ");
        nd5.a(this.$subList, sb, ", isAdd = ");
        sb.append(this.$isAdd);
        return sb.toString();
    }
}
