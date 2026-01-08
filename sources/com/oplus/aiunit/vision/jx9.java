package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HeifTransformChannel.kt */
/* loaded from: classes6.dex */
public final class jx9 extends Lambda implements Function0<String> {
    final /* synthetic */ String $imagePath;
    final /* synthetic */ int $index;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jx9(String str, int i) {
        super(0);
        this.$imagePath = str;
        this.$index = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("transform path = ");
        xr4.c(que.b, this.$imagePath, sb, ", ");
        sb.append(this.$index);
        return sb.toString();
    }
}
