package com.oplus.gallery.basebiz.transition;

import android.graphics.Rect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageTransitionManager.kt */
/* loaded from: classes8.dex */
public final class m extends Lambda implements Function0<String> {
    final /* synthetic */ Rect $targetPosition;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m(Rect rect) {
        super(0);
        this.$targetPosition = rect;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[targetPosition] =" + this.$targetPosition;
    }
}
