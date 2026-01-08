package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelinePreLoader.kt */
/* loaded from: classes8.dex */
public final class vcm extends Lambda implements Function0<String> {
    final /* synthetic */ String $text;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vcm(String str) {
        super(0);
        this.$text = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getTimePreloadCacheMediaIds = " + this.$text;
    }
}
