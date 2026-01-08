package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveSection.kt */
/* loaded from: classes9.dex */
public final class hgg extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $support;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hgg(boolean z) {
        super(0);
        this.$support = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<onOliveSupportChanged> supportOlive= " + this.$support;
    }
}
