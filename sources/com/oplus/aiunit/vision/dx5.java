package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DropPresenter.kt */
/* loaded from: classes8.dex */
public final class dx5 extends Lambda implements Function0<String> {
    final /* synthetic */ String $targetPath;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dx5(String str) {
        super(0);
        this.$targetPath = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "copyFileFromTmp come targetPath=" + this.$targetPath;
    }
}
