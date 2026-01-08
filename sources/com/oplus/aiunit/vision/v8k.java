package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareSessionManagerImpl.kt */
/* loaded from: classes9.dex */
public final class v8k extends Lambda implements Function0<String> {
    final /* synthetic */ p8k $shareSessionImpl;
    final /* synthetic */ String $uuid;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v8k(String str, p8k p8k) {
        super(0);
        this.$uuid = str;
        this.$shareSessionImpl = p8k;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[createSession] create share session succeeded, id:" + this.$uuid + ", shareSession:" + this.$shareSessionImpl;
    }
}
