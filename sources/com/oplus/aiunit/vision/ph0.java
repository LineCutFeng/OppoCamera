package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumPasswordSettingsUtil.kt */
/* loaded from: classes8.dex */
public final class ph0 extends Lambda implements Function0<String> {
    final /* synthetic */ int $type;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ph0(int i) {
        super(0);
        this.$type = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "jumpToChooseEncryptStyle type = " + this.$type;
    }
}
