package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: UploadProxy.kt */
/* loaded from: classes7.dex */
public final class r6n extends Lambda implements Function0<String> {
    final /* synthetic */ int $index;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r6n(int i) {
        super(0);
        this.$index = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("[getMediaItemByIndex] is null or has invalid filepath for "), this.$index, ",cannot request its download info");
    }
}
