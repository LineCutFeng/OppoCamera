package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class gxg extends Lambda implements Function0<String> {
    final /* synthetic */ t7l $reply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gxg(t7l t7l) {
        super(0);
        this.$reply = t7l;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("[shouldReleaseContent] <pending release task (slot="), this.$reply.f10242a.b, ")> start pending.");
    }
}
