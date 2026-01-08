package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterManager.kt */
/* loaded from: classes10.dex */
public final class f30 extends Lambda implements Function0<String> {
    final /* synthetic */ String $path;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f30(String str) {
        super(0);
        this.$path = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[readBitmap] failed! file not exist: path=" + this.$path;
    }
}
