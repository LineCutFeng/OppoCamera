package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoPreHandler.kt */
/* loaded from: classes9.dex */
public final class uc9 extends Lambda implements Function0<String> {
    final /* synthetic */ String $reason;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uc9(String str) {
        super(0);
        this.$reason = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return vdo.a(new StringBuilder("[preHandleFailed] reason="), this.$reason, ". callbackAfterDone will not be call!");
    }
}
