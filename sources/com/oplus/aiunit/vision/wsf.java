package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.tjf;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFuncViewModel.kt */
/* loaded from: classes8.dex */
public final class wsf extends Lambda implements Function0<String> {
    final /* synthetic */ tjf.c $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wsf(tjf.c cVar) {
        super(0);
        this.$it = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "observer focusPagerThumbnail:" + this.$it;
    }
}
