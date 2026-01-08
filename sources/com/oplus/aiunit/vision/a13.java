package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionImageInfo.kt */
/* loaded from: classes9.dex */
public final class a13 extends Lambda implements Function0<String> {
    final /* synthetic */ Map<Long, d13> $map;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a13(Map<Long, d13> map) {
        super(0);
        this.$map = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return nl.c(this.$map, new StringBuilder("buildCaptionImageInfoListForLocation, size:"));
    }
}
