package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.widget.OverlayConstraintLayout;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalTraversalStagger.kt */
/* loaded from: classes10.dex */
public final class up4 extends ay1 {
    public final j1n d;
    public final j1n e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public up4(OverlayConstraintLayout overlayConstraintLayout, j1n j1n) {
        super(overlayConstraintLayout);
        j1n j1n2 = j1n.b;
        Intrinsics.checkNotNullParameter(overlayConstraintLayout, "view");
        Intrinsics.checkNotNullParameter(j1n2, "measureCondition");
        Intrinsics.checkNotNullParameter(j1n2, "layoutCondition");
        Intrinsics.checkNotNullParameter(j1n, "drawCondition");
        this.d = j1n2;
        this.e = j1n;
    }
}
