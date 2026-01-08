package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TileDecoder.kt */
/* loaded from: classes8.dex */
public final class l7m extends Lambda implements Function0<String> {
    final /* synthetic */ String $colorSpaceName;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l7m(String str) {
        super(0);
        this.$colorSpaceName = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return vdo.a(new StringBuilder("[adjustBitmapColorSpaceIfNeeded] current is special colorSpace="), this.$colorSpaceName, ", need set to sRGB!");
    }
}
