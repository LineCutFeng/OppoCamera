package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class r8g extends Lambda implements Function0<String> {
    final /* synthetic */ String $invoker;
    final /* synthetic */ int $requestCode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r8g(int i, String str) {
        super(0);
        this.$requestCode = i;
        this.$invoker = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[suppressTopMenuIconShowIfNeed] requestCode=" + this.$requestCode + ", invoker=" + this.$invoker;
    }
}
