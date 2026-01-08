package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ReleaseCShotHelper.kt */
/* loaded from: classes8.dex */
public final class toi extends Lambda implements Function0<String> {
    final /* synthetic */ int $mediaSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public toi(int i) {
        super(0);
        this.$mediaSize = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[deleteCShotFileFromMediaStore]: delete media store redundant record, mediaSize:" + this.$mediaSize;
    }
}
