package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditInfoScanner.kt */
/* loaded from: classes9.dex */
public final class g26 extends Lambda implements Function0<String> {
    final /* synthetic */ List<String> $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g26(List<String> list) {
        super(0);
        this.$it = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("safeDeleteFile, needDeleteSize=");
        List<String> list = this.$it;
        sb.append(list != null ? Integer.valueOf(list.size()) : null);
        return sb.toString();
    }
}
