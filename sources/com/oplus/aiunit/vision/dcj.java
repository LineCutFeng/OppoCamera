package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SaveOliveFileTask.kt */
/* loaded from: classes11.dex */
public final class dcj extends Lambda implements Function0<String> {
    final /* synthetic */ Boolean $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dcj(Boolean bool) {
        super(0);
        this.$it = bool;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[writeSaveInfoToTarget] isSuccess: " + this.$it;
    }
}
