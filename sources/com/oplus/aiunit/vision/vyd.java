package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveDrawableLoader.kt */
/* loaded from: classes8.dex */
public final class vyd extends Lambda implements Function0<Boolean> {
    final /* synthetic */ qlc $mediaItem;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vyd(qlc qlc) {
        super(0);
        this.$mediaItem = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z = true;
        boolean z2 = !vlc.n(this.$mediaItem);
        boolean q = vlc.q(this.$mediaItem);
        if (!z2 && !q) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
