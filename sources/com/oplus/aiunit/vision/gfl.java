package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: StudyDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class gfl extends Lambda implements Function0<String> {
    final /* synthetic */ List<qfl> $list;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gfl(List<qfl> list) {
        super(0);
        this.$list = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$list, new StringBuilder("insertStudyData insert list size:"));
    }
}
