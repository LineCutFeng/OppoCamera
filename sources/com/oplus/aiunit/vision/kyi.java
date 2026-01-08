package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ResourcingAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class kyi extends Lambda implements Function0<String> {
    final /* synthetic */ sxi $key;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kyi(sxi sxi) {
        super(0);
        this.$key = sxi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[saveThumbnail] key not support, key=" + this.$key;
    }
}
