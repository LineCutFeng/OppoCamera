package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class hpg extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isVisible;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hpg(boolean z) {
        super(0);
        this.$isVisible = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updatePhotoPagerVisibility] isVisible=" + this.$isVisible;
    }
}
