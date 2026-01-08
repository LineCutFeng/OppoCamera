package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class xe9 extends Lambda implements Function0<String> {
    final /* synthetic */ sxi $resourceKey;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xe9(sxi sxi) {
        super(0);
        this.$resourceKey = sxi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<preDecodeThumbnail> failed to request bitmap, resourceKey=" + this.$resourceKey;
    }
}
