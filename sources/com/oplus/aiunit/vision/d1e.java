package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OlivePreviewController.kt */
/* loaded from: classes10.dex */
public final class d1e extends Lambda implements Function0<String> {
    final /* synthetic */ String $interpolationJson;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d1e(String str) {
        super(0);
        this.$interpolationJson = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[initSourceMetaData] interpolationJson = " + this.$interpolationJson;
    }
}
