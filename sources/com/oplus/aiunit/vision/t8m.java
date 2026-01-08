package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TileLayouter.kt */
/* loaded from: classes10.dex */
public final class t8m extends Lambda implements Function0<String> {
    final /* synthetic */ int $level;
    final /* synthetic */ Rect $resultDecodeRect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t8m(int i, Rect rect) {
        super(0);
        this.$level = i;
        this.$resultDecodeRect = rect;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateVisibleRect level=" + this.$level + " rect=" + this.$resultDecodeRect;
    }
}
