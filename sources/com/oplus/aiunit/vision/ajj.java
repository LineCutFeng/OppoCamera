package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SearchContentObserver.kt */
/* loaded from: classes9.dex */
public final class ajj extends Lambda implements Function0<String> {
    final /* synthetic */ String $fragmentClassName;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ajj(String str) {
        super(0);
        this.$fragmentClassName = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[isInPhotoViewScene] PhotoFragment is resumed: " + this.$fragmentClassName;
    }
}
