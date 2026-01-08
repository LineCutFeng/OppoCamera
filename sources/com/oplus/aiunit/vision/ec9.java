package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: GroupPhotoFileOperator.kt */
/* loaded from: classes9.dex */
public final class ec9 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $it;
    final /* synthetic */ nc9 $optimizedState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ec9(boolean z, nc9 nc9) {
        super(0);
        this.$it = z;
        this.$optimizedState = nc9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[resetLegacyOptStateTransaction] success=" + this.$it + ". state=" + this.$optimizedState + FilenameUtils.EXTENSION_SEPARATOR;
    }
}
