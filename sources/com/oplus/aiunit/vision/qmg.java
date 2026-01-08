package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageTransitionManager.kt */
/* loaded from: classes8.dex */
public final class qmg extends Lambda implements Function0<String> {
    final /* synthetic */ String $entrance;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qmg(String str) {
        super(0);
        this.$entrance = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyEnterTransitionStart] notifying, entrance=" + this.$entrance;
    }
}
