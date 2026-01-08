package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsLabelParser.kt */
/* loaded from: classes8.dex */
public final class fn extends Lambda implements Function0<String> {
    final /* synthetic */ List<String> $array;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fn(List<String> list) {
        super(0);
        this.$array = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getDiffs fastSplit array.size is " + this.$array.size() + " != DIFF_FILE_INFO_COL=4";
    }
}
