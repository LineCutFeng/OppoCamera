package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CopyResourceFileToDataDirTask.kt */
/* loaded from: classes10.dex */
public final class nv4 extends Lambda implements Function0<String> {
    final /* synthetic */ String $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nv4(String str) {
        super(0);
        this.$it = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "copyOriginalFile, already copy, originFileSubPath=" + this.$it;
    }
}
