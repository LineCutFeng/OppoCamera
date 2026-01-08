package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.oplus.gallery.standard_lib.ui.toolbar.behavior.HeaderTipScrollBehavior;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HeaderTipScrollBehavior.kt */
/* loaded from: classes10.dex */
public final class xu9 extends Lambda implements Function0<String> {
    final /* synthetic */ int $dy;
    final /* synthetic */ ViewGroup $it;
    final /* synthetic */ int $newHeight;
    final /* synthetic */ HeaderTipScrollBehavior this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xu9(int i, ViewGroup viewGroup, int i2, HeaderTipScrollBehavior headerTipScrollBehavior) {
        super(0);
        this.$newHeight = i;
        this.$it = viewGroup;
        this.$dy = i2;
        this.this$0 = headerTipScrollBehavior;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onListScroll] newHeight=" + this.$newHeight + " height=" + this.$it.getHeight() + " dy=" + this.$dy + " headerTipHeight=" + this.this$0.e + " alpha=" + this.$it.getAlpha();
    }
}
