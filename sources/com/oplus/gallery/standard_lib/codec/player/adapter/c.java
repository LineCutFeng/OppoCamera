package com.oplus.gallery.standard_lib.codec.player.adapter;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SessionPlayerWrapper.kt */
/* loaded from: classes10.dex */
public final class c extends Lambda implements Function0<String> {
    final /* synthetic */ SessionPlayerWrapper this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(SessionPlayerWrapper sessionPlayerWrapper) {
        super(0);
        this.this$0 = sessionPlayerWrapper;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[onSuccess] createPlayer onSuccess bindSurface=");
        sb.append(this.this$0.g != null);
        sb.append(' ');
        sb.append(this.this$0.c);
        return sb.toString();
    }
}
