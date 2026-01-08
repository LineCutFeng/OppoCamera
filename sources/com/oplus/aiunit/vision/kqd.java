package com.oplus.aiunit.vision;

import java.io.InputStream;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveThumbnailBitmapLoader.kt */
/* loaded from: classes10.dex */
public final class kqd extends Lambda implements Function0<InputStream> {
    final /* synthetic */ wod $oliveDecode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kqd(wod wod) {
        super(0);
        this.$oliveDecode = wod;
    }

    @Override // kotlin.jvm.functions.Function0
    public final InputStream invoke() {
        return this.$oliveDecode.e();
    }
}
