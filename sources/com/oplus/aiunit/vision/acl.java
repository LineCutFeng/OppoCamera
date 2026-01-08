package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: StickerVM.kt */
/* loaded from: classes10.dex */
public final class acl extends Lambda implements Function0<String> {
    final /* synthetic */ hbl $arg;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public acl(hbl hbl) {
        super(0);
        this.$arg = hbl;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "stickerRep, id: " + this.$arg.f5008a;
    }
}
