package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPreviewViewModel.kt */
/* loaded from: classes8.dex */
public final class btg extends Lambda implements Function0<String> {
    final /* synthetic */ int $count;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public btg(int i) {
        super(0);
        this.$count = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return kj1.a(new StringBuilder("[getPreviewTitle] error, count:"), this.$count, ' ');
    }
}
