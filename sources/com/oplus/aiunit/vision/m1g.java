package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: PhotoLnSViewModel.kt */
/* loaded from: classes8.dex */
public final class m1g extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m1g(boolean z) {
        super(0);
        this.$it = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return lg2.c(new StringBuilder("<isOliveLongPressHandlingObserver> called "), this.$it, FilenameUtils.EXTENSION_SEPARATOR);
    }
}
