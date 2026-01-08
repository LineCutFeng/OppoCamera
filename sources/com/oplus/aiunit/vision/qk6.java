package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorImageTransitionManager.kt */
/* loaded from: classes10.dex */
public final class qk6 extends Lambda implements Function0<String> {
    final /* synthetic */ int $imageHeight;
    final /* synthetic */ int $imageWidth;
    final /* synthetic */ Rect $it;
    final /* synthetic */ Rect $limitDisplayRect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qk6(Rect rect, int i, int i2, Rect rect2) {
        super(0);
        this.$limitDisplayRect = rect;
        this.$imageWidth = i;
        this.$imageHeight = i2;
        this.$it = rect2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getFinalDisplayRect] limitDisplayRect=" + this.$limitDisplayRect + ", imageWidth=" + this.$imageWidth + ", imageHeight=" + this.$imageHeight + ", target=" + this.$it;
    }
}
