package com.oplus.aiunit.vision;

import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: DelayRecycleScanner.kt */
/* loaded from: classes9.dex */
public final class jc5 extends Lambda implements Function0<String> {
    final /* synthetic */ Integer $recycleCount;
    final /* synthetic */ String[] $recycleMediaIdArgs;
    final /* synthetic */ String $recycleMediaIdWhere;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jc5(String str, String[] strArr, Integer num) {
        super(0);
        this.$recycleMediaIdWhere = str;
        this.$recycleMediaIdArgs = strArr;
        this.$recycleCount = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("\n                [performRecycle]\n                recycleMediaIdWhere: ");
        sb.append(this.$recycleMediaIdWhere);
        sb.append("\n                recycleMediaIdArgs: ");
        String[] strArr = this.$recycleMediaIdArgs;
        Intrinsics.checkNotNullExpressionValue(strArr, "$recycleMediaIdArgs");
        sb.append(ArraysKt___ArraysKt.joinToString$default(strArr, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        sb.append("\n                recycleCount: ");
        sb.append(this.$recycleCount);
        sb.append("\n            ");
        return StringsKt.trimIndent(sb.toString());
    }
}
