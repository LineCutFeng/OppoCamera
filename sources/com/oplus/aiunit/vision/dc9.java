package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: GroupPhotoFileOperator.kt */
/* loaded from: classes9.dex */
public final class dc9 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $it;
    final /* synthetic */ int $optStateCode;
    final /* synthetic */ nc9 $optimizedState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dc9(boolean z, nc9 nc9, int i) {
        super(0);
        this.$it = z;
        this.$optimizedState = nc9;
        this.$optStateCode = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[resetCompatOptStateTransaction] success=");
        sb.append(this.$it);
        sb.append(". state=");
        sb.append(this.$optimizedState);
        sb.append(", code=");
        return kj1.a(sb, this.$optStateCode, FilenameUtils.EXTENSION_SEPARATOR);
    }
}
