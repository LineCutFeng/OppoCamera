package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: InputArgumentsVM.kt */
/* loaded from: classes10.dex */
public final class l2b extends Lambda implements Function0<String> {
    final /* synthetic */ int $input;
    final /* synthetic */ int $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l2b(int i, int i2) {
        super(0);
        this.$input = i;
        this.$it = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[collectForMenuAutoSelect] autoSelect: input=");
        sb.append(this.$input);
        sb.append(", strategy=");
        return kj1.a(sb, this.$it, FilenameUtils.EXTENSION_SEPARATOR);
    }
}
