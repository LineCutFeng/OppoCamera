package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.gallery.collagepage.ui.CollageMenuFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageMenuFragment.kt */
/* loaded from: classes8.dex */
public final class ub4 extends Lambda implements Function0<Rect> {
    final /* synthetic */ CollageMenuFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ub4(CollageMenuFragment collageMenuFragment) {
        super(0);
        this.this$0 = collageMenuFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Rect invoke() {
        Rect bounds = this.this$0.requireActivity().getWindowManager().getCurrentWindowMetrics().getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        return bounds;
    }
}
