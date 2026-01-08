package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseReloadAllTask.kt */
/* loaded from: classes8.dex */
public final class eu1 extends Lambda implements Function0<String> {
    final /* synthetic */ int $index;
    final /* synthetic */ obb<Object> $oldItemInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eu1(int i, obb<Object> obb) {
        super(0);
        this.$index = i;
        this.$oldItemInfo = obb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadedData,same [" + this.$index + FileHighlighter.PARAMS_DIVIDER + this.$oldItemInfo + ']';
    }
}
