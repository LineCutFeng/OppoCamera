package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoIsolationTopMenu.kt */
/* loaded from: classes9.dex */
public final class ikm extends Lambda implements Function0<String> {
    final /* synthetic */ oa1<Drawable> $asyncObj;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ikm(oa1<Drawable> oa1) {
        super(0);
        this.$asyncObj = oa1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[preloadNavLightIcon] preload asyncObj : " + this.$asyncObj;
    }
}
