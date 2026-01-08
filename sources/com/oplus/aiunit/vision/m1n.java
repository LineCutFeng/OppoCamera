package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.foundation.ui.R$id;
import com.oplus.gallery.photo_page.ui.section.details.widget.OverlayConstraintLayout;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TraversalStaggerExt.kt */
/* loaded from: classes10.dex */
public final class m1n {

    /* renamed from: a  reason: collision with root package name */
    public static final int f7011a = R$id.tag_traversal_limiter;

    public static final woa a(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object tag = view.getTag(f7011a);
        if (tag instanceof woa) {
            return (woa) tag;
        }
        return null;
    }

    public static final void b(OverlayConstraintLayout overlayConstraintLayout, up4 up4) {
        Intrinsics.checkNotNullParameter(overlayConstraintLayout, "<this>");
        if (!Intrinsics.areEqual(up4.f2140a, overlayConstraintLayout)) {
            kg8.s("TraversalStaggerExt", 3, null, l1n.INSTANCE, 4);
            return;
        }
        woa a2 = a(overlayConstraintLayout);
        if (!Intrinsics.areEqual(up4, a2)) {
            if (a2 != null) {
                up4.e(a2);
            }
            overlayConstraintLayout.setTag(f7011a, up4);
        }
    }
}
