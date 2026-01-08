package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreProcessHelper.kt */
/* loaded from: classes10.dex */
public final class olh extends Lambda implements Function0<String> {
    final /* synthetic */ List<yde> $recordList;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.yde> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public olh(List<? extends yde> list) {
        super(0);
        this.$recordList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$recordList, new StringBuilder("requestBitmapWithoutSpecialRecord, recordSize="));
    }
}
