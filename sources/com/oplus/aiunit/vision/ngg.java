package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveSection.kt */
/* loaded from: classes9.dex */
public final class ngg extends Lambda implements Function0<String> {
    final /* synthetic */ String $reason;
    final /* synthetic */ boolean $show;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ngg(boolean z, String str) {
        super(0);
        this.$show = z;
        this.$reason = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<showOrHideTransformCompatibleFormatsTips> show=" + this.$show + " reason=" + this.$reason;
    }
}
