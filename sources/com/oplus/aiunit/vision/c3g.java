package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoViewModel.kt */
/* loaded from: classes7.dex */
public final class c3g extends Lambda implements Function0<String> {
    final /* synthetic */ int $slot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c3g(int i) {
        super(0);
        this.$slot = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[PhotoMediaItemGetter] cannot get mediaItem cause photoViewModel is null , is your VM finished ? slot : " + this.$slot;
    }
}
