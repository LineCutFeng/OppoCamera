package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: ScanOcrResultConvert.kt */
/* loaded from: classes8.dex */
public final class jej extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $count;
    final /* synthetic */ List<yej> $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jej(Ref.IntRef intRef, List<yej> list) {
        super(0);
        this.$count = intRef;
        this.$result = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("ScanOcrResultConvert, total in db count: ");
        sb.append(this.$count.element);
        sb.append(", valid count: ");
        return dic.a(this.$result, sb);
    }
}
