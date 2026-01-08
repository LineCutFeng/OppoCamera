package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DiffStage.kt */
/* loaded from: classes9.dex */
public final class yi5 extends Lambda implements Function0<String> {
    final /* synthetic */ List<ki5> $diffList;
    final /* synthetic */ y55<Object> $newDataSet;
    final /* synthetic */ y55<Object> $oldDataSet;
    final /* synthetic */ gj5<Object, Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yi5(gj5<Object, Object> gj5, List<ki5> list, y55<Object> y55, y55<Object> y552) {
        super(0);
        this.this$0 = gj5;
        this.$diffList = list;
        this.$oldDataSet = y55;
        this.$newDataSet = y552;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calcDiffEventsNotDirty] diffList : " + gj5.a(this.this$0, this.$diffList) + " , oldDataSet : " + this.$oldDataSet + " , newDataSet : " + this.$newDataSet;
    }
}
