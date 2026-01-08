package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class g4m extends Lambda implements Function0<String> {
    final /* synthetic */ i4m $thumbLineSlot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g4m(i4m i4m) {
        super(0);
        this.$thumbLineSlot = i4m;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loadContent] viewData is null for position " + this.$thumbLineSlot.f5348a;
    }
}
