package com.oplus.gallery.basebiz.transition;

import android.graphics.Rect;
import com.oplus.aiunit.vision.xx0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageTransitionManager.kt */
/* loaded from: classes8.dex */
public final class p extends Lambda implements Function0<String> {
    final /* synthetic */ xx0<Rect> $transition;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p(xx0<Rect> xx0) {
        super(0);
        this.$transition = xx0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[doExitWhenEnterTransition] duration: " + this.$transition.f12306a + " startDelay: " + this.$transition.b;
    }
}
