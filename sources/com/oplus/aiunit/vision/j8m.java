package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TileDrawableLoader.kt */
/* loaded from: classes8.dex */
public final class j8m extends Lambda implements Function0<String> {
    final /* synthetic */ qlc $originalMediaItem;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j8m(qlc qlc) {
        super(0);
        this.$originalMediaItem = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onCreateLoadJob] ignore, regionDecoder not found, path=" + this.$originalMediaItem.b;
    }
}
