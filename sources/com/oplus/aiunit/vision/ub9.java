package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.apache.commons.io.FilenameUtils;

/* compiled from: GroupPhotoFileOperator.kt */
/* loaded from: classes9.dex */
public final class ub9 extends Lambda implements Function0<String> {
    final /* synthetic */ nc9 $optState;
    final /* synthetic */ Integer $originalStateCode;
    final /* synthetic */ Ref.IntRef $stateCode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ub9(nc9 nc9, Integer num, Ref.IntRef intRef) {
        super(0);
        this.$optState = nc9;
        this.$originalStateCode = num;
        this.$stateCode = intRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[convertOptimizationStateCode] done. inputState=");
        sb.append(this.$optState);
        sb.append(", originalStateCode=");
        sb.append(this.$originalStateCode);
        sb.append(", outputCode=");
        return kj1.a(sb, this.$stateCode.element, FilenameUtils.EXTENSION_SEPARATOR);
    }
}
