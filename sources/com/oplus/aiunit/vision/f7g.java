package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class f7g extends Lambda implements Function0<String> {
    final /* synthetic */ Rect $contentDisplayRect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f7g(Rect rect) {
        super(0);
        this.$contentDisplayRect = rect;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<doPrepareEditImageParam> after contentDisplayRect=" + this.$contentDisplayRect.toShortString();
    }
}
