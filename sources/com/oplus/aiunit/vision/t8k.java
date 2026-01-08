package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareSessionManagerImpl.kt */
/* loaded from: classes9.dex */
public final class t8k extends Lambda implements Function0<String> {
    final /* synthetic */ Map.Entry<String, o8k> $entry;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t8k(Map.Entry<String, o8k> entry) {
        super(0);
        this.$entry = entry;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[close]close failed, cause:shareSession as shareSessionImpl failed, id:" + this.$entry.getKey() + ", shareSession:" + this.$entry.getValue();
    }
}
