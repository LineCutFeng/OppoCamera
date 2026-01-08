package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: DelayRecycleScanner.kt */
/* loaded from: classes9.dex */
public final class qc5 extends Lambda implements Function0<String> {
    final /* synthetic */ List<Long> $mediaIdList;
    final /* synthetic */ oz1[] $updateResult;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qc5(List<Long> list, oz1[] oz1Arr) {
        super(0);
        this.$mediaIdList = list;
        this.$updateResult = oz1Arr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("\n                [resetDelayRecycleFlag]\n                mediaIdList: ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.$mediaIdList, null, null, null, 0, null, null, 63, null));
        sb.append("\n                updateResult: ");
        oz1[] oz1Arr = this.$updateResult;
        Intrinsics.checkNotNullExpressionValue(oz1Arr, "$updateResult");
        sb.append(ArraysKt___ArraysKt.joinToString$default(oz1Arr, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        sb.append("\n            ");
        return StringsKt.trimIndent(sb.toString());
    }
}
