package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorGroupPhotoState.kt */
/* loaded from: classes10.dex */
public final class aj6 extends Lambda implements Function0<String> {
    final /* synthetic */ Rect $endOriginRect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aj6(Rect rect) {
        super(0);
        this.$endOriginRect = rect;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<updateExitTransitionRect> after endOriginRect=" + this.$endOriginRect.toShortString();
    }
}
