package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.apache.commons.io.FilenameUtils;

/* compiled from: GroupPhotoFileOperator.kt */
/* loaded from: classes9.dex */
public final class cc9 extends Lambda implements Function0<String> {
    final /* synthetic */ nc9 $optState;
    final /* synthetic */ int $optStateCode;
    final /* synthetic */ Ref.IntRef $stateCode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cc9(int i, nc9 nc9, Ref.IntRef intRef) {
        super(0);
        this.$optStateCode = i;
        this.$optState = nc9;
        this.$stateCode = intRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[parseOptimizationStateCode] done. inputCode=");
        sb.append(this.$optStateCode);
        sb.append(", outputState=");
        sb.append(this.$optState);
        sb.append(" stateCode=");
        return kj1.a(sb, this.$stateCode.element, FilenameUtils.EXTENSION_SEPARATOR);
    }
}
